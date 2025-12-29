
import java.util.ArrayList;

public class Library {
    private ArrayList<String> books = new ArrayList<>();

    public void addBook(String book) {
        books.add(book);
        System.out.println("Kitap eklendi.");
    }

    public void removeBook(String book) {
        if (books.remove(book)) {
            System.out.println("Kitap silindi.");
        } else {
            System.out.println("Kitap bulunamadı.");
        }
    }

    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("Kütüphanede kitap yok.");
        } else {
            System.out.println("Kitap Listesi:");
            for (String book : books) {
                System.out.println("- " + book);
            }
        }
    }
}
