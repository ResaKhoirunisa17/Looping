public class Case4 {
    public static void main(String[] args) {
        int rows=1; rows=8; 
        int cols= rows; cols=8;
        for (rows = 1; rows<=8; rows++) {
            for (cols=rows; cols<=8; cols++) {
                System.out.print(cols+" ");
            }
            System.out.println();
        }
    }
}
     
