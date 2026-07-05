class MatrixCipher extends Cipher {
    @Override
    int[][] encrypt(int[][] A, int[][] B, int size) {
        int[][] C = new int[A.length][size];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < size; j++) {
                int sum = 0;
                for (int k = 0; k < size; k++) {
                    sum = sum + A[i][k] * B[k][j];
                }
                C[i][j] = sum;
            }
        }
        return C;
    }

    @Override
    int[][] decrypt(int[][] C, double[][] B_inv, int size) {
        int[][] D = new int[C.length][size];
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < size; j++) {
                double sum = 0;
                for (int k = 0; k < size; k++) {
                    sum = sum + C[i][k] * B_inv[k][j];
                }
                D[i][j] = (int) Math.round(sum);
            }
        }
        return D;
    }
}
