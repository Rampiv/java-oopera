package components.shows;

import components.people.Actor;
import components.people.Director;

import java.util.ArrayList;

public class Opera extends MusicalShow {
    String choirSize;

    public Opera(String title, int duration, Director director, ArrayList<Actor> listOfActors, String musicAuthor, String librettoText, String choirSize) {
        super(title, duration, director, listOfActors, musicAuthor, librettoText);
        this.choirSize = choirSize;
    }
}
