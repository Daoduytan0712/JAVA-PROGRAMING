package Cau31;
import java.util.Random;

class Coin {
    public static final int HEADS = 0;
    public static final int TAILS = 1;
    
    private int face;
    private Random random;

    // Constructor tạo đồng xu với mặt ngẫu nhiên
    public Coin() {
        random = new Random();
        flip();
    }

    // Lật đồng xu
    public void flip() {
        face = random.nextInt(2); // 0 hoặc 1
    }

    // Kiểm tra mặt ngửa
    public boolean isHeads() {
        return face == HEADS;
    }

    // Trả về chuỗi kết quả
    @Override
    public String toString() {
        return (face == HEADS) ? "Heads" : "Tails";
    }
}

// Kiểm thử: Tung đồng xu 1000 lần
class CountFlips {
    public static void main(String[] args) {
        Coin coin = new Coin();
        int headsCount = 0;
        int tailsCount = 0;

        for (int i = 0; i < 1000; i++) {
            coin.flip();
            if (coin.isHeads()) {
                headsCount++;
            } else {
                tailsCount++;
            }
        }

        System.out.println("Số lần mặt ngửa: " + headsCount);
        System.out.println("Số lần mặt sấp: " + tailsCount);
    }
}

// Giả lập trò chơi tung đồng xu giữa người và máy
class FlipRace {
    public static void main(String[] args) {
        Coin userCoin = new Coin();
        Coin computerCoin = new Coin();
        
        int userStreak = 0;
        int computerStreak = 0;

        while (userStreak < 3 && computerStreak < 3) {
            userCoin.flip();
            computerCoin.flip();
            
            System.out.println("Người chơi: " + userCoin + " | Máy: " + computerCoin);

            // Kiểm tra số lần liên tiếp mặt ngửa
            userStreak = (userCoin.isHeads()) ? userStreak + 1 : 0;
            computerStreak = (computerCoin.isHeads()) ? computerStreak + 1 : 0;
        }

        // Kết quả trò chơi
        if (userStreak == 3 && computerStreak == 3) {
            System.out.println("Hòa! Cả hai bên cùng đạt 3 lần mặt ngửa liên tiếp.");
        } else if (userStreak == 3) {
            System.out.println("Người chơi thắng!");
        } else {
            System.out.println("Máy thắng!");
        }
    }
}
