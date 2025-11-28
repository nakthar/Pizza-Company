import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.WritableImage;
import javafx.stage.FileChooser;
import javax.imageio.ImageIO;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;

//This is the class HW4
public class HW4 extends Application {
    Scene scene;  //The main container for all visual content
    VBox root;  //The vertical layout of the entire scene
    HBox hbox;  //The horizontal layout within the VBox: menu -> image
    VBox choice;  //Another vertical layout with in the HBox; contains the menu (choices)

    ArrayList<ImageView> imgV;  //An Arraylist containing all the displayed images
    StackPane layerImg;  //An StackPane for layering the images on top of each other

    Label titleApp;  //Contains title for the pizza app

    Label lblSize;  //A label to indicate the options for pizza size
    RadioButton small, medium, large;  //RadioButtons for each available pizza size
    RadioButton sizeSelected;  //Saves the currently selected size option
    ToggleGroup tgSize;  //Ensures only one option can be selected at a time
    HBox HBSize;  //Displays the RadiaButton in a horizontal layout

    Label lblCrust;  //A label to indicate the options for pizza crust
    RadioButton CSDeepDish, NYThinCrust;  //RadioButtons for each available crust type
    RadioButton crustSelected;  //Saves the currently selected crust option
    ToggleGroup tgCrust;  //Ensures only one crust can be selected at a time
    HBox HBCrust; //Displays the RadioButon in a horizontal layout

    Label lblSauce;  //A label to indicate the options for pizza sauce
    ToggleButton marinara, BBQ, alfredo, chipotle;  //A ToggleButton for each of the sauce options
    ToggleButton sauceSelected; //Saves the currently selected sauce
    ToggleGroup tgSauce; //Ensure only one sauce can be selected at a time
    HBox HBSauce;  //Displays the ToggleButton in a horizontal layout

    Label lblCheese;  //A label to indicate the options for cheese level
    ComboBox<String> CBCheese; //A ComboBox for reach choosing the cheese level
    String cheeseSelected;  //Saves the selected cheese option
    HBox HBCheese;  //Displays the label and ComboBox in a horizontal layout

    Label lblTopping; //A label to indicate the available options for pizza toppings
    CheckBox mushroom, onion, olive, pepper, tomato, jalapeno, ham, chicken, pepperoni;  //A CheckBox for each of the topping options
    VBox firstRow;  //Displays the first row topping options
    VBox secRow;  //Displays the second row topping options
    HBox HBTopping;  //Displays the first and second row in a horizontal layout
    List<CheckBox> toppingSelection; //A List which contains all the topping options

    CheckBox chkSeasoning;  //A CheckBox for seasonings (yes/no)
    Boolean seasonSelected;  //Saves the selected option for the seasoning

    Button submit, reset;  //A button for submitting the current user selection and a button for resetting the options back to the default
    HBox SRBox;  //Displays submit and reset button side by side

    //An object instance is created for the class Pizza
    //Calls the no args constructor: default pizza style
    Pizza pizza = new Pizza();  //Call

    //For creating a diving line among each of the pizza options
    Separator separator;

    //A label for informing the user of successful pizza delivery
    Label confirmationText;

    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage stage) throws Exception {
        root = new VBox();  //Initializing the VBox root
        hbox = new HBox();  //Initializing the HBox which goes within the root
        choice = new VBox(); //Initialing the VBox which goes in the HBox

        imgV = new ArrayList<>();  //Initializing the Arraylist containing the displayed image
        layerImg = new StackPane();  //Initializing the StackPane which layers the images

        titleApp = new Label("Build your own Pizza!");  //Initialing the app title
        titleApp.getStyleClass().add("title-app"); //Assigning a style class to the Node to apply CSS

        ShowMenu();  //Calls the function ShowMenu(), containing all the initialized labels and buttons for the pizza selection

        setButton(pizza);  //Tracks the currently selected buttons and saves them to .setSelected() or .setValue()

        sizeChange(pizza);  //Uses listener to track size selection and updates it to the size variable in the Pizza class
        crustChange(pizza);  //Uses listener to track crust selection and updates it to the crust variable in the Pizza class
        sauceChange(pizza);  //Uses listener to track sauce selection and updates it to the sauce variable in the Pizza class
        cheeseChange(pizza);  //Uses listener to track cheese selection and updates it to the cheese variable in the Pizza class
        toppingChange(pizza);  //Uses listener to track topping selection and updates it to the topping variable in the Pizza class
        seasoningChange(pizza);  //Uses listener to track seasoning selection and update it to the seasoning variable in
                                // the Pizza class

        loadImage(pizza); //Displays and updates the current pizza image based on the selected option and their image path

        //These are the children for the VBox choice
        //Contains all labels and their corresponding buttons or drop down
        choice.getChildren().addAll(
                //The label and buttons for the pizza added
                lblSize, HBSize,
                //A horizontal divider line is added
                makeSeparator(),
                //The label and buttons for the crust are added
                lblCrust, HBCrust,
                //A divider line
                new Separator(),
                //Label and sauce button added
                HBSauce,
                //Divider line
                new Separator(),
                //Label and drop down for cheese added
                HBCheese,
                //Divider line
                new Separator(),
                //Label and topping CheckBox added
                lblTopping, HBTopping,
                //Divider line
                new Separator(),
                //CheckBox for seasoning added
                chkSeasoning,
                //Divider line
                new Separator(),
                //Submit and reset button added
                SRBox,
                //Successful delivery/confirmation label added
                confirmationText
        );

        //The following event is to happen should the submit button be clicked
        submit.setOnAction(event -> {
            //A label with following text and img gets displayed
            confirmationText.setText("Order Ready! Your pizza has been delivered to: " + captureAndSaveDisplay(layerImg));
            confirmationText.setMaxWidth(650); //Sets the max width of the label to 650
            confirmationText.setWrapText(true); //Wraps the text to the next line
        });

        //The following event is to happen should the reset button be clicked
        reset.setOnAction(event -> {
            //Loops through the toppingSelection List
            for (CheckBox cb: toppingSelection){
                cb.setSelected(false); //And sets all the CheckBox to false (deselected)
            }

            pizza = new Pizza(); //Calls a new object instance of the class Pizza
            setButton(pizza); //Again, the setButton() is called to use the default variables from the Pizza instance to
                                //the corresponding choice to either .setSelected or .setValue
            loadImage(pizza); //Again, displays and update the image for the pizza selection

        });

        choice.setSpacing(10); //Creates a space among each of the children
        choice.setStyle("-fx-font-weight: bold"); //Bolds the text of the children
        choice.setAlignment(Pos.CENTER); //Aligns the children to the center

        hbox.getChildren().addAll(choice, layerImg); //The HBox choice and StackPane are added as children to the HBox
        hbox.setPadding(new Insets(50, 0, 0, 10)); //Apply padding to the top and left of the children

        root.getChildren().addAll(titleApp, hbox); //The title of the app and the HBox gets added as children to VBox root
        root.setAlignment(Pos.TOP_CENTER); //Aligns the children to the center

        scene = new Scene(root,1200,800); //Creates a new scene with root as main layout, sized 1200 by 800
        scene.getStylesheets().add("assets/stylesheets/styles.css");
        stage.setScene(scene); //Attaches the scene to the stage
        stage.setTitle("Pizza Store"); //Sets the stage title to Pizza Store
        stage.show(); //Displays the stage
    }
    //The following method provided by the instructor
    //method implementation
    public String captureAndSaveDisplay(StackPane pizzaLayers){
    // Adapted from: https://stackoverflow.com/questions/38028825/javafx-save-view-of-pane-to-image/38028893
        FileChooser fileChooser = new FileChooser();
        //Set extension filter
        fileChooser.getExtensionFilters().add(new
                FileChooser.ExtensionFilter("png files (*.png)", "*.png"));
        //Prompt user to select a file
        File file = fileChooser.showSaveDialog(null);
        if(file != null){
            try {
                //Set the capture area
                WritableImage writableImage = new
                        WritableImage((int)pizzaLayers.getWidth(),(int)pizzaLayers.getHeight());
                pizzaLayers.snapshot(null, writableImage);
                RenderedImage renderedImage =
                        SwingFXUtils.fromFXImage(writableImage, null);
                //Write the snapshot to the chosen file
                ImageIO.write(renderedImage, "png", file);
                return file.getAbsolutePath();
            } catch (IOException ex) { ex.printStackTrace(); }
        }
        return null;
    }

    //This is the function which creates the divider among the children in the VBox choice
    //Used AI to find out "how to create a horizontal line in Java FX"
    Separator makeSeparator(){
        separator = new Separator(); //Initializes the separator
        separator.setOrientation(Orientation.HORIZONTAL); //Creates a horizontal line
        separator.setPrefWidth(600); //Sets the width of the line to 600
        separator.setMaxWidth(Double.MAX_VALUE); //Allows the separator to expand upon the full width available

        return separator; //Returns the created separator to the caller
    }

    //This is the function where all the labels and buttons for selections get initialized
    public void ShowMenu() {
        lblSize = new Label("Choose your size"); //Initializes the size label to the following text
        small = new RadioButton("Small"); //Creates and initializes the small sized RadioButton
        medium = new RadioButton("Medium"); //Creates and initializes the medium-sized RadioButton
        large = new RadioButton("Large"); //Creates and initializes the large sized RadioButton
        tgSize = new ToggleGroup(); //Initializes the ToggleGroup
        tgSize.getToggles().addAll(small, medium, large); //Adds in the size buttons to the toggle group; enabling one
                                                            // selection only
        HBSize = new HBox(small, medium, large); //Displays the buttons in a horizontal row in the corresponding order
                                                // entered
        HBSize.setSpacing(10); //Creates a space of 10 between the buttons
        HBSize.setAlignment(Pos.CENTER); //Aligns the buttons to the center


        lblCrust = new Label("Choose your Crust"); //Initializes the crust label to the following text
        CSDeepDish = new RadioButton("Chicago Style Deep Dish"); //Creates and initializes a RadioButton to the
                                                                    // following text
        NYThinCrust = new RadioButton("New York Thin Crust"); //Creates and initializes a RadioButton to the
                                                                    // following text
        tgCrust = new ToggleGroup(); //Initializes the ToggleGroup
        tgCrust.getToggles().addAll(CSDeepDish, NYThinCrust); //Adds in the RadioButton to the ToggleGroup
        HBCrust = new HBox(CSDeepDish, NYThinCrust); //Displays the RadioButton in horizontal row
        HBCrust.setSpacing(10); //Sets a space of 10 between the RadioButton
        HBCrust.setAlignment(Pos.CENTER); //Aligns the RadioButton to the center

        lblSauce = new Label("Choose your Sauce"); //Initializes the sauce label to the following text
        marinara = new ToggleButton("Marinara"); //Creates and initializes a ToggleButton to the following text
        BBQ = new ToggleButton("Barbeque"); //Creates and initializes a ToggleButton to the following text
        alfredo = new ToggleButton("Alfredo"); //Creates and initializes a ToggleButton to the following text
        chipotle = new ToggleButton("Chipotle"); //Creates and initializes a ToggleButton to the following text
        tgSauce = new ToggleGroup(); //Initializes the ToggleGroup
        tgSauce.getToggles().addAll(marinara, BBQ, alfredo, chipotle); //Adds in the ToggleButton to the ToggleGroup
        HBSauce = new HBox(lblSauce, marinara, BBQ, alfredo, chipotle); //Displays the ToggleButtons in a horizontal row
        lblSauce.setPadding(new Insets(0, 10, 0, 0)); //Apply padding to the right of the label
        HBSauce.setAlignment(Pos.CENTER); //Aligns the buttons to the center

        lblCheese = new Label("Choose Cheese Level"); //Initializes the sauce label to the following text
        CBCheese = new ComboBox<>(); //Initializes the ComboBox
        CBCheese.getItems().addAll("None", "Normal", "Extra"); //Adds the following items to the ComboBox
        HBCheese = new HBox(lblCheese, CBCheese); //Displays the label and ComboBox side by side
        HBCheese.setSpacing(10); //Creates a space of 10 between the label and ComboBox
        HBCheese.setAlignment(Pos.CENTER); //Aligns the label and ComboBox to the center

        lblTopping = new Label("Choose your Toppings"); //Initializes the sauce label to the following
        mushroom = new CheckBox("Mushroom"); //Creates and initializes a CheckBox with the following text
        onion = new CheckBox("Onion"); //Creates and initializes a CheckBox with the following text
        olive = new CheckBox("Olive"); //Creates and initializes a CheckBox with the following text
        pepper = new CheckBox("Pepper"); //Creates and initializes a CheckBox with the following text
        tomato = new CheckBox("Tomato"); //Creates and initializes a CheckBox with the following text
        jalapeno = new CheckBox("Jalapeno"); //Creates and initializes a CheckBox with the following text
        ham = new CheckBox("Ham"); //Creates and initializes a CheckBox with the following text
        chicken = new CheckBox("Chicken"); //Creates and initializes a CheckBox with the following text
        pepperoni = new CheckBox("Pepperoni"); //Creates and initializes a CheckBox with the following text
        firstRow = new VBox(mushroom, onion, olive, pepper, tomato); //Initializes a VBox containing the CheckBox:
                                                                    // mushroom, onion, olive, pepper, tomato
        secRow = new VBox(jalapeno, ham, chicken, pepperoni, firstRow); //Initializes another VBox also containing the
                                                                        // rest of the CheckBox
        HBTopping = new HBox(firstRow, secRow); //Displays the two VBox side by side
        //Initializes an ArrayList containing all the CheckBoxes
        toppingSelection = Arrays.asList(mushroom, onion, olive, pepper, tomato, jalapeno, ham, chicken, pepperoni);
        HBTopping.setAlignment(Pos.CENTER); //Aligns the VBoxes containing the CheckBoxes to the center

        chkSeasoning = new CheckBox("Add Seasoning?"); //Creates and initializes a CheckBox with the following text

        submit = new Button("Submit Order"); //Creates and initializes the button to the following text
        reset = new Button("Reset Order"); //Creates and initializes the button to the following text
        SRBox = new HBox(submit, reset); //Initializes an HBox containing the submit and reset button
        SRBox.setSpacing(25); //Creates a spacing of 25 between the two button: submit and reset
        SRBox.setAlignment(Pos.CENTER); //Aligns the two button to the center
        reset.getStyleClass().add("reset-button"); //Assigning a style class to the Node to apply CSS

        confirmationText = new Label(); //Initializes the label confirming submission
    }

    //This function updates the Pizza object's size to reload the corresponding image
    public void sizeChange(Pizza pizza){
        //Attaches a listener to tgSize
        tgSize.selectedToggleProperty().addListener(new ChangeListener<Toggle>() {
            @Override
            public void changed(ObservableValue<? extends Toggle> observable, Toggle oldValue, Toggle newValue) {
                //Checks to see if a selection has been made
                if(newValue != null){
                    sizeSelected = (RadioButton) newValue; //Initializes sizeSelected to the newValue
                    pizza.setSize(sizeSelected.getText()); //Updates the Pizza object's size using the text of the
                                                            // selected RadioButton
                }
                loadImage(pizza); //Loads the pizza image to the updated size selection
            }
        });

    }

    //This function updates the Pizza object's crust to reload the corresponding image
    public void crustChange(Pizza pizza){
        //Attaches a listener to tgCrust
        tgCrust.selectedToggleProperty().addListener(new ChangeListener<Toggle>() {
            @Override
            public void changed(ObservableValue<? extends Toggle> observable, Toggle oldValue, Toggle newValue) {
                //Checks to see if a selection has been made
                if (newValue != null){
                    crustSelected = (RadioButton) newValue; //Initializes crustSelected to the newValue
                    pizza.setCrust(crustSelected.getText()); //Updates the Pizza object's crust using the text of the
                                                            //selected RadioButton
                }
                loadImage(pizza); //Loads the pizza image to the updated crust selection
            }
        });
    }

    //This function updates the Pizza object's sauce to reload the corresponding image
    public void sauceChange(Pizza pizza){
        //Attaches a listener to tgSauce
        tgSauce.selectedToggleProperty().addListener(new ChangeListener<Toggle>() {
            @Override
            public void changed(ObservableValue<? extends Toggle> observable, Toggle oldValue, Toggle newValue) {
                //Checks to see if a selection has been made
                if(newValue != null){
                    sauceSelected = (ToggleButton) newValue; //Initializes crustSelected to the newValue
                    pizza.setSauce(sauceSelected.getText()); //Updates the Pizza object's sauce using the text of the
                                                            //selected ToggleButton
                }
                //If a sauce gets deselected
                else {
                    pizza.setSauce("null"); //Updates the Pizza object's sauce to null
                }
                loadImage(pizza); //Removes the deselected image
            }
        });
    }

    //This function updates the Pizza object's cheese to reload the corresponding image
    public void cheeseChange(Pizza pizza){
        //Attaches a listener to tgCheese
        CBCheese.valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                //Checks to see if a selection has been made
                if (newValue != null){
                    cheeseSelected = newValue; //Initializes crustSelected to the newValue
                    //Checks to see if the selected option was Normal
                    if (cheeseSelected.equals("Normal")) {
                        pizza.setCheese("Normal"); //Updates the Pizza object's cheese to Normal
                    }
                    //Checks to see if the selected option was Extra
                    if (cheeseSelected.equals("Extra")){
                        pizza.setCheese("Extra"); //Updates the Pizza object's cheese to Extra
                    }
                    //Checks to see if the selected option was None
                    if (cheeseSelected.equals("None")){
                        pizza.setCheese("None"); //Updates the Pizza object's cheese to None
                    }
                }
                //Updates the pizza image based on the selected value
                loadImage(pizza);
            }
        });
    }

    //This function updates the Pizza object's topping to reload the corresponding image
    public void toppingChange(Pizza pizza){
        //loops through the ArrayList toppingSelection
        for (CheckBox cb: toppingSelection){
            //Attaches a listener to the current index
            cb.selectedProperty().addListener(new ChangeListener<Boolean>() {
                @Override
                public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
                    //Checks to see if a selection has been made
                    if (newValue != null) {
                        pizza.setToppings(cb.getText(), newValue); //Updates the Pizza object's topping based on the newValue
                    }
                    loadImage(pizza); //Updates pizza image based on the selected toppings
                }
            });
        }
    }

    //This function updates the Pizza object's seasoning to reload the corresponding image
    public void seasoningChange(Pizza pizza){
        //Attaches a listener to chkSeasoning
        chkSeasoning.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
                //Checks to see if a selection has been made
                if (newValue != null){
                    seasonSelected = newValue; //Initializes seasonSelected to the newValue
                    pizza.setSeasoning(seasonSelected); //Updates the Pizza object's seasoning based on newValue
                }
                loadImage(pizza); //Updates the corresponding image to the selected value
            }
        });
    }

    //This function sets the buttons to .getSelected or .setValue based on the Pizza object's getters
    public void setButton(Pizza pizza){
        //Uses Pizza object's size getter function for button selection
        switch(pizza.getSize()){
            case "Small": //Checks if the return getter is "Small"
                small.setSelected(true); //Sets the selected button for small true
                break; //Breaks out of switch
            case "Medium": //Checks if the return getter is "Medium"
                medium.setSelected(true); //Sets the selected button for medium true
                break; //Breaks out of switch
            case "Large": //Checks if the return getter is "Large"
                large.setSelected(true); //Sets the selected button for large true
                break; //Breaks out of switch
        }

        //Uses Pizza object's crust getter function for button selection
        switch(pizza.getCrust()){
            case "Chicago Style Deep Dish": //Checks if the return getter is the following text
                CSDeepDish.setSelected(true); //Sets the selected button for CSDeepDish true
                break; //Breaks out of switch
            case "New York Thin Crust": //Checks if the return getter is the following text
                NYThinCrust.setSelected(true); //Sets the selected button for NYThinCrust true
                break; //Breaks out of switch
        }

        //Uses Pizza object's sauce getter function for button selection
        switch(pizza.getSauce()){
            case "Marinara": //Checks if the return getter is the following text
                marinara.setSelected(true); //Sets the selected button for marinara true
                break; //Breaks out of switch
            case "Barbeque": //Checks if the return getter is the following text
                BBQ.setSelected(true); //Sets the selected button for BBQ true
                break; //Breaks out of switch
            case "Alfredo": //Checks if the return getter is the following text
                alfredo.setSelected(true); //Sets the selected button for alfredo true
                break; //Breaks out of switch
            case "Chipotle": //Checks if the return getter is the following text
                chipotle.setSelected(true); //Sets the selected button for chipotle true
                break; //Breaks out of switch
        }

        //Uses Pizza object's cheese getter function for button selection
        switch(pizza.getCheese()){
            case "None": //Checks if the return getter is the following text
                CBCheese.setValue("None");  //Sets the selected value for CBCheese to "None"
                break; //Breaks out of switch
            case "Normal": //Checks if the return getter is the following text
                CBCheese.setValue("Normal"); //Sets the selected value for CBCheese to "Normal"
                break; //Breaks out of switch
            case "Extra": //Checks if the return getter is the following text
                CBCheese.setValue("Extra"); //Sets the selected value for CBCheese to "Extra"
                break; //Breaks out of switch
        }

        //Loops through the Pizza object's topping ArrayList
        for (String s: pizza.getTopping()){
            //Ues each of the index of the ArrayList for button selection
            switch(s){
                case "Mushroom": //Checks if the return getter is the following text
                    mushroom.setSelected(true); //Sets the selected button for mushroom to true
                    break; //Breaks out of switch
                case "Onion": //Checks if the return getter is the following text
                    onion.setSelected(true); //Sets the selected button for onion to true
                    break; //Breaks out of switch
                case "Olive": //Checks if the return getter is the following text
                    olive.setSelected(true); //Sets the selected button for olive to true
                    break; //Breaks out of switch
                case "Pepper": //Checks if the return getter is the following text
                    pepper.setSelected(true); //Sets the selected button for pepper to true
                    break; //Breaks out of switch
                case "Tomato": //Checks if the return getter is the following text
                    tomato.setSelected(true); //Sets the selected button for tomato to true
                    break; //Breaks out of switch
                case "Jalapeno": //Checks if the return getter is the following text
                    jalapeno.setSelected(true); //Sets the selected button for jalapeño to true
                    break; //Breaks out of switch
                case "Ham": //Checks if the return getter is the following text
                    ham.setSelected(true); //Sets the selected button for ham to true
                    break; //Breaks out of switch
                case "Chicken": //Checks if the return getter is the following text
                    chicken.setSelected(true); //Sets the selected button for chicken to true
                    break; //Breaks out of switch
                case "Pepperoni": //Checks if the return getter is the following text
                    pepperoni.setSelected(true); //Sets the selected button for pepperoni to true
                    break; //Breaks out of switch
            }
        }

        //Checks to see if Pizza object's seasoning getter return true
        if (pizza.getSeasoning() == true){
            chkSeasoning.setSelected(true); //If yes, then sets the selected button for chkSeasoning true
        }
        //Checks to see if Pizza object's seasoning getter return to true
        if (pizza.getSeasoning() == false){
            chkSeasoning.setSelected(false); //If yes, then sets the selected button for chkSeasoning to false
        }
    }

    //This function was created to avoid repeating code
    //Helps resize image based on the selected size
    public void resizeImage(int size){
        //Loops through the ArrayList imgV
        for (ImageView iv: imgV){
            iv.setFitWidth(size); //Sets the width size to the passed in size
            iv.setFitHeight(size); //Sets the height size to the passed in size
            iv.setPreserveRatio(false); //Allows image to stretch to the assigned dimensions
        }
    }

    //This function assigns the image size to ImageView based on the Pizza object's size getter
    public void getStrSize(Pizza pizza){
        //Uses Pizza object's size getter as expression
        switch(pizza.getSize()){
            case "Small": //Checks to see if the getter returns a "Small"
                resizeImage(350); //Assigns the size 350 to the function resizeImage()
                break; //Breaks out of switch
            case "Medium": //Checks to see if the getter returns a "Medium"
                resizeImage(400); //Assigns the size 400 to the function resizeImage()
                break; //Breaks out of switch
            case "Large": //Checks to see if the getter returns a "Large"
                resizeImage(450); //Assigns the size 450 to the function resizeImage()
                break; //Breaks out of switch
        }
    }

    //This function updates and displays all the images to the screen
    void loadImage(Pizza pizza){
        imgV.clear(); //Clears previous saved images in the arrayList imgV
        layerImg.getChildren().clear(); //Clears previous images in teh StackPane

        imgV.add(new ImageView(pizza.getCrustPath())); //Using Pizza object, adds in the return image path from the function
        //Ensures that if the function getSaucePath() returns a null, then no image gets added
        if (pizza.getSaucePath() != null) {
            imgV.add(new ImageView(pizza.getSaucePath())); //Using Pizza object, adds in the return image path from the function
        }
        //Ensures that if the function getCheesePath() returns a null, then no image gets added
        if (pizza.getCheesePath() != null){
            imgV.add(new ImageView(pizza.getCheesePath())); //Using Pizza object, adds in the return image path from the function
        }
        //Ensures that if the function getToppingPath() returns a null, then no image gets added
        for (String s: pizza.getToppingPath()){
            imgV.add(new ImageView(s)); //Using Pizza object, adds in the return image path from the function
        }
        //Ensures that if the function getSeasonedPath() returns a null, then no image gets added
        if (pizza.getSeasonedPath() != null){
            imgV.add(new ImageView(pizza.getSeasonedPath())); //Using Pizza object, adds in the return image path from the function
        }

        //The function getStrSuze is called to set the pizza size
        getStrSize(pizza);

        //All the images saved in imV get added into the StackPane
        layerImg.getChildren().addAll(imgV);
        //Applying padding to the top and left of the pizza image
        layerImg.setPadding(new Insets(60, 0, 0, 80));

    }

}
