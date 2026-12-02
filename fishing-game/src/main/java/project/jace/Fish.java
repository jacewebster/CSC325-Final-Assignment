package project.jace;

public class Fish 
{
    private String name;
    private int weight;
    private String rarity;
    private String imagePath;

    public Fish(String name, int weight, String rarity, String imagePath)
    {
        this.name = name;
        this.weight = weight;
        this.rarity = rarity;
        this.imagePath = imagePath;
    }

    public String fishDetails()
    {
        return name + " [" + weight + " oz] <" + rarity + ">";
    }

    @Override 
    public String toString()
    {
        return name + "," + weight + "," + rarity + "," + imagePath;
    }

    public String getRarity()
    {
        return rarity;
    }

    public String getName()
    {
        return name;
    }

    public int getWeight()
    {
        return weight;
    }

    public String getImagePath()
    {
        return imagePath;
    }

    public static Fish fishSaveString(String data) //for save/load in a txt file
    {
        String[] section = data.split(",");
        
        String n = section[0].trim();
        int w = Integer.parseInt(section[1].trim());
        String r = section[2].trim();
        String i = section[3].trim();
        return new Fish(n, w, r, i);
    }
}
