package tn.esprit.gestionzoo.interfaces;

// Prosit 8 - Instruction 35: Omnivore inherits from Carnivore AND Herbivore
// (an interface can extend several interfaces)
public interface Omnivore<T> extends Carnivore<T>, Herbivore<T> {
    void eatPlantAndMeet(T food);
}
