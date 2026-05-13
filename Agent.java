// Abstract class dasar semua agent
public abstract class Agent {

    protected String name;

    // Encapsulation -> private
    private int hp;

    // Constructor
    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    // Getter HP
    public int getHp() {
        return hp;
    }

    // Setter HP dengan validasi exception
    public void setHp(int hp) throws DeadAgentException {

        // Throw exception jika HP <= 0
        if (hp <= 0) {
            throw new DeadAgentException(name + " telah tumbang!");
        }

        this.hp = hp;
    }

    // Method abstract
    public abstract void ultimateSkill();
}