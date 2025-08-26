
public class Bai17 {
    public static void main(String[] args) {
        //Dap an
        char[][] studentAnswers = {
                {'A', 'B', 'A', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
                {'D', 'B', 'A', 'B', 'C', 'A', 'E', 'E', 'A', 'D'},
                {'E', 'D', 'D', 'A', 'C', 'B', 'E', 'E', 'A', 'D'},
                {'C', 'B', 'A', 'E', 'D', 'C', 'E', 'E', 'A', 'D'},
                {'A', 'B', 'D', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
                {'B', 'B', 'E', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
                {'B', 'B', 'A', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
                {'E', 'B', 'E', 'C', 'C', 'D', 'E', 'E', 'A', 'D'}
        };

        // Dap an chinh xac
        char[] answerKey = {'D', 'B', 'D', 'C', 'C', 'D', 'A', 'E', 'A', 'D'};

        // Mang luu so cau dung cua moi sinh vien
        int[][] studentScores = new int[8][2];

        // inh so cau dung
        for (int i = 0; i < studentAnswers.length; i++) {
            int correctCount = 0;
            for (int j = 0; j < answerKey.length; j++) {
                if (studentAnswers[i][j] == answerKey[j]) {
                    correctCount++;
                }
            }
            studentScores[i][0] = i;
            studentScores[i][1] = correctCount;
        }
        System.out.println("Ket qua cham thi:");
        for (int[] student : studentScores) {
            System.out.println("Sinh vien " + student[0] + ": " + student[1] + " cau dung");
        }
    }
}
