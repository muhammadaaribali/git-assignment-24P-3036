public class Student {
    private String name;
    private String rollNo;
    private int[] marks;

    public Student(String name, String rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public double average() {
        if (marks.length == 0) {
            return 0;
        }
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        return (double) sum / marks.length;
    }

    public char grade() {
        double avg = average();
        if (avg >= 85) {
            return 'A';
        } else if (avg >= 70) {
            return 'B';
        } else if (avg >= 60) {
            return 'C';
        } else if (avg >= 50) {
            return 'D';
        }
        return 'F';
    }
}
