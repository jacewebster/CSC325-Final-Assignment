package project.jace;

import java.nio.file.Path;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class App extends Application 
{
    private static Scene scene;
    private VBox inventoryElements;
    private VBox inventoryBox;
    private VBox statsBox;
    private Timeline biteTimeline;
    private Timeline missedBiteTimeline;
    private ImageView playerView;
    private Label biteLabel;
    private HBox caughtFishBox;
    private HBox keepOrGambleBox;
    private BorderPane root;
    private Button keepButton = new Button("Keep");
    private Button gambleButton = new Button("Gamble");
    private Label timesCastLabel;
    private Label fishCaughtLabel;
    private Label wonGamblesLabel;
    private Button fishingButton;

    private GameManager game = new GameManager();
    private SaveLoad storage = new SaveLoad(Path.of("game-save.txt"));
    private Fish caughtFish;

    @Override
    public void start(Stage stage)
    {
        root = new BorderPane();

        settingsBar();

        //player
        Image playerIdle = new Image(getClass().getResourceAsStream("/images/player1.png"));
        Image playerCast = new Image(getClass().getResourceAsStream("/images/player2.png"));
        playerView = new ImageView(playerIdle);
        playerView.setScaleX(2);
        playerView.setScaleY(2);

        VBox gameBox = new VBox(25);
        gameBox.setAlignment(Pos.CENTER);

        biteLabel = new Label("Bite!");
        biteLabel.setVisible(false);

        fishingButton = new Button("Cast Rod");
        fishingButton.setOnAction(e -> 
        {
            if (fishingButton.getText().equals("Cast Rod"))
            {
                game.getFishingManager().castRod();
                game.getStatsManager().addCast();
                updateStats();
                playerView.setImage(playerCast);
                fishingButton.setText("Reel In");
                startRandomFishBiteTime();
            }
            else if (fishingButton.getText().equals("Reel In"))
            {
                caughtFish = game.getFishingManager().reelRod();
                playerView.setImage(playerIdle);
                fishingButton.setText("Cast Rod");
                cancelBiteTime();
                biteLabel.setVisible(false);
                updateCaughtFishBox(caughtFish);
            }
        });

        //caught Fish HBox
        caughtFishBox = new HBox(5);
        caughtFishBox.setMinHeight(40);
        caughtFishBox.setPrefHeight(40);
        caughtFishBox.setAlignment(Pos.CENTER);

        keepOrGambleBox = new HBox(5);
        keepOrGambleBox.setMinHeight(40);
        keepOrGambleBox.setPrefHeight(40);
        keepOrGambleBox.setAlignment(Pos.CENTER);

        gameBox.getChildren().addAll(playerView, biteLabel, fishingButton, caughtFishBox, keepOrGambleBox);
        root.setCenter(gameBox);

        inventoryWindow();

        statsWindow();

        scene = new Scene(root, 1080, 600, Color.BLUE);
        stage.setTitle("Hook Line & Wager");
        stage.setScene(scene);
        stage.show();
    }

    private void settingsBar()
    {
        //file tab
        Menu fileMenu = new Menu("File");

        MenuItem saveItem = new MenuItem("Save");
        saveItem.setOnAction(e -> {
            saveGame();
        });
        MenuItem loadItem = new MenuItem("Load");
        loadItem.setOnAction(e -> {
            loadGame();
        });

        fileMenu.getItems().addAll(saveItem, loadItem);

        //view tab
        Menu viewMenu = new Menu("View");

        CheckMenuItem showInventory = new CheckMenuItem("Show Inventory");
        showInventory.setSelected(true);
        showInventory.setOnAction(e -> {
            inventoryBox.setVisible(showInventory.isSelected());
        });
        CheckMenuItem showStats = new CheckMenuItem("Show Stats");
        showStats.setSelected(true);
        showStats.setOnAction(e -> {
            statsBox.setVisible(showStats.isSelected());
        });

        viewMenu.getItems().addAll(showInventory, showStats);

        MenuBar menu = new MenuBar(fileMenu, viewMenu);
        root.setTop(menu);
    }

    private void inventoryWindow()
    {
        inventoryBox = new VBox(10);
        inventoryBox.setPrefWidth(300);

        //inventory label
        Label inventoryLabel = new Label("Inventory");
        inventoryLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        inventoryLabel.setMaxWidth(Double.MAX_VALUE);
        inventoryLabel.setAlignment(Pos.CENTER);

        //inventory elements
        inventoryElements = new VBox(5);
        inventoryElements.setAlignment(Pos.TOP_CENTER);
        updateInventory(inventoryElements);

        //inventory scroll pane
        ScrollPane inventoryScroll = new ScrollPane(inventoryElements);
        inventoryScroll.setFitToWidth(true);
        inventoryScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        VBox.setVgrow(inventoryScroll, Priority.ALWAYS);

        inventoryBox.getChildren().addAll(inventoryLabel, inventoryScroll);
        BorderPane.setMargin(inventoryBox, new Insets(16, 0, 16, 16));
        root.setLeft(inventoryBox);
    }

    private void statsWindow()
    {
        statsBox = new VBox(10);
        statsBox.setPrefWidth(300);

        //stats title label
        Label statsLabel = new Label("Game Stats");
        statsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        statsLabel.setMaxWidth(Double.MAX_VALUE);
        statsLabel.setAlignment(Pos.CENTER);

        //times cast rod
        timesCastLabel = new Label("Fishing Rod Casts: 0");

        //fish caught
        fishCaughtLabel = new Label("Fish Caught: 0");

        //fish gambled
        wonGamblesLabel = new Label("Gambles Won: 0");

        updateStats();

        statsBox.getChildren().addAll(statsLabel, timesCastLabel, fishCaughtLabel, wonGamblesLabel);
        BorderPane.setMargin(statsBox, new Insets(16, 0, 16, 16));
        root.setRight(statsBox);
    }

    private void updateStats()
    {
        StatsManager stats = game.getStatsManager();

        timesCastLabel.setText("Fishing Rod Casts: " + stats.getCasts());
        fishCaughtLabel.setText("Fish Caught: " + stats.getFishCaught());
        wonGamblesLabel.setText("Gambles Won: " + stats.getGamblesWon());
    }

    private void saveGame()
    {
        Task<Void> saveTask = new Task()
        {
            @Override 
            protected Void call() throws Exception
            {
                storage.save(game);
                return null;
            }
        };

        saveTask.setOnSucceeded(e -> {
            showMessage(Alert.AlertType.INFORMATION, "Saved game", "Progress saved.");
        });

        saveTask.setOnFailed(e -> {
            showMessage(Alert.AlertType.ERROR, "Save failed", saveTask.getException().getMessage());
        });

        new Thread(saveTask).start();
    }

    private void loadGame() 
    {
        Task<Void> loadTask = new Task<>()
        {
            @Override
            protected Void call() throws Exception
            {
                storage.loadInto(game);
                return null;
            }
        };

        loadTask.setOnSucceeded(e -> {
            updateInventory(inventoryElements);
            updateStats();
            showMessage(Alert.AlertType.INFORMATION, "Loaded game", "Progress loaded.");
        });

        loadTask.setOnFailed(e -> {
            showMessage(Alert.AlertType.ERROR, "Load failed", loadTask.getException().getMessage());
        });

        new Thread(loadTask).start();
    }

    private void showMessage(Alert.AlertType type, String title, String message) 
    {
        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    private void updateInventory(VBox fishInInventory)
    {
        fishInInventory.getChildren().clear();

        for (Fish fish : game.getInventory().getCaughtFish()) 
        {
            HBox createdFishBox = new HBox(5);
            createdFishBox.setAlignment(Pos.TOP_LEFT);

            Image fishImage = new Image(getClass().getResourceAsStream(fish.getImagePath()));
            ImageView fishImageView = new ImageView(fishImage);
            Label fishInfo = new Label(fish.fishDetails());
            
            createdFishBox.getChildren().addAll(fishImageView, fishInfo);
            fishInInventory.getChildren().add(createdFishBox);
        }
    }

    private void startRandomFishBiteTime()
    {
        double randomDelay = 1.0 + Math.random() * 4.0;

        missedBiteTimeline = new Timeline(new KeyFrame(Duration.seconds(randomDelay/2), e -> {
                biteLabel.setVisible(false);
                game.getFishingManager().setIsFishCaught(false);
            })
        );

        biteTimeline = new Timeline(new KeyFrame(Duration.seconds(randomDelay), e -> {
                biteLabel.setVisible(true);
                game.getFishingManager().bite();
                missedBiteTimeline.setCycleCount(1);
                missedBiteTimeline.play();
            })
        );

        biteTimeline.setCycleCount(1);
        biteTimeline.play();
    }

    private void cancelBiteTime()
    {
        if (biteTimeline != null)
        {
            biteTimeline.stop();
            missedBiteTimeline.stop();
        }
    }

    private void updateCaughtFishBox(Fish fish)
    {
        this.caughtFish = fish;

        Image fishImage = new Image(getClass().getResourceAsStream(caughtFish.getImagePath()));
        ImageView fishImageView = new ImageView(fishImage);
        Label fishInfo = new Label(caughtFish.fishDetails());
        caughtFishBox.getChildren().setAll(fishImageView, fishInfo);
        caughtFishBox.setVisible(true);
        keepOrGambleBox.setVisible(true);
        fishingButton.setDisable(true);

        keepButton.setOnAction(e -> 
        {
            game.getInventory().addFish(caughtFish);
            game.getStatsManager().addFishCaught();
            updateStats();
            updateInventory(inventoryElements);
            caughtFishBox.setVisible(false);
            keepOrGambleBox.setVisible(false);
            fishingButton.setDisable(false);
        });

        gambleButton.setOnAction(e ->
        {
            caughtFish = game.getGamblingManager().gambleCatch(caughtFish);

            if (caughtFish.getRarity().equals("Junk"))
            {
                game.getInventory().addFish(caughtFish);
                updateStats();
                updateInventory(inventoryElements);
                caughtFishBox.setVisible(false);
                keepOrGambleBox.setVisible(false);
                fishingButton.setDisable(false);
                return;
            }

            updateCaughtFishBox(caughtFish);
        });

        keepOrGambleBox.getChildren().setAll(keepButton, gambleButton);
    }

    public static void main(String[] args) 
    {
        launch();
    }
}