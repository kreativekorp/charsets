package com.kreative.charset.generated;

import com.kreative.charset.TableCharsetDecoder;
import com.kreative.charset.TableCharsetEncoder;
import java.nio.charset.Charset;

public class XMsWingdingsCharset extends Charset {
	public XMsWingdingsCharset() {
		super("x-ms-wingdings", new String[]{});
	}

	public boolean contains(Charset cs) {
		return false;
	}

	public TableCharsetDecoder newDecoder() {
		return new XMsWingdingsCharsetDecoder(this);
	}

	public TableCharsetEncoder newEncoder() {
		return new XMsWingdingsCharsetEncoder(this);
	}

	private static final class XMsWingdingsCharsetDecoder extends TableCharsetDecoder {
		private XMsWingdingsCharsetDecoder(Charset cs) {
			super(cs, 1.58984f, 3f, 1);
		}
		protected int getNextState(int state, int input) {
			return 0;
		}
		private static final long[] GETOUTPUT0_20 = getOutput0_20();
		private static final long[] getOutput0_20() {
			return new long[] {
				0x20L, 0xDD89D83DL, 0x2702L, 0x2701L, 0xFE0EDC53D83DL, 0xDD6DD83DL, 0xDD6ED83DL, 0xDD6FD83DL, 0xDD7FD83DL, 0x2706L, 0xDD82D83DL, 0xDD83D83DL, 0xFE0EDCEAD83DL, 0xFE0EDCEBD83DL, 0xFE0EDCECD83DL, 0xFE0EDCEDD83DL,
				0xDDC0D83DL, 0xDDC1D83DL, 0xDDCED83DL, 0xDDCFD83DL, 0xDDD0D83DL, 0xDDC4D83DL, 0xFE0E23F3L, 0xDDAED83DL, 0xDDB0D83DL, 0xDDB2D83DL, 0xDDB3D83DL, 0xDDB4D83DL, 0xDDABD83DL, 0xDDACD83DL, 0x2707L, 0x270DL,
				0xDD8ED83DL, 0x270CL, 0xDD8FD83DL, 0xFE0EDC4DD83DL, 0xFE0EDC4ED83DL, 0x261CL, 0x261EL, 0x261DL, 0xDD97D83DL, 0xDD90D83DL, 0x263AL, 0xFE0EDE10D83DL, 0x2639L, 0xFE0EDCA3D83DL, 0xDD71D83DL, 0xDFF3D83CL,
				0xDFF1D83CL, 0x2708L, 0x263CL, 0xDF22D83CL, 0x2744L, 0xDD46D83DL, 0x271EL, 0xDD48D83DL, 0x2720L, 0x2721L, 0x262AL, 0x262FL, 0xDD49D83DL, 0x2638L, 0xFE0E2648L, 0xFE0E2649L,
				0xFE0E264AL, 0xFE0E264BL, 0xFE0E264CL, 0xFE0E264DL, 0xFE0E264EL, 0xFE0E264FL, 0xFE0E2650L, 0xFE0E2651L, 0xFE0E2652L, 0xFE0E2653L, 0xDE70D83DL, 0xDE75D83DL, 0xFE0E26ABL, 0xDD3ED83DL, 0x25FCL, 0xDF8FD83DL,
				0xDF90D83DL, 0x2751L, 0x2752L, 0xDF9FD83DL, 0x29EBL, 0x25C6L, 0x2756L, 0xDF99D83DL, 0x2327L, 0x2BB9L, 0x2318L, 0xDFF5D83CL, 0xDFF6D83CL, 0xDE76D83DL, 0xDE77D83DL, 0x7FL,
				0xDD0BD83CL, 0x2780L, 0x2781L, 0x2782L, 0x2783L, 0x2784L, 0x2785L, 0x2786L, 0x2787L, 0x2788L, 0x2789L, 0xDD0CD83CL, 0x278AL, 0x278BL, 0x278CL, 0x278DL,
				0x278EL, 0x278FL, 0x2790L, 0x2791L, 0x2792L, 0x2793L, 0xDE62D83DL, 0xDE60D83DL, 0xDE61D83DL, 0xDE63D83DL, 0xDE5ED83DL, 0xDE5CD83DL, 0xDE5DD83DL, 0xDE5FD83DL, 0x2219L, 0x2022L,
				0x2B1DL, 0x2B58L, 0xDF86D83DL, 0xDF88D83DL, 0xDF8AD83DL, 0xDF8BD83DL, 0xDD3FD83DL, 0x25AAL, 0xDF8ED83DL, 0xDFC1D83DL, 0xDFC5D83DL, 0x2605L, 0xDFCBD83DL, 0xDFCFD83DL, 0xDFD3D83DL, 0xDFD1D83DL,
				0x2BD0L, 0x2316L, 0x2BCEL, 0x2BCFL, 0x2BD1L, 0x272AL, 0x2730L, 0xFE0EDD50D83DL, 0xFE0EDD51D83DL, 0xFE0EDD52D83DL, 0xFE0EDD53D83DL, 0xFE0EDD54D83DL, 0xFE0EDD55D83DL, 0xFE0EDD56D83DL, 0xFE0EDD57D83DL, 0xFE0EDD58D83DL,
				0xFE0EDD59D83DL, 0xFE0EDD5AD83DL, 0xFE0EDD5BD83DL, 0x2BB0L, 0x2BB1L, 0x2BB2L, 0x2BB3L, 0x2BB4L, 0x2BB5L, 0x2BB6L, 0x2BB7L, 0xDE6AD83DL, 0xDE6BD83DL, 0xDE55D83DL, 0xDE54D83DL, 0xDE57D83DL,
				0xDE56D83DL, 0xDE50D83DL, 0xDE51D83DL, 0xDE52D83DL, 0xDE53D83DL, 0x232BL, 0x2326L, 0x2B98L, 0x2B9AL, 0x2B99L, 0x2B9BL, 0x2B88L, 0x2B8AL, 0x2B89L, 0x2B8BL, 0xDC68D83EL,
				0xDC6AD83EL, 0xDC69D83EL, 0xDC6BD83EL, 0xDC6CD83EL, 0xDC6DD83EL, 0xDC6FD83EL, 0xDC6ED83EL, 0xDC78D83EL, 0xDC7AD83EL, 0xDC79D83EL, 0xDC7BD83EL, 0xDC7CD83EL, 0xDC7DD83EL, 0xDC7FD83EL, 0xDC7ED83EL, 0x21E6L,
				0x21E8L, 0x21E7L, 0x21E9L, 0x2B04L, 0x21F3L, 0x2B01L, 0x2B00L, 0x2B03L, 0x2B02L, 0xDCACD83EL, 0xDCADD83EL, 0xDDF6D83DL, 0x2713L, 0xDDF7D83DL, 0xDDF9D83DL, 0xF0FFL,
			};
		}
		private long getOutput0(int input) {
			if (input >= 0x0 && input <= 0x1F) return CommonSubtables.DAC0[input - 0x0];
			if (input >= 0x20 && input <= 0xFF) return GETOUTPUT0_20[input - 0x20];
			return 0;
		}
		protected long getOutput(int state, int input) {
			switch (state) {
			case 0: return getOutput0(input);
			default: return 0;
			}
		}
	}

	private static final class XMsWingdingsCharsetEncoder extends TableCharsetEncoder {
		private XMsWingdingsCharsetEncoder(Charset cs) {
			super(cs, 1f, 1f, new byte[]{32}, 3);
		}
		private int getNextState0(int input) {
			switch (input) {
			case 0x23F3: return 0x1;
			case 0x2648: return 0x2;
			case 0x2649: return 0x3;
			case 0x264A: return 0x4;
			case 0x264B: return 0x5;
			case 0x264C: return 0x6;
			case 0x264D: return 0x7;
			case 0x264E: return 0x8;
			case 0x264F: return 0x9;
			case 0x2650: return 0xA;
			case 0x2651: return 0xB;
			case 0x2652: return 0xC;
			case 0x2653: return 0xD;
			case 0x26AB: return 0xE;
			case 0xD83C: return 0xF;
			case 0xD83D: return 0x10;
			case 0xD83E: return 0x26;
			}
			return 0;
		}
		private int getNextState16(int input) {
			switch (input) {
			case 0xDC4D: return 0x11;
			case 0xDC4E: return 0x12;
			case 0xDC53: return 0x13;
			case 0xDCA3: return 0x14;
			case 0xDCEA: return 0x15;
			case 0xDCEB: return 0x16;
			case 0xDCEC: return 0x17;
			case 0xDCED: return 0x18;
			case 0xDD50: return 0x19;
			case 0xDD51: return 0x1A;
			case 0xDD52: return 0x1B;
			case 0xDD53: return 0x1C;
			case 0xDD54: return 0x1D;
			case 0xDD55: return 0x1E;
			case 0xDD56: return 0x1F;
			case 0xDD57: return 0x20;
			case 0xDD58: return 0x21;
			case 0xDD59: return 0x22;
			case 0xDD5A: return 0x23;
			case 0xDD5B: return 0x24;
			case 0xDE10: return 0x25;
			}
			return 0;
		}
		protected int getNextState(int state, int input) {
			switch (state) {
			case 0: return getNextState0(input);
			case 16: return getNextState16(input);
			default: return 0;
			}
		}
		private static final char[] GETOUTPUT0_261C = getOutput0_261C();
		private static final char[] getOutput0_261C() {
			return "EGF\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000Z\u0000\u0000\u0000\u0000[\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000]LJ\u0000R\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000^_`abcdefghi".toCharArray();
		}
		private static final char[] GETOUTPUT0_2780 = getOutput0_2780();
		private static final char[] getOutput0_2780() {
			return "\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\u008A\u008C\u008D\u008E\u008F\u0090\u0091\u0092\u0093\u0094\u0095".toCharArray();
		}
		private long getOutput0(int input) {
			if (input >= 0x0 && input <= 0x1F) return CommonSubtables.EAC0[input - 0x0];
			if (input >= 0x261C && input <= 0x2653) return GETOUTPUT0_261C[input - 0x261C];
			if (input >= 0x2780 && input <= 0x2793) return GETOUTPUT0_2780[input - 0x2780];
			switch (input) {
			case 0x20: return 0x20L;
			case 0x7F: return 0x7FL;
			case 0x2022: return 0x9FL;
			case 0x21E6: return 0xEFL;
			case 0x21E7: return 0xF1L;
			case 0x21E8: return 0xF0L;
			case 0x21E9: return 0xF2L;
			case 0x21F3: return 0xF4L;
			case 0x2219: return 0x9EL;
			case 0x2316: return 0xB1L;
			case 0x2318: return 0x7AL;
			case 0x2326: return 0xD6L;
			case 0x2327: return 0x78L;
			case 0x232B: return 0xD5L;
			case 0x23F3: return 0x36L;
			case 0x25AA: return 0xA7L;
			case 0x25C6: return 0x75L;
			case 0x25FC: return 0x6EL;
			case 0x2605: return 0xABL;
			case 0x26AB: return 0x6CL;
			case 0x2701: return 0x23L;
			case 0x2702: return 0x22L;
			case 0x2706: return 0x29L;
			case 0x2707: return 0x3EL;
			case 0x2708: return 0x51L;
			case 0x270C: return 0x41L;
			case 0x270D: return 0x3FL;
			case 0x2713: return 0xFCL;
			case 0x271E: return 0x56L;
			case 0x2720: return 0x58L;
			case 0x2721: return 0x59L;
			case 0x272A: return 0xB5L;
			case 0x2730: return 0xB6L;
			case 0x2744: return 0x54L;
			case 0x2751: return 0x71L;
			case 0x2752: return 0x72L;
			case 0x2756: return 0x76L;
			case 0x29EB: return 0x74L;
			case 0x2B00: return 0xF6L;
			case 0x2B01: return 0xF5L;
			case 0x2B02: return 0xF8L;
			case 0x2B03: return 0xF7L;
			case 0x2B04: return 0xF3L;
			case 0x2B1D: return 0xA0L;
			case 0x2B58: return 0xA1L;
			case 0x2B88: return 0xDBL;
			case 0x2B89: return 0xDDL;
			case 0x2B8A: return 0xDCL;
			case 0x2B8B: return 0xDEL;
			case 0x2B98: return 0xD7L;
			case 0x2B99: return 0xD9L;
			case 0x2B9A: return 0xD8L;
			case 0x2B9B: return 0xDAL;
			case 0x2BB0: return 0xC3L;
			case 0x2BB1: return 0xC4L;
			case 0x2BB2: return 0xC5L;
			case 0x2BB3: return 0xC6L;
			case 0x2BB4: return 0xC7L;
			case 0x2BB5: return 0xC8L;
			case 0x2BB6: return 0xC9L;
			case 0x2BB7: return 0xCAL;
			case 0x2BB9: return 0x79L;
			case 0x2BCE: return 0xB2L;
			case 0x2BCF: return 0xB3L;
			case 0x2BD0: return 0xB0L;
			case 0x2BD1: return 0xB4L;
			case 0xF0FF: return 0xFF01L;
			}
			return 0;
		}
		private long getOutput1(int input) {
			switch (input) {
			case 0xFE0E: return 0x36L;
			case 0xFE0F: return 0x36L;
			}
			return 0;
		}
		private long getOutput2(int input) {
			switch (input) {
			case 0xFE0E: return 0x5EL;
			case 0xFE0F: return 0x5EL;
			}
			return 0;
		}
		private long getOutput3(int input) {
			switch (input) {
			case 0xFE0E: return 0x5FL;
			case 0xFE0F: return 0x5FL;
			}
			return 0;
		}
		private long getOutput4(int input) {
			switch (input) {
			case 0xFE0E: return 0x60L;
			case 0xFE0F: return 0x60L;
			}
			return 0;
		}
		private long getOutput5(int input) {
			switch (input) {
			case 0xFE0E: return 0x61L;
			case 0xFE0F: return 0x61L;
			}
			return 0;
		}
		private long getOutput6(int input) {
			switch (input) {
			case 0xFE0E: return 0x62L;
			case 0xFE0F: return 0x62L;
			}
			return 0;
		}
		private long getOutput7(int input) {
			switch (input) {
			case 0xFE0E: return 0x63L;
			case 0xFE0F: return 0x63L;
			}
			return 0;
		}
		private long getOutput8(int input) {
			switch (input) {
			case 0xFE0E: return 0x64L;
			case 0xFE0F: return 0x64L;
			}
			return 0;
		}
		private long getOutput9(int input) {
			switch (input) {
			case 0xFE0E: return 0x65L;
			case 0xFE0F: return 0x65L;
			}
			return 0;
		}
		private long getOutput10(int input) {
			switch (input) {
			case 0xFE0E: return 0x66L;
			case 0xFE0F: return 0x66L;
			}
			return 0;
		}
		private long getOutput11(int input) {
			switch (input) {
			case 0xFE0E: return 0x67L;
			case 0xFE0F: return 0x67L;
			}
			return 0;
		}
		private long getOutput12(int input) {
			switch (input) {
			case 0xFE0E: return 0x68L;
			case 0xFE0F: return 0x68L;
			}
			return 0;
		}
		private long getOutput13(int input) {
			switch (input) {
			case 0xFE0E: return 0x69L;
			case 0xFE0F: return 0x69L;
			}
			return 0;
		}
		private long getOutput14(int input) {
			switch (input) {
			case 0xFE0E: return 0x6CL;
			case 0xFE0F: return 0x6CL;
			}
			return 0;
		}
		private long getOutput15(int input) {
			switch (input) {
			case 0xDD0B: return 0x80L;
			case 0xDD0C: return 0x8BL;
			case 0xDF22: return 0x53L;
			case 0xDFF1: return 0x50L;
			case 0xDFF3: return 0x4FL;
			case 0xDFF5: return 0x7BL;
			case 0xDFF6: return 0x7CL;
			}
			return 0;
		}
		private static final char[] GETOUTPUT16_DD3E = getOutput16_DD3E();
		private static final char[] getOutput16_DD3E() {
			return "m\u00A6\u0000\u0000\u0000\u0000\u0000\u0000U\u0000W\\\u0000\u0000\u0000\u0000\u0000\u0000\u00B7\u00B8\u00B9\u00BA\u00BB\u00BC\u00BD\u00BE\u00BF\u00C0\u00C1\u00C2".toCharArray();
		}
		private static final char[] GETOUTPUT16_DE50 = getOutput16_DE50();
		private static final char[] getOutput16_DE50() {
			return "\u00D1\u00D2\u00D3\u00D4\u00CE\u00CD\u00D0\u00CF\u0000\u0000\u0000\u0000\u009B\u009C\u009A\u009D\u0097\u0098\u0096\u0099\u0000\u0000\u0000\u0000\u0000\u0000\u00CB\u00CC\u0000\u0000\u0000\u0000j\u0000\u0000\u0000\u0000k}~".toCharArray();
		}
		private long getOutput16(int input) {
			if (input >= 0xDD3E && input <= 0xDD5B) return GETOUTPUT16_DD3E[input - 0xDD3E];
			if (input >= 0xDE50 && input <= 0xDE77) return GETOUTPUT16_DE50[input - 0xDE50];
			switch (input) {
			case 0xDC4D: return 0x43L;
			case 0xDC4E: return 0x44L;
			case 0xDC53: return 0x24L;
			case 0xDCA3: return 0x4DL;
			case 0xDCEA: return 0x2CL;
			case 0xDCEB: return 0x2DL;
			case 0xDCEC: return 0x2EL;
			case 0xDCED: return 0x2FL;
			case 0xDD6D: return 0x25L;
			case 0xDD6E: return 0x26L;
			case 0xDD6F: return 0x27L;
			case 0xDD71: return 0x4EL;
			case 0xDD7F: return 0x28L;
			case 0xDD82: return 0x2AL;
			case 0xDD83: return 0x2BL;
			case 0xDD89: return 0x21L;
			case 0xDD8E: return 0x40L;
			case 0xDD8F: return 0x42L;
			case 0xDD90: return 0x49L;
			case 0xDD97: return 0x48L;
			case 0xDDAB: return 0x3CL;
			case 0xDDAC: return 0x3DL;
			case 0xDDAE: return 0x37L;
			case 0xDDB0: return 0x38L;
			case 0xDDB2: return 0x39L;
			case 0xDDB3: return 0x3AL;
			case 0xDDB4: return 0x3BL;
			case 0xDDC0: return 0x30L;
			case 0xDDC1: return 0x31L;
			case 0xDDC4: return 0x35L;
			case 0xDDCE: return 0x32L;
			case 0xDDCF: return 0x33L;
			case 0xDDD0: return 0x34L;
			case 0xDDF6: return 0xFBL;
			case 0xDDF7: return 0xFDL;
			case 0xDDF9: return 0xFEL;
			case 0xDE10: return 0x4BL;
			case 0xDF86: return 0xA2L;
			case 0xDF88: return 0xA3L;
			case 0xDF8A: return 0xA4L;
			case 0xDF8B: return 0xA5L;
			case 0xDF8E: return 0xA8L;
			case 0xDF8F: return 0x6FL;
			case 0xDF90: return 0x70L;
			case 0xDF99: return 0x77L;
			case 0xDF9F: return 0x73L;
			case 0xDFC1: return 0xA9L;
			case 0xDFC5: return 0xAAL;
			case 0xDFCB: return 0xACL;
			case 0xDFCF: return 0xADL;
			case 0xDFD1: return 0xAFL;
			case 0xDFD3: return 0xAEL;
			}
			return 0;
		}
		private long getOutput17(int input) {
			switch (input) {
			case 0xFE0E: return 0x43L;
			case 0xFE0F: return 0x43L;
			}
			return 0;
		}
		private long getOutput18(int input) {
			switch (input) {
			case 0xFE0E: return 0x44L;
			case 0xFE0F: return 0x44L;
			}
			return 0;
		}
		private long getOutput19(int input) {
			switch (input) {
			case 0xFE0E: return 0x24L;
			case 0xFE0F: return 0x24L;
			}
			return 0;
		}
		private long getOutput20(int input) {
			switch (input) {
			case 0xFE0E: return 0x4DL;
			case 0xFE0F: return 0x4DL;
			}
			return 0;
		}
		private long getOutput21(int input) {
			switch (input) {
			case 0xFE0E: return 0x2CL;
			case 0xFE0F: return 0x2CL;
			}
			return 0;
		}
		private long getOutput22(int input) {
			switch (input) {
			case 0xFE0E: return 0x2DL;
			case 0xFE0F: return 0x2DL;
			}
			return 0;
		}
		private long getOutput23(int input) {
			switch (input) {
			case 0xFE0E: return 0x2EL;
			case 0xFE0F: return 0x2EL;
			}
			return 0;
		}
		private long getOutput24(int input) {
			switch (input) {
			case 0xFE0E: return 0x2FL;
			case 0xFE0F: return 0x2FL;
			}
			return 0;
		}
		private long getOutput25(int input) {
			switch (input) {
			case 0xFE0E: return 0xB7L;
			case 0xFE0F: return 0xB7L;
			}
			return 0;
		}
		private long getOutput26(int input) {
			switch (input) {
			case 0xFE0E: return 0xB8L;
			case 0xFE0F: return 0xB8L;
			}
			return 0;
		}
		private long getOutput27(int input) {
			switch (input) {
			case 0xFE0E: return 0xB9L;
			case 0xFE0F: return 0xB9L;
			}
			return 0;
		}
		private long getOutput28(int input) {
			switch (input) {
			case 0xFE0E: return 0xBAL;
			case 0xFE0F: return 0xBAL;
			}
			return 0;
		}
		private long getOutput29(int input) {
			switch (input) {
			case 0xFE0E: return 0xBBL;
			case 0xFE0F: return 0xBBL;
			}
			return 0;
		}
		private long getOutput30(int input) {
			switch (input) {
			case 0xFE0E: return 0xBCL;
			case 0xFE0F: return 0xBCL;
			}
			return 0;
		}
		private long getOutput31(int input) {
			switch (input) {
			case 0xFE0E: return 0xBDL;
			case 0xFE0F: return 0xBDL;
			}
			return 0;
		}
		private long getOutput32(int input) {
			switch (input) {
			case 0xFE0E: return 0xBEL;
			case 0xFE0F: return 0xBEL;
			}
			return 0;
		}
		private long getOutput33(int input) {
			switch (input) {
			case 0xFE0E: return 0xBFL;
			case 0xFE0F: return 0xBFL;
			}
			return 0;
		}
		private long getOutput34(int input) {
			switch (input) {
			case 0xFE0E: return 0xC0L;
			case 0xFE0F: return 0xC0L;
			}
			return 0;
		}
		private long getOutput35(int input) {
			switch (input) {
			case 0xFE0E: return 0xC1L;
			case 0xFE0F: return 0xC1L;
			}
			return 0;
		}
		private long getOutput36(int input) {
			switch (input) {
			case 0xFE0E: return 0xC2L;
			case 0xFE0F: return 0xC2L;
			}
			return 0;
		}
		private long getOutput37(int input) {
			switch (input) {
			case 0xFE0E: return 0x4BL;
			case 0xFE0F: return 0x4BL;
			}
			return 0;
		}
		private static final char[] GETOUTPUT38_DC68 = getOutput38_DC68();
		private static final char[] getOutput38_DC68() {
			return "\u00DF\u00E1\u00E0\u00E2\u00E3\u00E4\u00E6\u00E5\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00E7\u00E9\u00E8\u00EA\u00EB\u00EC\u00EE\u00ED".toCharArray();
		}
		private long getOutput38(int input) {
			if (input >= 0xDC68 && input <= 0xDC7F) return GETOUTPUT38_DC68[input - 0xDC68];
			switch (input) {
			case 0xDCAC: return 0xF9L;
			case 0xDCAD: return 0xFAL;
			}
			return 0;
		}
		protected long getOutput(int state, int input) {
			switch (state) {
			case 0: return getOutput0(input);
			case 1: return getOutput1(input);
			case 2: return getOutput2(input);
			case 3: return getOutput3(input);
			case 4: return getOutput4(input);
			case 5: return getOutput5(input);
			case 6: return getOutput6(input);
			case 7: return getOutput7(input);
			case 8: return getOutput8(input);
			case 9: return getOutput9(input);
			case 10: return getOutput10(input);
			case 11: return getOutput11(input);
			case 12: return getOutput12(input);
			case 13: return getOutput13(input);
			case 14: return getOutput14(input);
			case 15: return getOutput15(input);
			case 16: return getOutput16(input);
			case 17: return getOutput17(input);
			case 18: return getOutput18(input);
			case 19: return getOutput19(input);
			case 20: return getOutput20(input);
			case 21: return getOutput21(input);
			case 22: return getOutput22(input);
			case 23: return getOutput23(input);
			case 24: return getOutput24(input);
			case 25: return getOutput25(input);
			case 26: return getOutput26(input);
			case 27: return getOutput27(input);
			case 28: return getOutput28(input);
			case 29: return getOutput29(input);
			case 30: return getOutput30(input);
			case 31: return getOutput31(input);
			case 32: return getOutput32(input);
			case 33: return getOutput33(input);
			case 34: return getOutput34(input);
			case 35: return getOutput35(input);
			case 36: return getOutput36(input);
			case 37: return getOutput37(input);
			case 38: return getOutput38(input);
			default: return 0;
			}
		}
	}
}
