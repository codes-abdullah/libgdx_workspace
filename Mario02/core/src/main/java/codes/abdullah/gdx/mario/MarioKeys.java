package codes.abdullah.gdx.mario;

import codes.abdullah.gdx.api.GameObjectBitSet;

public class MarioKeys {
	public static final String WINDOW_WIDTH = "WINDOW_WIDTH";
	public static final String WINDOW_HEIGHT = "WINDOW_HEIGHT";
	public static final String VIEWPORT_WIDTH = "VIEWPORT_WIDTH";
	public static final String VIEWPORT_HEIGHT = "VIEWPORT_HEIGHT";
	public static final String PPM = "PPM";
	public static final String MAP01 = "MAP01";
	public static final String ATLAS_ALL = "ATLAS_ALL";
	public static final String GRAVITY = "GRAVITY";
	// ========================

	public static final String TAIL_LAYER_GRAPHIC = "graphic";
	public static final String TILE_LAYER_BACKGROUND = "background";
	public static final String ATLAS_LITTLE_MARIO = "little_mario";
	public static final String ATLAS_GOOMBA = "goomba";
	public static final String TILESET_PALLET_01 = "pallet_01";
	// ==========================
	public static final String DIR_SOUND = "mario/sound/";
	public static final String DIR_MUSIC = "mario/music/";
	public static final String MUSIC_OVERWORLD = DIR_MUSIC + "overworld.mp3";
	public static final String SOUND_JUMP = DIR_SOUND + "jump.mp3";
	public static final String SOUND_COIN = DIR_SOUND + "coin.mp3";
	public static final String SOUND_COIN_BUMP = DIR_SOUND + "coin_bump.mp3";
	public static final String SOUND_BREAK_BLOCK = DIR_SOUND + "break_block.mp3";
	public static final String[] SOUNDS = { SOUND_JUMP, SOUND_COIN, SOUND_BREAK_BLOCK, SOUND_COIN_BUMP };
	public static final String[] MUSICS = { MUSIC_OVERWORLD };

	// ==========================
	
	public static final GameObjectBitSet MARIO_AND_COIN_OR_BRICK = MarioGameObjectContactBitSet.of(MarioGameObjectContactBit.MARIO, MarioGameObjectContactBit.COIN, MarioGameObjectContactBit.BRICK);
	public static final GameObjectBitSet MARIO_AND_GROUND = MarioGameObjectContactBitSet.of(MarioGameObjectContactBit.MARIO, MarioGameObjectContactBit.GROUND);
	public static final GameObjectBitSet MARIO_AND_PIPE = MarioGameObjectContactBitSet.of(MarioGameObjectContactBit.MARIO, MarioGameObjectContactBit.PIPE);

	public static final GameObjectBitSet MARIO_AND_ENEMY = MarioGameObjectContactBitSet.of(MarioGameObjectContactBit.MARIO, MarioGameObjectContactBit.ENEMY);
	public static final GameObjectBitSet ENEMY_AND_OBJECT = MarioGameObjectContactBitSet.of(MarioGameObjectContactBit.OBJECT, MarioGameObjectContactBit.ENEMY);
	
	
	public static void main(String[] args) {
		boolean pressed = true;
		boolean released = true;
		GameObjectBitSet b = MarioGameObjectTransformationBitSet.of(MarioGameObjectTransformationBit.IDEAL);
		b = b.xor(MarioGameObjectTransformationBit.TRANSLATE_LEFT);
		b = b.not(MarioGameObjectTransformationBit.TRANSLATE_LEFT);
		b = b.xor(MarioGameObjectTransformationBit.TRANSLATE_LEFT);
		
		System.out.println(b);
//		System.out.println(MarioGameObjectTransformationBitSet.
//				of(MarioGameObjectTransformationBit.TRANSLATE_RIGHT).
//				xor(MarioGameObjectTransformationBit.TRANSLATE_RIGHT, MarioGameObjectTransformationBit.TRANSLATE_LEFT));
	}
}
