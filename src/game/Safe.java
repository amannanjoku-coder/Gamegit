package game;

public class Safe extends Item {
	private boolean opened;
	private boolean notebooks;
	
	public Safe() {
		super("safe", true);
		opened = false;
		notebooks = false;
	}
	@Override
	public void open() {
		if(opened) {
			Game.print("The safe has already been opened.");
		} else {
			opened = true;
	}  if (!notebooks) {
			Game.getCurrentRoom().addItem(new Notebook());
			notebooks = true;
		Game.print("You open the " + getName()  +  " and find a notebook.");
	}
	else {
	Game.print("You open the " + getName()  +  " and find it empty.");
	}
}
	
	@Override
	public void close() {
			if (opened) {
				opened = false;
				Game.print("You close the safe.");
		}
		else {
			Game.print("The safe is closed already boi.");
		}
		
	}
}
