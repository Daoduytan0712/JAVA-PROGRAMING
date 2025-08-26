package Cau46;
class RationalNumber {
    private int numerator;   // Tử số
    private int denominator; // Mẫu số

    // Hàm tìm ước số chung lớn nhất (GCD)
    private int gcd(int num1, int num2) {
        while (num2 != 0) {
            int temp = num2;
            num2 = num1 % num2;
            num1 = temp;
        }
        return Math.abs(num1);
    }

    // Rút gọn phân số
    private void reduce() {
        int gcdValue = gcd(numerator, denominator);
        numerator /= gcdValue;
        denominator /= gcdValue;
    }

    // Constructor
    public RationalNumber(int numerator, int denominator) {
        if (denominator == 0) {
            denominator = 1; // Nếu mẫu số là 0, đặt thành 1 để tránh lỗi.
        }

        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }

        this.numerator = numerator;
        this.denominator = denominator;
        reduce(); // Rút gọn phân số ngay khi tạo
    }

    // Trả về tử số
    public int getNumerator() {
        return numerator;
    }

    // Trả về mẫu số
    public int getDenominator() {
        return denominator;
    }

    // Trả về số nghịch đảo
    public RationalNumber reciprocal() {
        return new RationalNumber(denominator, numerator);
    }

    // Cộng hai phân số
    public RationalNumber add(RationalNumber op2) {
        int newNumerator = this.numerator * op2.denominator + op2.numerator * this.denominator;
        int newDenominator = this.denominator * op2.denominator;
        return new RationalNumber(newNumerator, newDenominator);
    }

    // Trừ hai phân số
    public RationalNumber subtract(RationalNumber op2) {
        int newNumerator = this.numerator * op2.denominator - op2.numerator * this.denominator;
        int newDenominator = this.denominator * op2.denominator;
        return new RationalNumber(newNumerator, newDenominator);
    }

    // Nhân hai phân số
    public RationalNumber multiply(RationalNumber op2) {
        int newNumerator = this.numerator * op2.numerator;
        int newDenominator = this.denominator * op2.denominator;
        return new RationalNumber(newNumerator, newDenominator);
    }

    // Chia hai phân số
    public RationalNumber divide(RationalNumber op2) {
        return this.multiply(op2.reciprocal());
    }

    // Kiểm tra hai phân số có bằng nhau không
    public boolean equals(RationalNumber op2) {
        return this.numerator == op2.numerator && this.denominator == op2.denominator;
    }

    // Trả về biểu diễn chuỗi của phân số
    public String toString() {
        return numerator + "/" + denominator;
    }
}

// Chương trình kiểm thử RationalNumber
class RationalTester {
    public static void main(String[] args) {
        RationalNumber r1 = new RationalNumber(6, 8); // Rút gọn thành 3/4
        RationalNumber r2 = new RationalNumber(1, 3);

        // In ra hai phân số
        System.out.println("Phân số 1: " + r1);
        System.out.println("Phân số 2: " + r2);

        // Kiểm tra bằng nhau
        System.out.println("Phân số 1 có bằng phân số 2 không? " + r1.equals(r2));

        // Nghịch đảo phân số 1
        System.out.println("Nghịch đảo của phân số 1: " + r1.reciprocal());

        // Cộng hai phân số
        System.out.println("Cộng: " + r1 + " + " + r2 + " = " + r1.add(r2));

        // Trừ hai phân số
        System.out.println("Trừ: " + r1 + " - " + r2 + " = " + r1.subtract(r2));

        // Nhân hai phân số
        System.out.println("Nhân: " + r1 + " * " + r2 + " = " + r1.multiply(r2));

        // Chia hai phân số
        System.out.println("Chia: " + r1 + " / " + r2 + " = " + r1.divide(r2));
    }
}
