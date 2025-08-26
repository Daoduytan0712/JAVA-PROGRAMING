package Cau34;
class ClockS {
    private int seconds; // Lưu tổng số giây từ 00:00:00

    // Constructor mặc định, khởi tạo đồng hồ với giá trị 00:00:00
    public ClockS() {
        seconds = 0;
    }

    // Thiết lập thời gian mới
    public void setTime(int h, int m, int s) {
        if (h < 0 || h > 23 || m < 0 || m > 59 || s < 0 || s > 59) {
            System.out.println("Thời gian không hợp lệ!");
            return;
        }
        seconds = h * 3600 + m * 60 + s;
    }

    // Lấy giờ
    public int getHours() {
        return seconds / 3600;
    }

    // Lấy phút
    public int getMinutes() {
        return (seconds % 3600) / 60;
    }

    // Lấy giây
    public int getSeconds() {
        return seconds % 60;
    }

    // Trả về thời gian dạng hh:mm:ss
    public String getTime() {
        return String.format("%02d:%02d:%02d", getHours(), getMinutes(), getSeconds());
    }

    // Trả về tổng số giây tính từ 00:00:00
    public int totalSeconds() {
        return seconds;
    }

    // Thêm giây vào thời gian hiện tại (cho phép số âm)
    public void addSeconds(int s) {
        seconds += s;
        if (seconds < 0) {
            seconds = 0;
        } else if (seconds >= 86400) { // Giới hạn trong phạm vi 24 giờ
            seconds %= 86400;
        }
    }
}

// Kiểm thử các chức năng của ClockS
class TestClockS {
    public static void main(String[] args) {
        ClockS clock = new ClockS();
        System.out.println("Thời gian ban đầu: " + clock.getTime());

        // Thiết lập thời gian
        clock.setTime(12, 30, 45);
        System.out.println("Thời gian sau khi thiết lập: " + clock.getTime());

        // Kiểm tra các thành phần thời gian
        System.out.println("Giờ: " + clock.getHours());
        System.out.println("Phút: " + clock.getMinutes());
        System.out.println("Giây: " + clock.getSeconds());

        // Tổng số giây từ 00:00:00
        System.out.println("Tổng số giây: " + clock.totalSeconds());

        // Thêm giây vào thời gian hiện tại
        clock.addSeconds(75);
        System.out.println("Thời gian sau khi thêm 75 giây: " + clock.getTime());

        // Trừ giây (số âm)
        clock.addSeconds(-90);
        System.out.println("Thời gian sau khi trừ 90 giây: " + clock.getTime());

        // Thêm giây vượt quá 24 giờ
        clock.addSeconds(86400);
        System.out.println("Thời gian sau khi thêm 86400 giây (24 giờ): " + clock.getTime());
    }
}
