package RefernceObject;

 class Engine {

	public void run() {
		System.out.println("Running Engine");
	}
}
class Car{
	private Engine eng;
	public void start() {
		eng.run();
		System.out.println("Start engine");
	}
	public Engine getEng() {
		return eng;
	}
	public void setEng(Engine eng) {
		this.eng = eng;
	}
	
}
