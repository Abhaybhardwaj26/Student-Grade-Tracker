public class Student {
    private int rollNo;
    private String name;
    private int[] marks;
    private double percentage;
    private String grade;

    public Student(int rollNo, String name, int[] marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        calculateResult();
    }

    private void calculateResult() {
        int total = 0;
        for (int m : marks) {
            total += m;
        }
        this.percentage = total / (double) marks.length;

        if (percentage >= 90) grade = "A+";
        else if (percentage >= 75) grade = "A";
        else if (percentage >= 60) grade = "B";
        else if (percentage >= 50) grade = "C";
        else grade = "Fail";
    }

    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public double getPercentage() { return percentage; }
    public String getGrade() { return grade; }

    @Override
    public String toString() {
        return rollNo + " | " + name + " | " + percentage + "% | " + grade;
    }
}
