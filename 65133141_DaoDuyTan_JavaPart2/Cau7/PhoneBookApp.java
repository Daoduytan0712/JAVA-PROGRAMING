package Cau7;
import java.util.Scanner;
import java.util.Vector;

class Entry {
    String name;
    String phoneNumber;

    public Entry(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }
}

class PhoneBook {
    private Vector<Entry> contacts = new Vector<>();

    public void addEntry(String name, String phoneNumber) {
        contacts.add(new Entry(name, phoneNumber));
    }

    public String getPhoneNumber(String name) {
        for (Entry entry : contacts) {
            if (entry.name.equalsIgnoreCase(name)) {
                return entry.phoneNumber;
            }
        }
        return "Khong thay so dien thoai!";
    }

    public boolean updatePhoneNumber(String name, String newPhoneNumber) {
        for (Entry entry : contacts) {
            if (entry.name.equalsIgnoreCase(name)) {
                entry.phoneNumber = newPhoneNumber;
                return true;
            }
        }
        return false;
    }

    public boolean removeEntry(String name) {
        return contacts.removeIf(entry -> entry.name.equalsIgnoreCase(name));
    }

    public void listContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Danh ba trong");
        } else {
            for (Entry entry : contacts) {
                System.out.println(entry.name + " - " + entry.phoneNumber);
            }
        }
    }
}

public class PhoneBookApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PhoneBook phoneBook = new PhoneBook();
        
        while (true) {
            System.out.println("\n1-Add | 2-Search | 3-Update | 4-Delete | 5-List | 0-Exit");
            System.out.print("Chon so: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Nhap ho ten: ");
                    String name = scanner.nextLine();
                    System.out.print("Nhap so dien thoai ");
                    String phone = scanner.nextLine();
                    phoneBook.addEntry(name, phone);
                    break;
                case 2:
                    System.out.print("Nhap ten can tim: ");
                    name = scanner.nextLine();
                    System.out.println("So dien thoai: " + phoneBook.getPhoneNumber(name));
                    break;
                case 3:
                    System.out.print("Nhap ten sua: ");
                    name = scanner.nextLine();
                    System.out.print("Nhap SDT moi: ");
                    phone = scanner.nextLine();
                    if (phoneBook.updatePhoneNumber(name, phone)) {
                        System.out.println("Sua thanh cong");
                    } else {
                        System.out.println("Khong co");
                    }
                    break;
                case 4:
                    System.out.print("Chon ten xoa ");
                    name = scanner.nextLine();
                    if (phoneBook.removeEntry(name)) {
                        System.out.println("Xoa roi");
                    } else {
                        System.out.println("Khong co de xoa");
                    }
                    break;
                case 5:
                    phoneBook.listContacts();
                    break;
                case 0:
                    System.out.println("Thoat ra roi");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lua chon khong ton tai!");
            }
        }
    }
}
