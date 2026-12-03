package com.pluralsight;

import com.pluralsight.ui.UserInterface;

// Starting point of the application
public class Application {
    public static void main(String[] args) {

        // ==================================================
        //               APPLICATION ENTRY POINT
        // ==================================================

        // create the user interface
        UserInterface userInterface = new UserInterface();

        // display the home screen
        userInterface.display();
    }
}
