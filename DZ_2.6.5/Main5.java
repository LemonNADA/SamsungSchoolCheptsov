interface Liveable {
    boolean isLive = false;
    String breathe();
    String reproduction();
    String feed(Liveable[] organizms);
}