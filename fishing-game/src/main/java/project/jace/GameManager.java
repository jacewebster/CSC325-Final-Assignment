package project.jace;

public class GameManager 
{
    private FishingManager fishingManager;
    private GamblingManager gamblingManager;
    private StatsManager statsManager;
    private Inventory inventory;
    private final FishPool fishPool = new FishPool();

    public GameManager()
    {
        fishingManager = new FishingManager(this);
        gamblingManager = new GamblingManager(this);
        statsManager = new StatsManager();
        inventory = new Inventory();
    }

    public Inventory getInventory()
    {
        return inventory;
    }

    public void setInventory(Inventory inventory)
    {
        this.inventory = inventory;
    }

    public FishPool getFishPool()
    {
        return fishPool;
    }

    public FishingManager getFishingManager()
    {
        return fishingManager;
    }

    public GamblingManager getGamblingManager()
    {
        return gamblingManager;
    }

    public StatsManager getStatsManager()
    {   
        return statsManager;
    }

    public void setStats(StatsManager statsManager)
    {
        this.statsManager = statsManager;
    }
}
