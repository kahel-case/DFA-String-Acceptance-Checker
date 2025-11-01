package sys.main;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.ResourceBundle;

public class Controller implements Initializable {
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    @FXML private Button button_checkInput;
    @FXML private TextField textField_input;
    @FXML private Label label_acceptReject;

    @FXML
    protected void checkInput() {
        button_checkInput.setDisable(true);

        if (!validateInput()) {
            label_acceptReject.setText("INVALID");
            label_acceptReject.setTextFill(Color.RED);
            button_checkInput.setDisable(false);
            return;
        }

        if (stateMachine().equals(finalState)) {
            label_acceptReject.setText("ACCEPTED");
            label_acceptReject.setTextFill(Color.GREEN);
        } else {
            label_acceptReject.setText("REJECTED");
            label_acceptReject.setTextFill(Color.RED);
        }

        button_checkInput.setDisable(false);
    }

    private boolean validateInput() {
        String input = textField_input.getText();
        int stringLength = textField_input.getLength();
        boolean bool = !input.isBlank() && !input.isEmpty();

        for (int i = 0; i < stringLength; i++) {
            String c = String.valueOf(input.charAt(i));
            if (!(c.equals("0") || c.equals("1"))) {
                bool = false;
                break;
            }
        }
        return bool;
    }

    private enum State {
        A, AB, AC
    }

    private final State startState = State.A;
    private final State finalState = State.AC;

    private State stateMachine() {
        State currentState = startState;

        String input = textField_input.getText();
        int stringLength = textField_input.getLength();

        for (int i = 0; i < stringLength; i++) {
            String c = String.valueOf(input.charAt(i));
            currentState = changeState(currentState, c);
        }

        return currentState;
    }

    private State changeState(State currentState, String input) {
        int row = currentState.ordinal();

        State[][] stateMatrix = {
            {State.AB, State.A},
            {State.AB, State.AC},
            {State.AB, State.A},
        };

        return stateMatrix[row][Integer.parseInt(input)];
    }
}