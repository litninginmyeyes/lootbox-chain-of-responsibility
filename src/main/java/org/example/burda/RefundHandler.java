package org.example.burda;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class RefundHandler extends Handler{

    RefundHandler(Handler processor){
        super(processor);
    }

    @Override
    public int process(int request){
        if (request != Handler.REFUND){
            return super.process(request);
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Не проиграли!");
        alert.setHeaderText(" Не проиграли!");
        ButtonType ok = new ButtonType("Ок");
        alert.getButtonTypes().clear();
        alert.getButtonTypes().addAll(ok);
        Optional<ButtonType> option = alert.showAndWait();

        return 1;
    }
}
