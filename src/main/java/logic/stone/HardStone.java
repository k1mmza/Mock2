package logic.stone;

public class HardStone extends Stone {
    protected int durability;

    public HardStone(int posX, int posY, int durability){
        super(posX, posY);
        setDurability(durability);
    }

    public void dig(int digPower) {
        setDurability(getDurability() - digPower);
        if(getDurability() <= 0){
            destroy();
        }
    }

    public int getDurability() {
        return durability;
    }

    public void setDurability(int durability) {
        if(durability <= 0){
            durability = 0;
        } else if(durability >= 5){
            durability = 5;
        }
        this.durability = durability;
    }


}
