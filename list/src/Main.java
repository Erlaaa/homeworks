import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<String> tasks = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = getChoice();

            switch (choice) {
                case 0:
                    System.out.println("До свидания!");
                    return;
                case 1:
                    addTask();
                    break;
                case 2:
                    showTasks();
                    break;
                case 3:
                    removeByNumber();
                    break;
                case 4:
                    removeByExactName();
                    break;
                case 5:
                    removeByKeyword();
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
                    continue;
            }

            showTasks();
        }
    }

    private static void printMenu() {
        System.out.println("Выберите операцию:");
        System.out.println("0. Выход из программы");
        System.out.println("1. Добавить дело");
        System.out.println("2. Показать дела");
        System.out.println("3. Удалить дело по номеру");
        System.out.println("4. Удалить дело по названию");
        System.out.println("5. Удалить дело по ключевому слову");
        System.out.print("Ваш выбор: ");
    }

    private static int getChoice() {
        while (!scanner.hasNextInt()) {
            System.out.print("Введите число: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static void addTask() {
        scanner.nextLine();
        System.out.print("Введите название задачи: ");
        String task = scanner.nextLine().trim();

        if (task.isEmpty()) {
            System.out.println("Название задачи не может быть пустым.");
            return;
        }

        if (tasks.contains(task)) {
            System.out.println("Такое дело уже есть в списке.");
        } else {
            tasks.add(task);
            System.out.println("Добавлено!");
        }
    }

    private static void showTasks() {
        System.out.println("Ваш список дел:");
        if (tasks.isEmpty()) {
            System.out.println("(список пуст)");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
        System.out.println();
    }

    private static void removeByNumber() {
        if (tasks.isEmpty()) {
            System.out.println("Список дел пуст.");
            return;
        }

        System.out.print("Введите номер для удаления: ");
        int number = getChoice();

        if (number < 1 || number > tasks.size()) {
            System.out.println("Нет дела с таким номером.");
        } else {
            String removed = tasks.remove(number - 1);
            System.out.println("Удалено!");
        }
    }

    private static void removeByExactName() {
        scanner.nextLine();
        System.out.print("Введите задачу для удаления: ");
        String task = scanner.nextLine().trim();

        if (tasks.remove(task)) {
            System.out.println("Удалено!");
        } else {
            System.out.println("Дело с таким названием не найдено.");
        }
    }

    private static void removeByKeyword() {
        scanner.nextLine();
        System.out.print("Введите ключевое слово для удаления: ");
        String keyword = scanner.nextLine().trim();

        if (keyword.isEmpty()) {
            System.out.println("Ключевое слово не может быть пустым.");
            return;
        }

      
        Iterator<String> iterator = tasks.iterator();
        boolean removed = false;

        while (iterator.hasNext()) {
            String task = iterator.next();
            if (task.toLowerCase().contains(keyword.toLowerCase())) {
                iterator.remove();
                removed = true;
            }
        }

        if (removed) {
            System.out.println("Удалено!");
        } else {
            System.out.println("Задачи, содержащие это слово, не найдены.");
        }
    }
}