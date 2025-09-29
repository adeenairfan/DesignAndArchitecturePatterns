package facadeDesignPattern;

public class HomeTheatreTest {
public static void main(String[] args) {

DvdPlayer dvdPlayer = new DvdPlayer();
Projector projector = new Projector();
SoundSystem soundSystem = new SoundSystem();
Lights lights = new Lights();


HomeTheatreFacade homeTheatre = new HomeTheatreFacade(dvdPlayer,
projector, soundSystem, lights);

homeTheatre.watchMovie("The Matrix");
System.out.println("\nMovie is over...\n");
homeTheatre.endMovie();
}
}