package flatmap;

import java.util.ArrayList;
import java.util.List;


class Student1 {
    private String studentName;
    private List<Integer> phoneNumbers=new ArrayList<>();

    private List<String> nickNames=new ArrayList<>();

    public Student1(String studentName, List<Integer> phoneNumbers,List<String> nickNames) {
        this.studentName = studentName;
        this.phoneNumbers = phoneNumbers;
        this.nickNames=nickNames;
    }

    public List<String> getNickNames() {
        return nickNames;
    }

    public String getStudentName() {
        return studentName;
    }

    public List<Integer> getPhoneNumbers() {
        return phoneNumbers;
    }

    @Override
    public String toString() {
        return "Student1{" +
                "studentName='" + studentName + '\'' +
                ", phoneNumbers=" + phoneNumbers +
                ", nickNames=" + nickNames +
                '}';
    }
}
