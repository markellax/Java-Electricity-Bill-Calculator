import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Button;
import javafx.scene.Scene;

public class billcounter extends Application{
    @Override
    public void start(Stage stage) {
        //vertical layout
        VBox vertlayout = new VBox(25);

        //application title
        Label title = new Label("Electricity Bill Calculator");
        vertlayout.getChildren().add(title);
        title.getStyleClass().add("title");

        //kwh input field
        TextField textfieldkwh = new TextField();
        textfieldkwh.setPromptText("Please enter the number of kWh consumed");
        vertlayout.getChildren().add(textfieldkwh);

        //customer type label 
        Label customertypelebel = new Label("Please select customer type:");
        vertlayout.getChildren().add(customertypelebel);

        //customer type dropdown
        ComboBox<String> customertype = new ComboBox<>();
        customertype.getItems().add("Residential");
        customertype.getItems().add("Business");
        vertlayout.getChildren().add(customertype);

        //calculate button
        Button calculatebutton = new Button("CALCULATE");
        vertlayout.getChildren().add(calculatebutton);

        Label resultlabel = new Label("");
        vertlayout.getChildren().add(resultlabel);

        Label resultfeelabel = new Label("");
        vertlayout.getChildren().add(resultfeelabel);

        //when button clicked get values
        calculatebutton.setOnAction(event -> {
        //get textfieldkwh and convert into int
        int kwh;
        try {
            kwh = Integer.parseInt(textfieldkwh.getText());
            }
        //if textfieldkwh is wrong
        catch (NumberFormatException e) {
            resultlabel.setText("Please enter a valid number!");
            resultfeelabel.setText("");
            return;
        }
        //get dropdown customertype value
        String type = customertype.getValue();
        //pricing rates
        double class1 = 0.10;
        double class2 = 0.12;
        double class3 = 0.15;
        //fixed charges
        int residential = 5;
        int business = 12;

        if (kwh>0){
            //check customer type
            if (type != null){
                //first pricing tier
                    if (kwh <= 250) {
                        double class1bill = kwh * class1;
                        double total1bill = class1bill;
                        resultlabel.setText("Your bill without fixed charges is: " + total1bill + "€");//display bill before fixed charge
                    //add fixed charge
                    if (type.equals("Residential")){
                        double final11bill = total1bill  + residential;
                        resultfeelabel.setText("Your bill is including residential fee: " + final11bill + "€");//display bill with residential charge
                    }
                    else{
                        double final12bill = total1bill  + business;
                        resultfeelabel.setText("Your bill is including business fee: " + final12bill + "€");//display bill with business charge
                        }
                    } 
                    //second pricing tier
                    else if (kwh <= 500) {
                        double class1bill = 250 * class1;
                        double class2bill = (kwh - 250) * class2;
                        double total2bill = class2bill + class1bill;
                        resultlabel.setText("Your bill without fixed charges is: " + total2bill + "€");//display bill before fixed charge
                        //add fixed charge
                    if (type.equals("Residential")){
                        double final21bill = total2bill  + residential;
                        resultfeelabel.setText("Your bill is including residential fee: " + final21bill + "€");//display bill with residential charge
                    }
                    else{
                        double final22bill = total2bill  + business;
                        resultfeelabel.setText("Your bill is including business fee: " + final22bill + "€");//display bill with business charge
                        }
                    } 
                    //third pricing tier
                    else {
                        double class1bill = 250 * class1;
                        double class2bill = 250 * class2;
                        double class3bill = (kwh - 500) * class3;
                        double total3bill = class3bill + class2bill + class1bill;
                        resultlabel.setText("Your bill without fixed charges is: " + total3bill + "€");//display bill before fixed charge
                    //add fixed charge
                    if (type.equals("Residential")){
                        double final31bill = total3bill  + residential;
                        resultfeelabel.setText("Your bill is including residential fee: " + final31bill + "€");//display bill with residential charge
                    }
                    else{
                        double final32bill = total3bill  + business;
                        resultfeelabel.setText("Your bill is including business fee: " + final32bill + "€");//display bill with business charge
                        }
                    }
                }
            else{
                resultlabel.setText("Please enter a valid customer type!");
                return;
                }
            }
        //invalid consumption value
        else{
            resultlabel.setText("Please enter a positive number!");
            return;
        }
});

        //set window title
        stage.setTitle("Electricity Bill Calculator");

        //create scene with the layout
        Scene scene = new Scene(vertlayout, 400, 500);

        //connect css 
        scene.getStylesheets().add(
        getClass().getResource("/css/style.css").toExternalForm()
        );

        //set scene to window
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
