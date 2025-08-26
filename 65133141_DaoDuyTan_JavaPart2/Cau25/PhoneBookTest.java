package Cau25;
import java.util.Hashtable;
import java.util.Scanner;

class PhoneBook {
    private Hashtable<String, String> contacts;

    public PhoneBook() {
        contacts = new Hashtable<>();
    }

    public void addEntry(String name, String phoneNumber) {
        contacts.put(name, phoneNumber);
        System.out.println("Đã thêm: " + name + " - " + phoneNumber);
    }

    public String searchEntry(String name) {
        return contacts.getOrDefault(name, "Không tìm thấy!");
    }

    public void updateEntry(String name, String newPhoneNumber) {
        if (contacts.containsKey(name)) {
            contacts.put(name, newPhoneNumber);
            System.out.println("Cập nhật số điện thoại của " + name + " thành " + newPhoneNumber);
        } else {
            System.out.println("Không tìm thấy " + name + " trong danh bạ.");
        }
    }

    public void deleteEntry(String name) {
        if (contacts.remove(name) != null) {
            System.out.println("Đã xóa " + name + " khỏi danh bạ.");
        } else {
            System.out.println("Không tìm thấy " + name + " trong danh bạ.");
        }
    }

    public void listEntries() {
        if (contacts.isEmpty()) {
            System.out.println("Danh bạ trống.");
        } else {
            contacts.forEach((name, phone) -> System.out.println(name + " - " + phone));
        }
    }
}

public class PhoneBookTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PhoneBook phoneBook = new PhoneBook();
        int choice;

        do {
            System.out.println("\nDanh bạ điện thoại:");
            System.out.println("1 - Thêm số điện thoại");
            System.out.println("2 - Tìm kiếm");
            System.out.println("3 - Sửa số điện thoại");
            System.out.println("4 - Xóa số điện thoại");
            System.out.println("5 - Liệt kê danh bạ");
            System.out.println("0 - Thoát");
            System.out.print("Nhập lựa chọn: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập tên: ");
                    String name = scanner.nextLine();
                    System.out.print("Nhập số điện thoại: ");
                    String phone = scanner.nextLine();
                    phoneBook.addEntry(name, phone);
                    break;
                case 2:
                    System.out.print("Nhập tên cần tìm: ");
                    name = scanner.nextLine();
                    System.out.println("Số điện thoại: " + phoneBook.searchEntry(name));
                    break;
                case 3:
                    System.out.print("Nhập tên cần sửa: ");
                    name = scanner.nextLine();
                    System.out.print("Nhập số điện thoại mới: ");
                    phone = scanner.nextLine();
                    phoneBook.updateEntry(name, phone);
                    break;
                case 4:
                    System.out.print("Nhập tên cần xóa: ");
                    name = scanner.nextLine();
                    phoneBook.deleteEntry(name);
                    break;
                case 5:
                    phoneBook.listEntries();
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại!");
            }
        } while (choice != 0);
        scanner.close();
    }
}
