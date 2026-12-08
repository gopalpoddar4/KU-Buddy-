import java.net.URLClassLoader;
import java.net.URL;
import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class Inspect {
    public static void main(String[] args) throws Exception {
        URL url = new File("pdf-compose-classes/").toURI().toURL();
        URLClassLoader loader = new URLClassLoader(new URL[]{url});
        
        Class<?> viewerKt = loader.loadClass("androidx.pdf.compose.PdfViewerKt");
        System.out.println("Methods in PdfViewerKt:");
        for (Method m : viewerKt.getDeclaredMethods()) {
            System.out.print(m.getName() + "(");
            for (Parameter p : m.getParameters()) {
                System.out.print(p.getName() + ":" + p.getType().getSimpleName() + " ");
            }
            System.out.println(")");
        }

        Class<?> stateKt = loader.loadClass("androidx.pdf.compose.PdfViewerStateKt");
        System.out.println("Methods in PdfViewerStateKt:");
        for (Method m : stateKt.getDeclaredMethods()) {
            System.out.print(m.getName() + "(");
            for (Parameter p : m.getParameters()) {
                System.out.print(p.getName() + ":" + p.getType().getSimpleName() + " ");
            }
            System.out.println(")");
        }
    }
}
