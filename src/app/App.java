package app;

import menu.MainMenu;
import service.GarageService;

import java.util.Scanner;

public class App {
    static void main() {
        GarageService garageService = new GarageService();

        MainMenu mainMenu = new MainMenu();

        mainMenu.start(garageService);
    }
}

