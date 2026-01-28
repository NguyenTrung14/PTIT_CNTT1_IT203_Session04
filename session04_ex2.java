public class session04_ex2 {
    public static void main(String[] args) {

        String description = "Sach giao khoa Toan lop 12, Ke: A1-102, tinh trang moi";
        if (description.contains("Ke:")) {
            int start = description.indexOf("Ke:") + 3;
            int end = description.indexOf(",", start);
            String location;
            if (end != -1) {
                location = description.substring(start, end).trim();
            } else {
                location = description.substring(start).trim();
            }
            System.out.println("Vi tri tim thay: " + location);
            StringBuilder newDescription = new StringBuilder(description);
            int index = newDescription.indexOf("Ke:");
            newDescription.replace(index, index + 3, "Vi tri luu tru:");
            System.out.println("Mo ta moi: " + newDescription + ".");
        } else {
            System.out.println("Khong tim thay thong tin ke sach.");
        }
    }
}
