import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class Book {
    String title;
    String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}

class Reader {
    private String fullName;
    private int libraryCardNum;
    private String faculty;
    private String birthDate;
    private String phone;

    public Reader(String fullName, int libraryCardNum, String faculty, String birthDate, String phone) {
        this.fullName = fullName;
        this.libraryCardNum = libraryCardNum;
        this.faculty = faculty;
        this.birthDate = birthDate;
        this.phone = phone;
    }

    public void takeBook(int count) {
        System.out.println(fullName + " взяв " + count + " книги.");
    }

    public void takeBook(String... titles) {
        System.out.print(fullName + " взяв книги: ");
        for (int i = 0; i < titles.length; i++) {
            System.out.print(titles[i]);
            if (i != titles.length - 1) System.out.print(", ");
        }
        System.out.println(".");
    }

    public void takeBook(Book... books) {
        System.out.print(fullName + " взяв книги: ");
        for (int i = 0; i < books.length; i++) {
            System.out.print(books[i].title);
            if (i != books.length - 1) System.out.print(", ");
        }
        System.out.println(".");
    }


    public void returnBook(int count) {
        System.out.println(fullName + " повернув " + count + " книги.");
    }

    public void returnBook(String... titles) {
        System.out.print(fullName + " повернув книги: ");
        for (int i = 0; i < titles.length; i++) {
            System.out.print(titles[i]);
            if (i != titles.length - 1) System.out.print(", ");
        }
        System.out.println(".");
    }

    public void returnBook(Book... books) {
        System.out.print(fullName + " повернув книги: ");
        for (int i = 0; i < books.length; i++) {
            System.out.print(books[i].title);
            if (i != books.length - 1) System.out.print(", ");
        }
        System.out.println(".");
    }

    public String toString() {
        return "ПІБ: " + fullName +
                " | Квиток: " + libraryCardNum +
                " | Факультет: " + faculty +
                " | Д.Н.: " + birthDate +
                " | Тел: " + phone;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Reader> readers = new ArrayList<>();

        readers.add(new Reader("Цибаняк Н.В. ", 101, "ІТ-технологій", "01.01.2000", "+380991234567"));
        readers.add(new Reader("Покач А.М.", 102, "Економічний", "15.05.2001", "+380997654321"));
        readers.add(new Reader("ВсеПросто А.В.", 103, "Історичний", "20.10.1999", "+380631112233"));

        Reader student = readers.get(0);

        System.out.println("Демонстрація takeBook");

        student.takeBook(3);

        student.takeBook("Пригоди", "Словник", "Енциклопедія");

        Book b1 = new Book("Кобзар", "Т. Шевченко");
        Book b2 = new Book("Захар Беркут", "І. Франко");
        student.takeBook(b1, b2);


        System.out.println("\nДемонстрація returnBook");
        student.returnBook(3);
        student.returnBook("Пригоди", "Словник", "Енциклопедія");
        student.returnBook(b1, b2);

        String fileName = "readers_list.txt";

        try (FileWriter writer = new FileWriter(fileName)) {
            for (Reader r : readers) {
                writer.write(r.toString() + "\n");
            }
            System.out.println("\n[Інфо] Дані успішно записані у файл '" + fileName + "'");
        } catch (IOException e) {
            System.out.println("\n[Помилка] Не вдалося записати у файл.");
            e.printStackTrace();
        }
    }
}