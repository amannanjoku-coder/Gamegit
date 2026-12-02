package game;

public class Notebook extends Item {
	private boolean reads;
	
	public Notebook() {
		super("notebook");
		reads = false;
	}
	@Override
	public void read() {
		if (reads) {
			Game.print("You read the " + getName() + ", nothing valuable is in here.");
		}
		else {
			Game.inventory.add(new Item("password"));
			reads = true;
			Game.print("You read the " + getName() + "and find the password.");
		}
	}

}