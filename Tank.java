public class Tank extends Wanderer {
    public Tank(int idNumber, String name, String username,
                String password, int maxHp, int attack, int defense) {
        super(idNumber, name, username, password, maxHp, attack, defense);
    }

    @Override
    public int modifyDamageTaken(int incomingDamage) {
        // TODO
        return 0;
    }
}