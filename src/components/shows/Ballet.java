package components.shows;

import components.people.Actor;
import components.people.Director;
import components.people.Person;

import java.util.ArrayList;

public class Ballet extends MusicalShow {
   private Person choreographer;

    public Ballet(String title, int duration, Director director, ArrayList<Actor> listOfActors, Person musicAuthor, String librettoText, Person choreographer) {
        super(title, duration, director, listOfActors, musicAuthor, librettoText);
        this.choreographer = choreographer;
    }

    public void setChoreographer(Person choreographer) {
        this.choreographer = choreographer;
    }

    public Person getChoreographer() {
        return choreographer;
    }
}
