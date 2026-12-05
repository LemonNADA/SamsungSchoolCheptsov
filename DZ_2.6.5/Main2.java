interface Message {
    int maxSize = 0;
    void send();
    void delete(int numLetter);
    String read(int numLetter);
}