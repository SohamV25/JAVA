package StudentChallange;

import java.util.Calendar;

class Student {
    private String rollNo;
    static int counter = 1;

    public Student() {
        rollNo = generateRollNo();
    }

    private String generateRollNo() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);

        String rn = "Univ-" + year + "-" + counter;
        counter++;

        return rn;
    }

    public String getRollNo() {
        return rollNo;
    }
}

public class RollNo {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            Student obj = new Student();
            System.out.println(obj.getRollNo());
        }
    }
}