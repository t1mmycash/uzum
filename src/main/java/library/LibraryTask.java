package library;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class LibraryTask {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Добавить книгу");
            System.out.println("2. Показать все книги");
            System.out.println("3. Найти книгу по ID");
            System.out.println("4. Удалить книгу по ID");
            System.out.println("5. Выйти");
            System.out.print("Выберите действие: ");

            int action;

            try {
                action = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Введите целое число.");
                scanner.next();
                continue;
            }

            switch (action) {
                case (1):
                    System.out.print("Введите название книги: ");
                    String title = scanner.nextLine();
                    System.out.print("Введите автора книги: ");
                    String author = scanner.nextLine();
                    library.addBook(title, author);
                    break;

                case 2:
                    List<Book> allBooks = library.getAll();
                    if (allBooks.isEmpty()) {
                        System.out.println("В библиотеке нет книг.");
                    } else {
                        System.out.println("Список всех книг:");
                        allBooks.forEach(System.out::println);
                    }
                    break;

                case 3:
                    System.out.println("Введите ID книги ");
                    int searchId = scanner.nextInt();
                    Book foundBook = library.getBook(searchId);
                    if (foundBook == null) {
                        System.out.println("Книга с ID " + searchId + " не найдена.");

                    } else {
                        System.out.println("Найдена книга: " + foundBook);
                    }
                    break;

                case 4:
                    System.out.println("Введите ID книги для удаления");
                    int deleteId = scanner.nextInt();
                    boolean deleted = library.removeBook(deleteId);
                    if (deleted) {
                        System.out.println("Книга с ID " + deleteId + " успешно удалена.");
                    } else {
                        System.out.println("Книга с ID " + deleteId + " не найдена.");
                    }
                    break;

                case 5:
                    System.out.println("Выход из программы.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }

        }
    }
}
