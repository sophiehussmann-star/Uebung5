package h1;

public class H1_main {
    public static void main(String[] args) {
        int [] myArray = {1, 2, 3, 4, 5};

        int i = 0;
        int j = myArray.length - 1;

        while (i < j) {
            int temp = myArray[i];
            myArray[i] = myArray[j];
            myArray[j] = temp;
            i++;
            j--;
        }
        for (int k = 0; k < myArray.length; k++) {
            System.out.println(myArray[k]);
        }


    }
}
