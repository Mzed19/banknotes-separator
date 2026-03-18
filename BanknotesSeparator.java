import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class BanknotesSeparator {
    public static Integer[] allBanknotes = {100, 5, 50, 20, 200, 2, 10};
    
    public static void main(String[] args) {
        Arrays.sort(allBanknotes, Collections.reverseOrder());
 
        Scanner scanner = new Scanner(System.in);

        System.out.print("Valor para separar em notas: ");
        Integer valueToSeparate = scanner.nextInt();
        scanner.close();

        Integer valueRemaining = valueToSeparate;
        ArrayList<Integer> toWithdrawBanknotes = new ArrayList<>();

        for (Integer banknotes : allBanknotes) {
            while(valueRemaining >= banknotes){
                valueRemaining -= banknotes;
                toWithdrawBanknotes.add(banknotes);
            }
        }

        System.out.println(toWithdrawBanknotes);

        if(valueRemaining != 0){
            System.out.print("Sobraram R$ "+valueRemaining+" que não puderam ser convertidos em notas");
        }
    }
}