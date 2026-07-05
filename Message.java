class Message {
    private String text;
    private String original;
    private boolean padded;

    Message(String text) {
        this.original = text;
        this.text = text.toUpperCase();
        if (this.text.length() % 2 != 0) {
            this.text = this.text + " ";
            this.padded = true;
        }
    }

    String getText() {
        return text;
    }

    String getOriginal() {
        return original;
    }

    boolean wasPadded() {
        return padded;
    }

    int letterToNum(char c) {
        return (int) c;
    }

    char numToLetter(int n) {
        return (char) n;
    }
}
