package org.example.burda;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class JackpotHandler extends Handler{

    JackpotHandler(Handler processor){
        super(processor);
    }

    @Override
    public int process(int request){
        if (request != Handler.JACKPOT){
            return super.process(request);
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Вы везунчик!");
        alert.setHeaderText(" Джекпот ваш!");
        ButtonType ok = new ButtonType("Ок");
        alert.getButtonTypes().clear();
        alert.getButtonTypes().addAll(ok);
        Optional<ButtonType> option = alert.showAndWait();

        return 5;
    }
}
