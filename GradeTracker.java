public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Ali", "24P-0001", new int[]{85, 90, 78}),
            new Student("Sara", "24P-0002", new int[]{92, 88, 95}),
            new Student("Usman", "24P-0003", new int[]{70, 65, 80})
        };

        for (Student s : students) {
            System.out.printf("%s (%s): average = %.2f%n",
                    s.getName(), s.getRollNo(), s.average());
        }
    }
}
