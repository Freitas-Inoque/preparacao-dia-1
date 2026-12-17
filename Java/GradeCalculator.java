import java.util.Scanner; 
public class GradeCalculator {

 public static void main(String args []){

 double M[]= new double [5];

Scanner Sc= new Scanner(System.in);

System.out.println("Indique as suas notas: ");
double S=0;
for(int i=0;i<5;i++){
    M[i]=Sc.nextDouble();
    S=S+M[i];
}
S=S/M.length;
System.out.println("Media: "+S);
if(S<10 && S>=0){
    System.out.println("Reprovado");
}else if (S>=10 && S<=20){
    System.out.println("Aprovado");
}else{
    System.out.println("Indeterminado, falha congetina nos valores!");
}
Sc.close();
    }
    
}
