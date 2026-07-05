class EncodingMatrix {
    private int[][] B;
    private int size;
    private double[][] B_inv;

    EncodingMatrix(int[][] B, int size) {
        this.B = B;
        this.size = size;
        this.B_inv = calculateInverse(B, size);
    }

    private double[][] calculateInverse(int[][] M, int n) {
        double[][] mat = new double[n][n * 2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = M[i][j];
            }
            mat[i][n + i] = 1;
        }
        for (int i = 0; i < n; i++) {
            if (mat[i][i] == 0) {
                boolean swapped = false;
                for (int k = i + 1; k < n; k++) {
                    if (mat[k][i] != 0) {
                        double[] temp = mat[i];
                        mat[i] = mat[k];
                        mat[k] = temp;
                        swapped = true;
                        break;
                    }
                }
                if (!swapped) return null;
            }
            double pivot = mat[i][i];
            for (int j = 0; j < n * 2; j++) {
                mat[i][j] = mat[i][j] / pivot;
            }
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = mat[k][i];
                    for (int j = 0; j < n * 2; j++) {
                        mat[k][j] = mat[k][j] - factor * mat[i][j];
                    }
                }
            }
        }
        double[][] inv = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                inv[i][j] = mat[i][n + j];
            }
        }
        return inv;
    }

    boolean isInvertible() {
        return B_inv != null;
    }

    int[][] getB() {
        return B;
    }

    double[][] getB_inv() {
        return B_inv;
    }

    int getSize() {
        return size;
    }
}
