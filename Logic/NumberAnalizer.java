import java.util.Scanner;
public class NumberAnalizer {
    public static void main(String args []){
        int Numbers []= new int [10];
        Scanner Sc= new Scanner(System.in);
        int S=0;
         System.out.println("Insira numeros inteiro: ");
for(int i=0;i<Numbers.length;i++){
    System.out.println("Proximo: ");
    Numbers[i]=Sc.nextInt();
    S=S+Numbers[i];
}
int QuantidadePares=0,QuantidadeImpares=0;
for(int i=0;i<Numbers.length;i++){
    if(Numbers[i]%2==0){
QuantidadePares++;
    }else{
       QuantidadeImpares++; 
    }
}
System.out.println("Pares: "+QuantidadePares);
System.out.println("Impares: "+QuantidadeImpares);
System.out.println("A media: "+S/Numbers.length);
System.out.println("A soma: "+S);
int Maior=Numbers[0];
int Menor=Numbers[0];

for(int i=1;i<Numbers.length;i++){
   if(Maior>Numbers[i]){ 
    Maior=Numbers[i];
   } 
   if(Menor<Numbers[i]){ 
    Menor=Numbers[i];
   } 
}
System.out.println("Maior: "+ Maior);
System.out.println("Menor: "+ Menor);


        Sc.close();
    } 
}
