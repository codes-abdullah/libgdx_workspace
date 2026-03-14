package codes.abdullah.gdx.sprites;

public class BodyBits {
	
	public static final BodyBits NONE = of();
	private final short bits;

	private BodyBits(BodyBit... bb) {
		short n = 0;
		for (BodyBit b : bb) {
			n |= b.bit();
		}
		this.bits = n;
	}

	private BodyBits(int bits) {
		this.bits = (short) bits;
	}

	public static BodyBits of(BodyBit... bb) {
		return new BodyBits(bb);
	}

	public static BodyBits of(int bits) {
		return new BodyBits((short) bits);
	}

	@Override
	public String toString() {
		return toBinary16(bits) + "\t" + translate(bits);
	}

	public static String translate(short mask) {
		StringBuilder sb = new StringBuilder();

		for (BodyBit b : BodyBit.values()) {
			if ((mask & b.bit()) != 0) {
				if (sb.length() > 0)
					sb.append(" | ");
				sb.append(b.name());
			}
		}

		return sb.length() == 0 ? "0" : sb.toString();
	}

	public static String toBinary16(short bits) {
		String s = String.format("%16s", Integer.toBinaryString(bits & 0xFFFF)).replace(' ', '0');

		return s.replaceAll("(.{4})(?!$)", "$1_");
	}

	public short bits() {
		return bits;
	}

	public BodyBit[] toArray() {
		int count = 0;

		// count first
		for (BodyBit b : BodyBit.values()) {
			if ((bits & b.bit()) != 0) {
				count++;
			}
		}

		BodyBit[] arr = new BodyBit[count];
		int i = 0;

		// fill
		for (BodyBit b : BodyBit.values()) {
			if ((bits & b.bit()) != 0) {
				arr[i++] = b;
			}
		}

		return arr;
	}

	public BodyBits others() {
		short all = 0;

		for (BodyBit b : BodyBit.values()) {
			all |= b.bit();
		}

		short otherBits = (short) (all & ~bits);
		return BodyBits.of(otherBits);
	}

	public BodyBits not(BodyBit... bb) {
		short m = this.bits;

		for (BodyBit b : bb) {
			m &= ~b.bit();
		}

		return new BodyBits(m);
	}

	public BodyBits or(BodyBit... bb) {
		short m = this.bits;

		for (BodyBit b : bb) {
			m |= b.bit();
		}

		return new BodyBits(m);
	}

	public BodyBits and(BodyBit... bb) {
		short m = this.bits;

		for (BodyBit b : bb) {
			m &= b.bit();
		}

		return new BodyBits(m);
	}
	
	
	
	public boolean is(int f) {
		return (f & bits) == f;
	}
	

}
