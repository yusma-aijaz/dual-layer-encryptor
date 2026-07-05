class SubstitutionCipher {
    private int key;

    SubstitutionCipher(int key) {
        this.key = key;
    }

    char encryptChar(char c, int position) {
        if (c < 'A' || c > 'Z') return c;
        int original = c - 'A';
        int encrypted = (original * key + position * position + key * key * key) % 26;
        return (char) ('A' + encrypted);
    }

    char decryptChar(char c, int position) {
        if (c < 'A' || c > 'Z') return c;
        int encrypted = c - 'A';
        int keyCubed = key * key * key;
        int posSq = position * position;
        int modInverse = findModInverse(key, 26);
        if (modInverse == -1) return c;
        int original = ((encrypted - posSq - keyCubed) % 26 + 26) % 26;
        original = (original * modInverse) % 26;
        return (char) ('A' + original);
    }

    private int findModInverse(int a, int m) {
        a = a % m;
        for (int x = 1; x < m; x++) {
            if ((a * x) % m == 1) return x;
        }
        return -1;
    }

    String applyEncrypt(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            result = result + encryptChar(text.charAt(i), i);
        }
        return result;
    }

    String applyDecrypt(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            result = result + decryptChar(text.charAt(i), i);
        }
        return result;
    }
}
