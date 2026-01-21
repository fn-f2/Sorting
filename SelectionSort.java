import java.util.Scanner;

public class SelectionSort
{   
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int[] arr = {1, 3, 7, 4, 9, 6, 8, 1000, 2, 0, 2, 2};
        
        for (int i = 0; i < arr.length; i++)
        {
            for (int j = i; j < arr.length; j++)
            {
                if (arr[i] > arr[j])
                {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        
        for (int c = 0; c < arr.length; c++)
        {
            System.out.println(arr[c]);
        }
    }
}


