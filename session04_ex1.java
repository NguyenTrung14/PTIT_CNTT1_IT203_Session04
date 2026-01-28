import java.util.Scanner;

public class session04_ex1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten sach: ");
        String title = sc.nextLine();
        System.out.print("Nhap ten tac gia: ");
        String author = sc.nextLine();
        title = title.trim().replaceAll("\\s+", " ");
        author = author.trim().replaceAll("\\s+", " ");
        title = title.toUpperCase();
        String[] words = author.split(" ");
        StringBuilder sbAuthor = new StringBuilder();

        for (String word : words) {
            sbAuthor.append(word.substring(0, 1).toUpperCase()).append(word.substring(1).toLowerCase()).append(" ");
        }
        String formattedAuthor = sbAuthor.toString().trim();
        System.out.println("\nKet qua:");
        System.out.println(title + " - Tac gia: " + formattedAuthor);
        sc.close();
    }
}
