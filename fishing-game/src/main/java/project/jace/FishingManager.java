package project.jace;

public class FishingManager
{
    private GameManager gameManager;

    private boolean isFishing = false;
    private boolean isFishCaught = false;
    private Fish caughtFish;

    public FishingManager(GameManager gameManager)
    {
        this.gameManager = gameManager;

        isFishing = false;
        isFishCaught = false;
        caughtFish = null;
    }

    public boolean castRod()
    {
        if (isFishing)
        {
            return false;
        }

        isFishing = true;
        isFishCaught = false;
        caughtFish = null;

        return true;
    }

    public void bite()
    {
        if (isFishing)
        {
            isFishCaught = true;
        }
    }

    public Fish reelRod()
    {
        if (!isFishing) //if reeled in while not fishing
        {
            return null;
        }

        isFishing = false;

        if (!isFishCaught) //if reeled in before a fish is caught
        {
            return null;
        }

        caughtFish = gameManager.getFishPool().rollRandomFishRarity();
        return caughtFish;
    }

    public void setIsFishCaught(boolean isFishCaught)
    {
        this.isFishCaught = isFishCaught;
    }
}
