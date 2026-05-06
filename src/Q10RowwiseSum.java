public class Q10RowwiseSum {
    static void main(String[] args) {

        int[][] data = {
                {12, 45, 33},
                {28, 16, 54},
                {71, 39, 22}
        };
        for( int i = 0; i < data.length; i++ ) {
            int sum=0;
            for (int j = 0; j < data[i].length; j++ ) {
                sum += data[i][j];
            }
                System.out.println(" row " + i + " sum " + sum);

            }
        for (int j = 0; j < data[0].length; j++) {
            int max = data[0][j]; // start with first row element of column

            for (int i = 1; i < data.length; i++) {
                if (data[i][j] > max) {
                    max = data[i][j];
                }
            }

            System.out.println("Column " + j + " Max: " + max);
        }
    }
           // System.out.println( data[i][0] + " " + data[i][1] );
        }


