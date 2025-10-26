import java.util.Arrays;

public class turn_figuregroup {

    public static void main(String[] args) {
        int []a = {1,2,3};
        for (int i = 0;i <= a.length/2;i++){
            int t = a[a.length - 1 - i];
            a[a.length - 1 -i] = a[i];
            a[i] =t;
        }
        System.out.println(Arrays.toString(a));
    }
}
