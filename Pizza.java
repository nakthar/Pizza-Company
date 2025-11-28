import java.util.ArrayList;
import java.util.Arrays;

//This is the Pizza class containing all the attributes to the pizza: size, crust, sauce, cheese, topping, seasoning
public class Pizza {
    String strSize; //A string variable containing the size of the pizza
    String strCrust;  //A string variable containing the type of crust
    String strSauce; //A string variable containing the type of sauce
    String strCheese; //A string variable containing the cheese level
    ArrayList<String> strToppings; //An ArrayList containing the types of toppings
    Boolean isSeasoned; //A boolean variable indicating whether the pizza has been seasoned

    //This function contains the default value of each of the pizza attribute
    Pizza(){
        strSize = "Medium";  //Pizza size is initialized to "Medium"
        strCrust = "Chicago Style Deep Dish"; //Crust is initialized to the following text
        strSauce = "Chipotle"; //Sauce is initialized to the following text
        strCheese = "Normal"; //Cheese is initialized to the following text
        strToppings = new ArrayList<>(Arrays.asList("Pepperoni", "Mushroom", "Pepper")); //Toppings are initialized to
                                                                                         //following choices
        isSeasoned = true; //Seasoning is initialized to true
    }

    //This is the getter function for the variable strSize
    public String getSize(){
        return strSize; //Returns the value saved in strSize
    }
    //This is the getter function for the variable strCrust
    public String getCrust(){
        return strCrust; //Returns the value saved in strCrust
    }
    //This is the getter function for the variable strSauce
    public String getSauce(){
        return strSauce; //Returns the value saved in strSauce
    }
    //This is the getter function for the variable strCheese
    public String getCheese(){
        return strCheese; //Returns the value saved in strCheese
    }
    //This is the getter function for the variable strToppings
    public ArrayList<String> getTopping(){
        return strToppings; //Returns the value saved in strToppings
    }
    //This is the getter function for the variable strSeasoned
    public Boolean getSeasoning(){
        return isSeasoned; //Returns the current seasoning status (true/false)
    }

    //This is the setter function for the variable strSize
    public void setSize(String size){
        strSize = size; //Sets strSize to the passed in string
    }
    //This is the setter function for the variable strCrust
    public void setCrust(String crust){
        strCrust = crust; //Sets strCrust to the passed in string
    }
    //This is the setter function for the variable strSauce
    public void setSauce(String sauce){
        strSauce = sauce; //Sets strSauce to the passed in string
    }
    //This is the setter function for the variable strCheese
    public void setCheese(String cheese){
        strCheese = cheese; //Sets strCheese to the passed in string
    }
    //This is the setter function for the variable strToppings
    public void setToppings(String topping, Boolean isSelected){
        //Checks if the passed in boolean is true
        if (isSelected){
            //Adds the passed in string to the strTopping ArrayList
            strToppings.add(topping);
        }
        //Ensures that if a topping is deselected
        else {
            //Then the topping is removed from the ArrayList using the passed in String
            strToppings.remove(topping);
        }
    }
    //This is the setter function for the variable isSeasoned
    public void setSeasoning(Boolean seasoning){
        isSeasoned = seasoning; //Sets isSeasoned to the passed in boolean
    }

    //This function returns the image path of the initialized crust attribute
    public String getCrustPath(){
        //Uses the variable strCrust as expression
        switch(strCrust){
            case "Chicago Style Deep Dish": //Checks if value of strCrust is the following text
                return "file:HW4/src/assets/images/crust_chicago.png"; //Returns the image path to Chicago Style Deep Dish
            case "New York Thin Crust": //Checks if value of strCrust is the following text
                return "file:HW4/src/assets/images/crust_nyc.png"; //Returns the image path to New York Thin Crust
            default: //If it is neither of the above
                return ""; //Then it returns an empty string
        }

    }

    //This function returns the image path of the initialized sauce attribute
    public String getSaucePath(){
        //Uses the variable strSauce as expression
        switch(strSauce){
            case "Marinara": //Checks if value of strSauce is the following text
                return "file:HW4/src/assets/images/sauce_marinara.png"; //Returns the image path to Marinara
            case "Barbeque": //Checks if value of strSauce is the following text
                return "file:HW4/src/assets/images/sauce_barbeque.png"; //Returns the image path to Barbeque
            case "Alfredo": //Checks if value of strSauce is the following text
                return "file:HW4/src/assets/images/sauce_alfredo.png"; //Returns the image path to Alfredo
            case "Chipotle": //Checks if value of strSauce is the following text
                return "file:HW4/src/assets/images/sauce_chipotle.png"; //Returns the image path to Chipotle
            case "null": //Checks if value of strSauce is the following text
                return null; //Returns no image path
            default: //If it is none of the above
                return ""; //Then it returns an empty string
        }
    }

    //This function returns the image path of the initialized cheese attribute
    public String getCheesePath(){
        //Uses the variable strCheese as expression
        switch(strCheese){
            case "None": //Checks if value of strSauce is the following text
                return null; //Returns null
            case "Normal": //Checks if value of strSauce is the following text
                return "file:HW4/src/assets/images/cheese_normal.png"; //Returns the image path of Normal
            case "Extra": //Checks if value of strSauce is the following text
                return "file:Hw4/src/assets/images/cheese_extra.png"; //Returns the image path of Extra
            default: //If it is none of the above
                return ""; //Then it returns an empty string
        }
    }

    //This function returns the image path of the initialized topping attribute
    public ArrayList<String> getToppingPath() {
        //Create and initialize an ArrayList named toppingImg
        ArrayList<String> toppingImg = new ArrayList<>();
        //Loops through the ArrayList strToppings
        for (String e : strToppings) {
            //Uses each of the index of the ArrayList as expression
            switch(e) {
                case "Mushroom": //Checks if value of strSauce is the following text
                    toppingImg.add("file:HW4/src/assets/images/topping_mushroom.png"); //Add the image path of Mushroom to toppingImg
                    break; //Breaks out of the switch
                case "Onion": //Checks if value of strSauce is the following text
                    toppingImg.add("file:HW4/src/assets/images/topping_onion.png"); //Add the image path of Onion to toppingImg
                    break; //Breaks out of the switch
                case "Olive": //Checks if value of strSauce is the following text
                    toppingImg.add("file:HW4/src/assets/images/topping_olive.png"); //Add the image path of Olive to toppingImg
                    break; //Breaks out of the switch
                case "Pepper": //Checks if value of strSauce is the following text
                    toppingImg.add("file:HW4/src/assets/images/topping_pepper.png"); //Add the image path of Pepper to toppingImg
                    break; //Breaks out of the switch
                case "Tomato": //Checks if value of strSauce is the following text
                    toppingImg.add("file:HW4/src/assets/images/topping_tomato.png"); //Add the image path of Tomato to toppingImg
                    break; //Breaks out of the switch
                case "Jalapeno": //Checks if value of strSauce is the following text
                    toppingImg.add("file:HW4/src/assets/images/topping_jalapeno.png"); //Add the image path of Jalapeño to toppingImg
                    break; //Breaks out of the switch
                case "Ham": //Checks if value of strSauce is the following text
                    toppingImg.add("file:HW4/src/assets/images/topping_ham.png"); //Add the image path of Ham to toppingImg
                    break; //Breaks out of the switch
                case "Chicken": //Checks if value of strSauce is the following text
                    toppingImg.add("file:HW4/src/assets/images/topping_chicken.png"); //Add the image path of Chicken to toppingImg
                    break; //Breaks out of the switch
                case "Pepperoni": //Checks if value of strSauce is the following text
                    toppingImg.add("file:HW4/src/assets/images/topping_pepperoni.png"); //Add the image path of Pepperoni to toppingImg
                    break; //Breaks out of the switch

            }
        }
        //Returns the ArrayList toppingImg containing all the added image path
        return toppingImg;
    }

    //This function returns the image path of seasoning attribute
    public String getSeasonedPath(){
        //Checks to see if isSeasoned is set to true
        if(isSeasoned == true){
            return "file:HW4/src/assets/images/seasoning.png"; //Returns the image path to the seasoning
        }
        return null; //Else returns null if false
    }

}
