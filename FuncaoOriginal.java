public class FuncaoOriginal {

    public static int findVal(int numbers[], int val)
    {
        int find = -1;

        for (int i = 0; i < numbers.length; i++)
        {
            if(numbers[i] == val)
            {
                find = i;
            }
        }

        return(find);
    }

    public static void main(String[] args)
    {
        int[] numeros = {5, 8, 10};

        System.out.println(findVal(numeros, 5));
    }
}