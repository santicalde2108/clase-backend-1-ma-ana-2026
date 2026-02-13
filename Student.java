import java.util.ArrayList;
import java.util.List;

public class Student {
    String name;
    int birthYear;

    public static final String GREETING_MESSAGE = "Hello students!";
    public static final int CURRENT_YEAR = 2026;

    public static final String[] STUDENT_NAMES = {
        "Santiago", "Maria", "Sebastian", "Juanita", "Hernan" };
        public static final int[] STUDENT_BIRTH_YEARS = { 1985, 1993, 1990, 2005, 2003};


    public List<Integer> agesList;

    public Student() {
        this.agesList = new ArrayList<>();
    }

    public void showMessage() {
        System.out.println(GREETING_MESSAGE);
    }

    public int calculateAge(int birthYear) {
        return CURRENT_YEAR - birthYear;
    }

    public void fillAgeList(List<Integer> ageList, int[]birthYears) {
        for (int birthYear : birthYears) {
            int age = calculateAge(birthYear);
            ageList.add(age);
        }
    }

    public void listStudents() {
        System.out.println("Student List:");

        for (int i = 0; i < STUDENT_NAMES.length; i++){
            String studentName = STUDENT_NAMES[i];
            int age = agesList.get(i);
            System.out.println(studentName + " - Age: " + age + " years");

        }
    }

    public static void main(String[] args) {
        Student studentManager = new Student();

        studentManager.showMessage();

        studentManager.fillAgeList(studentManager.agesList, STUDENT_BIRTH_YEARS);

        studentManager.listStudents();
    }
}
