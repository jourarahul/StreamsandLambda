package streams;

public class UpperCaseTest {

    public static void main(String[] args) {


        UpperCaseTest upperCaseTest=new UpperCaseTest();
        IUpperCase iUpperCase=upperCaseTest::convertToUpperCase;
        String s = iUpperCase.convertToUpperCase("hello");
        System.out.println(s);

        IUpperCase iUpperCase1=new UpperCaseTest()::convertToUpperCase;
        String s1 = iUpperCase1.convertToUpperCase("rahul");
        System.out.println(s1);

        IUpperCase1 iUpperCase2=UpperCaseTest::convertToUpperCase;//new UpperCaseTest().convertToUpperCase("joura");
        String s2 = iUpperCase2.convertToUpperCase(new UpperCaseTest(), "joura");
        System.out.println(s2);


    }

    String convertToUpperCase(String str){
        return str.toUpperCase();
    }
}
