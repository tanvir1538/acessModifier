import java.util.Scanner;
class myemployee{
    private String name="tanvir kabir";
    private   int id=816;
    public String getName(){
        return name;
    }
    public void setName(String n){
         this.name= n ;
    }
    public int getId(){
        return id;
    }
     public void setId(int i){
        this.id= i;
    }

    

}







public class privatemod{
    public static void main(String[] args) {
        myemployee thing =new myemployee();
        Scanner input =new Scanner(System.in);
        System.out.println("set name is "+thing.getName());
        System.out.println("get id is "+thing.getId());


        
    }
}