public class class_obj3 {
    String name;
    int rollno;
    //func
    public void display(){
        System.out.println(name);
        System.out.println(rollno);

    }
    public void setValues(String str,int num){
        name=str;
        rollno=num;

    }
}


class mainapp{
    public static void main(String[] args) {
        class_obj3 code=new class_obj3();
        code.setValues("nivi",38);
        code.display();

        class_obj3 javac=new class_obj3();
        javac.name="nili";
        javac.rollno=39;
        javac.display();
    }

}

  
    

