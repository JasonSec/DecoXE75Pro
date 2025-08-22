package io.netty.handler.codec.http;

import io.netty.util.AsciiString;
import kotlin.text.y;
import org.apache.commons.codec.language.l;
import org.bouncycastle.pqc.math.linearalgebra.w;
import pe.h;

public final class HttpHeaderValidationUtil {
    private static final long TOKEN_CHARS_HIGH;
    private static final long TOKEN_CHARS_LOW;

    private static final class BitSet128 {
        private long high;
        private long low;

        private BitSet128() {
        }

        static boolean contains(byte b10, long j10, long j11) {
            if (b10 < 0) {
                return false;
            }
            return b10 < 64 ? 0 != ((1 << b10) & j11) : 0 != (j10 & (1 << (b10 - h.J)));
        }

        /* access modifiers changed from: package-private */
        public BitSet128 bits(char... cArr) {
            for (char c10 : cArr) {
                if (c10 < '@') {
                    this.low = (1 << c10) | this.low;
                } else {
                    this.high = (1 << (c10 - '@')) | this.high;
                }
            }
            return this;
        }

        /* access modifiers changed from: package-private */
        public long high() {
            return this.high;
        }

        /* access modifiers changed from: package-private */
        public long low() {
            return this.low;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: char} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: char} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: char} */
        /* access modifiers changed from: package-private */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public io.netty.handler.codec.http.HttpHeaderValidationUtil.BitSet128 range(char r6, char r7) {
            /*
                r5 = this;
            L_0x0000:
                if (r6 > r7) goto L_0x001a
                r0 = 1
                r2 = 64
                if (r6 >= r2) goto L_0x000f
                long r2 = r5.low
                long r0 = r0 << r6
                long r0 = r0 | r2
                r5.low = r0
                goto L_0x0017
            L_0x000f:
                long r2 = r5.high
                int r4 = r6 + -64
                long r0 = r0 << r4
                long r0 = r0 | r2
                r5.high = r0
            L_0x0017:
                int r6 = r6 + 1
                goto L_0x0000
            L_0x001a:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.HttpHeaderValidationUtil.BitSet128.range(char, char):io.netty.handler.codec.http.HttpHeaderValidationUtil$BitSet128");
        }
    }

    static {
        BitSet128 bits = new BitSet128().range('0', '9').range('a', 'z').range('A', w.f102266c).bits(l.f94698d, '.', '_', '~').bits('!', '#', '$', '%', y.f92897d, '\'', '*', '+', '^', '`', '|');
        TOKEN_CHARS_HIGH = bits.high();
        TOKEN_CHARS_LOW = bits.low();
    }

    private HttpHeaderValidationUtil() {
    }

    public static boolean isConnectionHeader(CharSequence charSequence, boolean z10) {
        AsciiString asciiString;
        int length = charSequence.length();
        if (length != 2) {
            if (length == 7) {
                asciiString = HttpHeaderNames.UPGRADE;
            } else if (length == 10) {
                return AsciiString.contentEqualsIgnoreCase(charSequence, HttpHeaderNames.CONNECTION) || AsciiString.contentEqualsIgnoreCase(charSequence, HttpHeaderNames.KEEP_ALIVE);
            } else {
                if (length == 16) {
                    asciiString = HttpHeaderNames.PROXY_CONNECTION;
                } else if (length != 17) {
                    return false;
                } else {
                    asciiString = HttpHeaderNames.TRANSFER_ENCODING;
                }
            }
            return AsciiString.contentEqualsIgnoreCase(charSequence, asciiString);
        } else if (z10) {
            return false;
        } else {
            return AsciiString.contentEqualsIgnoreCase(charSequence, HttpHeaderNames.TE);
        }
    }

    public static boolean isTeNotTrailers(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence.length() == 2 && AsciiString.contentEqualsIgnoreCase(charSequence, HttpHeaderNames.TE) && !AsciiString.contentEqualsIgnoreCase(charSequence2, HttpHeaderValues.TRAILERS);
    }

    private static int validateAsciiStringToken(AsciiString asciiString) {
        byte[] array = asciiString.array();
        int arrayOffset = asciiString.arrayOffset() + asciiString.length();
        for (int arrayOffset2 = asciiString.arrayOffset(); arrayOffset2 < arrayOffset; arrayOffset2++) {
            if (!BitSet128.contains(array[arrayOffset2], TOKEN_CHARS_HIGH, TOKEN_CHARS_LOW)) {
                return arrayOffset2 - asciiString.arrayOffset();
            }
        }
        return -1;
    }

    private static int validateCharSequenceToken(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!BitSet128.contains((byte) charSequence.charAt(i10), TOKEN_CHARS_HIGH, TOKEN_CHARS_LOW)) {
                return i10;
            }
        }
        return -1;
    }

    public static int validateToken(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? validateAsciiStringToken((AsciiString) charSequence) : validateCharSequenceToken(charSequence);
    }

    public static int validateValidHeaderValue(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return -1;
        }
        return charSequence instanceof AsciiString ? verifyValidHeaderValueAsciiString((AsciiString) charSequence) : verifyValidHeaderValueCharSequence(charSequence);
    }

    private static int verifyValidHeaderValueAsciiString(AsciiString asciiString) {
        byte[] array = asciiString.array();
        int arrayOffset = asciiString.arrayOffset();
        byte b10 = array[arrayOffset] & 255;
        if (b10 < 33 || b10 == Byte.MAX_VALUE) {
            return 0;
        }
        int length = asciiString.length();
        for (int i10 = arrayOffset + 1; i10 < length; i10++) {
            byte b11 = array[i10] & 255;
            if ((b11 < 32 && b11 != 9) || b11 == Byte.MAX_VALUE) {
                return i10 - arrayOffset;
            }
        }
        return -1;
    }

    private static int verifyValidHeaderValueCharSequence(CharSequence charSequence) {
        char charAt = charSequence.charAt(0);
        if (charAt < '!' || charAt == 127) {
            return 0;
        }
        int length = charSequence.length();
        for (int i10 = 1; i10 < length; i10++) {
            char charAt2 = charSequence.charAt(i10);
            if ((charAt2 < ' ' && charAt2 != 9) || charAt2 == 127) {
                return i10;
            }
        }
        return -1;
    }
}
