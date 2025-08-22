package io.netty.handler.codec.http;

import i.c;
import io.netty.buffer.ByteBuf;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bouncycastle.i18n.e;

public class HttpVersion implements Comparable<HttpVersion> {
    public static final HttpVersion HTTP_1_0 = new HttpVersion("HTTP", 1, 0, false, true);
    static final String HTTP_1_0_STRING = "HTTP/1.0";
    public static final HttpVersion HTTP_1_1 = new HttpVersion("HTTP", 1, 1, true, true);
    static final String HTTP_1_1_STRING = "HTTP/1.1";
    private static final Pattern VERSION_PATTERN = Pattern.compile("(\\S+)/(\\d+)\\.(\\d+)");
    private final byte[] bytes;
    private final boolean keepAliveDefault;
    private final int majorVersion;
    private final int minorVersion;
    private final String protocolName;
    private final String text;

    public HttpVersion(String str, int i10, int i11, boolean z10) {
        this(str, i10, i11, z10, false);
    }

    private HttpVersion(String str, int i10, int i11, boolean z10, boolean z11) {
        String upperCase = ObjectUtil.checkNonEmptyAfterTrim(str, "protocolName").toUpperCase();
        for (int i12 = 0; i12 < upperCase.length(); i12++) {
            if (Character.isISOControl(upperCase.charAt(i12)) || Character.isWhitespace(upperCase.charAt(i12))) {
                throw new IllegalArgumentException("invalid character in protocolName");
            }
        }
        ObjectUtil.checkPositiveOrZero(i10, "majorVersion");
        ObjectUtil.checkPositiveOrZero(i11, "minorVersion");
        this.protocolName = upperCase;
        this.majorVersion = i10;
        this.minorVersion = i11;
        String str2 = upperCase + c.f16177b + i10 + '.' + i11;
        this.text = str2;
        this.keepAliveDefault = z10;
        if (z11) {
            this.bytes = str2.getBytes(CharsetUtil.US_ASCII);
        } else {
            this.bytes = null;
        }
    }

    public HttpVersion(String str, boolean z10) {
        String upperCase = ObjectUtil.checkNonEmptyAfterTrim(str, e.f16351i).toUpperCase();
        Matcher matcher = VERSION_PATTERN.matcher(upperCase);
        if (matcher.matches()) {
            String group = matcher.group(1);
            this.protocolName = group;
            int parseInt = Integer.parseInt(matcher.group(2));
            this.majorVersion = parseInt;
            int parseInt2 = Integer.parseInt(matcher.group(3));
            this.minorVersion = parseInt2;
            this.text = group + c.f16177b + parseInt + '.' + parseInt2;
            this.keepAliveDefault = z10;
            this.bytes = null;
            return;
        }
        throw new IllegalArgumentException("invalid version format: " + upperCase);
    }

    public static HttpVersion valueOf(String str) {
        ObjectUtil.checkNotNull(str, e.f16351i);
        if (str == HTTP_1_1_STRING) {
            return HTTP_1_1;
        }
        if (str == HTTP_1_0_STRING) {
            return HTTP_1_0;
        }
        String trim = str.trim();
        if (!trim.isEmpty()) {
            HttpVersion version0 = version0(trim);
            return version0 == null ? new HttpVersion(trim, true) : version0;
        }
        throw new IllegalArgumentException("text is empty (possibly HTTP/0.9)");
    }

    private static HttpVersion version0(String str) {
        if (HTTP_1_1_STRING.equals(str)) {
            return HTTP_1_1;
        }
        if (HTTP_1_0_STRING.equals(str)) {
            return HTTP_1_0;
        }
        return null;
    }

    public int compareTo(HttpVersion httpVersion) {
        int compareTo = protocolName().compareTo(httpVersion.protocolName());
        if (compareTo != 0) {
            return compareTo;
        }
        int majorVersion2 = majorVersion() - httpVersion.majorVersion();
        return majorVersion2 != 0 ? majorVersion2 : minorVersion() - httpVersion.minorVersion();
    }

    /* access modifiers changed from: package-private */
    public void encode(ByteBuf byteBuf) {
        byte[] bArr = this.bytes;
        if (bArr == null) {
            byteBuf.writeCharSequence(this.text, CharsetUtil.US_ASCII);
        } else {
            byteBuf.writeBytes(bArr);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HttpVersion)) {
            return false;
        }
        HttpVersion httpVersion = (HttpVersion) obj;
        return minorVersion() == httpVersion.minorVersion() && majorVersion() == httpVersion.majorVersion() && protocolName().equals(httpVersion.protocolName());
    }

    public int hashCode() {
        return (((protocolName().hashCode() * 31) + majorVersion()) * 31) + minorVersion();
    }

    public boolean isKeepAliveDefault() {
        return this.keepAliveDefault;
    }

    public int majorVersion() {
        return this.majorVersion;
    }

    public int minorVersion() {
        return this.minorVersion;
    }

    public String protocolName() {
        return this.protocolName;
    }

    public String text() {
        return this.text;
    }

    public String toString() {
        return text();
    }
}
