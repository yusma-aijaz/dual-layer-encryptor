abstract class Cipher {
    abstract int[][] encrypt(int[][] A, int[][] B, int size);
    abstract int[][] decrypt(int[][] C, double[][] B_inv, int size);

    void printMatrix(int[][] M) {
        for (int i = 0; i < M.length; i++) {
            System.out.print("[ ");
            for (int j = 0; j < M[i].length; j++) {
                System.out.printf("%-6d", M[i][j]);
            }
            System.out.println("]");
        }
    }
}
