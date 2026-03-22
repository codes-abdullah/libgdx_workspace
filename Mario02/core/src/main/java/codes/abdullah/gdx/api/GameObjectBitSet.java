package codes.abdullah.gdx.api;

public interface GameObjectBitSet {

	short bits();

	boolean is(int flags);

	boolean is(GameObjectBit flags);

	boolean isAll(GameObjectBit... flags);

	boolean isAny(GameObjectBit... flags);

	boolean is(GameObjectBitSet flags);

	GameObjectBitRepository getRepository();

	GameObjectBitSet newInstance(GameObjectBit... bits);

	GameObjectBitSet newInstance(short bits);

	public static String toBinary16(short bits) {
		String s = String.format("%16s", Integer.toBinaryString(bits & 0xFFFF)).replace(' ', '0');
		return s.replaceAll("(.{4})(?!$)", "$1_");
	}

	public static String translate(short mask, GameObjectBitRepository repo) {
		StringBuilder sb = new StringBuilder();
		for (GameObjectBit b : repo.getAll()) {
			if ((mask & b.bit()) != 0) {
				if (sb.length() > 0)
					sb.append(" | ");
				sb.append(b.getName());
			}
		}

		return sb.length() == 0 ? "0" : sb.toString();
	}

	GameObjectBit[] toArray();

	GameObjectBitSet not(GameObjectBit... bb);

	GameObjectBitSet not(GameObjectBitSet set);

	GameObjectBitSet or(GameObjectBit... bb);

	GameObjectBitSet or(GameObjectBitSet set);

	GameObjectBitSet and(GameObjectBit... bb);

	GameObjectBitSet and(GameObjectBitSet set);

	GameObjectBitSet xor(GameObjectBit... bb);

	GameObjectBitSet xor(GameObjectBitSet set);

}
