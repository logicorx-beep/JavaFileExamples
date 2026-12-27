import java.util.*;
import java.io.*;

public class WriteFile {
    public static void write (String filePath, Scanner scanner) {
        try (FileWriter fileWriter = new FileWriter(filePath)) {
            System.out.print("Введите текст вашего файла: ");
            String inputUserTextForFileCreate = scanner.nextLine();
            System.out.println();
            fileWriter.write(inputUserTextForFileCreate);
            System.out.println("---Файл успешно создан---");
        } catch (IOException e) {
            System.out.println("IOException!..");
        }
    }
}
