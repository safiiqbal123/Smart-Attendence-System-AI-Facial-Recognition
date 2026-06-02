import javax.swing.*;
import java.io.File;
import org.opencv.core.*;
import org.opencv.videoio.VideoCapture;
import org.opencv.highgui.HighGui;
import org.opencv.imgproc.Imgproc;
import org.opencv.imgcodecs.Imgcodecs;

public class FaceCapture {
    public static void captureFaceImages(String rollNo) {
        if (!OpenCVLoader.load()) return;

        try {
            File dir = new File("dataset/" + rollNo);
            if (!dir.exists()) dir.mkdirs();

            VideoCapture camera = new VideoCapture(0);
            if (!camera.isOpened()) {
                JOptionPane.showMessageDialog(null, "Camera not opened. Close Camera/Zoom/Meet and try again.");
                return;
            }

            JOptionPane.showMessageDialog(null,
                    "Webcam will open.\nKeep face inside the green box.\n30 images will be saved automatically.\nPress ESC to stop.");

            Mat frame = new Mat();
            int count = 0;

            while (count < 30) {
                camera.read(frame);
                if (frame.empty()) continue;

                Rect box = centerBox(frame);
                Imgproc.rectangle(frame, box, new Scalar(0, 255, 0), 2);

                Mat crop = new Mat(frame, box);
                Mat gray = new Mat();
                Imgproc.cvtColor(crop, gray, Imgproc.COLOR_BGR2GRAY);
                Imgproc.resize(gray, gray, new Size(200, 200));

                if (count % 1 == 0) {
                    Imgcodecs.imwrite("dataset/" + rollNo + "/face_" + count + ".jpg", gray);
                    count++;
                }

                Imgproc.putText(frame, "Captured: " + count + "/30", new Point(20, 35),
                        Imgproc.FONT_HERSHEY_SIMPLEX, 1, new Scalar(0, 255, 0), 2);

                HighGui.imshow("Face Capture", frame);
                if (HighGui.waitKey(120) == 27) break;
            }

            camera.release();
            HighGui.destroyAllWindows();
            JOptionPane.showMessageDialog(null, "Face images saved successfully: " + count);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Face Capture Error: " + ex.getMessage());
        }
    }

    static Rect centerBox(Mat frame) {
        int w = frame.width();
        int h = frame.height();
        int size = Math.min(w, h) / 2;
        int x = (w - size) / 2;
        int y = (h - size) / 2;
        return new Rect(x, y, size, size);
    }
}
