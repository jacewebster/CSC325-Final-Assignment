package project.jace;

public class StatsManager 
{
    private int casts = 0;
    private int fishCaught = 0;
    private int gamblesWon = 0;

    public void addCast()
    {
        casts++;
    }

    public void addFishCaught()
    {
        fishCaught++;
    }

    public void addGamblesWon()
    {
        gamblesWon++;
    }

    public int getCasts()
    {
        return casts;
    }

    public int getFishCaught()
    {
        return fishCaught;
    }

    public int getGamblesWon()
    {
        return gamblesWon;
    }

    public void setCasts(int val)
    {
        casts = val;
    }

    public void setFishCaught(int val)
    {
        fishCaught = val;
    }

    public void setGamblesWon(int val)
    {
        gamblesWon = val;
    }
}
