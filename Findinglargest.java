import java.net.SocketPermission;
import java.util.Scanner;
public class Findinglargest{
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int a  = obj.nextInt();
        int b  = obj.nextInt();
        int c  = obj.nextInt();
        if(a >= b){
            if(a >= c){
                System.out.println("a is large:"+a);
            }else{
                System.out.println("c is the largest:"+c);
            }
        }else{
            if(b>=a){
                System.out.println("b is the largest:"+b);
            }else{
                System.out.println("c is the largeest:"+c);
            }
        }
    }
}