import javafx.application.Application;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.text.Font;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.paint.Color;

/**
* Purpose: Creates the graphics for the buttons toss 2 dice, lock it in, done and the values 1-9 as well as assinging the action for each button. It also has labels that present the scoring, who is playing and what round they are on.
* @author L.Chiu
* @date Dec 6, 2026
*/
public class Main extends Application {
    Button[] buttons= new Button[9];
    Tile[] tiles = new Tile[9];
    Die meep = new Die();
    int playerOne = 0;
    int playerTwo = 0;
    int rounds = 1;
    int counterSign = 0;

    public static void main(String[] args) {
        launch();
    }

/**
*Purpose: Creates the graphics for the buttons and labels as well as assigning what happens when each button is pressed.
* @param stage
*/
    @Override
    public void start(Stage stage) {
        Font bigFont = Font.font("Comic Sans", 28);
        Font smallerFont = Font.font("Comic Sans", 20);  
        Font smallestFont = Font.font("Comic Sans", 16);  

        Label rolled = new Label(); 
        rolled.setTextFill(Color.WHITE);

        Label counterOne = new Label("Player 1 Score: 0"); 
        counterOne.setFont(smallestFont);
        counterOne.setTextFill(Color.PALEGREEN);

        Label counterTwo = new Label("Player 2 Score: 0"); 
        counterTwo.setFont(smallestFont);
        counterTwo.setTextFill(Color.PALEGREEN);

        Label thePlayer = new Label("Player 1  Round 1"); 
        thePlayer.setFont(smallerFont);
        thePlayer.setTextFill(Color.WHITE);

        VBox screen = new VBox(20);
        screen.setStyle("-fx-background-color:#3A4726");

        screen.setAlignment(Pos.CENTER);
        Label title = new Label("Shut the box");
        title.setTextFill(Color.WHITE);
        title.setFont(bigFont);

        Button tossDice = new Button("Toss 2 Dice");
        tossDice.setStyle("-fx-background-color:#FCFAF6");

        Button lockIn = new Button ("Lock it in");
        lockIn.setStyle("-fx-background-color:#FCFAF6");

        Button done = new Button ("Done");
        done.setStyle("-fx-background-color:#FCFAF6");

        HBox functions = new HBox();
        functions.setAlignment(Pos.CENTER);
        functions.getChildren().addAll(tossDice, lockIn, done);

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        

        for(int i=0; i<buttons.length; i++){
            buttons[i] = new Button(String.valueOf(i+1));
            buttons[i].setStyle("-fx-background-color:#FCFAF6");
            tiles[i] = new Tile();
    
            int index=i;
            buttons[index].setOnAction(e->{
                if( tiles[index].getStatus() == false){
                    buttons[index].setStyle("-fx-background-color:#9AA38A");
                    tiles[index].chosen();
            }

                else if (tiles[index].getStatus() == true){
                    buttons[index].setStyle("-fx-background-color:#F7F0E7");
                    tiles[index].deselected();
            }
            });
          buttonBox.getChildren().add(buttons[i]);
        }



        tossDice.setOnAction(e->{
            rolled.setFont(smallerFont);
            if(meep.getDice()!=0){
                Alert changeDice = new Alert(AlertType.INFORMATION);
                changeDice.setTitle("Alert");
                changeDice.setHeaderText(null);
                changeDice.setContentText("Please input values before rerolling:)");
                changeDice.showAndWait();
            }


            else if(buttons[6].isDisabled() && buttons[7].isDisabled() && buttons[8].isDisabled()){
                tossDice.setText("Toss A Die");
                if (counterSign == 0){
                    counterSign++;
                    Alert changeDice = new Alert(AlertType.INFORMATION);
                    changeDice.setTitle("New Information!!!");
                    changeDice.setHeaderText(null);
                    changeDice.setContentText("You are now rolling one die");
                    changeDice.showAndWait();
                }
                rolled.setText("You rolled: " + meep.rollDiceOne());
            }

            else{
                tossDice.setText("Toss 2 Dice");
                rolled.setText("You rolled: " + meep.rollDiceTwo());
            }

        });

        

        lockIn.setOnAction(e->{
            int addition = 0;
            for(int p=0; p<buttons.length ; p++){
                if(tiles[p].getStatus() == true && !buttons[p].isDisabled()){
                    addition += p + 1;
                }
            }

            if (addition == meep.getDice() && meep.getDice()!=0){
            for(int q=0; q<buttons.length ; q++){
                int indexB = q;
                if(tiles[indexB].getStatus() == true){
                    buttons[indexB].setDisable(true);
                    tiles[q].deselected();
                    meep.reset();
                }

            }
            }

            else{
                Alert notAddAlert = new Alert(AlertType.INFORMATION);
                notAddAlert.setTitle("Error");
                notAddAlert.setHeaderText(null);
                notAddAlert.setContentText("It does not add up");
                notAddAlert.showAndWait();
            }
        });

        done.setOnAction(e->{
            counterSign = 0;
            if(rounds/10==1 || rounds/9==1 || rounds/8 ==1|| rounds/7 ==1|| rounds/6 ==1){ 
            for(int p=0; p<buttons.length ; p++){
                if(!buttons[p].isDisabled()){
                    playerTwo += p+1;
                }
            }
            }
            else{
                for(int p=0; p<buttons.length ; p++){
                if(!buttons[p].isDisabled()){
                    playerOne += p+1;
                }
            }
            }

            for(int p=0; p<buttons.length ; p++){
                buttons[p].setStyle("-fx-background-color:#F7F0E7");
                buttons[p].setDisable(false);
                tiles[p].deselected();
            
        }
        meep.reset();
        counterOne.setText("Player 1 Score: " + playerOne);
        counterTwo.setText("Player 2 Score: " + playerTwo);
        rounds++;
        if(rounds>=1 && rounds<=5){
            thePlayer.setText("Player 1  Round " + rounds);
        }

        else if(rounds>=6 && rounds<=10){
            thePlayer.setText("Player 2  Round "+(rounds-5));
        }

        else{
            Alert winner = new Alert(AlertType.INFORMATION);
            winner.setHeaderText(null);
            if(playerOne>playerTwo){
                winner.setContentText("The Winner is Player 2!!!");
            }
            else if(playerOne<playerTwo) {
                winner.setContentText("The Winner is Player 1!!!");
            }
            else{
                winner.setContentText("Its a tie");
            }
            winner.showAndWait();
        }
        });
        
        screen.getChildren().addAll(title,counterOne, counterTwo, thePlayer, buttonBox,rolled,functions);

        Scene scene = new Scene(screen, 640, 480);
        stage.setScene(scene);
        stage.show();
    }
}