public class Case3 {
    public static void main(String[] args) {
        int rows=1; rows=3; 
        int cols= 1; cols=3;
        for (rows = 1; rows<=3; rows++) {
            for (cols=1; cols<=3; cols++) {
                System.out.println(rows + "x" + cols + " = " + (rows * cols));
            }
            System.out.println();
        }
    }
}
