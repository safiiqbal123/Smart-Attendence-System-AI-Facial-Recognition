import javax.swing.*;
import org.opencv.core.Core;

public class OpenCVLoader {
    private static boolean loaded = false;

    public static boolean load() {
        if (loaded) return true;

        try {
            System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
            loaded = true;
            return true;
        } catch (UnsatisfiedLinkError e) {
            JOptionPane.showMessageDialog(
                    null,
                    "OpenCV DLL not found.\n\nFix:\n1. Copy opencv_java4120.dll\n2. Paste into your JDK bin folder\n\nError: " + e.getMessage()
            );
            return false;
        }
    }
}
