package Test_rupal.Java_practice;

public class MaxNumfromRow {
    public  static void main(String a[])
    {

        int arr[][]={{2,4,5},{3,0,7},{1,2,9}};
        int min=arr[0][0];//assuming first num of array as min to compare with every element
        int mincolumn=0;
        for(int i=0; i<3;i++) {
            for (int j = 0; j < 3; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    System.out.println(min);
                    mincolumn=j;
                    System.out.println(mincolumn);
                }
            }
        }

    }
}
