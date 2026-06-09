package org.example.burda;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class LossHandler extends Handler{

    LossHandler(Handler processor){
        super(processor);
    }

    @Override
    public int process(int request){
        if (request != Handler.LOSS){
            return super.process(request);
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Вы проиграли!");

        alert.setHeaderText("Монетка потеряна, но всегда можно отыграться!");



        ButtonType replay = new ButtonType("Продолжить играть", ButtonBar.ButtonData.YES);

        ButtonType vacation = new ButtonType("Отдохнуть", ButtonBar.ButtonData.NO);

        alert.getButtonTypes().clear();

        alert.getButtonTypes().addAll(replay, vacation);

        Optional<ButtonType> option = alert.showAndWait();



        if (option.get().getButtonData() == ButtonBar.ButtonData.YES)

            return -1;

        else

            return QUIT;
    }
}
