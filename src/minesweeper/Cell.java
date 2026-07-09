package minesweeper;

public class Cell {
	private boolean bomb;
    private boolean open;
    private boolean flag;
    private int aroundBomb;
    
    
    
    
	public boolean isBomb() {
		return bomb;
	}
	public void setBomb(boolean bomb) {
		this.bomb = bomb;
	}
	public boolean isOpen() {
		return open;
	}
	public void setOpen(boolean open) {
		this.open = open;
	}
	public boolean isFlag() {
		return flag;
	}
	public void setFlag(boolean flag) {
		this.flag = flag;
	}
	public int getAroundBomb() {
		return aroundBomb;
	}
	public void setAroundBomb(int aroundBomb) {
		this.aroundBomb = aroundBomb;
	}
    
    
}
