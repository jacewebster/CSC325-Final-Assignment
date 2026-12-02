package project.jace;

import java.util.ArrayList;
import java.util.List;

public class Inventory 
{
    private List<Fish> caughtFish = new ArrayList<>();

    public void addFish(Fish fish)
    {
        if (fish != null)
        {
            caughtFish.add(fish);
        }
    }

    public List<Fish> getCaughtFish()
    {
        return caughtFish;
    }
}
