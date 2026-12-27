import java.util.*;
import java.io.*;

public class ReadFile {
    public static void read (String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            System.out.println("---Текст вашего файла---");
            System.out.println();
            String textByFileForUserRead;
            while ((textByFileForUserRead = reader.readLine()) != null) {
                System.out.println(textByFileForUserRead);
            }
        } catch (IOException e) {
            System.out.println("IOException!..");
        }
    }
}
