package object;

import entity.Entity;
import main.GamePanel;

public class OBJHeart extends Entity{
    

public OBJHeart(GamePanel gp){
    super (gp);

    name = "Heart";
    image = setup("/Objects/fullHeart");
    image2 = setup("/Objects/halfHeart");
    image3 = setup("/Objects/noHeart");

    }

}
