public class Main {
    public static Student getTopStudent(Student[] arr) {
        if (arr == null) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null) {
                if (top == null || s.getGpa() > top.getGpa()) {
                    top = s;
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int sum = 0;
        for (Student s : arr) {
            if (s != null) {
                sum += s.getCredits();
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Bekhan", "250001", "Software Engineering");
        s1.updateGPA(3.8);
        s1.addCredits(24);

        Student s2 = new Student("Dana", "250002", "Computer Science");
        s2.updateGPA(3.4);
        s2.addCredits(20);

        Student s3 = new Student("Timur", "250003", "Information Systems");
        s3.updateGPA(3.9);
        s3.addCredits(30);

        Student s4 = new Student("Amina", "250004", "Data Science");
        s4.updateGPA(3.1);
        s4.addCredits(18);

        Student s5 = new Student("Dias", "250005", "Cybersecurity");
        s5.updateGPA(3.6);
        s5.addCredits(27);

        Course course = new Course("Object-Oriented Programming", "Dr. Smith", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);

        System.out.println(course);
        System.out.println("Highest credit student: " + course.highestCreditStudent());

        Student[] allStudents = {s1, s2, s3, s4, s5};
        System.out.println("Top GPA student: " + getTopStudent(allStudents));
        System.out.println("Honors count: " + countHonors(allStudents));
        System.out.println("Total credits: " + totalCredits(allStudents));
    }
}