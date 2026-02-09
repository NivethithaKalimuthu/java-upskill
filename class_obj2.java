public class class_obj2 {
    String name;
    int rollno;
    //func
    public void display(){
        System.out.println(name);
        System.out.println(rollno);

    }
}

class mainapp{
    public static void main(String[] args) {
        class_obj2 java=new class_obj2();
        java.name="nivethitha";
        java.rollno=38;
        java.display();

        class_obj2 javac=new class_obj2();
        javac.name="nili";
        javac.rollno=39;
        javac.display();
    }

}

  