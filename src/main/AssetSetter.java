package main;

import object.OBJtresure;
import Monsters.MONSnake;
import entity.NPCwizard;
import object.OBJBoots;
import object.OBJDoor;
import object.OBJEgg;
import object.OBJFly;

public class AssetSetter {

    GamePanel gp;

    public AssetSetter(GamePanel gp){
        this.gp = gp;
    }
public void setObject(){
   gp.obj[0] = new OBJEgg(gp); 
   gp.obj[0].worldx = 33 * gp.tileSize;
   gp.obj[0].worldy = 36 * gp.tileSize;

    gp.obj[1] = new OBJEgg(gp);
    gp.obj[1].worldx = 32 * gp.tileSize;
    gp.obj[1].worldy = 1 * gp.tileSize;

    gp.obj[2] = new OBJEgg(gp);
    gp.obj[2].worldx = 20 * gp.tileSize;
    gp.obj[2].worldy = 24 * gp.tileSize;

    gp.obj[3] = new OBJEgg(gp);
    gp.obj[3].worldx = 17 * gp.tileSize;
    gp.obj[3].worldy = 34 * gp.tileSize;

    gp.obj[4] = new OBJEgg(gp);
    gp.obj[4].worldx = 1 * gp.tileSize;
    gp.obj[4].worldy = 12 * gp.tileSize;
//DOOR
    gp.obj[5] = new OBJDoor(gp);
    gp.obj[5].worldx = 12 * gp.tileSize;
    gp.obj[5].worldy = 1 * gp.tileSize;
//TRESURE
   gp.obj[6] = new OBJtresure(gp);
   gp.obj[6].worldx = 23 * gp.tileSize;
   gp.obj[6].worldy = 10 * gp.tileSize;
//BOOTS
   gp.obj[7] = new OBJBoots(gp);
   gp.obj[7].worldx = 4 * gp.tileSize;
   gp.obj[7].worldy = 34 * gp.tileSize;
//FLY
    gp.obj[8] = new OBJFly(gp);
    gp.obj[8].worldx = 3 * gp.tileSize;
    gp.obj[8].worldy = 38 * gp.tileSize;
//EGGS
    gp.obj[10] = new OBJEgg(gp); 
   gp.obj[10].worldx = 8 * gp.tileSize;
   gp.obj[10].worldy = 19 * gp.tileSize;

    gp.obj[11] = new OBJEgg(gp);
    gp.obj[11].worldx = 36 * gp.tileSize;
    gp.obj[11].worldy = 13 * gp.tileSize;

    gp.obj[12] = new OBJEgg(gp);
    gp.obj[12].worldx = 1 * gp.tileSize;
    gp.obj[12].worldy = 2 * gp.tileSize;

    gp.obj[13] = new OBJEgg(gp);
    gp.obj[13].worldx = 16 * gp.tileSize;
    gp.obj[13].worldy = 37 * gp.tileSize;

    gp.obj[14] = new OBJEgg(gp);
    gp.obj[14].worldx = 17 * gp.tileSize;
    gp.obj[14].worldy = 6 * gp.tileSize;


}
    public void setNPC(){
        gp.npc[0] = new NPCwizard(gp);
        gp.npc[0].worldx = gp.tileSize * 12;
        gp.npc[0].worldy = gp.tileSize * 28;

        gp.npc[1] = new NPCwizard(gp);
        gp.npc[1].worldx = gp.tileSize * 13;
        gp.npc[1].worldy = gp.tileSize * 32;

        gp.npc[2] = new NPCwizard(gp);
        gp.npc[2].worldx = gp.tileSize * 17;
        gp.npc[2].worldy = gp.tileSize * 1;
    }
    public void setMonsters() {
        gp.monster[0] = new MONSnake(gp);
        gp.monster[0].worldx = gp.tileSize * 17;
        gp.monster[0].worldy = gp.tileSize * 12;

        gp.monster[1] = new MONSnake(gp);
        gp.monster[1].worldx = gp.tileSize * 18;
        gp.monster[1].worldy = gp.tileSize * 32;

        gp.monster[2] = new MONSnake(gp);
        gp.monster[2].worldx = gp.tileSize * 30;
        gp.monster[2].worldy = gp.tileSize * 25;

        gp.monster[3] = new MONSnake(gp);
        gp.monster[3].worldx = gp.tileSize * 35;
        gp.monster[3].worldy = gp.tileSize * 33;

        gp.monster[4] = new MONSnake(gp);
        gp.monster[4].worldx = gp.tileSize * 34;
        gp.monster[4].worldy = gp.tileSize * 1;

        gp.monster[5] = new MONSnake(gp);
        gp.monster[5].worldx = gp.tileSize * 36;
        gp.monster[5].worldy = gp.tileSize * 3;
    }
}