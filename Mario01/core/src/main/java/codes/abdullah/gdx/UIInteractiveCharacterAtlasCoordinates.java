package codes.abdullah.gdx;

public class UIInteractiveCharacterAtlasCoordinates {
	private final String name;
	private final int width, height;
	private final int count, index;

	public UIInteractiveCharacterAtlasCoordinates(String name, int index, int width, int height, int count) {
		this.name = name;
		this.index = index;
		this.width = width;
		this.height = height;
		this.count = count;
	}
	
	public int getIndex() {
		return index;
	}

	public String getName() {
		return name;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	public int getCount() {
		return count;
	}
}
