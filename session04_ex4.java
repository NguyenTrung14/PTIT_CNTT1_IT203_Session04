import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class session04_ex4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Vui long nhap ma the: ");
        String code = sc.nextLine().trim();
        Pattern pattern = Pattern.compile("^([A-Z]{2})(\\d{4})(\\d{5})$");
        Matcher matcher = pattern.matcher(code);
        if (!matcher.matches()) {
            if (!code.matches("^[A-Z]{2}.*")) {
                System.out.println("Thieu tien to TV");
            } else if (!code.matches("^[A-Z]{2}\\d{4}.*")) {
                System.out.println("Nam khong hop le");
            } else if (!code.matches("^[A-Z]{2}\\d{4}\\d{5}$")) {
                System.out.println("Thieu 5 chu so cuoi");
            } else {
                System.out.println("Sai dinh dang ma the");
            }
            sc.close();
            return;
        }
        int year = Integer.parseInt(matcher.group(2));
        int currentYear = java.time.Year.now().getValue();
        if (year < 2000 || year > currentYear) {
            System.out.println("Nam khong hop le");
            sc.close();
            return;
        }
        System.out.println("Ma the hop le");
        sc.close();
    }
}
