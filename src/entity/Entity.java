package entity;

import java.awt.Graphics2D;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.UtilityTool;

public class Entity {
    GamePanel gp;
    public int worldx, worldy;
    public int speed;
   

    public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2, Frame;
    public String direction = "down";
     public String npcName;


    public int spritesCounter = 0;
    public int spritesNum = 1;
    public Rectangle solidArea = new Rectangle(0,0,40,40);
    public int solidAreaDefaultX, solidAreaDefaultY;
    public boolean collisionOn = false;
    public int actionLockCounter = 0;
    public boolean invincible = false;
    public int invincibleCounter = 0;
    String dialog[] = new String[100];
    int dialogIndex = 0; 
    public BufferedImage image, image2,image3;
    public String name;
    public boolean collision = false;  
    public int type; // 0 = player, 1 = npc, 2 = monsters

// Character heart
    public int maxLife;
    public int life;




    public Entity(GamePanel gp){
        this.gp = gp;
    }

    public void setAction(){

    }
    
    public void speak(){
           if(dialog[dialogIndex] == null){
            dialogIndex = 0;
        }
        gp.ui.currentDialog = dialog[dialogIndex];
        dialogIndex++;

    // for the direction of the npc talking, para hindi nakatalikod satin pag nagg uusap
        switch (gp.player.direction) {
            case "up":
                direction = "down";
                break;
            case "down":
                direction = "up";
                break;
            case "left":
                direction = "right";
                break;
            case "right":
                direction = "left";
                break;
        
            default:
                break;
        }
    }
    
    public void update(){
        setAction();

        collisionOn = false;
        gp.cChecker.checkTile(this);
        gp.cChecker.checkObject(this, false);
        gp.cChecker.checkEntity(this, gp.npc);
        gp.cChecker.checkEntity(this, gp.monster);
       boolean contactPlayer = gp.cChecker.checkPlayer(this);

       if(this.type == 2 && contactPlayer == true){
            if(gp.player.invincible == false){
                gp.player.life -= 1;
                gp.player.invincible = true;
                if(gp.player.life == 0){
                    gp.gameState = gp.tittleState;
                }
            }
       }

         if (collisionOn == false){
            switch (direction) {
                case "up":
                    worldy-= speed;
                    break;
                case "down":
                    worldy += speed;
                    break;
                case "left":
                    worldx -= speed;
                    break;
                case "right":
                    worldx += speed;
                    break;
            
                default:
                    break;
            }
        }

        spritesCounter++;
        if (spritesCounter > 12){
            if (spritesNum == 1){
                spritesNum = 2;
            }else if (spritesNum == 2){
                spritesNum = 1;
            }

            spritesCounter = 0;
        }
    }

        public void draw(Graphics2D g2){

        
        BufferedImage image = null;
        int screenX = worldx - gp.player.worldx + gp.player.screenX;
        int screenY = worldy - gp.player.worldy + gp.player.screenY;

            if (worldx + gp.tileSize > gp.player.worldx - gp.player.screenX &&
                worldx - gp.tileSize < gp.player.worldx + gp.player.screenX &&
                worldy + gp.tileSize > gp.player.worldy - gp.player.screenY &&
                worldy - gp.tileSize < gp.player.worldy + gp.player.screenY
            ){
              

        switch (direction) {//para yung other images like up and down gumana, parang naglalakd talaga
            case "up":
                if (spritesNum == 1){
                    image = up1;
                }
                if (spritesNum == 2){
                    image = up2;
                }
                break;

            case "down":
               if (spritesNum == 1){
                    image = down1;
                }
                if (spritesNum == 2){
                    image = down2;
                }
                break;

            case "left":
               if (spritesNum == 1){
                    image = left1;
                }
                if (spritesNum == 2){
                    image = left2;
                }
                break;

            case "right":
                if (spritesNum == 1){
                    image = right1;
                }
                if (spritesNum == 2){
                    image = right2;
                }
                break;
        }
                g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);// dito na sya ma dodraw sa screen
}
    }
    public BufferedImage setup(String imagePath){

    UtilityTool uTool = new UtilityTool();
    BufferedImage image = null;
    try {
        image = ImageIO.read(getClass().getResourceAsStream(imagePath +".png"));
        image = uTool.scaleImage(image, gp.tileSize, gp.tileSize);
    } catch (IOException e) {
        e.printStackTrace();
}
    return image;

}
}
