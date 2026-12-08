package tn.esprit.gestionzoo.entities;

import tn.esprit.gestionzoo.enums.Food;
import tn.esprit.gestionzoo.interfaces.Omnivore;

// Prosit 5 (Instruction 20, 22, 23) + Prosit 8 (Instruction 37: implements Omnivore<Food>)
public class Terrestrial extends Animal implements Omnivore<Food> {

    protected int nbrLegs;

    public Terrestrial() {
    }

    public Terrestrial(String family, String name, int age, boolean isMammal, int nbrLegs) {
        super(family, name, age, isMammal);
        this.nbrLegs = nbrLegs;
    }

    public int getNbrLegs() {
        return nbrLegs;
    }

    public void setNbrLegs(int nbrLegs) {
        this.nbrLegs = nbrLegs;
    }

    // ---------- Prosit 8 - Instruction 37 ----------
    // Omnivore extends Carnivore and Herbivore, so the 3 methods must be redefined.

    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT) {
            System.out.println(getName() + " (terrestrial) is eating meat.");
        } else {
            System.out.println(getName() + " (terrestrial): eatMeat() expects MEAT, not " + meat + ".");
        }
    }

    @Override
    public void eatPlant(Food plant) {
        if (plant == Food.PLANT) {
            System.out.println(getName() + " (terrestrial) is eating plants.");
        } else {
            System.out.println(getName() + " (terrestrial): eatPlant() expects PLANT, not " + plant + ".");
        }
    }

    @Override
    public void eatPlantAndMeet(Food food) {
        if (food == Food.BOTH) {
            System.out.println(getName() + " (terrestrial) is eating plants and meat.");
        } else {
            System.out.println(getName() + " (terrestrial): eatPlantAndMeet() expects BOTH, not " + food + ".");
        }
    }

    @Override
    public String toString() {
        return "Terrestrial: " + super.toString() + ", nbrLegs=" + nbrLegs;
    }
}
