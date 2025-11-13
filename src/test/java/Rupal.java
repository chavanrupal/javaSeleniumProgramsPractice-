public class Rupal {
    public static void main(String[] args) {
        int arr[] = {3, 6, 12, 1, 5, 8};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0 && i % 2 == 0) {
                break;
            } else if (arr[i] % 2 == 0 && (i % 2) == 1) {
                int temp = arr[i];
                arr[i] = arr[i - 1];
                arr[i - 1] = temp;
                break;

            }
//            else if((i % 2) == 0 && arr[i] % 2 == 1)
//            {
//                int t = arr[i];
//                arr[i] = arr[i+1];
//                arr[i+1] = t;
//            }

        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }
}
