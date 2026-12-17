import java.util.Scanner;
public class ThreeNumbersComparison {
    public static void main(String args []){
        Scanner Sc=new Scanner(System.in);
System.out.println("Write the three numbers: ");
int A=Sc.nextInt();
int B=Sc.nextInt();
int C=Sc.nextInt();
if(A>B && A>C){
  System.out.println(A);
}else if(A<B && B>C){
System.out.println(B);
}else{
    System.out.println(C);
}

        Sc.close();
    }
    
}
