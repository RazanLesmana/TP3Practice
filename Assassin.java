public class Assassin extends Wanderer {
    public Assassin(int idNumber, String name, String username,
                    String password, int maxHp, int attack, int defense) {
        super(idNumber, name, username, password, maxHp, attack, defense);
    }

    @Override
    public int modifyDamageDealt(int baseDamage) {
        // TODO
        return 0;
    }

}