package com.kreative.charset.generated;

import com.kreative.charset.TableCharsetDecoder;
import com.kreative.charset.TableCharsetEncoder;
import java.nio.charset.Charset;

public class XMsWebdingsCharset extends Charset {
	public XMsWebdingsCharset() {
		super("x-ms-webdings", new String[]{});
	}

	public boolean contains(Charset cs) {
		return false;
	}

	public TableCharsetDecoder newDecoder() {
		return new XMsWebdingsCharsetDecoder(this);
	}

	public TableCharsetEncoder newEncoder() {
		return new XMsWebdingsCharsetEncoder(this);
	}

	private static final class XMsWebdingsCharsetDecoder extends TableCharsetDecoder {
		private XMsWebdingsCharsetDecoder(Charset cs) {
			super(cs, 1.99219f, 3f, 1);
		}
		protected int getNextState(int state, int input) {
			return 0;
		}
		private static final long[] GETOUTPUT0_20 = getOutput0_20();
		private static final long[] getOutput0_20() {
			return new long[] {
				0x20L, 0xDD77D83DL, 0xDD78D83DL, 0xDD72D83DL, 0xDD76D83DL, 0xFE0EDFC6D83CL, 0xDF96D83CL, 0xDD87D83DL, 0xDDE8D83DL, 0xDDE9D83DL, 0xDDF0D83DL, 0xDDF1D83DL, 0xDF36D83CL, 0xDF97D83CL, 0xDE7ED83DL, 0xDE7CD83DL,
				0xDDD5D83DL, 0xDDD6D83DL, 0xDDD7D83DL, 0x23F4L, 0x23F5L, 0x23F6L, 0x23F7L, 0xFE0E23EAL, 0xFE0E23E9L, 0x23EEL, 0x23EDL, 0x23F8L, 0x23F9L, 0x23FAL, 0xDDDAD83DL, 0xDDF3D83DL,
				0xDEE0D83DL, 0xDFD7D83CL, 0xDFD8D83CL, 0xDFD9D83CL, 0xDFDAD83CL, 0xDFDCD83CL, 0xFE0EDFEDD83CL, 0xDFDBD83CL, 0xFE0EDFE0D83CL, 0xDFD6D83CL, 0xDFDDD83CL, 0xDEE3D83DL, 0xFE0EDD0DD83DL, 0xDFD4D83CL, 0xDC41D83DL, 0xFE0EDC42D83DL,
				0xDFDED83CL, 0xDFD5D83CL, 0xDEE4D83DL, 0xDFDFD83CL, 0xDEF3D83DL, 0xDD6CD83DL, 0xDD6BD83DL, 0xDD68D83DL, 0xFE0EDD08D83DL, 0xDF94D83CL, 0xDF95D83CL, 0xDDECD83DL, 0xDE7DD83DL, 0xDDEDD83DL, 0xDDEAD83DL, 0xDDEBD83DL,
				0x2B94L, 0x2714L, 0xFE0EDEB2D83DL, 0xFE0E2B1CL, 0xDEE1D83DL, 0xFE0EDCE6D83DL, 0xDEF1D83DL, 0xFE0E2B1BL, 0xFE0EDE91D83DL, 0xDEC8D83DL, 0xDEE9D83DL, 0xDEF0D83DL, 0xDFC8D83DL, 0xDD74D83DL, 0x2B24L, 0xDEE5D83DL,
				0xFE0EDE94D83DL, 0xDDD8D83DL, 0xDDD9D83DL, 0xFE0E2753L, 0xDEF2D83DL, 0xFE0EDE87D83DL, 0xFE0EDE8DD83DL, 0xFE0E26F3L, 0x29B8L, 0x2296L, 0xFE0EDEADD83DL, 0xDDEED83DL, 0x23D0L, 0xDDEFD83DL, 0xDDF2D83DL, 0x7FL,
				0xFE0EDEB9D83DL, 0xFE0EDEBAD83DL, 0xDEC9D83DL, 0xDECAD83DL, 0xFE0EDEBCD83DL, 0xFE0EDC7DD83DL, 0xDFCBD83CL, 0x26F7L, 0xFE0EDFC2D83CL, 0xDFCCD83CL, 0xFE0EDFCAD83CL, 0xFE0EDFC4D83CL, 0xDFCDD83CL, 0xDFCED83CL, 0xFE0EDE98D83DL, 0xDDE0D83DL,
				0xDEE2D83DL, 0xFE0EDCB0D83DL, 0xDFF7D83CL, 0xFE0EDCB3D83DL, 0xFE0EDC6AD83DL, 0xDDE1D83DL, 0xDDE2D83DL, 0xDDE3D83DL, 0x272FL, 0xDD84D83DL, 0xDD85D83DL, 0xDD83D83DL, 0xDD86D83DL, 0xDDB9D83DL, 0xDDBAD83DL, 0xDDBBD83DL,
				0xDD75D83DL, 0xDD70D83DL, 0xDDBDD83DL, 0xDDBED83DL, 0xFE0EDCCBD83DL, 0xDDD2D83DL, 0xDDD3D83DL, 0xDD6ED83DL, 0xFE0EDCDAD83DL, 0xDDDED83DL, 0xDDDFD83DL, 0xDDC3D83DL, 0xDDC2D83DL, 0xDDBCD83DL, 0xFE0EDFADD83CL, 0xDF9CD83CL,
				0xDF98D83CL, 0xDF99D83CL, 0xFE0EDFA7D83CL, 0xFE0EDCBFD83DL, 0xDF9ED83CL, 0xFE0EDCF7D83DL, 0xDF9FD83CL, 0xFE0EDFACD83CL, 0xDCFDD83DL, 0xFE0EDCF9D83DL, 0xDCFED83DL, 0xFE0EDCFBD83DL, 0xDF9AD83CL, 0xDF9BD83CL, 0xFE0EDCFAD83DL, 0xFE0EDCBBD83DL,
				0xDDA5D83DL, 0xDDA6D83DL, 0xDDA7D83DL, 0xDD79D83DL, 0xFE0EDFAED83CL, 0xDD7BD83DL, 0xDD7CD83DL, 0xFE0EDCDFD83DL, 0xDD81D83DL, 0xDD80D83DL, 0xDDA8D83DL, 0xDDA9D83DL, 0xDDBFD83DL, 0xDDAAD83DL, 0xDDDCD83DL, 0xFE0EDD12D83DL,
				0xFE0EDD13D83DL, 0xDDDDD83DL, 0xFE0EDCE5D83DL, 0xFE0EDCE4D83DL, 0xDD73D83DL, 0xDF23D83CL, 0xDF24D83CL, 0xDF25D83CL, 0xDF26D83CL, 0x2601L, 0xDF28D83CL, 0xDF27D83CL, 0xDF29D83CL, 0xDF2AD83CL, 0xDF2CD83CL, 0xDF2BD83CL,
				0xFE0EDF1CD83CL, 0xDF21D83CL, 0xDECBD83DL, 0xDECFD83DL, 0xDF7DD83CL, 0xFE0EDF78D83CL, 0xDECED83DL, 0xDECDD83DL, 0x24C5L, 0xFE0E267FL, 0xDEC6D83DL, 0xDD88D83DL, 0xFE0EDF93D83CL, 0xDDE4D83DL, 0xDDE5D83DL, 0xDDE6D83DL,
				0xDDE7D83DL, 0xDEEAD83DL, 0xDC3FD83DL, 0xFE0EDC26D83DL, 0xFE0EDC1FD83DL, 0xFE0EDC15D83DL, 0xFE0EDC08D83DL, 0xDE6CD83DL, 0xDE6ED83DL, 0xDE6DD83DL, 0xDE6FD83DL, 0xDDFAD83DL, 0xFE0EDF0DD83CL, 0xFE0EDF0FD83CL, 0xFE0EDF0ED83CL, 0xDD4AD83DL,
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

	private static final class XMsWebdingsCharsetEncoder extends TableCharsetEncoder {
		private XMsWebdingsCharsetEncoder(Charset cs) {
			super(cs, 1f, 1f, new byte[]{115}, 3);
		}
		private int getNextState0(int input) {
			switch (input) {
			case 0x23E9: return 0x1;
			case 0x23EA: return 0x2;
			case 0x267F: return 0x3;
			case 0x26F3: return 0x4;
			case 0x2753: return 0x5;
			case 0x2B1B: return 0x6;
			case 0x2B1C: return 0x7;
			case 0xD83C: return 0x8;
			case 0xD83D: return 0x19;
			}
			return 0;
		}
		private int getNextState8(int input) {
			switch (input) {
			case 0xDF0D: return 0x9;
			case 0xDF0E: return 0xA;
			case 0xDF0F: return 0xB;
			case 0xDF1C: return 0xC;
			case 0xDF78: return 0xD;
			case 0xDF93: return 0xE;
			case 0xDFA7: return 0xF;
			case 0xDFAC: return 0x10;
			case 0xDFAD: return 0x11;
			case 0xDFAE: return 0x12;
			case 0xDFC2: return 0x13;
			case 0xDFC4: return 0x14;
			case 0xDFC6: return 0x15;
			case 0xDFCA: return 0x16;
			case 0xDFE0: return 0x17;
			case 0xDFED: return 0x18;
			}
			return 0;
		}
		private static final char[] GETNEXTSTATE25_DCB0 = getNextState25_DCB0();
		private static final char[] getNextState25_DCB0() {
			return "!\u0000\u0000\"\u0000\u0000\u0000\u0000\u0000\u0000\u0000#\u0000\u0000\u0000$\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000%\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000&\u0000\u0000\u0000\u0000\'\u0000\u0000\u0000\u0000()*\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000+\u0000,-.\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000/\u0000\u0000\u0000\u00000\u0000\u0000\u0000\u000012".toCharArray();
		}
		private int getNextState25(int input) {
			if (input >= 0xDCB0 && input <= 0xDD13) return GETNEXTSTATE25_DCB0[input - 0xDCB0];
			switch (input) {
			case 0xDC08: return 0x1A;
			case 0xDC15: return 0x1B;
			case 0xDC1F: return 0x1C;
			case 0xDC26: return 0x1D;
			case 0xDC42: return 0x1E;
			case 0xDC6A: return 0x1F;
			case 0xDC7D: return 0x20;
			case 0xDE87: return 0x33;
			case 0xDE8D: return 0x34;
			case 0xDE91: return 0x35;
			case 0xDE94: return 0x36;
			case 0xDE98: return 0x37;
			case 0xDEAD: return 0x38;
			case 0xDEB2: return 0x39;
			case 0xDEB9: return 0x3A;
			case 0xDEBA: return 0x3B;
			case 0xDEBC: return 0x3C;
			}
			return 0;
		}
		protected int getNextState(int state, int input) {
			switch (state) {
			case 0: return getNextState0(input);
			case 8: return getNextState8(input);
			case 25: return getNextState25(input);
			default: return 0;
			}
		}
		private long getOutput0(int input) {
			if (input >= 0x0 && input <= 0x1F) return CommonSubtables.EAC0[input - 0x0];
			switch (input) {
			case 0x20: return 0x20L;
			case 0x7F: return 0x7FL;
			case 0x2296: return 0x79L;
			case 0x23D0: return 0x7CL;
			case 0x23E9: return 0x38L;
			case 0x23EA: return 0x37L;
			case 0x23ED: return 0x3AL;
			case 0x23EE: return 0x39L;
			case 0x23F4: return 0x33L;
			case 0x23F5: return 0x34L;
			case 0x23F6: return 0x35L;
			case 0x23F7: return 0x36L;
			case 0x23F8: return 0x3BL;
			case 0x23F9: return 0x3CL;
			case 0x23FA: return 0x3DL;
			case 0x24C5: return 0xE8L;
			case 0x2601: return 0xD9L;
			case 0x267F: return 0xE9L;
			case 0x26F3: return 0x77L;
			case 0x26F7: return 0x87L;
			case 0x2714: return 0x61L;
			case 0x272F: return 0x98L;
			case 0x2753: return 0x73L;
			case 0x29B8: return 0x78L;
			case 0x2B1B: return 0x67L;
			case 0x2B1C: return 0x63L;
			case 0x2B24: return 0x6EL;
			case 0x2B94: return 0x60L;
			}
			return 0;
		}
		private long getOutput1(int input) {
			switch (input) {
			case 0xFE0E: return 0x38L;
			case 0xFE0F: return 0x38L;
			}
			return 0;
		}
		private long getOutput2(int input) {
			switch (input) {
			case 0xFE0E: return 0x37L;
			case 0xFE0F: return 0x37L;
			}
			return 0;
		}
		private long getOutput3(int input) {
			switch (input) {
			case 0xFE0E: return 0xE9L;
			case 0xFE0F: return 0xE9L;
			}
			return 0;
		}
		private long getOutput4(int input) {
			switch (input) {
			case 0xFE0E: return 0x77L;
			case 0xFE0F: return 0x77L;
			}
			return 0;
		}
		private long getOutput5(int input) {
			switch (input) {
			case 0xFE0E: return 0x73L;
			case 0xFE0F: return 0x73L;
			}
			return 0;
		}
		private long getOutput6(int input) {
			switch (input) {
			case 0xFE0E: return 0x67L;
			case 0xFE0F: return 0x67L;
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
		private static final char[] GETOUTPUT8_DF0D = getOutput8_DF0D();
		private static final char[] getOutput8_DF0D() {
			return "\u00FC\u00FE\u00FD\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00E0\u0000\u0000\u0000\u0000\u00E1\u0000\u00D5\u00D6\u00D7\u00D8\u00DB\u00DA\u00DC\u00DD\u00DF\u00DE\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000,".toCharArray();
		}
		private static final char[] GETOUTPUT8_DF93 = getOutput8_DF93();
		private static final char[] getOutput8_DF93() {
			return "\u00ECYZ&-\u00B0\u00B1\u00BC\u00BD\u00AF\u0000\u00B4\u00B6\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00B2\u0000\u0000\u0000\u0000\u00B7\u00AE\u00C4".toCharArray();
		}
		private static final char[] GETOUTPUT8_DFC2 = getOutput8_DFC2();
		private static final char[] getOutput8_DFC2() {
			return "\u0088\u0000\u008B\u0000%\u0000\u0000\u0000\u008A\u0086\u0089\u008C\u008D\u0000\u0000\u0000\u0000\u0000MQIABCDGEJPSH\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000F\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0092".toCharArray();
		}
		private long getOutput8(int input) {
			if (input >= 0xDF0D && input <= 0xDF36) return GETOUTPUT8_DF0D[input - 0xDF0D];
			if (input >= 0xDF93 && input <= 0xDFAE) return GETOUTPUT8_DF93[input - 0xDF93];
			if (input >= 0xDFC2 && input <= 0xDFF7) return GETOUTPUT8_DFC2[input - 0xDFC2];
			switch (input) {
			case 0xDF78: return 0xE5L;
			case 0xDF7D: return 0xE4L;
			}
			return 0;
		}
		private long getOutput9(int input) {
			switch (input) {
			case 0xFE0E: return 0xFCL;
			case 0xFE0F: return 0xFCL;
			}
			return 0;
		}
		private long getOutput10(int input) {
			switch (input) {
			case 0xFE0E: return 0xFEL;
			case 0xFE0F: return 0xFEL;
			}
			return 0;
		}
		private long getOutput11(int input) {
			switch (input) {
			case 0xFE0E: return 0xFDL;
			case 0xFE0F: return 0xFDL;
			}
			return 0;
		}
		private long getOutput12(int input) {
			switch (input) {
			case 0xFE0E: return 0xE0L;
			case 0xFE0F: return 0xE0L;
			}
			return 0;
		}
		private long getOutput13(int input) {
			switch (input) {
			case 0xFE0E: return 0xE5L;
			case 0xFE0F: return 0xE5L;
			}
			return 0;
		}
		private long getOutput14(int input) {
			switch (input) {
			case 0xFE0E: return 0xECL;
			case 0xFE0F: return 0xECL;
			}
			return 0;
		}
		private long getOutput15(int input) {
			switch (input) {
			case 0xFE0E: return 0xB2L;
			case 0xFE0F: return 0xB2L;
			}
			return 0;
		}
		private long getOutput16(int input) {
			switch (input) {
			case 0xFE0E: return 0xB7L;
			case 0xFE0F: return 0xB7L;
			}
			return 0;
		}
		private long getOutput17(int input) {
			switch (input) {
			case 0xFE0E: return 0xAEL;
			case 0xFE0F: return 0xAEL;
			}
			return 0;
		}
		private long getOutput18(int input) {
			switch (input) {
			case 0xFE0E: return 0xC4L;
			case 0xFE0F: return 0xC4L;
			}
			return 0;
		}
		private long getOutput19(int input) {
			switch (input) {
			case 0xFE0E: return 0x88L;
			case 0xFE0F: return 0x88L;
			}
			return 0;
		}
		private long getOutput20(int input) {
			switch (input) {
			case 0xFE0E: return 0x8BL;
			case 0xFE0F: return 0x8BL;
			}
			return 0;
		}
		private long getOutput21(int input) {
			switch (input) {
			case 0xFE0E: return 0x25L;
			case 0xFE0F: return 0x25L;
			}
			return 0;
		}
		private long getOutput22(int input) {
			switch (input) {
			case 0xFE0E: return 0x8AL;
			case 0xFE0F: return 0x8AL;
			}
			return 0;
		}
		private long getOutput23(int input) {
			switch (input) {
			case 0xFE0E: return 0x48L;
			case 0xFE0F: return 0x48L;
			}
			return 0;
		}
		private long getOutput24(int input) {
			switch (input) {
			case 0xFE0E: return 0x46L;
			case 0xFE0F: return 0x46L;
			}
			return 0;
		}
		private static final char[] GETOUTPUT25_DCB0 = getOutput25_DCB0();
		private static final char[] getOutput25_DCB0() {
			return "\u0091\u0000\u0000\u0093\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00BF\u0000\u0000\u0000\u00B3\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00A4\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00A8\u0000\u0000\u0000\u0000\u00C7\u0000\u0000\u0000\u0000\u00D3\u00D2e\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00B5\u0000\u00B9\u00BE\u00BB\u0000\u00B8\u00BA\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000X\u0000\u0000\u0000\u0000L\u0000\u0000\u0000\u0000\u00CF\u00D0".toCharArray();
		}
		private static final char[] GETOUTPUT25_DD68 = getOutput25_DD68();
		private static final char[] getOutput25_DD68() {
			return "W\u0000\u0000VU\u0000\u00A7\u0000\u00A1\u0000#\u00D4m\u00A0$!\"\u00C3\u0000\u00C5\u00C6\u0000\u0000\u0000\u00C9\u00C8\u0000\u009B\u0099\u009A\u009C\'\u00EB".toCharArray();
		}
		private static final char[] GETOUTPUT25_DDA5 = getOutput25_DDA5();
		private static final char[] getOutput25_DDA5() {
			return "\u00C0\u00C1\u00C2\u00CA\u00CB\u00CD\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u009D\u009E\u009F\u00AD\u00A2\u00A3\u00CC\u0000\u0000\u00AC\u00AB\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00A5\u00A6\u0000012qr>\u0000\u00CE\u00D1\u00A9\u00AA\u008F\u0095\u0096\u0097\u00ED\u00EE\u00EF\u00F0()^_[]{}*+~?\u0000\u0000\u0000\u0000\u0000\u0000\u00FB".toCharArray();
		}
		private static final char[] GETOUTPUT25_DEAD = getOutput25_DEAD();
		private static final char[] getOutput25_DEAD() {
			return "z\u0000\u0000\u0000\u0000b\u0000\u0000\u0000\u0000\u0000\u0000\u0080\u0081\u0000\u0084\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u00EA\u0000i\u0082\u0083\u00E2\u0000\u00E7\u00E6\u00E3\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000@d\u0090KRo\u0000\u0000\u0000j\u00F1\u0000\u0000\u0000\u0000\u0000kftT".toCharArray();
		}
		private long getOutput25(int input) {
			if (input >= 0xDCB0 && input <= 0xDD13) return GETOUTPUT25_DCB0[input - 0xDCB0];
			if (input >= 0xDD68 && input <= 0xDD88) return GETOUTPUT25_DD68[input - 0xDD68];
			if (input >= 0xDDA5 && input <= 0xDDFA) return GETOUTPUT25_DDA5[input - 0xDDA5];
			if (input >= 0xDEAD && input <= 0xDEF3) return GETOUTPUT25_DEAD[input - 0xDEAD];
			switch (input) {
			case 0xDC08: return 0xF6L;
			case 0xDC15: return 0xF5L;
			case 0xDC1F: return 0xF4L;
			case 0xDC26: return 0xF3L;
			case 0xDC3F: return 0xF2L;
			case 0xDC41: return 0x4EL;
			case 0xDC42: return 0x4FL;
			case 0xDC6A: return 0x94L;
			case 0xDC7D: return 0x85L;
			case 0xDD4A: return 0xFF01L;
			case 0xDE6C: return 0xF7L;
			case 0xDE6D: return 0xF9L;
			case 0xDE6E: return 0xF8L;
			case 0xDE6F: return 0xFAL;
			case 0xDE7C: return 0x2FL;
			case 0xDE7D: return 0x5CL;
			case 0xDE7E: return 0x2EL;
			case 0xDE87: return 0x75L;
			case 0xDE8D: return 0x76L;
			case 0xDE91: return 0x68L;
			case 0xDE94: return 0x70L;
			case 0xDE98: return 0x8EL;
			case 0xDFC8: return 0x6CL;
			}
			return 0;
		}
		private long getOutput26(int input) {
			switch (input) {
			case 0xFE0E: return 0xF6L;
			case 0xFE0F: return 0xF6L;
			}
			return 0;
		}
		private long getOutput27(int input) {
			switch (input) {
			case 0xFE0E: return 0xF5L;
			case 0xFE0F: return 0xF5L;
			}
			return 0;
		}
		private long getOutput28(int input) {
			switch (input) {
			case 0xFE0E: return 0xF4L;
			case 0xFE0F: return 0xF4L;
			}
			return 0;
		}
		private long getOutput29(int input) {
			switch (input) {
			case 0xFE0E: return 0xF3L;
			case 0xFE0F: return 0xF3L;
			}
			return 0;
		}
		private long getOutput30(int input) {
			switch (input) {
			case 0xFE0E: return 0x4FL;
			case 0xFE0F: return 0x4FL;
			}
			return 0;
		}
		private long getOutput31(int input) {
			switch (input) {
			case 0xFE0E: return 0x94L;
			case 0xFE0F: return 0x94L;
			}
			return 0;
		}
		private long getOutput32(int input) {
			switch (input) {
			case 0xFE0E: return 0x85L;
			case 0xFE0F: return 0x85L;
			}
			return 0;
		}
		private long getOutput33(int input) {
			switch (input) {
			case 0xFE0E: return 0x91L;
			case 0xFE0F: return 0x91L;
			}
			return 0;
		}
		private long getOutput34(int input) {
			switch (input) {
			case 0xFE0E: return 0x93L;
			case 0xFE0F: return 0x93L;
			}
			return 0;
		}
		private long getOutput35(int input) {
			switch (input) {
			case 0xFE0E: return 0xBFL;
			case 0xFE0F: return 0xBFL;
			}
			return 0;
		}
		private long getOutput36(int input) {
			switch (input) {
			case 0xFE0E: return 0xB3L;
			case 0xFE0F: return 0xB3L;
			}
			return 0;
		}
		private long getOutput37(int input) {
			switch (input) {
			case 0xFE0E: return 0xA4L;
			case 0xFE0F: return 0xA4L;
			}
			return 0;
		}
		private long getOutput38(int input) {
			switch (input) {
			case 0xFE0E: return 0xA8L;
			case 0xFE0F: return 0xA8L;
			}
			return 0;
		}
		private long getOutput39(int input) {
			switch (input) {
			case 0xFE0E: return 0xC7L;
			case 0xFE0F: return 0xC7L;
			}
			return 0;
		}
		private long getOutput40(int input) {
			switch (input) {
			case 0xFE0E: return 0xD3L;
			case 0xFE0F: return 0xD3L;
			}
			return 0;
		}
		private long getOutput41(int input) {
			switch (input) {
			case 0xFE0E: return 0xD2L;
			case 0xFE0F: return 0xD2L;
			}
			return 0;
		}
		private long getOutput42(int input) {
			switch (input) {
			case 0xFE0E: return 0x65L;
			case 0xFE0F: return 0x65L;
			}
			return 0;
		}
		private long getOutput43(int input) {
			switch (input) {
			case 0xFE0E: return 0xB5L;
			case 0xFE0F: return 0xB5L;
			}
			return 0;
		}
		private long getOutput44(int input) {
			switch (input) {
			case 0xFE0E: return 0xB9L;
			case 0xFE0F: return 0xB9L;
			}
			return 0;
		}
		private long getOutput45(int input) {
			switch (input) {
			case 0xFE0E: return 0xBEL;
			case 0xFE0F: return 0xBEL;
			}
			return 0;
		}
		private long getOutput46(int input) {
			switch (input) {
			case 0xFE0E: return 0xBBL;
			case 0xFE0F: return 0xBBL;
			}
			return 0;
		}
		private long getOutput47(int input) {
			switch (input) {
			case 0xFE0E: return 0x58L;
			case 0xFE0F: return 0x58L;
			}
			return 0;
		}
		private long getOutput48(int input) {
			switch (input) {
			case 0xFE0E: return 0x4CL;
			case 0xFE0F: return 0x4CL;
			}
			return 0;
		}
		private long getOutput49(int input) {
			switch (input) {
			case 0xFE0E: return 0xCFL;
			case 0xFE0F: return 0xCFL;
			}
			return 0;
		}
		private long getOutput50(int input) {
			switch (input) {
			case 0xFE0E: return 0xD0L;
			case 0xFE0F: return 0xD0L;
			}
			return 0;
		}
		private long getOutput51(int input) {
			switch (input) {
			case 0xFE0E: return 0x75L;
			case 0xFE0F: return 0x75L;
			}
			return 0;
		}
		private long getOutput52(int input) {
			switch (input) {
			case 0xFE0E: return 0x76L;
			case 0xFE0F: return 0x76L;
			}
			return 0;
		}
		private long getOutput53(int input) {
			switch (input) {
			case 0xFE0E: return 0x68L;
			case 0xFE0F: return 0x68L;
			}
			return 0;
		}
		private long getOutput54(int input) {
			switch (input) {
			case 0xFE0E: return 0x70L;
			case 0xFE0F: return 0x70L;
			}
			return 0;
		}
		private long getOutput55(int input) {
			switch (input) {
			case 0xFE0E: return 0x8EL;
			case 0xFE0F: return 0x8EL;
			}
			return 0;
		}
		private long getOutput56(int input) {
			switch (input) {
			case 0xFE0E: return 0x7AL;
			case 0xFE0F: return 0x7AL;
			}
			return 0;
		}
		private long getOutput57(int input) {
			switch (input) {
			case 0xFE0E: return 0x62L;
			case 0xFE0F: return 0x62L;
			}
			return 0;
		}
		private long getOutput58(int input) {
			switch (input) {
			case 0xFE0E: return 0x80L;
			case 0xFE0F: return 0x80L;
			}
			return 0;
		}
		private long getOutput59(int input) {
			switch (input) {
			case 0xFE0E: return 0x81L;
			case 0xFE0F: return 0x81L;
			}
			return 0;
		}
		private long getOutput60(int input) {
			switch (input) {
			case 0xFE0E: return 0x84L;
			case 0xFE0F: return 0x84L;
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
			case 39: return getOutput39(input);
			case 40: return getOutput40(input);
			case 41: return getOutput41(input);
			case 42: return getOutput42(input);
			case 43: return getOutput43(input);
			case 44: return getOutput44(input);
			case 45: return getOutput45(input);
			case 46: return getOutput46(input);
			case 47: return getOutput47(input);
			case 48: return getOutput48(input);
			case 49: return getOutput49(input);
			case 50: return getOutput50(input);
			case 51: return getOutput51(input);
			case 52: return getOutput52(input);
			case 53: return getOutput53(input);
			case 54: return getOutput54(input);
			case 55: return getOutput55(input);
			case 56: return getOutput56(input);
			case 57: return getOutput57(input);
			case 58: return getOutput58(input);
			case 59: return getOutput59(input);
			case 60: return getOutput60(input);
			default: return 0;
			}
		}
	}
}
