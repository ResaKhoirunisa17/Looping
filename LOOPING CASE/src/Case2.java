public class Case2 {
    public static void main(String[] args) {
        int rows=1; rows=3; 
        int cols= 1; cols=7;
        for (rows = 1; rows <= 3; rows++) {
            for (cols=1; cols<=7; cols++) {
                System.out.print((rows + (cols - 1) * 2) + " ");
            }
            System.out.println();
        }
    }
}
