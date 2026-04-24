public class Fighter extends Wanderer {
    private int furyStacks;

    public Fighter(int idNumber, String name, String username,
                   String password, int maxHp, int attack, int defense) {
        super(idNumber, name, username, password, maxHp, attack, defense);
        // TODO
    }

    @Override
    public int modifyDamageDealt(int baseDamage) {
        // TODO
        return 0;
    }

    @Override
    public void onTurnEnd(int result) {
        // TODO
    }

    @Override
    public void resetBattleState() {
        // TODO
    }
}