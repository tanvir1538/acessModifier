import java.util.Scanner;
import java.util.Random;
public class paper {
    public static void main(String[] args){
        Scanner src =new Scanner(System.in);
        Random random=new Random();
        System.out.println("0=rock 1=paper 2=scissors");
        int computeruser=random.nextInt(3);
        System.out.println("press number your turn");
        int userInput=src.nextInt();
        if( userInput== computeruser){
            System.out.println("draw");
        }
        else if((userInput==0) && (computeruser==2) ||((userInput==1) && (computeruser==0) ) ||((userInput==2) && (computeruser==1) )){

            System.out.println("you win");

        }
        else{
            System.out.println("you lose");

        }
        // System.out.println("computer choice "+computeruser);
        if(computeruser==0){
            System.out.println("computer choice rock");
        }
                if(computeruser==1){
            System.out.println("computer choice paper");
        }
                if(computeruser==2){
            System.out.println("computer choice scissors");
        }





    }
    
    
}
