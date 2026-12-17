import java.util.Scanner;
public class Factorial{

    public static void main(String [] args){
        Scanner Sc= new Scanner(System.in);
System.out.println("INsira um numero: ");
int Number=Sc.nextInt();

long Factorial=1;
for(int i=1;i<=Number;i++){
Factorial*=i;
}
System.out.println("Factorial: "+Factorial);
Sc.close();
    }

}