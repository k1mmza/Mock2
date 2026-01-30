package logic.stone;

import logic.game.GameManager;

public class Gear extends HardStone{
    private int upgradeValue;

    public Gear(int posX, int posY){
        super(posX, posY, 2);
        setUpgradeValue(1);
    }
    public Gear(int posX, int posY, int upgradeValue){
        super(posX, posY, 2);
        setUpgradeValue(upgradeValue);
    }

    public void destroy(){
        GameManager.getInstance().addDigPower(this.getUpgradeValue());
        super.destroy();
    }

    public int getUpgradeValue() {
        return upgradeValue;
    }

    public void setUpgradeValue(int upgradeValue) {
        if(upgradeValue < 1){
            upgradeValue = 1;
        }
        this.upgradeValue = upgradeValue;
    }

}
