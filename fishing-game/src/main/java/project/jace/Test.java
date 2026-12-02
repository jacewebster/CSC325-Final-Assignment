package project.jace;

import java.io.IOException;

public class Test 
{
    public static void main(String[] args) throws IOException
    {
        GameManager game = new GameManager();
        FishingManager fishingManager = game.getFishingManager();
        GamblingManager gamblingManager = game.getGamblingManager();
        Inventory inventory = game.getInventory();

        fishingManager.castRod();
        fishingManager.bite();
        Fish fish = fishingManager.reelRod();
        System.out.println(fish.fishDetails());
        
        Fish newFish = gamblingManager.gambleCatch(fish);
        System.out.println(newFish.fishDetails());
    }
}
