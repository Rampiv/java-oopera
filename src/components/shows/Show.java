package components.shows;

import components.people.Actor;
import components.people.Director;

import java.util.ArrayList;

public class Show {
    protected String title;
    protected int duration;
    protected Director director;
    protected ArrayList<Actor> listOfActors = new ArrayList<>();

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public ArrayList<Actor> getListOfActors() {
        return listOfActors;
    }

    public void setListOfActors(ArrayList<Actor> listOfActors) {
        this.listOfActors = listOfActors;
    }

    public void addListOfActors(Actor actor) {
        if (listOfActors.contains(actor)) {
            System.out.println("Данный актер уже имеется в списке: " + actor.toString());
        } else {
            listOfActors.add(actor);
        }
    }

    public void replaceActor(Actor newActor, String initActorSurname) {
        boolean result = false;
        for (int i = 0; i < listOfActors.size(); i++) {
            if (listOfActors.get(i).getSurname().equals(initActorSurname)) {
                listOfActors.remove(listOfActors.get(i));
                listOfActors.add(newActor);
                System.out.println("Новый актер " + newActor.toString() + " добавлен вместо актера " + initActorSurname);
                result = true;
            }
        }
        if (!result){
            System.out.println("Данного актера: " + initActorSurname + " не существует. Замена отменена");
        }
    }


}