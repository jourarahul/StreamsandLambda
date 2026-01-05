package flatmap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;


class Student{
    private String studentName;
    private List<Integer> phoneNumbers=new ArrayList<>();

    public Student(String studentName, List<Integer> phoneNumbers) {
        this.studentName = studentName;
        this.phoneNumbers = phoneNumbers;
    }

    public String getStudentName() {
        return studentName;
    }

    public List<Integer> getPhoneNumbers() {
        return phoneNumbers;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentName='" + studentName + '\'' +
                ", phoneNumbers=" + phoneNumbers +
                '}';
    }
}
public class Test1 {



    public static void main(String[] args) {


        List<String> listOfWords= Arrays.asList("abhilash","rahul","Joura");

        Function<String, List<String>> funcStrToStrArray=new Function<String,  List<String>>() {
            @Override
            public  List<String> apply(String str) {
                String[] strArray = str.split("");
                List<String> stringList = Arrays.asList(strArray);
                return stringList;
            }
        };

     /*   List<String> listOfString = funcStrToStrArray.apply("abhilash");
        System.out.println(listOfString);

        List<List<String>> map = map(listOfWords, funcStrToStrArray);
        System.out.println(map);*/

      /*  List<String> lists = flatMap(listOfWords, funcStrToStrArray);
        System.out.println(lists);*/









        Student abhi=new Student("abhilash",Arrays.asList(12345,43244));
        Student Rakesh=new Student("Rakesh",Arrays.asList(11111,44444));
        Student Joe=new Student("Joe",Arrays.asList(22222,33333));

        List<Student> studentList=new ArrayList<>();
        studentList.add(abhi);
        studentList.add(Rakesh);
        studentList.add(Joe);

        // input : student -- (abhi)
        // output: List<Integer> //12345,43244
       // System.out.println(studentList);

        Function<Student,List<Integer>> funStudentToListOfInteger=new Function<Student, List<Integer>>() {
            @Override
            public List<Integer> apply(Student student) {
                List<Integer> phoneNumbers=student.getPhoneNumbers();
                return phoneNumbers;
            }
        };
        List<Integer> phoneNumbers = funStudentToListOfInteger.apply(Joe);
       // System.out.println(phoneNumbers);

        List<Integer> phoneNumberList = flatMapV2(studentList, funStudentToListOfInteger);
        System.out.println(phoneNumberList);

    }


    private static<T,R> List<R> flatMapV2(List<T> inputList, Function<T,List<R>> mapper){

        List<R> returnList=new ArrayList<>();
        for(T input:inputList){
            List<R> outputList = mapper.apply(input);
            for (R output:outputList){
                returnList.add(output);
            }
        }
        return returnList;

    }
    private static List<List<String>> map(List<String> listOfWords, Function<String, List<String>> funcStrToStrArray) {

        List<List<String>> returnList=new ArrayList<>();
        for(String s:listOfWords){
            List<String> apply = funcStrToStrArray.apply(s);
            returnList.add(apply);
        }

        return returnList;
    }

    static List<String> flatMap(List<String> inputList,Function<String, List<String>> mapper){

      List<String> returnList=new ArrayList<>();
        for(String str:inputList){
            List<String> listOfString = mapper.apply(str); //abhilash-> [a,b,h,i,l,a,s,h]
            for(String s:listOfString){
                returnList.add(s);
            }
            //returnList.add(listOfString);
        }
        return returnList;
    }


}
