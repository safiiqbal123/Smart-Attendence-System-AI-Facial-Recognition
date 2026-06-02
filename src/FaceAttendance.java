import javax.swing.*;
import java.io.File;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import org.opencv.core.*;
import org.opencv.videoio.VideoCapture;
import org.opencv.highgui.HighGui;
import org.opencv.imgproc.Imgproc;
import org.opencv.imgcodecs.Imgcodecs;

public class FaceAttendance {
    public static void startAttendance() {
        if (!OpenCVLoader.load()) return;

        try {
            VideoCapture camera = new VideoCapture(0);
            if (!camera.isOpened()) {
                JOptionPane.showMessageDialog(null, "Camera not opened. Close Camera/Zoom/Meet and try again.");
                return;
            }

            JOptionPane.showMessageDialog(null,
                    "Webcam will open.\nKeep face inside the green box.\nAttendance marks when face matches.\nPress ESC to stop.");

            Mat frame = new Mat();

            while (true) {
                camera.read(frame);
                if (frame.empty()) continue;

                Rect box = FaceCapture.centerBox(frame);
                Imgproc.rectangle(frame, box, new Scalar(0, 255, 0), 2);

                Mat crop = new Mat(frame, box);
                Mat gray = new Mat();
                Imgproc.cvtColor(crop, gray, Imgproc.COLOR_BGR2GRAY);
                Imgproc.resize(gray, gray, new Size(200, 200));

                MatchResult result = findBestMatch(gray);

                if (result != null) {
                    Imgproc.putText(frame, "Best: " + result.rollNo + " Score: " + String.format("%.1f", result.score),
                            new Point(20, 35), Imgproc.FONT_HERSHEY_SIMPLEX, 0.8, new Scalar(0,255,0), 2);

                    if (result.score < 42) {
                        markAttendance(result.rollNo);
                        camera.release();
                        HighGui.destroyAllWindows();
                        JOptionPane.showMessageDialog(null, "Attendance marked for roll no: " + result.rollNo);
                        return;
                    }
                } else {
                    Imgproc.putText(frame, "No registered face found", new Point(20, 35),
                            Imgproc.FONT_HERSHEY_SIMPLEX, 0.8, new Scalar(0,0,255), 2);
                }

                HighGui.imshow("Face Attendance", frame);
                if (HighGui.waitKey(60) == 27) break;
            }

            camera.release();
            HighGui.destroyAllWindows();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Face Attendance Error: " + ex.getMessage());
        }
    }

    static MatchResult findBestMatch(Mat current) {
        File dataset = new File("dataset");
        if (!dataset.exists()) return null;

        File[] folders = dataset.listFiles(File::isDirectory);
        if (folders == null) return null;

        MatchResult best = null;

        for (File folder : folders) {
            File[] images = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".jpg"));
            if (images == null) continue;

            for (File img : images) {
                Mat saved = Imgcodecs.imread(img.getAbsolutePath(), Imgcodecs.IMREAD_GRAYSCALE);
                if (saved.empty()) continue;

                Imgproc.resize(saved, saved, new Size(200, 200));

                Mat diff = new Mat();
                Core.absdiff(current, saved, diff);
                Scalar mean = Core.mean(diff);
                double score = mean.val[0];

                if (best == null || score < best.score) {
                    best = new MatchResult(folder.getName(), score);
                }
            }
        }

        return best;
    }

    static void markAttendance(String rollNo) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement sid = con.prepareStatement("SELECT id FROM students WHERE roll_no=?");
            sid.setString(1, rollNo);
            ResultSet rs = sid.executeQuery();

            if (!rs.next()) {
                JOptionPane.showMessageDialog(null, "Student not found in database");
                con.close();
                return;
            }

            int studentId = rs.getInt("id");

            PreparedStatement check = con.prepareStatement(
                    "SELECT id FROM attendance WHERE student_id=? AND date=?"
            );
            check.setInt(1, studentId);
            check.setString(2, LocalDate.now().toString());
            ResultSet crs = check.executeQuery();

            if (crs.next()) {
                JOptionPane.showMessageDialog(null, "Attendance already marked today");
                con.close();
                return;
            }

            PreparedStatement pst = con.prepareStatement(
                    "INSERT INTO attendance(student_id, date, time, status) VALUES(?,?,?,?)"
            );

            pst.setInt(1, studentId);
            pst.setString(2, LocalDate.now().toString());
            pst.setString(3, LocalTime.now().withNano(0).toString());
            pst.setString(4, "Present");
            pst.executeUpdate();

            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Attendance Save Error: " + ex.getMessage());
        }
    }

    static class MatchResult {
        String rollNo;
        double score;

        MatchResult(String rollNo, double score) {
            this.rollNo = rollNo;
            this.score = score;
        }
    }
}
