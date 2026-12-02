package project.jace;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SaveLoad
{
    private Path savePath;

    public SaveLoad(Path savePath) 
    {
        this.savePath = savePath;
    }

    public Path getSavePath() 
    {
        return savePath;
    }

    public void save(GameManager game) throws IOException 
    {
        List<String> lines = new ArrayList<>();

        //save stats
        StatsManager stats = game.getStatsManager();
        lines.add("casts=" + stats.getCasts());
        lines.add("fishCaught=" + stats.getFishCaught());   
        lines.add("gamblesWon=" + stats.getGamblesWon());

        //save fish
        for (Fish fish : game.getInventory().getCaughtFish())
        {
            lines.add("fish=" + fish.toString());
        }

        Path parent = savePath.toAbsolutePath().getParent();

        if (parent != null) 
        {
            Files.createDirectories(parent);
        }

        Files.write(this.savePath, lines);
    }

    public void loadInto(GameManager game) throws IOException 
    {
        // if the file doesn't exist, throw an exception
        if (!Files.exists(savePath)) 
        {
            throw new IOException("No save file found at " + savePath.toAbsolutePath());
        }

        Inventory loadedInventory = new Inventory();
        StatsManager loadedStats = new StatsManager();

        for (String line : Files.readAllLines(savePath)) 
        {
            String[] parts = line.split("=", 2);

            // if we had an invalid save
            if (parts.length != 2) 
            {
                continue;
            }

            String key = parts[0].trim();
            String value = parts[1].trim();

            switch (key)
            {
                case "fish":
                    loadedInventory.addFish(Fish.fishSaveString(value));
                    break;
                case "casts":
                    loadedStats.setCasts(Integer.parseInt(value));
                    break;
                case "fishCaught":
                    loadedStats.setFishCaught(Integer.parseInt(value));
                    break;
                case "gamblesWon":
                    loadedStats.setGamblesWon(Integer.parseInt(value));
                    break;
            }
        }
        
        game.setInventory(loadedInventory);
        game.setStats(loadedStats);
    }
}
