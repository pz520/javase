import java.util.Arrays;
import java.util.Scanner;

public class ArrayExtend {
    public static void main(String[] args) {
        int[] array  ={1,2,3};
        Scanner myScanner = new Scanner(System.in);

    do {
        int [] newArray =new  int [array.length + 1];
        for (int i = 0;i <array.length ; i++){
            newArray [i] = array [i];
        }
        System.out.println("请输入要更新的数字");
        int t = myScanner.nextInt();
        newArray [newArray.length -1] = t;
        System.out.println("是否要继续增加？(y/n)");
        char x = myScanner.next().charAt(0);
        if (x == 'n'){
            System.out.println(Arrays.toString(newArray));
            break;
        }
        array = newArray;




    }while(true);
    }
}
