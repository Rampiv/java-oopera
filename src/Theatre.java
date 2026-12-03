import components.people.Actor;
import components.people.Director;
import components.people.Person;
import components.shows.Ballet;
import components.shows.Opera;
import components.shows.Show;
import enums.Gender;

import java.util.ArrayList;

public class Theatre {
    public static void main(String[] args) {
        Actor actor1 = new Actor("Alex1", "Tatalex1", Gender.MALE, 190);
        Actor actor2 = new Actor("Alex2", "Tatalex2", Gender.MALE, 100);
        Actor actor3 = new Actor("Alex3", "Tatalex3", Gender.FEMALE, 170);

        Director director1 = new Director("Toma", "TomDada", Gender.FEMALE, 1);
        Director director2= new Director("Tom", "TomDad", Gender.MALE, 2);

        Person musicAuthor = new Person("Lala", "Lash", Gender.FEMALE);
        Person choreographer = new Person("Bababuisk","Lashinski", Gender.MALE);
        String librettoText1 = "vot tak vot";
        String librettoText2 = "ne vot tak vot";
        String chorizeSize = "i dont know whaaa";

        ArrayList<Actor> theatreShow= new ArrayList<>();
        theatreShow.add(actor1);
        theatreShow.add(actor2);
        ArrayList<Actor> theatreOpera= new ArrayList<>();
        theatreOpera.add(actor2);
        theatreOpera.add(actor3);
        ArrayList<Actor> theatreBallet= new ArrayList<>();
        theatreBallet.add(actor3);
        theatreBallet.add(actor1);

        Show show = new Show("where are you", 90, director1, theatreShow);
        Opera opera = new Opera("who are you", 120, director2, theatreOpera, musicAuthor, librettoText1, chorizeSize);
        Ballet ballet = new Ballet("what are you", 60, director1, theatreBallet, musicAuthor, librettoText2, choreographer);

        System.out.println("ПУНКТ 4");
        System.out.println("Список актеров для обычного спектакля: " + show.getListOfActors());
        System.out.println("Список актеров для оперы: " + opera.getListOfActors());
        System.out.println("Список актеров для баллета: " + ballet.getListOfActors());
        System.out.println("---".repeat(5));

        System.out.println("ПУНКТ 5");
        System.out.println("Замена актера №2 на №1 в опере");
        System.out.println("Список актеров для оперы ДО: " + opera.getListOfActors());
        opera.replaceActor(actor1, actor2.getSurname());
        System.out.println("Список актеров для оперы ПОСЛЕ: " + opera.getListOfActors());
        System.out.println("---".repeat(5));

        System.out.println("ПУНКТ 6");
        System.out.println("Замена актера №1 на НЕСУЩЕСТВУЮЩЕГО АКТЕРА в баллете");
        System.out.println("Список актеров для баллета ДО: " + ballet.getListOfActors());
        ballet.replaceActor(actor1, "IMPOSTER");
        System.out.println("Список актеров для баллета ПОСЛЕ: " + ballet.getListOfActors());
        System.out.println("---".repeat(5));

        System.out.println("ПУНКТ 7");
        System.out.println("Либретто оперы: " + opera.getLibrettoText());
        System.out.println("Либретто балета: " + ballet.getLibrettoText());
        System.out.println("---".repeat(5));

    }
}
