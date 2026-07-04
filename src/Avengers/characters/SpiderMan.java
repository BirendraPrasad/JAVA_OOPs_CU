package Avengers.characters;

import Avengers.actions.SavingPeople;

public class SpiderMan extends SavingPeople {

    // Overriding method
    public void save() {

        System.out.println(
                "SpiderMan swings through buildings and rescues civilians!"
        );
    }

    public void webTrap() {

        System.out.println(
                "SpiderMan creates a web trap!"
        );
    }
}