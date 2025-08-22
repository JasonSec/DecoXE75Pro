package io.netty.handler.codec.http;

import com.tplink.tpm5.component.more.wan.b;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xbill.DNS.TTL;

public final class HttpUtil {
    private static final AsciiString CHARSET_EQUALS = AsciiString.of(HttpHeaderValues.CHARSET + "=");
    private static final String COMMA_STRING = String.valueOf(StringUtil.COMMA);
    private static final AsciiString SEMICOLON = AsciiString.cached(";");

    private HttpUtil() {
    }

    public static String formatHostnameForHttp(InetSocketAddress inetSocketAddress) {
        String hostname = NetUtil.getHostname(inetSocketAddress);
        if (!NetUtil.isValidIpV6Address(hostname)) {
            return hostname;
        }
        if (!inetSocketAddress.isUnresolved()) {
            hostname = NetUtil.toAddressString(inetSocketAddress.getAddress());
        }
        return '[' + hostname + ']';
    }

    public static Charset getCharset(HttpMessage httpMessage) {
        return getCharset(httpMessage, CharsetUtil.ISO_8859_1);
    }

    public static Charset getCharset(HttpMessage httpMessage, Charset charset) {
        String str = httpMessage.headers().get((CharSequence) HttpHeaderNames.CONTENT_TYPE);
        return str != null ? getCharset((CharSequence) str, charset) : charset;
    }

    public static Charset getCharset(CharSequence charSequence) {
        return charSequence != null ? getCharset(charSequence, CharsetUtil.ISO_8859_1) : CharsetUtil.ISO_8859_1;
    }

    public static Charset getCharset(CharSequence charSequence, Charset charset) {
        CharSequence charsetAsSequence;
        if (!(charSequence == null || (charsetAsSequence = getCharsetAsSequence(charSequence)) == null)) {
            if (charsetAsSequence.length() > 2 && charsetAsSequence.charAt(0) == '\"' && charsetAsSequence.charAt(charsetAsSequence.length() - 1) == '\"') {
                charsetAsSequence = charsetAsSequence.subSequence(1, charsetAsSequence.length() - 1);
            }
            try {
                return Charset.forName(charsetAsSequence.toString());
            } catch (IllegalCharsetNameException | UnsupportedCharsetException unused) {
            }
        }
        return charset;
    }

    public static CharSequence getCharsetAsSequence(HttpMessage httpMessage) {
        String str = httpMessage.headers().get((CharSequence) HttpHeaderNames.CONTENT_TYPE);
        if (str != null) {
            return getCharsetAsSequence((CharSequence) str);
        }
        return null;
    }

    public static CharSequence getCharsetAsSequence(CharSequence charSequence) {
        int length;
        ObjectUtil.checkNotNull(charSequence, "contentTypeValue");
        AsciiString asciiString = CHARSET_EQUALS;
        int indexOfIgnoreCaseAscii = AsciiString.indexOfIgnoreCaseAscii(charSequence, asciiString, 0);
        if (indexOfIgnoreCaseAscii == -1 || (length = indexOfIgnoreCaseAscii + asciiString.length()) >= charSequence.length()) {
            return null;
        }
        CharSequence subSequence = charSequence.subSequence(length, charSequence.length());
        int indexOfIgnoreCaseAscii2 = AsciiString.indexOfIgnoreCaseAscii(subSequence, SEMICOLON, 0);
        return indexOfIgnoreCaseAscii2 == -1 ? subSequence : subSequence.subSequence(0, indexOfIgnoreCaseAscii2);
    }

    @Deprecated
    public static CharSequence getCharsetAsString(HttpMessage httpMessage) {
        return getCharsetAsSequence(httpMessage);
    }

    public static int getContentLength(HttpMessage httpMessage, int i10) {
        return (int) Math.min(TTL.MAX_VALUE, getContentLength(httpMessage, (long) i10));
    }

    public static long getContentLength(HttpMessage httpMessage) {
        HttpHeaders headers = httpMessage.headers();
        AsciiString asciiString = HttpHeaderNames.CONTENT_LENGTH;
        String str = headers.get((CharSequence) asciiString);
        if (str != null) {
            return Long.parseLong(str);
        }
        long webSocketContentLength = (long) getWebSocketContentLength(httpMessage);
        if (webSocketContentLength >= 0) {
            return webSocketContentLength;
        }
        throw new NumberFormatException("header not found: " + asciiString);
    }

    public static long getContentLength(HttpMessage httpMessage, long j10) {
        String str = httpMessage.headers().get((CharSequence) HttpHeaderNames.CONTENT_LENGTH);
        if (str != null) {
            return Long.parseLong(str);
        }
        long webSocketContentLength = (long) getWebSocketContentLength(httpMessage);
        return webSocketContentLength >= 0 ? webSocketContentLength : j10;
    }

    public static CharSequence getMimeType(HttpMessage httpMessage) {
        String str = httpMessage.headers().get((CharSequence) HttpHeaderNames.CONTENT_TYPE);
        if (str != null) {
            return getMimeType((CharSequence) str);
        }
        return null;
    }

    public static CharSequence getMimeType(CharSequence charSequence) {
        ObjectUtil.checkNotNull(charSequence, "contentTypeValue");
        int indexOfIgnoreCaseAscii = AsciiString.indexOfIgnoreCaseAscii(charSequence, SEMICOLON, 0);
        if (indexOfIgnoreCaseAscii != -1) {
            return charSequence.subSequence(0, indexOfIgnoreCaseAscii);
        }
        if (charSequence.length() > 0) {
            return charSequence;
        }
        return null;
    }

    static int getWebSocketContentLength(HttpMessage httpMessage) {
        HttpHeaders headers = httpMessage.headers();
        return httpMessage instanceof HttpRequest ? (!HttpMethod.GET.equals(((HttpRequest) httpMessage).method()) || !headers.contains((CharSequence) HttpHeaderNames.SEC_WEBSOCKET_KEY1) || !headers.contains((CharSequence) HttpHeaderNames.SEC_WEBSOCKET_KEY2)) ? -1 : 8 : (!(httpMessage instanceof HttpResponse) || ((HttpResponse) httpMessage).status().code() != 101 || !headers.contains((CharSequence) HttpHeaderNames.SEC_WEBSOCKET_ORIGIN) || !headers.contains((CharSequence) HttpHeaderNames.SEC_WEBSOCKET_LOCATION)) ? -1 : 16;
    }

    public static boolean is100ContinueExpected(HttpMessage httpMessage) {
        return isExpectHeaderValid(httpMessage) && httpMessage.headers().contains((CharSequence) HttpHeaderNames.EXPECT, (CharSequence) HttpHeaderValues.CONTINUE, true);
    }

    public static boolean isAsteriskForm(String str) {
        return "*".equals(str);
    }

    public static boolean isAsteriskForm(URI uri) {
        return isAsteriskForm(uri.toString());
    }

    public static boolean isContentLengthSet(HttpMessage httpMessage) {
        return httpMessage.headers().contains((CharSequence) HttpHeaderNames.CONTENT_LENGTH);
    }

    private static boolean isExpectHeaderValid(HttpMessage httpMessage) {
        return (httpMessage instanceof HttpRequest) && httpMessage.protocolVersion().compareTo(HttpVersion.HTTP_1_1) >= 0;
    }

    public static boolean isKeepAlive(HttpMessage httpMessage) {
        HttpHeaders headers = httpMessage.headers();
        AsciiString asciiString = HttpHeaderNames.CONNECTION;
        return !headers.containsValue(asciiString, HttpHeaderValues.CLOSE, true) && (httpMessage.protocolVersion().isKeepAliveDefault() || httpMessage.headers().containsValue(asciiString, HttpHeaderValues.KEEP_ALIVE, true));
    }

    public static boolean isOriginForm(String str) {
        return str.startsWith(b.K);
    }

    public static boolean isOriginForm(URI uri) {
        return isOriginForm(uri.toString());
    }

    public static boolean isTransferEncodingChunked(HttpMessage httpMessage) {
        return httpMessage.headers().containsValue(HttpHeaderNames.TRANSFER_ENCODING, HttpHeaderValues.CHUNKED, true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        r2 = r2.headers().get((java.lang.CharSequence) io.netty.handler.codec.http.HttpHeaderNames.EXPECT);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static boolean isUnsupportedExpectation(io.netty.handler.codec.http.HttpMessage r2) {
        /*
            boolean r0 = isExpectHeaderValid(r2)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            io.netty.handler.codec.http.HttpHeaders r2 = r2.headers()
            io.netty.util.AsciiString r0 = io.netty.handler.codec.http.HttpHeaderNames.EXPECT
            java.lang.String r2 = r2.get((java.lang.CharSequence) r0)
            if (r2 == 0) goto L_0x0021
            io.netty.util.AsciiString r0 = io.netty.handler.codec.http.HttpHeaderValues.CONTINUE
            java.lang.String r0 = r0.toString()
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 != 0) goto L_0x0021
            r1 = 1
        L_0x0021:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.HttpUtil.isUnsupportedExpectation(io.netty.handler.codec.http.HttpMessage):boolean");
    }

    public static long normalizeAndGetContentLength(List<? extends CharSequence> list, boolean z10, boolean z11) {
        if (list.isEmpty()) {
            return -1;
        }
        String charSequence = ((CharSequence) list.get(0)).toString();
        boolean z12 = true;
        if (list.size() <= 1 && charSequence.indexOf(44) < 0) {
            z12 = false;
        }
        if (z12 && !z10) {
            if (z11) {
                charSequence = null;
                for (CharSequence charSequence2 : list) {
                    String[] split = charSequence2.toString().split(COMMA_STRING, -1);
                    int length = split.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 < length) {
                            String trim = split[i10].trim();
                            if (charSequence == null) {
                                charSequence = trim;
                            } else if (!trim.equals(charSequence)) {
                                throw new IllegalArgumentException("Multiple Content-Length values found: " + list);
                            }
                            i10++;
                        }
                    }
                }
            } else {
                throw new IllegalArgumentException("Multiple Content-Length values found: " + list);
            }
        }
        if (charSequence.isEmpty() || !Character.isDigit(charSequence.charAt(0))) {
            throw new IllegalArgumentException("Content-Length value is not a number: " + charSequence);
        }
        try {
            return ObjectUtil.checkPositiveOrZero(Long.parseLong(charSequence), "Content-Length value");
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException("Content-Length value is not a number: " + charSequence, e10);
        }
    }

    public static void set100ContinueExpected(HttpMessage httpMessage, boolean z10) {
        HttpHeaders headers = httpMessage.headers();
        if (z10) {
            headers.set((CharSequence) HttpHeaderNames.EXPECT, (Object) HttpHeaderValues.CONTINUE);
        } else {
            headers.remove((CharSequence) HttpHeaderNames.EXPECT);
        }
    }

    public static void setContentLength(HttpMessage httpMessage, long j10) {
        httpMessage.headers().set((CharSequence) HttpHeaderNames.CONTENT_LENGTH, (Object) Long.valueOf(j10));
    }

    public static void setKeepAlive(HttpHeaders httpHeaders, HttpVersion httpVersion, boolean z10) {
        AsciiString asciiString;
        AsciiString asciiString2;
        if (httpVersion.isKeepAliveDefault()) {
            if (!z10) {
                asciiString2 = HttpHeaderNames.CONNECTION;
                asciiString = HttpHeaderValues.CLOSE;
            }
            httpHeaders.remove((CharSequence) HttpHeaderNames.CONNECTION);
            return;
        }
        if (z10) {
            asciiString2 = HttpHeaderNames.CONNECTION;
            asciiString = HttpHeaderValues.KEEP_ALIVE;
        }
        httpHeaders.remove((CharSequence) HttpHeaderNames.CONNECTION);
        return;
        httpHeaders.set((CharSequence) asciiString2, (Object) asciiString);
    }

    public static void setKeepAlive(HttpMessage httpMessage, boolean z10) {
        setKeepAlive(httpMessage.headers(), httpMessage.protocolVersion(), z10);
    }

    public static void setTransferEncodingChunked(HttpMessage httpMessage, boolean z10) {
        HttpHeaders headers;
        AsciiString asciiString;
        if (z10) {
            httpMessage.headers().set((CharSequence) HttpHeaderNames.TRANSFER_ENCODING, (Object) HttpHeaderValues.CHUNKED);
            headers = httpMessage.headers();
            asciiString = HttpHeaderNames.CONTENT_LENGTH;
        } else {
            List<String> all = httpMessage.headers().getAll((CharSequence) HttpHeaderNames.TRANSFER_ENCODING);
            if (!all.isEmpty()) {
                ArrayList arrayList = new ArrayList(all);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (HttpHeaderValues.CHUNKED.contentEqualsIgnoreCase((CharSequence) it2.next())) {
                        it2.remove();
                    }
                }
                boolean isEmpty = arrayList.isEmpty();
                headers = httpMessage.headers();
                if (isEmpty) {
                    asciiString = HttpHeaderNames.TRANSFER_ENCODING;
                } else {
                    headers.set((CharSequence) HttpHeaderNames.TRANSFER_ENCODING, (Iterable<?>) arrayList);
                    return;
                }
            } else {
                return;
            }
        }
        headers.remove((CharSequence) asciiString);
    }
}
