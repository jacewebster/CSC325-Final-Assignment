package project.jace;

import java.util.Random;

public class GamblingManager
{
    private FishPool fishPool;
    private GameManager gameManager;

    private Random random = new Random();

    public GamblingManager (GameManager gameManager)
    {
        fishPool = gameManager.getFishPool();
        this.gameManager = gameManager;
    }

    public Fish gambleCatch(Fish wageredFish)
    {
        String rarity = wageredFish.getRarity();
        double winChance = getWinChance(rarity);
        double roll = random.nextDouble();

        if (roll < winChance)
        {
            gameManager.getStatsManager().addGamblesWon();
            return fishPool.getRandomFishOfRarity(getHigherRarity(rarity));
        }

        return fishPool.getRandomFishOfRarity("Junk");
    }

    private double getWinChance(String rarity)
    {
        switch (rarity) 
        {
            case "Common":
                return 0.7;
            case "Uncommon":
                return 0.6;
            case "Rare":
                return 0.3;
            default:
                return 0.10;
        }
    }

    private String getHigherRarity(String rarity)
    {
        switch (rarity) 
        {
            case "Common":
                return "Uncommon";
            case "Uncommon":
                return "Rare";
            case "Rare":
                return "Legendary";
            case "Legendary":
                return "Legendary";
            default:
                return "Common";
        }
    }
}
