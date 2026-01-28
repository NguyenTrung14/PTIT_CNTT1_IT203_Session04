import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class session04_ex3 {

    public static void main(String[] args) {
        String[] transactions = {"BK001-20/01", "BK005-21/01", "BK099-22/01"};
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String now = LocalDateTime.now().format(fmt);
        long startSB = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        sb.append("--- Bao cao muon sach ---\n");
        sb.append("Thoi gian tao: ").append(now).append("\n");
        for (String t : transactions) {
            sb.append("Giao dich: ").append(t).append("\n");
        }

        String reportSB = sb.toString();
        long endSB = System.nanoTime();
        long timeSB = endSB - startSB;

        long startStr = System.nanoTime();
        String reportStr = "";
        reportStr += "--- BAO CAO MUON SACH ---\n";
        reportStr += "Thoi gian tao: " + now + "\n";

        for (String t : transactions) {
            reportStr += "Giao dịch: " + t + "\n";
        }
        long endStr = System.nanoTime();
        long timeStr = endStr - startStr;
        System.out.println(reportSB);
        System.out.println("Thoi gian thuc thi (StringBuilder): " + timeSB + " ns");
        System.out.println("Thoi gian thuc thi (String +): " + timeStr + " ns");
    }
}