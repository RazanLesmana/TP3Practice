public class Wanderer extends User implements Combatant {
    private String id;
    private int level;
    private int exp;
    private int coins;
    private double currentHp;
    private double maxHp;
    private double attack;
    private double defense;
    private Monster currentTarget;
    private double currentMultiplier;
    private String customDamageNote;

    public Wanderer(int idNumber, String name, String username,
                    String password, double maxHp, double attack, double defense) {
        super(name, username, password);
        this.id = "P" + idNumber;
        this.level = 1;
        this.exp = 0;
        this.coins = 0;
        this.maxHp = maxHp;
        this.currentHp = maxHp;  
        this.attack = attack;
        this.defense = defense;
    }

    public boolean canTakeQuest(Difficulty difficulty) {
        // TODO
        return false;
    }

    public void addExp(int amount) {
        // TODO
    }

    public void addCoins(int amount) {
        // TODO
    }

    public int getNextLevelExp(int currentLevel) {
        // TODO: rekursif
        return 0;
    }

    public void setCurrentHp(double hp) {
        // TODO
    }

    public double getCurrentHp() {
        return currentHp;
    }
    
    void setBattleContext(Monster target, double multiplier) {
        // TODO
    }

    Monster getCurrentTarget() {
        // TODO
        return null;
    }

    double getCurrentMultiplier() {
        // TODO
        return 0;
    }

    void setCustomDamageNote(String customDamageNote) {
        // TODO
    }

    String consumeCustomDamageNote() {
        // TODO
        return null;
    }

    @Override
    public String getWelcomeMessage() {
        return "Selama datang, Pengembara " + getName() + "!";
    }

    // Implementasi Combatant
    @Override
    public String getName() { return null; }

    @Override
    public double getAttackPower() { return 0; }

    @Override
    public double getDefense() { return 0; }

    @Override
    public void takeDamage(double damage) {
        // TODO
    }

    // Implementasi mekanisme pertempuran
    public void onTurnStart() {
    }

    public double modifyDamageDealt(double baseDamage) {
        // TODO
        return 0;
    }

    public double modifyDamageTaken(double incomingDamage) {
        // TODO
        return 0;
    }

    public void onTurnEnd(int result) {
    }

    public void resetBattleState() {
        // TODO
    }


    @Override
    public boolean isDefeated() { return false; }

    @Override
    public String getCombatInfo() { return null; }

    @Override
    public String toString() {
        return "ID Pengembara: " + id + "\n" +
               "Nama Pengembara: " + getName() + "\n" +
               "Username: " + getUsername() + "\n" +
               "Level Pengembara: " + level + "\n" +
               "Exp Pengembara: " + exp + " poin exp\n" +
               "Koin Didapatkan: " + coins + " koin\n" +
               "HP: " + currentHp + "/" + maxHp + "\n" +
               "Attack: " + attack + " | Defense: " + defense;
    }
}