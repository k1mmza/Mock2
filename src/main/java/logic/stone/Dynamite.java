package logic.stone;

import utils.GameUtilities;

public class Dynamite extends Stone {
    public Dynamite(int posX, int posY){
        super(posX, posY);
    }
    public void destroy(){
        super.destroy();
        GameUtilities.getAdjacentStones(posX, posY).forEach(Stone::destroy);
    }
}
