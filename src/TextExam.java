import java.util.*;

public class TextExam {
    private final Scanner scanner;

    public TextExam () {
        this.scanner = new Scanner(System.in);
    }

    public void run () {
        System.out.println("---Файловый менеджер---");
        System.out.println();

        System.out.print("Введите путь к файлу (Будьте внимательны!!!): ");
        String inputUserFilePath = scanner
                .nextLine()
                .strip();
        System.out.println();

        System.out.print("Выберите действия для файла читать/записывать: ");
        String inputUserAnswerByFileOperation = scanner
                .nextLine()
                .strip()
                .toLowerCase(Locale.ROOT);
        System.out.println();

        if (inputUserAnswerByFileOperation.isEmpty()) {
            System.out.println("Ошибка ввода!..");
            return;
        }

        switch (inputUserAnswerByFileOperation) {
            case "читать":
                ReadFile.read(inputUserFilePath);
                break;
            case "записывать":
                WriteFile.write(inputUserFilePath, scanner);
                break;
            default:
                System.out.println("Ошибка ввода команды действия!..");
        }

        scanner.close();
    }
}
