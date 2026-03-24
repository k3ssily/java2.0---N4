import java.util.Scanner;
public class Main{
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int vetor[] = new int[8];
        
        vetor[0] = 20;
        vetor[1] = 30;
        vetor[2] = 400;
        vetor[3] = 50;
        vetor[4] = 60;
        vetor[5] = 70;
        vetor[6] = 80;
        vetor[7] = 90;
        
        int menor = vetor[0]; 
        
        for(int i = 1; i < vetor.length; i++){
            if(vetor[i] < menor){
                menor = vetor[i]; 
            }
        }
        
        System.out.println("O menor valor é: " + menor);
    }
}