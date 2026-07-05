import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter message: ");
        Message msg = new Message(sc.nextLine());
        System.out.print("Enter key (odd number recommended e.g. 3,5,7): ");
        int key = sc.nextInt();
        if (gcd(key, 26) != 1) {
            System.out.println("Error! Key must be coprime with 26. Try 1,3,5,7,9,11...");
            return;
        }
        SubstitutionCipher subCipher = new SubstitutionCipher(key);
        System.out.print("\nEnter number of rows of Encoding Matrix: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns of Encoding Matrix: ");
        int cols = sc.nextInt();
        if (rows != cols) {
            System.out.println("\nError! Encoding matrix must be a square matrix.");
            System.out.println("You entered " + rows + "x" + cols + " which is a rectangular matrix.");
            System.out.println("A rectangular matrix does not have an inverse which is necessary for decryption!");
            return;
        }
        int size = rows;
        int[][] B = new int[size][size];
        System.out.println("\nEnter " + size + "x" + size + " Encoding Matrix values:");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print("B[" + i + "][" + j + "]: ");
                B[i][j] = sc.nextInt();
            }
        }
        EncodingMatrix encMatrix = new EncodingMatrix(B, size);
        if (!encMatrix.isInvertible()) {
            System.out.println("\nError! This matrix is not invertible. Try different values.");
            return;
        }
        String originalText = msg.getText();
        String substituted = subCipher.applyEncrypt(originalText);
        System.out.println("\nOriginal Text : " + msg.getOriginal());
        System.out.println("After Substitution : " + substituted);
        String text = substituted;
        while (text.length() % size != 0) {
            text = text + " ";
        }
        int numRows = text.length() / size;
        int[][] A = new int[numRows][size];
        for (int i = 0; i < text.length(); i++) {
            A[i / size][i % size] = msg.letterToNum(text.charAt(i));
        }
        MatrixCipher cipher = new MatrixCipher();
        System.out.println("\n--- Matrix A (After Substitution) ---");
        cipher.printMatrix(A);
        int[][] C = cipher.encrypt(A, encMatrix.getB(), size);
        System.out.println("\n--- Matrix C (Encrypted) ---");
        cipher.printMatrix(C);
        System.out.print("\nEncrypted Stream: ");
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                System.out.print(C[i][j]);
                if (j < C[i].length - 1 || i < C.length - 1) System.out.print(" | ");
            }
        }
        System.out.println();
        int[][] D = cipher.decrypt(C, encMatrix.getB_inv(), size);
        System.out.println("\n--- Matrix D (Decrypted) ---");
        cipher.printMatrix(D);
        String decryptedSub = "";
        for (int i = 0; i < D.length; i++) {
            for (int j = 0; j < D[i].length; j++) {
                decryptedSub = decryptedSub + msg.numToLetter(D[i][j]);
            }
        }
        while (decryptedSub.length() > originalText.length()
                && decryptedSub.charAt(decryptedSub.length() - 1) == ' ') {
            decryptedSub = decryptedSub.substring(0, decryptedSub.length() - 1);
        }
        System.out.println("\nAfter Matrix Decrypt : " + decryptedSub);
        String finalResult = subCipher.applyDecrypt(decryptedSub);
        String restoredResult = "";
        for (int i = 0; i < msg.getOriginal().length(); i++) {
            char orig = msg.getOriginal().charAt(i);
            if (orig >= 'a' && orig <= 'z') {
                restoredResult = restoredResult + Character.toLowerCase(finalResult.charAt(i));
            } else {
                restoredResult = restoredResult + finalResult.charAt(i);
            }
        }
        System.out.println("\nDecrypted Message : " + restoredResult);
        sc.close();
    }

    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}
