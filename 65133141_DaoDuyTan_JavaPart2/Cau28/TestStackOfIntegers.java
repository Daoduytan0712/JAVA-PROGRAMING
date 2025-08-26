package Cau28;
import java.util.Scanner;

class StackOfIntegers {
    private int[] elements;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;

    // Constructor không tham số, dung lượng mặc định
    public StackOfIntegers() {
        this(DEFAULT_CAPACITY);
    }

    // Constructor có tham số, dung lượng được chỉ định
    public StackOfIntegers(int capacity) {
        elements = new int[capacity];
        size = 0;
    }

    // Kiểm tra stack có rỗng không
    public boolean empty() {
        return size == 0;
    }

    // Lấy phần tử trên cùng của stack nhưng không xóa nó
    public int peek() {
        if (empty()) throw new RuntimeException("Stack is empty");
        return elements[size - 1];
    }

    // Đẩy giá trị vào stack
    public void push(int value) {
        if (size >= elements.length) {
            int[] newElements = new int[elements.length * 2]; // Mở rộng kích thước mảng
            System.arraycopy(elements, 0, newElements, 0, elements.length);
            elements = newElements;
        }
        elements[size++] = value;
    }

    // Lấy phần tử trên cùng của stack và xóa nó
    public int pop() {
        if (empty()) throw new RuntimeException("Stack is empty");
        return elements[--size];
    }

    // Lấy kích thước stack
    public int getSize() {
        return size;
    }
}

public class TestStackOfIntegers {
    public static void main(String[] args) {
        StackOfIntegers stack = new StackOfIntegers();

        // Đẩy các số từ 0 đến 10 vào stack
        for (int i = 0; i <= 10; i++) {
            stack.push(i);
        }

        // Lấy ra từng phần tử và in ra màn hình
        System.out.print("Các phần tử trong stack (lấy ra theo thứ tự LIFO): ");
        while (!stack.empty()) {
            System.out.print(stack.pop() + " ");
        }
        System.out.println();

        // Phần kiểm tra tìm thừa số nguyên tố của một số nguyên dương
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một số nguyên dương: ");
        int number = scanner.nextInt();

        StackOfIntegers factors = new StackOfIntegers();
        int divisor = 2;

        while (number > 1) {
            while (number % divisor == 0) {
                factors.push(divisor);
                number /= divisor;
            }
            divisor++;
        }

        // In ra các thừa số theo thứ tự giảm dần
        System.out.print("Các thừa số nguyên tố theo thứ tự giảm dần: ");
        while (!factors.empty()) {
            System.out.print(factors.pop() + " ");
        }

        scanner.close();
    }
}
