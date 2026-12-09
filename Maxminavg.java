import java.util.Scanner;
public class Maxminavg {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int[] arr = new int[n];
       
        double average = 0;
        int sum = 0;
        for(int i =0; i < arr.length;i++){
        arr[i] = obj.nextInt();
        }
         int min = arr[0];
        int max = arr[0];
        for(int i = 0; i < arr.length;i++){
            if(arr[i] >max){
                max = arr[i];
            }
        
            if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println("the max value is:"+max);
        System.out.println("the min value is:"+min);
        for(int i = 0; i<arr.length;i++){
            sum = sum +arr[i];
        }
        average = sum/n;
        System.out.println("the average value is:"+average);
    }    
}
