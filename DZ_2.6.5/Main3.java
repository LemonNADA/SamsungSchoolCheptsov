interface Character {
    int maxDamage = 0;
    int maxArmor = 0;
    void attack(Character[] heroes);
    void destroy();
}