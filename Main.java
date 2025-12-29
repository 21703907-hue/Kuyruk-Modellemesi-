
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nKütüphane Kitap Takip Sistemi");
            System.out.println("1- Kitap Ekle");
            System.out.println("2- Kitap Sil");
            System.out.println("3- Kitap Listele");
            System.out.println("0- Çıkış");
            System.out.print("Seçiminiz: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Kitap Adı: ");
                    String name = scanner.nextLine();
                    library.addBook(name);
                    break;
                case 2:
                    System.out.print("Silinecek Kitap Adı: ");
                    String remove = scanner.nextLine();
                    library.removeBook(remove);
                    break;
                case 3:
                    library.listBooks();
                    break;
                case 0:
                    System.out.println("Çıkış yapılıyor...");
                    break;
                default:
                    System.out.println("Geçersiz seçim!");
            }
        } while (choice != 0);
    }
}
