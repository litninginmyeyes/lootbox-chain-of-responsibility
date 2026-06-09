package org.example.burda;

import javafx.animation.RotateTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.ResourceBundle;

public class GameController implements Initializable {

    @FXML
    private Label coinsLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private ImageView wheelView;

    RotateTransition spinAnimation = new RotateTransition();


    private Player player = new Player("Игрок", 5);

    ActionChain action;

    @Override
    public void initialize(URL location, ResourceBundle resources){
        updateCoinsLabel();
        spinAnimation.setNode(wheelView);
        spinAnimation.setDuration(javafx.util.Duration.millis(1500));
        spinAnimation.setByAngle(720);
        spinAnimation.setOnFinished(event -> {
            Platform.runLater(() -> {
                action = new ActionChain();
                int result = action.spin();
                handleResult(result);
            });
        });
    }

    @FXML
    public void onSpin(){
        if (!player.pay(1)){
            statusLabel.setText("Недостаточно средств");
            return;
        }
        updateCoinsLabel();
        statusLabel.setText("Колесо крутится...");
        spinAnimation.play();
    }

    @FXML
    public void onAddCoin(){
        player.addCoins(1);
        updateCoinsLabel();
    }

    private void updateCoinsLabel(){
        coinsLabel.setText("Монеты: " + player.getCoins());
    }

    private void handleResult(int result){
        if (result == Handler.QUIT){
            Platform.exit();
        }
        else if (result < 0){
            statusLabel.setText("Проигрыш");
            updateCoinsLabel();
        }
        else if (result > 0){
            player.addCoins(result);
            statusLabel.setText("Выигрыш: " + result);
            updateCoinsLabel();
        }
        else{
            statusLabel.setText("Пустой розыгрыш");
            updateCoinsLabel();
        }
    }
}