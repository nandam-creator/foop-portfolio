public class Andam {
    public static void main(String[] args){
            int totalSeconds = 4000;
            int hours = totalSeconds / 3600;
            int minutes = (totalSeconds % 3600) / 60;
            int seconds = totalSeconds % 60;
            int score_a = 85;
            int score_b = 90;
            int score_c = 78;
            double average = (double) (85 + 90 + 78) / 3;
            System.out.println(totalSeconds + " seconds = " + hours + " hr "+ minutes + " min " + seconds + " sec");
            System.out.println("Average of 85, 90, 78 = " + average);
            System.out.println("Is " + totalSeconds + " even? " + (totalSeconds % 2 == 0));
    }
}