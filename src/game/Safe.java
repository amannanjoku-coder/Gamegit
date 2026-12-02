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
		else if(Game.seeItem("password")==null) {
			Game.print("You don't have the passcode to open the safe.");
	} else if (Game.seeItem("notebook") == null) {
			Game.getCurrentRoom().addItem(new Notebook());
			opened = true;
			closed = false;
		Game.print("You open the " + getName() + "and find a notebook.");
	} else {
		opened = true;
		closed = false;
		Game.print("You open the " + getName() + "and find it empty.");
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