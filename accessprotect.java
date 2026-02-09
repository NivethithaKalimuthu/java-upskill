public class accessprotect {
    protected int money=5000;    


    void display(){
        System.out.println(money);
    }
    public static void main(String[] args){
        accessprotect obj=new accessprotect();
        obj.display();

    }

}
