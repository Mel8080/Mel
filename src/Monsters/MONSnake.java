package Monsters;

import java.util.Random;

import entity.Entity;
import main.GamePanel;

public class MONSnake extends Entity{

    public MONSnake(GamePanel gp) {
        super(gp);

        type = 2;
        name = "Snakey";
        speed = 5;
        maxLife  = 4;
        life = maxLife;

        solidArea.x = 3;
        solidArea.y = 10;
        solidArea.width = 42;
        solidArea.height = 30;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
    }
    public void getImage() {

        up1 = setup("/monster/SnakeRightMoving");
        up2 = setup("/monster/SnakeRight");

        down1 = setup("/monster/SnakeLeftMoving");
        down2 = setup("/monster/SnakeLeft");

        left1 = setup("/monster/SnakeLeft");
        left2 = setup("/monster/SnakeLeftMoving");

        right1 = setup("/monster/SnakeRight");
        right2 = setup("/monster/SnakeRightMoving");
        
        
    }
    public void setAction() {

        actionLockCounter++;

        if (actionLockCounter == 120){// per frame
        Random random = new Random();
        int i = random.nextInt(100)+1; // pick a number from 1 to 100;
        if( i <= 25 ){
            direction = "up";
        }
        if( i > 25 && i <= 50){
            direction = "down";
        }if ( i > 50 && i <= 75 ){
            direction = "left";       
        }if( i > 75 &&  i <= 100 ){
            direction = "right";
        }
        actionLockCounter = 0;
        }   
    }

}
