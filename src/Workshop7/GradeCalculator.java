package Workshop7;

public class GradeCalculator {

    public int average(int[] marks) {
        int total = 0;

        for (int m : marks) {
            total += m;
        }

        return total / marks.length;
    }
}
