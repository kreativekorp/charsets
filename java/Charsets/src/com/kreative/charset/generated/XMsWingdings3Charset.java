package com.kreative.charset.generated;

import com.kreative.charset.TableCharsetDecoder;
import com.kreative.charset.TableCharsetEncoder;
import java.nio.charset.Charset;

public class XMsWingdings3Charset extends Charset {
	public XMsWingdings3Charset() {
		super("x-ms-wingdings-3", new String[]{});
	}

	public boolean contains(Charset cs) {
		return false;
	}

	public TableCharsetDecoder newDecoder() {
		return new XMsWingdings3CharsetDecoder(this);
	}

	public TableCharsetEncoder newEncoder() {
		return new XMsWingdings3CharsetEncoder(this);
	}

	private static final class XMsWingdings3CharsetDecoder extends TableCharsetDecoder {
		private XMsWingdings3CharsetDecoder(Charset cs) {
			super(cs, 1.50622f, 2f, 1);
		}
		protected int getNextState(int state, int input) {
			return 0;
		}
		private static final int[] GETOUTPUT0_20 = getOutput0_20();
		private static final int[] getOutput0_20() {
			return new int[] {
				0x20, 0x2B60, 0x2B62, 0x2B61, 0x2B63, 0x2B66, 0x2B67, 0x2B69, 0x2B68, 0x2B70, 0x2B72, 0x2B71, 0x2B73, 0x2B76, 0x2B78, 0x2B7B,
				0x2B7D, 0x2B64, 0x2B65, 0x2B6A, 0x2B6C, 0x2B6B, 0x2B6D, 0x2B4D, 0x2BA0, 0x2BA1, 0x2BA2, 0x2BA3, 0x2BA4, 0x2BA5, 0x2BA6, 0x2BA7,
				0x2B90, 0x2B91, 0x2B92, 0x2B93, 0x2B80, 0x2B83, 0x2B7E, 0x2B7F, 0x2B84, 0x2B86, 0x2B85, 0x2B87, 0x2B8F, 0x2B8D, 0x2B8E, 0x2B8C,
				0x2B6E, 0x2B6F, 0x238B, 0x2324, 0x2303, 0x2325, 0x2423, 0x237D, 0x21EA, 0x2BB8, 0xDCA0D83E, 0xDCA1D83E, 0xDCA2D83E, 0xDCA3D83E, 0xDCA4D83E, 0xDCA5D83E,
				0xDCA6D83E, 0xDCA7D83E, 0xDCA8D83E, 0xDCA9D83E, 0xDCAAD83E, 0xDCABD83E, 0xDC50D83E, 0xDC52D83E, 0xDC51D83E, 0xDC53D83E, 0xDC54D83E, 0xDC55D83E, 0xDC57D83E, 0xDC56D83E, 0xDC58D83E, 0xDC59D83E,
				0x25B2, 0x25BC, 0x25B3, 0x25BD, 0x25C0, 0x25B6, 0x25C1, 0x25B7, 0x25E3, 0x25E2, 0x25E4, 0x25E5, 0xDF80D83D, 0xDF82D83D, 0xDF81D83D, 0x7F,
				0xDF83D83D, 0x2BC5, 0x2BC6, 0x2BC7, 0x2BC8, 0x2B9C, 0x2B9E, 0x2B9D, 0x2B9F, 0xDC10D83E, 0xDC12D83E, 0xDC11D83E, 0xDC13D83E, 0xDC14D83E, 0xDC16D83E, 0xDC15D83E,
				0xDC17D83E, 0xDC18D83E, 0xDC1AD83E, 0xDC19D83E, 0xDC1BD83E, 0xDC1CD83E, 0xDC1ED83E, 0xDC1DD83E, 0xDC1FD83E, 0xDC00D83E, 0xDC02D83E, 0xDC01D83E, 0xDC03D83E, 0xDC04D83E, 0xDC06D83E, 0xDC05D83E,
				0xDC07D83E, 0xDC08D83E, 0xDC0AD83E, 0xDC09D83E, 0xDC0BD83E, 0xDC20D83E, 0xDC22D83E, 0xDC24D83E, 0xDC26D83E, 0xDC28D83E, 0xDC2AD83E, 0xDC2CD83E, 0xDC9CD83E, 0xDC9DD83E, 0xDC9ED83E, 0xDC9FD83E,
				0xDC2ED83E, 0xDC30D83E, 0xDC32D83E, 0xDC34D83E, 0xDC36D83E, 0xDC38D83E, 0xDC3AD83E, 0xDC39D83E, 0xDC3BD83E, 0xDC98D83E, 0xDC9AD83E, 0xDC99D83E, 0xDC9BD83E, 0xDC3CD83E, 0xDC3ED83E, 0xDC3DD83E,
				0xDC3FD83E, 0xDC40D83E, 0xDC42D83E, 0xDC41D83E, 0xDC43D83E, 0xDC44D83E, 0xDC46D83E, 0xDC45D83E, 0xDC47D83E, 0x2BA8, 0x2BA9, 0x2BAA, 0x2BAB, 0x2BAC, 0x2BAD, 0x2BAE,
				0x2BAF, 0xDC60D83E, 0xDC62D83E, 0xDC61D83E, 0xDC63D83E, 0xDC64D83E, 0xDC65D83E, 0xDC67D83E, 0xDC66D83E, 0xDC70D83E, 0xDC72D83E, 0xDC71D83E, 0xDC73D83E, 0xDC74D83E, 0xDC75D83E, 0xDC77D83E,
				0xDC76D83E, 0xDC80D83E, 0xDC82D83E, 0xDC81D83E, 0xDC83D83E, 0xDC84D83E, 0xDC85D83E, 0xDC87D83E, 0xDC86D83E, 0xDC90D83E, 0xDC92D83E, 0xDC91D83E, 0xDC93D83E, 0xDC94D83E, 0xDC96D83E, 0xDC95D83E,
				0xDC97D83E,
			};
		}
		private long getOutput0(int input) {
			if (input >= 0x0 && input <= 0x1F) return CommonSubtables.DAC0[input - 0x0];
			if (input >= 0x20 && input <= 0xF0) return GETOUTPUT0_20[input - 0x20];
			return 0;
		}
		protected long getOutput(int state, int input) {
			switch (state) {
			case 0: return getOutput0(input);
			default: return 0;
			}
		}
	}

	private static final class XMsWingdings3CharsetEncoder extends TableCharsetEncoder {
		private XMsWingdings3CharsetEncoder(Charset cs) {
			super(cs, 1f, 1f, new byte[]{32}, 2);
		}
		private int getNextState0(int input) {
			switch (input) {
			case 0xD83D: return 0x1;
			case 0xD83E: return 0x2;
			}
			return 0;
		}
		protected int getNextState(int state, int input) {
			switch (state) {
			case 0: return getNextState0(input);
			default: return 0;
			}
		}
		private static final char[] GETOUTPUT0_2B60 = getOutput0_2B60();
		private static final char[] getOutput0_2B60() {
			return "!#\"$12%&(\'3546PQ)+*,\u0000\u0000-\u0000.\u0000\u0000/\u00000FGD\u0000\u0000EHJIK\u0000\u0000\u0000\u0000OMNL@ABC\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0085\u0087\u0086\u008889:;<=>?\u00C9\u00CA\u00CB\u00CC\u00CD\u00CE\u00CF\u00D0\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000Y\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0081\u0082\u0083\u0084".toCharArray();
		}
		private long getOutput0(int input) {
			if (input >= 0x0 && input <= 0x1F) return CommonSubtables.EAC0[input - 0x0];
			if (input >= 0x2B60 && input <= 0x2BC8) return GETOUTPUT0_2B60[input - 0x2B60];
			switch (input) {
			case 0x20: return 0x20L;
			case 0x7F: return 0x7FL;
			case 0x21EA: return 0x58L;
			case 0x2303: return 0x54L;
			case 0x2324: return 0x53L;
			case 0x2325: return 0x55L;
			case 0x237D: return 0x57L;
			case 0x238B: return 0x52L;
			case 0x2423: return 0x56L;
			case 0x25B2: return 0x70L;
			case 0x25B3: return 0x72L;
			case 0x25B6: return 0x75L;
			case 0x25B7: return 0x77L;
			case 0x25BC: return 0x71L;
			case 0x25BD: return 0x73L;
			case 0x25C0: return 0x74L;
			case 0x25C1: return 0x76L;
			case 0x25E2: return 0x79L;
			case 0x25E3: return 0x78L;
			case 0x25E4: return 0x7AL;
			case 0x25E5: return 0x7BL;
			case 0x2B4D: return 0x37L;
			}
			return 0;
		}
		private long getOutput1(int input) {
			switch (input) {
			case 0xDF80: return 0x7CL;
			case 0xDF81: return 0x7EL;
			case 0xDF82: return 0x7DL;
			case 0xDF83: return 0x80L;
			}
			return 0;
		}
		private static final char[] GETOUTPUT2_DC00 = getOutput2_DC00();
		private static final char[] getOutput2_DC00() {
			return "\u0099\u009B\u009A\u009C\u009D\u009F\u009E\u00A0\u00A1\u00A3\u00A2\u00A4\u0000\u0000\u0000\u0000\u0089\u008B\u008A\u008C\u008D\u008F\u008E\u0090\u0091\u0093\u0092\u0094\u0095\u0097\u0096\u0098\u00A5\u0000\u00A6\u0000\u00A7\u0000\u00A8\u0000\u00A9\u0000\u00AA\u0000\u00AB\u0000\u00B0\u0000\u00B1\u0000\u00B2\u0000\u00B3\u0000\u00B4\u0000\u00B5\u00B7\u00B6\u00B8\u00BD\u00BF\u00BE\u00C0\u00C1\u00C3\u00C2\u00C4\u00C5\u00C7\u00C6\u00C8\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000fhgijkmlno\u0000\u0000\u0000\u0000\u0000\u0000\u00D1\u00D3\u00D2\u00D4\u00D5\u00D6\u00D8\u00D7\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00D9\u00DB\u00DA\u00DC\u00DD\u00DE\u00E0\u00DF\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00E1\u00E3\u00E2\u00E4\u00E5\u00E6\u00E8\u00E7\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00E9\u00EB\u00EA\u00EC\u00ED\u00EF\u00EE\u00F0\u00B9\u00BB\u00BA\u00BC\u00AC\u00AD\u00AE\u00AFZ[\\]^_`abcde".toCharArray();
		}
		private long getOutput2(int input) {
			if (input >= 0xDC00 && input <= 0xDCAB) return GETOUTPUT2_DC00[input - 0xDC00];
			return 0;
		}
		protected long getOutput(int state, int input) {
			switch (state) {
			case 0: return getOutput0(input);
			case 1: return getOutput1(input);
			case 2: return getOutput2(input);
			default: return 0;
			}
		}
	}
}
