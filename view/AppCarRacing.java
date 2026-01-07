package trab3_2526.view;

import trab3_2526.model.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main application class for the "Unlikely Race" game.
 *
 * This class demonstrates how the game can be started.
 */
public class AppCarRacing {
    public static void main(String[] args) {
        // TODO: Implement code to read the player's name
        String playerName = /* Replace this with the code to read user input */ null;


        // Create a new RaceGame instance with:
        // - player name
        // - finish line at position 800
        // - three different types of racers
        RaceModel game = new RaceGame(playerName, 800,
                new Sprinter("🚗 sprinter"),
                new Crawler("🚙 crawler"),
                new Robot("🤖 robot"));

        // Create and display the main game frame (GUI),
        // passing the RaceGame instance to it
         new RaceFrame(game).setVisible(true);


    }


}
