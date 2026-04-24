public interface Combatant {
    String getName();
    int getAttackPower();
    int getDefense();
    void takeDamage(int damage);
    boolean isDefeated();
    String getCombatInfo();
}