package codes.abdullah.gdx.mario;

import codes.abdullah.gdx.api.GameObjectBit;
import codes.abdullah.gdx.api.GameObjectBitRepository;
import codes.abdullah.gdx.api.GameObjectBitSet;

public class MarioGameObjectContactBitSet implements GameObjectBitSet {
	private final short bits;

	@Override
	public GameObjectBitRepository getRepository() {
		return MarioGameObjectContactBitRepository.INSTANCE;
	}

	@Override
	public GameObjectBitSet newInstance(GameObjectBit... bits) {
		return new MarioGameObjectContactBitSet(bits);
	}

	@Override
	public GameObjectBitSet newInstance(short bits) {
		return new MarioGameObjectContactBitSet(bits);
	}

	public static GameObjectBitSet of(GameObjectBit... bb) {
		return new MarioGameObjectContactBitSet(bb);
	}

	public static GameObjectBitSet of(int bits) {
		return new MarioGameObjectContactBitSet((short) bits);
	}

	MarioGameObjectContactBitSet(GameObjectBit... bb) {
		short n = 0;
		for (GameObjectBit b : bb) {
			n |= b.bit();
		}
		this.bits = n;
	}

	MarioGameObjectContactBitSet(int bits) {
		this.bits = (short) bits;
	}

	public GameObjectBit[] toArray() {
		int count = 0;
		// count first
		for (GameObjectBit b : getRepository().getAll()) {
			if ((bits & b.bit()) != 0) {
				count++;
			}
		}
		GameObjectBit[] arr = new GameObjectBit[count];
		int i = 0;
		// fill
		for (GameObjectBit b : getRepository().getAll()) {
			if ((bits & b.bit()) != 0) {
				arr[i++] = b;
			}
		}
		return arr;
	}

	@Override
	public short bits() {
		return bits;
	}

	@Override
	public GameObjectBitSet not(GameObjectBit... bb) {
		short m = this.bits;
		for (GameObjectBit b : bb) {
			m &= ~b.bit();
		}
		return newInstance(m);
	}

	@Override
	public GameObjectBitSet not(GameObjectBitSet set) {
		return not(set.toArray());
	}

	@Override
	public GameObjectBitSet or(GameObjectBit... bb) {
		short m = this.bits;
		for (GameObjectBit b : bb) {
			m |= b.bit();
		}
		return newInstance(m);
	}

	@Override
	public GameObjectBitSet or(GameObjectBitSet set) {
		return or(set.toArray());
	}

	@Override
	public GameObjectBitSet xor(GameObjectBit... bb) {
		short m = this.bits;
		for (GameObjectBit b : bb) {
			m ^= b.bit();
		}
		return newInstance(m);
	}

	@Override
	public GameObjectBitSet xor(GameObjectBitSet set) {
		return xor(set.toArray());
	}

	@Override
	public GameObjectBitSet and(GameObjectBit... bb) {
		short m = this.bits;
		for (GameObjectBit b : bb) {
			m &= b.bit();
		}
		return newInstance(m);
	}

	@Override
	public GameObjectBitSet and(GameObjectBitSet set) {
		return and(set.toArray());
	}

	@Override
	public boolean is(int flags) {
		return (flags & bits) == flags;
	}

	@Override
	public boolean is(GameObjectBit flags) {
		return is(flags.bit());
	}

	@Override
	public boolean isAny(GameObjectBit... flags) {
		for (GameObjectBit b : flags) {
			if (is(b))
				return true;
		}
		return false;
	}

	@Override
	public boolean isAll(GameObjectBit... flags) {
		for (GameObjectBit b : flags) {
			if (!is(b))
				return false;
		}
		return true;
	}

	@Override
	public boolean is(GameObjectBitSet flags) {
		return is(flags.bits());
	}

	@Override
	public int hashCode() {
		return Short.hashCode(bits);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MarioGameObjectContactBitSet other = (MarioGameObjectContactBitSet) obj;
		return bits == other.bits;
	}

	@Override
	public String toString() {
		return GameObjectBitSet.toBinary16(bits) + " - " + GameObjectBitSet.translate(bits, getRepository());
	}
}
