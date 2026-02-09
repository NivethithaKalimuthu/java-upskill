public class constructorsample {
    int rollno;
    int marks;
     constructorsample(int num,int mark){
        System.out.println("this is default");
        rollno=num;
        marks=mark;
     }
}
class construct{
    public static void main(String[] args) {
        constructorsample obj=new constructorsample(78,33);
        System.out.println(obj.marks);
        System.out.println(obj.rollno);
    }
}
