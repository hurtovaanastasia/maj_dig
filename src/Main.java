import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите число элементов для массива: ");
        int n = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            System.out.print("Введите элемент № " + (i + 1) + " : ");
            arr[i] = in.nextInt();
        }

        int num = arr[0];
        int a = 0;
        for (int i = 0; i < n; i++){
            if (a == 0){
                num = arr[i];
                a++;
            }
            else {
                if (arr[i] == num){
                    a++;
                }
                else{
                    a--;
                }
            }
        }
        System.out.println(num);
    }
}