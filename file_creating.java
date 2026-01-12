// Creating a file
package anjali;
import java.io.File;
import java.io.IOException;
public class Demo {
    public static void main(String[] args) throws IOException {
        // give full file path + file name
        File f = new File("C:\\Users\\anjal\\OneDrive\\Documents\\Desktop\\leaning.txt");
        if (f.createNewFile()) {
            System.out.println("The file is created");
        } else {
            System.out.println("File already exists");
        }
    }
}
