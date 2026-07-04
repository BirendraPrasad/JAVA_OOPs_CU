package Avengers;

import Avengers.characters.IronMan;
import Avengers.characters.SpiderMan;
import Avengers.characters.Hulk;

public class MissionControl {

    public static void main(String[] args) {

        // Creating Objects
        IronMan tony = new IronMan();

        SpiderMan peter = new SpiderMan();

        Hulk bruce = new Hulk();

        System.out.println(
                "===== MISSION START ====="
        );

        System.out.println();

        // Iron Man
        tony.save();
        tony.launchMissiles();

        System.out.println();

        // Spider Man
        peter.save();
        peter.webTrap();

        System.out.println();

        // Hulk
        bruce.save();
        bruce.thunderClap();
    }
}