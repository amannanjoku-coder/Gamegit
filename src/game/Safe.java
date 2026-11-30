package game;

public class Safe extends Item {
	private boolean opened;
	private boolean closed;
	
	public Safe() {
		super("safe", true);
		opened = false;
		closed = false;
	}
	@Override
	public void open() {
		if(opened) {
			Game.print("You open the safe and it's empty.");
		}
		else if (opened) {
			if(Game.showInventory("password")==null)
				Game.print("You don't have to passcode to open the safe.");
		opened = true;
		Game.getCurrentRoom().addItem(new Notebook());
		Game.print("You open the " + getName() + "and find a notebook.");
	}

}
	
	@Override
	public void close() {
		if (Game.getCurrentRoom().getName().equals("attic")) {
			if (closed) {
				Game.print("The safe has been opened already boi.");
		}
		else {
			closed = true;
			Game.print("The safe is now closed.");
		}
		
		}
		else {
		Game.print("There is no safe in here boi.");
		}
	}
}