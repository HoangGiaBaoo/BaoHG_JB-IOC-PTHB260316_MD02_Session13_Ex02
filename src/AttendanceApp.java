import java.util.Scanner;

public class AttendanceApp {
    static AttendanceManager mgr = new AttendanceManager();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("*************** MENU QUẢN LÝ ĐIỂM DANH ***************");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị danh sách sinh viên");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1 -> {
                    System.out.print("Nhập id sinh viên :\n");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Nhập tên sinh viên:\n");
                    String name = sc.nextLine().trim();
                    mgr.add(new Student(id, name));
                    System.out.println("Sinh viên đã được thêm thành công.");
                }
                case 2 -> {
                    mgr.display();
                    System.out.print("Nhập id sinh viên cần sửa:\n");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    int idx = mgr.findById(id);
                    if (idx == -1) { System.out.println("Không tìm thấy sinh viên!"); break; }
                    System.out.print("Nhập tên mới sinh viên:\n");
                    String name = sc.nextLine().trim();
                    mgr.update(idx, new Student(id, name));
                    System.out.println("Sinh viên đã được sửa thành công.");
                }
                case 3 -> {
                    mgr.display();
                    System.out.print("Nhập id sinh viên cần xóa:\n");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    int idx = mgr.findById(id);
                    if (idx == -1) { System.out.println("Không tìm thấy sinh viên!"); break; }
                    mgr.delete(idx);
                    System.out.println("Đã xóa thành công sinh viên !");
                }
                case 4 -> mgr.display();
                case 5 -> { return; }
            }
        }
    }
}
