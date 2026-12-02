package project.jace;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FishPool 
{
    Random r = new Random();

    private Fish[] fishList = 
    {
        new Fish("Catfish", 30, "Common", "/images/catfish.png"),
        new Fish("Bluegill", 15, "Common", "/images/bluegill.png"),
        new Fish("Salmon", 60, "Common", "/images/salmon.png"),
        new Fish("Rainbow Trout", 30, "Uncommon", "/images/trout.png"),
        new Fish("Gar", 100, "Uncommon", "/images/gar.png"),
        new Fish("Red Herring", 20, "Rare", "/images/redHerring.png"),
        new Fish("Strugeon", 200, "Rare", "/images/sturgeon.png"),
        new Fish("Legendary Catfish", 1000, "Legendary", "/images/catfish.png"),
        new Fish("Old Boot", 10, "Junk", "/images/oldBoot.png"),
        new Fish("Rusty Can", 10, "Junk", "/images/rustyCan.png"),
    };

    private int fishWeightRandomize(int weight)
    {
        return r.nextInt(weight*2 - weight) + weight;
    }

    public Fish rollRandomFishRarity()
    {
        int roll = r.nextInt(100);
        String chosenRarity;

        if (roll < 40) chosenRarity = "Common";
        else if (roll < 65) chosenRarity = "Uncommon";
        else if (roll < 97) chosenRarity = "Rare";
        else chosenRarity = "Legendary";

        return getRandomFishOfRarity(chosenRarity);
    }

    public Fish getRandomFishOfRarity(String rarity)
    {
        List<Fish> filteredFishList = new ArrayList<>();
        
        for (Fish fih : fishList) 
        {
            if (fih.getRarity().equals(rarity))
            {
                filteredFishList.add(fih);
            }
        }
        
        Fish selectedFish = filteredFishList.get(r.nextInt(filteredFishList.size()));
        return new Fish(selectedFish.getName(), fishWeightRandomize(selectedFish.getWeight()), selectedFish.getRarity(), selectedFish.getImagePath());
    }
}
