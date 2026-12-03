package components.shows;

import components.people.Actor;
import components.people.Director;
import components.people.Person;

import java.util.ArrayList;

public class Opera extends MusicalShow {
    private String choirSize;

    public Opera(String title, int duration, Director director, ArrayList<Actor> listOfActors, Person musicAuthor, String librettoText, String choirSize) {
        super(title, duration, director, listOfActors, musicAuthor, librettoText);
        this.choirSize = choirSize;
    }

    public void setChoirSize(String choirSize) {
        this.choirSize = choirSize;
    }

    public String getChoirSize() {
        return choirSize;
    }




}
