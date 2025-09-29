package facadeDesignPattern;

public class HomeTheatreFacade {
	private DvdPlayer dvdPlayer;
	private Projector projector;
	private SoundSystem soundSystem;
	private Lights lights;
	
	public HomeTheatreFacade(DvdPlayer dvdPlayer, Projector projector, SoundSystem soundSystem, Lights lights) {
		this.dvdPlayer = dvdPlayer;
		this.projector = projector;
		this.soundSystem = soundSystem;
		this.lights = lights;
	}
	
public void watchMovie(String movie) {
	System.out.println("Get Ready to watch Movie..!");
	lights.dim(10);
	projector.on();
	projector.wideScreenMode();
	soundSystem.on();
	soundSystem.setVolume(7);
	dvdPlayer.on();
	dvdPlayer.play(movie);
}
public void endMovie() {
	System.out.println("Shutting down the theatre");
	dvdPlayer.off();
	projector.off();
	soundSystem.off();
	lights.on();
	
}


}
