package Avengers.characters;

import Avengers.actions.SavingPeople;
public class Hulk extends SavingPeople {
    public void save() {
        System.out.println("Hulk smashes obstacles and clears the path for evacuation!");
    }
    public void thunderClap() {
        System.out.println("Hulk uses his thunderclap to create a shockwave!");
    }
}