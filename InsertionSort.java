import java.util.Scanner;

public class InsertionSort
{   
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int[] arr = {1, 3, 7, 4, 9, 6, 8, 1000, 2, 0, 2, 2};

        for (int i = 1; i < arr.length; i++)
        {
            int temp = arr[i];
            int j = i-1;
            while (j >= 0 && arr[j] > temp) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = temp;
        }

        for (int c = 0; c < arr.length; c++)
        {
            System.out.println(arr[c]);
        }
    }
}

