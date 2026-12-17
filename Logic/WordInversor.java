import java.util.Scanner;
public class WordInversor {
    public static void main(String args []){
        Scanner Sc= new Scanner(System.in);
System.out.println("Insira a palavra: ");
String Palavra=Sc.nextLine();
String Invertida="";
for(int i=Palavra.length()-1;i>=0;i--){
    Invertida=Invertida+Palavra.charAt(i);
    /*olha aqui a palavra funciona da segunte maneira, oque vc coloca vai sair do ultimo ate o primeiro caracter e vai somar na 
    vai somar ate chegar no ultimo carcater e vai adicionado na palavra.
    */
}
System.out.println(Invertida);
Sc.close();
    }
}
