package io.netty.handler.codec.http;

import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import kotlin.text.y;
import org.bouncycastle.asn1.p1;

public class QueryStringEncoder {
    private static final char[] CHAR_MAP = "0123456789ABCDEF".toCharArray();
    private static final byte WRITE_UTF_UNKNOWN = 63;
    private final Charset charset;
    private boolean hasParams;
    private final StringBuilder uriBuilder;

    public QueryStringEncoder(String str) {
        this(str, HttpConstants.DEFAULT_CHARSET);
    }

    public QueryStringEncoder(String str, Charset charset2) {
        ObjectUtil.checkNotNull(charset2, "charset");
        this.uriBuilder = new StringBuilder(str);
        this.charset = CharsetUtil.UTF_8.equals(charset2) ? null : charset2;
    }

    private void appendEncoded(int i10) {
        StringBuilder sb2 = this.uriBuilder;
        sb2.append('%');
        sb2.append(forDigit(i10 >> 4));
        sb2.append(forDigit(i10));
    }

    private static boolean dontNeedEncoding(char c10) {
        return (c10 >= 'a' && c10 <= 'z') || (c10 >= 'A' && c10 <= 'Z') || ((c10 >= '0' && c10 <= '9') || c10 == '-' || c10 == '_' || c10 == '.' || c10 == '*' || c10 == '~');
    }

    private void encodeComponent(CharSequence charSequence) {
        if (this.charset == null) {
            encodeUtf8Component(charSequence);
        } else {
            encodeNonUtf8Component(charSequence);
        }
    }

    private void encodeNonUtf8Component(CharSequence charSequence) {
        int length = charSequence.length();
        char[] cArr = null;
        int i10 = 0;
        while (i10 < length) {
            char charAt = charSequence.charAt(i10);
            if (dontNeedEncoding(charAt)) {
                this.uriBuilder.append(charAt);
                i10++;
            } else {
                if (cArr == null) {
                    cArr = new char[(charSequence.length() - i10)];
                }
                int i11 = 0;
                do {
                    cArr[i11] = charAt;
                    i11++;
                    i10++;
                    if (i10 >= charSequence.length()) {
                        break;
                    }
                    charAt = charSequence.charAt(i10);
                } while (!dontNeedEncoding(charAt));
                for (byte appendEncoded : new String(cArr, 0, i11).getBytes(this.charset)) {
                    appendEncoded(appendEncoded);
                }
            }
        }
    }

    private void encodeUtf8Component(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!dontNeedEncoding(charSequence.charAt(i10))) {
                encodeUtf8Component(charSequence, i10, length);
                return;
            }
        }
        this.uriBuilder.append(charSequence);
    }

    private void encodeUtf8Component(CharSequence charSequence, int i10, int i11) {
        if (i10 > 0) {
            this.uriBuilder.append(charSequence, 0, i10);
        }
        encodeUtf8ComponentSlow(charSequence, i10, i11);
    }

    private void encodeUtf8ComponentSlow(CharSequence charSequence, int i10, int i11) {
        int i12;
        while (i10 < i11) {
            char charAt = charSequence.charAt(i10);
            if (charAt >= 128) {
                if (charAt < 2048) {
                    i12 = (charAt >> 6) | 192;
                } else if (StringUtil.isSurrogate(charAt)) {
                    if (!Character.isHighSurrogate(charAt)) {
                        appendEncoded(63);
                    } else {
                        i10++;
                        if (i10 == charSequence.length()) {
                            appendEncoded(63);
                            return;
                        }
                        writeUtf8Surrogate(charAt, charSequence.charAt(i10));
                    }
                    i10++;
                } else {
                    appendEncoded((charAt >> 12) | p1.f96724s4);
                    i12 = ((charAt >> 6) & 63) | 128;
                }
                appendEncoded(i12);
                charAt = (charAt & '?') | 128;
            } else if (dontNeedEncoding(charAt)) {
                this.uriBuilder.append(charAt);
                i10++;
            }
            appendEncoded(charAt);
            i10++;
        }
    }

    private static char forDigit(int i10) {
        return CHAR_MAP[i10 & 15];
    }

    private void writeUtf8Surrogate(char c10, char c11) {
        if (!Character.isLowSurrogate(c11)) {
            appendEncoded(63);
            if (Character.isHighSurrogate(c11)) {
                c11 = '?';
            }
            appendEncoded(c11);
            return;
        }
        int codePoint = Character.toCodePoint(c10, c11);
        appendEncoded((codePoint >> 18) | 240);
        appendEncoded(((codePoint >> 12) & 63) | 128);
        appendEncoded(((codePoint >> 6) & 63) | 128);
        appendEncoded((codePoint & 63) | 128);
    }

    public void addParam(String str, String str2) {
        ObjectUtil.checkNotNull(str, "name");
        if (this.hasParams) {
            this.uriBuilder.append(y.f92897d);
        } else {
            this.uriBuilder.append('?');
            this.hasParams = true;
        }
        encodeComponent(str);
        if (str2 != null) {
            this.uriBuilder.append('=');
            encodeComponent(str2);
        }
    }

    public String toString() {
        return this.uriBuilder.toString();
    }

    public URI toUri() throws URISyntaxException {
        return new URI(toString());
    }
}
