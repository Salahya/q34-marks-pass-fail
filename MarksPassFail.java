public class MarksPassFail {
    public static void main(String[] args) {
        int[] marks = {72, 45, 50, 88, 39, 64};
        int total = 0;

        for (int mark : marks) {
            total += mark;
            if (mark >= 50) {
                System.out.println(mark + " - Pass");
            } else {
                System.out.println(mark + " - Fail");
            }
        }

        double average = (double) total / marks.length;
        System.out.println("Average mark: " + average);
    }
}
