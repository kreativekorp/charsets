package com.kreative.charset.generated;

import com.kreative.charset.TableCharsetDecoder;
import com.kreative.charset.TableCharsetEncoder;
import java.nio.charset.Charset;

public class XMsWingdings2Charset extends Charset {
	public XMsWingdings2Charset() {
		super("x-ms-wingdings-2", new String[]{});
	}

	public boolean contains(Charset cs) {
		return false;
	}

	public TableCharsetDecoder newDecoder() {
		return new XMsWingdings2CharsetDecoder(this);
	}

	public TableCharsetEncoder newEncoder() {
		return new XMsWingdings2CharsetEncoder(this);
	}

	private static final class XMsWingdings2CharsetDecoder extends TableCharsetDecoder {
		private XMsWingdings2CharsetDecoder(Charset cs) {
			super(cs, 1.652f, 3f, 1);
		}
		protected int getNextState(int state, int input) {
			return 0;
		}
		private static final long[] GETOUTPUT0_20 = getOutput0_20();
		private static final long[] getOutput0_20() {
			return new long[] {
				0x20L, 0xDD8AD83DL, 0xDD8BD83DL, 0xDD8CD83DL, 0xDD8DD83DL, 0x2704L, 0x2700L, 0xDD7ED83DL, 0xDD7DD83DL, 0xDDC5D83DL, 0xDDC6D83DL, 0xDDC7D83DL, 0xDDC8D83DL, 0xDDC9D83DL, 0xDDCAD83DL, 0xDDCBD83DL,
				0xDDCCD83DL, 0xDDCDD83DL, 0xFE0EDCCBD83DL, 0xDDD1D83DL, 0xDDD4D83DL, 0xDDB5D83DL, 0xDDB6D83DL, 0xDDB7D83DL, 0xDDB8D83DL, 0xDDADD83DL, 0xDDAFD83DL, 0xDDB1D83DL, 0xDD92D83DL, 0xDD93D83DL, 0xDD98D83DL, 0xDD99D83DL,
				0xDD9AD83DL, 0xDD9BD83DL, 0xFE0EDC48D83DL, 0xFE0EDC49D83DL, 0xDD9CD83DL, 0xDD9DD83DL, 0xDD9ED83DL, 0xDD9FD83DL, 0xDDA0D83DL, 0xDDA1D83DL, 0xFE0EDC46D83DL, 0xFE0EDC47D83DL, 0xDDA2D83DL, 0xDDA3D83DL, 0xDD91D83DL, 0xDDF4D83DL,
				0xDDF8D83DL, 0xDDF5D83DL, 0x2611L, 0x2BBDL, 0x2612L, 0x2BBEL, 0x2BBFL, 0xDEC7D83DL, 0x29B8L, 0xDE71D83DL, 0xDE74D83DL, 0xDE72D83DL, 0xDE73D83DL, 0x203DL, 0xDE79D83DL, 0xDE7AD83DL,
				0xDE7BD83DL, 0xDE66D83DL, 0xDE64D83DL, 0xDE65D83DL, 0xDE67D83DL, 0xDE5AD83DL, 0xDE58D83DL, 0xDE59D83DL, 0xDE5BD83DL, 0x24EAL, 0x2460L, 0x2461L, 0x2462L, 0x2463L, 0x2464L, 0x2465L,
				0x2466L, 0x2467L, 0x2468L, 0x2469L, 0x24FFL, 0x2776L, 0x2777L, 0x2778L, 0x2779L, 0x277AL, 0x277BL, 0x277CL, 0x277DL, 0x277EL, 0x277FL, 0x7FL,
				0x2609L, 0xFE0EDF15D83CL, 0x263DL, 0x263EL, 0x2E3FL, 0x271DL, 0xDD47D83DL, 0xFE0EDD5CD83DL, 0xFE0EDD5DD83DL, 0xFE0EDD5ED83DL, 0xFE0EDD5FD83DL, 0xFE0EDD60D83DL, 0xFE0EDD61D83DL, 0xFE0EDD62D83DL, 0xFE0EDD63D83DL, 0xFE0EDD64D83DL,
				0xFE0EDD65D83DL, 0xFE0EDD66D83DL, 0xFE0EDD67D83DL, 0xDE68D83DL, 0xDE69D83DL, 0x22C5L, 0xDF84D83DL, 0x2981L, 0x25CFL, 0x25CBL, 0xDF85D83DL, 0xDF87D83DL, 0xDF89D83DL, 0x2299L, 0x29BFL, 0xDF8CD83DL,
				0xDF8DD83DL, 0xFE0E25FEL, 0x25A0L, 0x25A1L, 0xDF91D83DL, 0xDF92D83DL, 0xDF93D83DL, 0xDF94D83DL, 0x25A3L, 0xDF95D83DL, 0xDF96D83DL, 0xDF97D83DL, 0xDF98D83DL, 0x2B29L, 0x2B25L, 0x25C7L,
				0xDF9AD83DL, 0x25C8L, 0xDF9BD83DL, 0xDF9CD83DL, 0xDF9DD83DL, 0xDF9ED83DL, 0x2B2AL, 0x2B27L, 0x25CAL, 0xDFA0D83DL, 0x25D6L, 0x25D7L, 0x2BCAL, 0x2BCBL, 0x2BC0L, 0x2BC1L,
				0x2B1FL, 0x2BC2L, 0x2B23L, 0x2B22L, 0x2BC3L, 0x2BC4L, 0xDFA1D83DL, 0xDFA2D83DL, 0xDFA3D83DL, 0xDFA4D83DL, 0xDFA5D83DL, 0xDFA6D83DL, 0xDFA7D83DL, 0xDFA8D83DL, 0xDFA9D83DL, 0xDFAAD83DL,
				0xDFABD83DL, 0xDFACD83DL, 0xDFADD83DL, 0xDFAED83DL, 0xDFAFD83DL, 0xDFB0D83DL, 0xDFB1D83DL, 0xDFB2D83DL, 0xDFB3D83DL, 0xDFB4D83DL, 0xDFB5D83DL, 0xDFB6D83DL, 0xDFB7D83DL, 0xDFB8D83DL, 0xDFB9D83DL, 0xDFBAD83DL,
				0xDFBBD83DL, 0xDFBCD83DL, 0xDFBDD83DL, 0xDFBED83DL, 0xDFBFD83DL, 0xDFC0D83DL, 0xDFC2D83DL, 0xDFC4D83DL, 0xDFC6D83DL, 0xDFC9D83DL, 0xDFCAD83DL, 0x2736L, 0xDFCCD83DL, 0xDFCED83DL, 0xDFD0D83DL, 0xDFD2D83DL,
				0x2739L, 0xDFC3D83DL, 0xDFC7D83DL, 0x272FL, 0xDFCDD83DL, 0xDFD4D83DL, 0x2BCCL, 0x2BCDL, 0x203BL, 0x2042L,
			};
		}
		private long getOutput0(int input) {
			if (input >= 0x0 && input <= 0x1F) return CommonSubtables.DAC0[input - 0x0];
			if (input >= 0x20 && input <= 0xF9) return GETOUTPUT0_20[input - 0x20];
			return 0;
		}
		protected long getOutput(int state, int input) {
			switch (state) {
			case 0: return getOutput0(input);
			default: return 0;
			}
		}
	}

	private static final class XMsWingdings2CharsetEncoder extends TableCharsetEncoder {
		private XMsWingdings2CharsetEncoder(Charset cs) {
			super(cs, 1f, 1f, new byte[]{32}, 3);
		}
		private int getNextState0(int input) {
			switch (input) {
			case 0x25FE: return 0x1;
			case 0xD83C: return 0x2;
			case 0xD83D: return 0x4;
			}
			return 0;
		}
		private int getNextState2(int input) {
			switch (input) {
			case 0xDF15: return 0x3;
			}
			return 0;
		}
		private int getNextState4(int input) {
			switch (input) {
			case 0xDC46: return 0x5;
			case 0xDC47: return 0x6;
			case 0xDC48: return 0x7;
			case 0xDC49: return 0x8;
			case 0xDCCB: return 0x9;
			case 0xDD5C: return 0xA;
			case 0xDD5D: return 0xB;
			case 0xDD5E: return 0xC;
			case 0xDD5F: return 0xD;
			case 0xDD60: return 0xE;
			case 0xDD61: return 0xF;
			case 0xDD62: return 0x10;
			case 0xDD63: return 0x11;
			case 0xDD64: return 0x12;
			case 0xDD65: return 0x13;
			case 0xDD66: return 0x14;
			case 0xDD67: return 0x15;
			}
			return 0;
		}
		protected int getNextState(int state, int input) {
			switch (state) {
			case 0: return getNextState0(input);
			case 2: return getNextState2(input);
			case 4: return getNextState4(input);
			default: return 0;
			}
		}
		private long getOutput0(int input) {
			if (input >= 0x0 && input <= 0x1F) return CommonSubtables.EAC0[input - 0x0];
			switch (input) {
			case 0x20: return 0x20L;
			case 0x7F: return 0x7FL;
			case 0x203B: return 0xF8L;
			case 0x203D: return 0x5DL;
			case 0x2042: return 0xF9L;
			case 0x2299: return 0x9DL;
			case 0x22C5: return 0x95L;
			case 0x2460: return 0x6AL;
			case 0x2461: return 0x6BL;
			case 0x2462: return 0x6CL;
			case 0x2463: return 0x6DL;
			case 0x2464: return 0x6EL;
			case 0x2465: return 0x6FL;
			case 0x2466: return 0x70L;
			case 0x2467: return 0x71L;
			case 0x2468: return 0x72L;
			case 0x2469: return 0x73L;
			case 0x24EA: return 0x69L;
			case 0x24FF: return 0x74L;
			case 0x25A0: return 0xA2L;
			case 0x25A1: return 0xA3L;
			case 0x25A3: return 0xA8L;
			case 0x25C7: return 0xAFL;
			case 0x25C8: return 0xB1L;
			case 0x25CA: return 0xB8L;
			case 0x25CB: return 0x99L;
			case 0x25CF: return 0x98L;
			case 0x25D6: return 0xBAL;
			case 0x25D7: return 0xBBL;
			case 0x25FE: return 0xA1L;
			case 0x2609: return 0x80L;
			case 0x2611: return 0x52L;
			case 0x2612: return 0x54L;
			case 0x263D: return 0x82L;
			case 0x263E: return 0x83L;
			case 0x2700: return 0x26L;
			case 0x2704: return 0x25L;
			case 0x271D: return 0x85L;
			case 0x272F: return 0xF3L;
			case 0x2736: return 0xEBL;
			case 0x2739: return 0xF0L;
			case 0x2776: return 0x75L;
			case 0x2777: return 0x76L;
			case 0x2778: return 0x77L;
			case 0x2779: return 0x78L;
			case 0x277A: return 0x79L;
			case 0x277B: return 0x7AL;
			case 0x277C: return 0x7BL;
			case 0x277D: return 0x7CL;
			case 0x277E: return 0x7DL;
			case 0x277F: return 0x7EL;
			case 0x2981: return 0x97L;
			case 0x29B8: return 0x58L;
			case 0x29BF: return 0x9EL;
			case 0x2B1F: return 0xC0L;
			case 0x2B22: return 0xC3L;
			case 0x2B23: return 0xC2L;
			case 0x2B25: return 0xAEL;
			case 0x2B27: return 0xB7L;
			case 0x2B29: return 0xADL;
			case 0x2B2A: return 0xB6L;
			case 0x2BBD: return 0x53L;
			case 0x2BBE: return 0x55L;
			case 0x2BBF: return 0x56L;
			case 0x2BC0: return 0xBEL;
			case 0x2BC1: return 0xBFL;
			case 0x2BC2: return 0xC1L;
			case 0x2BC3: return 0xC4L;
			case 0x2BC4: return 0xC5L;
			case 0x2BCA: return 0xBCL;
			case 0x2BCB: return 0xBDL;
			case 0x2BCC: return 0xF6L;
			case 0x2BCD: return 0xF7L;
			case 0x2E3F: return 0x84L;
			}
			return 0;
		}
		private long getOutput1(int input) {
			switch (input) {
			case 0xFE0E: return 0xA1L;
			case 0xFE0F: return 0xA1L;
			}
			return 0;
		}
		private long getOutput2(int input) {
			switch (input) {
			case 0xDF15: return 0x81L;
			}
			return 0;
		}
		private long getOutput3(int input) {
			switch (input) {
			case 0xFE0E: return 0x81L;
			case 0xFE0F: return 0x81L;
			}
			return 0;
		}
		private static final char[] GETOUTPUT4_DD7D = getOutput4_DD7D();
		private static final char[] getOutput4_DD7D() {
			return "(\'\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000!\"#$\u0000\u0000\u0000N<=\u0000\u0000\u0000\u0000>?@ADEFGHILM\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00009\u0000:\u0000;\u0000\u0000\u00005678\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000)*+,-./01\u0000\u0000\u00003\u0000\u00004".toCharArray();
		}
		private static final char[] GETOUTPUT4_DE58 = getOutput4_DE58();
		private static final char[] getOutput4_DE58() {
			return "fgeh\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000bcad\u0093\u0094\u0000\u0000\u0000\u0000\u0000\u0000\u0000Y[\\Z\u0000\u0000\u0000\u0000^_`".toCharArray();
		}
		private static final char[] GETOUTPUT4_DF84 = getOutput4_DF84();
		private static final char[] getOutput4_DF84() {
			return "\u0096\u009A\u0000\u009B\u0000\u009C\u0000\u0000\u009F\u00A0\u0000\u0000\u0000\u00A4\u00A5\u00A6\u00A7\u00A9\u00AA\u00AB\u00AC\u0000\u00B0\u00B2\u00B3\u00B4\u00B5\u0000\u00B9".toCharArray();
		}
		private long getOutput4(int input) {
			if (input >= 0xDD7D && input <= 0xDDD4) return GETOUTPUT4_DD7D[input - 0xDD7D];
			if (input >= 0xDE58 && input <= 0xDE7B) return GETOUTPUT4_DE58[input - 0xDE58];
			if (input >= 0xDFA1 && input <= 0xDFC0) return input - 0xDFA1 + 0xC6;
			if (input >= 0xDF84 && input <= 0xDFA0) return GETOUTPUT4_DF84[input - 0xDF84];
			switch (input) {
			case 0xDC46: return 0x4AL;
			case 0xDC47: return 0x4BL;
			case 0xDC48: return 0x42L;
			case 0xDC49: return 0x43L;
			case 0xDCCB: return 0x32L;
			case 0xDD47: return 0x86L;
			case 0xDD5C: return 0x87L;
			case 0xDD5D: return 0x88L;
			case 0xDD5E: return 0x89L;
			case 0xDD5F: return 0x8AL;
			case 0xDD60: return 0x8BL;
			case 0xDD61: return 0x8CL;
			case 0xDD62: return 0x8DL;
			case 0xDD63: return 0x8EL;
			case 0xDD64: return 0x8FL;
			case 0xDD65: return 0x90L;
			case 0xDD66: return 0x91L;
			case 0xDD67: return 0x92L;
			case 0xDDF4: return 0x4FL;
			case 0xDDF5: return 0x51L;
			case 0xDDF8: return 0x50L;
			case 0xDEC7: return 0x57L;
			case 0xDFC2: return 0xE6L;
			case 0xDFC3: return 0xF1L;
			case 0xDFC4: return 0xE7L;
			case 0xDFC6: return 0xE8L;
			case 0xDFC7: return 0xF2L;
			case 0xDFC9: return 0xE9L;
			case 0xDFCA: return 0xEAL;
			case 0xDFCC: return 0xECL;
			case 0xDFCD: return 0xF4L;
			case 0xDFCE: return 0xEDL;
			case 0xDFD0: return 0xEEL;
			case 0xDFD2: return 0xEFL;
			case 0xDFD4: return 0xF5L;
			}
			return 0;
		}
		private long getOutput5(int input) {
			switch (input) {
			case 0xFE0E: return 0x4AL;
			case 0xFE0F: return 0x4AL;
			}
			return 0;
		}
		private long getOutput6(int input) {
			switch (input) {
			case 0xFE0E: return 0x4BL;
			case 0xFE0F: return 0x4BL;
			}
			return 0;
		}
		private long getOutput7(int input) {
			switch (input) {
			case 0xFE0E: return 0x42L;
			case 0xFE0F: return 0x42L;
			}
			return 0;
		}
		private long getOutput8(int input) {
			switch (input) {
			case 0xFE0E: return 0x43L;
			case 0xFE0F: return 0x43L;
			}
			return 0;
		}
		private long getOutput9(int input) {
			switch (input) {
			case 0xFE0E: return 0x32L;
			case 0xFE0F: return 0x32L;
			}
			return 0;
		}
		private long getOutput10(int input) {
			switch (input) {
			case 0xFE0E: return 0x87L;
			case 0xFE0F: return 0x87L;
			}
			return 0;
		}
		private long getOutput11(int input) {
			switch (input) {
			case 0xFE0E: return 0x88L;
			case 0xFE0F: return 0x88L;
			}
			return 0;
		}
		private long getOutput12(int input) {
			switch (input) {
			case 0xFE0E: return 0x89L;
			case 0xFE0F: return 0x89L;
			}
			return 0;
		}
		private long getOutput13(int input) {
			switch (input) {
			case 0xFE0E: return 0x8AL;
			case 0xFE0F: return 0x8AL;
			}
			return 0;
		}
		private long getOutput14(int input) {
			switch (input) {
			case 0xFE0E: return 0x8BL;
			case 0xFE0F: return 0x8BL;
			}
			return 0;
		}
		private long getOutput15(int input) {
			switch (input) {
			case 0xFE0E: return 0x8CL;
			case 0xFE0F: return 0x8CL;
			}
			return 0;
		}
		private long getOutput16(int input) {
			switch (input) {
			case 0xFE0E: return 0x8DL;
			case 0xFE0F: return 0x8DL;
			}
			return 0;
		}
		private long getOutput17(int input) {
			switch (input) {
			case 0xFE0E: return 0x8EL;
			case 0xFE0F: return 0x8EL;
			}
			return 0;
		}
		private long getOutput18(int input) {
			switch (input) {
			case 0xFE0E: return 0x8FL;
			case 0xFE0F: return 0x8FL;
			}
			return 0;
		}
		private long getOutput19(int input) {
			switch (input) {
			case 0xFE0E: return 0x90L;
			case 0xFE0F: return 0x90L;
			}
			return 0;
		}
		private long getOutput20(int input) {
			switch (input) {
			case 0xFE0E: return 0x91L;
			case 0xFE0F: return 0x91L;
			}
			return 0;
		}
		private long getOutput21(int input) {
			switch (input) {
			case 0xFE0E: return 0x92L;
			case 0xFE0F: return 0x92L;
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
			default: return 0;
			}
		}
	}
}
