package io.netty.handler.codec.http2;

import com.tplink.tpm5.component.more.wan.b;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.codec.UnsupportedValueConverter;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.DefaultHttpRequest;
import io.netty.handler.codec.http.DefaultHttpResponse;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpScheme;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.URI;
import java.util.Iterator;
import java.util.Map;

public final class HttpConversionUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final AsciiString EMPTY_REQUEST_PATH = AsciiString.cached(b.K);
    private static final CharSequenceMap<AsciiString> HTTP_TO_HTTP2_HEADER_BLACKLIST;
    public static final HttpMethod OUT_OF_MESSAGE_SEQUENCE_METHOD = HttpMethod.OPTIONS;
    public static final String OUT_OF_MESSAGE_SEQUENCE_PATH = "";
    public static final HttpResponseStatus OUT_OF_MESSAGE_SEQUENCE_RETURN_CODE = HttpResponseStatus.OK;

    public enum ExtensionHeaderNames {
        STREAM_ID("x-http2-stream-id"),
        SCHEME("x-http2-scheme"),
        PATH("x-http2-path"),
        STREAM_PROMISE_ID("x-http2-stream-promise-id"),
        STREAM_DEPENDENCY_ID("x-http2-stream-dependency-id"),
        STREAM_WEIGHT("x-http2-stream-weight");
        
        private final AsciiString text;

        private ExtensionHeaderNames(String str) {
            this.text = AsciiString.cached(str);
        }

        public AsciiString text() {
            return this.text;
        }
    }

    private static final class Http2ToHttpHeaderTranslator {
        private static final CharSequenceMap<AsciiString> REQUEST_HEADER_TRANSLATIONS;
        private static final CharSequenceMap<AsciiString> RESPONSE_HEADER_TRANSLATIONS;
        private final HttpHeaders output;
        private final int streamId;
        private final CharSequenceMap<AsciiString> translations;

        static {
            CharSequenceMap<AsciiString> charSequenceMap = new CharSequenceMap<>();
            REQUEST_HEADER_TRANSLATIONS = charSequenceMap;
            CharSequenceMap<AsciiString> charSequenceMap2 = new CharSequenceMap<>();
            RESPONSE_HEADER_TRANSLATIONS = charSequenceMap2;
            charSequenceMap2.add(Http2Headers.PseudoHeaderName.AUTHORITY.value(), HttpHeaderNames.HOST);
            charSequenceMap2.add(Http2Headers.PseudoHeaderName.SCHEME.value(), ExtensionHeaderNames.SCHEME.text());
            charSequenceMap.add(charSequenceMap2);
            charSequenceMap2.add(Http2Headers.PseudoHeaderName.PATH.value(), ExtensionHeaderNames.PATH.text());
        }

        Http2ToHttpHeaderTranslator(int i10, HttpHeaders httpHeaders, boolean z10) {
            this.streamId = i10;
            this.output = httpHeaders;
            this.translations = z10 ? REQUEST_HEADER_TRANSLATIONS : RESPONSE_HEADER_TRANSLATIONS;
        }

        /* access modifiers changed from: package-private */
        public void translateHeaders(Iterable<Map.Entry<CharSequence, CharSequence>> iterable) throws Http2Exception {
            StringBuilder sb2 = null;
            for (Map.Entry next : iterable) {
                CharSequence charSequence = (CharSequence) next.getKey();
                CharSequence charSequence2 = (CharSequence) next.getValue();
                AsciiString asciiString = this.translations.get(charSequence);
                if (asciiString != null) {
                    this.output.add((CharSequence) asciiString, (Object) AsciiString.of(charSequence2));
                } else if (Http2Headers.PseudoHeaderName.isPseudoHeader(charSequence)) {
                    continue;
                } else if (charSequence.length() == 0 || charSequence.charAt(0) == ':') {
                    throw Http2Exception.streamError(this.streamId, Http2Error.PROTOCOL_ERROR, "Invalid HTTP/2 header '%s' encountered in translation to HTTP/1.x", charSequence);
                } else if (HttpHeaderNames.COOKIE.equals(charSequence)) {
                    if (sb2 == null) {
                        sb2 = InternalThreadLocalMap.get().stringBuilder();
                    } else if (sb2.length() > 0) {
                        sb2.append("; ");
                    }
                    sb2.append(charSequence2);
                } else {
                    this.output.add(charSequence, (Object) charSequence2);
                }
            }
            if (sb2 != null) {
                this.output.add((CharSequence) HttpHeaderNames.COOKIE, (Object) sb2.toString());
            }
        }
    }

    static {
        CharSequenceMap<AsciiString> charSequenceMap = new CharSequenceMap<>();
        HTTP_TO_HTTP2_HEADER_BLACKLIST = charSequenceMap;
        AsciiString asciiString = HttpHeaderNames.CONNECTION;
        AsciiString asciiString2 = AsciiString.EMPTY_STRING;
        charSequenceMap.add(asciiString, asciiString2);
        charSequenceMap.add(HttpHeaderNames.KEEP_ALIVE, asciiString2);
        charSequenceMap.add(HttpHeaderNames.PROXY_CONNECTION, asciiString2);
        charSequenceMap.add(HttpHeaderNames.TRANSFER_ENCODING, asciiString2);
        charSequenceMap.add(HttpHeaderNames.HOST, asciiString2);
        charSequenceMap.add(HttpHeaderNames.UPGRADE, asciiString2);
        charSequenceMap.add(ExtensionHeaderNames.STREAM_ID.text(), asciiString2);
        charSequenceMap.add(ExtensionHeaderNames.SCHEME.text(), asciiString2);
        charSequenceMap.add(ExtensionHeaderNames.PATH.text(), asciiString2);
    }

    private HttpConversionUtil() {
    }

    public static void addHttp2ToHttpHeaders(int i10, Http2Headers http2Headers, FullHttpMessage fullHttpMessage, boolean z10) throws Http2Exception {
        addHttp2ToHttpHeaders(i10, http2Headers, z10 ? fullHttpMessage.trailingHeaders() : fullHttpMessage.headers(), fullHttpMessage.protocolVersion(), z10, fullHttpMessage instanceof HttpRequest);
    }

    public static void addHttp2ToHttpHeaders(int i10, Http2Headers http2Headers, HttpHeaders httpHeaders, HttpVersion httpVersion, boolean z10, boolean z11) throws Http2Exception {
        try {
            new Http2ToHttpHeaderTranslator(i10, httpHeaders, z11).translateHeaders(http2Headers);
            httpHeaders.remove((CharSequence) HttpHeaderNames.TRANSFER_ENCODING);
            httpHeaders.remove((CharSequence) HttpHeaderNames.TRAILER);
            if (!z10) {
                httpHeaders.setInt(ExtensionHeaderNames.STREAM_ID.text(), i10);
                HttpUtil.setKeepAlive(httpHeaders, httpVersion, true);
            }
        } catch (Http2Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, th2, "HTTP/2 to HTTP/1.x headers conversion error", new Object[0]);
        }
    }

    private static String extractPath(CharSequence charSequence, Http2Headers http2Headers) {
        CharSequence path;
        String str;
        if (HttpMethod.CONNECT.asciiName().contentEqualsIgnoreCase(charSequence)) {
            path = http2Headers.authority();
            str = "authority header cannot be null in the conversion to HTTP/1.x";
        } else {
            path = http2Headers.path();
            str = "path header cannot be null in conversion to HTTP/1.x";
        }
        return ((CharSequence) ObjectUtil.checkNotNull(path, str)).toString();
    }

    public static HttpResponseStatus parseStatus(CharSequence charSequence) throws Http2Exception {
        try {
            HttpResponseStatus parseLine = HttpResponseStatus.parseLine(charSequence);
            if (parseLine != HttpResponseStatus.SWITCHING_PROTOCOLS) {
                return parseLine;
            }
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Invalid HTTP/2 status code '%d'", Integer.valueOf(parseLine.code()));
        } catch (Http2Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, th2, "Unrecognized HTTP status code '%s' encountered in translation to HTTP/1.x", charSequence);
        }
    }

    static void setHttp2Authority(String str, Http2Headers http2Headers) {
        if (str == null) {
            return;
        }
        if (str.isEmpty()) {
            http2Headers.authority(AsciiString.EMPTY_STRING);
            return;
        }
        int indexOf = str.indexOf(64) + 1;
        int length = str.length() - indexOf;
        if (length != 0) {
            http2Headers.authority(new AsciiString((CharSequence) str, indexOf, length));
            return;
        }
        throw new IllegalArgumentException("authority: " + str);
    }

    private static void setHttp2Scheme(HttpHeaders httpHeaders, Http2Headers http2Headers) {
        setHttp2Scheme(httpHeaders, URI.create(""), http2Headers);
    }

    private static void setHttp2Scheme(HttpHeaders httpHeaders, URI uri, Http2Headers http2Headers) {
        AsciiString name;
        AsciiString of2;
        String scheme = uri.getScheme();
        if (!StringUtil.isNullOrEmpty(scheme)) {
            of2 = new AsciiString((CharSequence) scheme);
        } else {
            String str = httpHeaders.get((CharSequence) ExtensionHeaderNames.SCHEME.text());
            if (str != null) {
                of2 = AsciiString.of(str);
            } else {
                int port = uri.getPort();
                HttpScheme httpScheme = HttpScheme.HTTPS;
                if (port == httpScheme.port()) {
                    name = httpScheme.name();
                } else {
                    int port2 = uri.getPort();
                    HttpScheme httpScheme2 = HttpScheme.HTTP;
                    if (port2 == httpScheme2.port()) {
                        name = httpScheme2.name();
                    } else {
                        throw new IllegalArgumentException(":scheme must be specified. see https://tools.ietf.org/html/rfc7540#section-8.1.2.3");
                    }
                }
                http2Headers.scheme(name);
                return;
            }
        }
        http2Headers.scheme(of2);
    }

    private static void splitValidCookieHeader(Http2Headers http2Headers, CharSequence charSequence) {
        AsciiString asciiString;
        try {
            AsciiString of2 = AsciiString.of(charSequence);
            int forEachByte = of2.forEachByte(ByteProcessor.FIND_SEMI_COLON);
            if (forEachByte != -1) {
                int i10 = 0;
                do {
                    asciiString = HttpHeaderNames.COOKIE;
                    http2Headers.add(asciiString, of2.subSequence(i10, forEachByte, false));
                    i10 = forEachByte + 2;
                    if (i10 >= of2.length() || (forEachByte = of2.forEachByte(i10, of2.length() - i10, ByteProcessor.FIND_SEMI_COLON)) == -1) {
                        http2Headers.add(asciiString, of2.subSequence(i10, of2.length(), false));
                    }
                    asciiString = HttpHeaderNames.COOKIE;
                    http2Headers.add(asciiString, of2.subSequence(i10, forEachByte, false));
                    i10 = forEachByte + 2;
                    break;
                } while ((forEachByte = of2.forEachByte(i10, of2.length() - i10, ByteProcessor.FIND_SEMI_COLON)) == -1);
                http2Headers.add(asciiString, of2.subSequence(i10, of2.length(), false));
                return;
            }
            http2Headers.add(HttpHeaderNames.COOKIE, of2);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static FullHttpRequest toFullHttpRequest(int i10, Http2Headers http2Headers, ByteBuf byteBuf, boolean z10) throws Http2Exception {
        CharSequence charSequence = (CharSequence) ObjectUtil.checkNotNull(http2Headers.method(), "method header cannot be null in conversion to HTTP/1.x");
        DefaultFullHttpRequest defaultFullHttpRequest = new DefaultFullHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.valueOf(charSequence.toString()), extractPath(charSequence, http2Headers).toString(), byteBuf, z10);
        try {
            addHttp2ToHttpHeaders(i10, http2Headers, defaultFullHttpRequest, false);
            return defaultFullHttpRequest;
        } catch (Http2Exception e10) {
            defaultFullHttpRequest.release();
            throw e10;
        } catch (Throwable th2) {
            defaultFullHttpRequest.release();
            throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, th2, "HTTP/2 to HTTP/1.x headers conversion error", new Object[0]);
        }
    }

    public static FullHttpRequest toFullHttpRequest(int i10, Http2Headers http2Headers, ByteBufAllocator byteBufAllocator, boolean z10) throws Http2Exception {
        return toFullHttpRequest(i10, http2Headers, byteBufAllocator.buffer(), z10);
    }

    public static FullHttpResponse toFullHttpResponse(int i10, Http2Headers http2Headers, ByteBuf byteBuf, boolean z10) throws Http2Exception {
        DefaultFullHttpResponse defaultFullHttpResponse = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, parseStatus(http2Headers.status()), byteBuf, z10);
        try {
            addHttp2ToHttpHeaders(i10, http2Headers, defaultFullHttpResponse, false);
            return defaultFullHttpResponse;
        } catch (Http2Exception e10) {
            defaultFullHttpResponse.release();
            throw e10;
        } catch (Throwable th2) {
            defaultFullHttpResponse.release();
            throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, th2, "HTTP/2 to HTTP/1.x headers conversion error", new Object[0]);
        }
    }

    public static FullHttpResponse toFullHttpResponse(int i10, Http2Headers http2Headers, ByteBufAllocator byteBufAllocator, boolean z10) throws Http2Exception {
        return toFullHttpResponse(i10, http2Headers, byteBufAllocator.buffer(), z10);
    }

    public static Http2Headers toHttp2Headers(HttpHeaders httpHeaders, boolean z10) {
        if (httpHeaders.isEmpty()) {
            return EmptyHttp2Headers.INSTANCE;
        }
        DefaultHttp2Headers defaultHttp2Headers = new DefaultHttp2Headers(z10, httpHeaders.size());
        toHttp2Headers(httpHeaders, (Http2Headers) defaultHttp2Headers);
        return defaultHttp2Headers;
    }

    public static Http2Headers toHttp2Headers(HttpMessage httpMessage, boolean z10) {
        HttpHeaders headers = httpMessage.headers();
        DefaultHttp2Headers defaultHttp2Headers = new DefaultHttp2Headers(z10, headers.size());
        if (httpMessage instanceof HttpRequest) {
            HttpRequest httpRequest = (HttpRequest) httpMessage;
            String asString = headers.getAsString(HttpHeaderNames.HOST);
            if (HttpUtil.isOriginForm(httpRequest.uri()) || HttpUtil.isAsteriskForm(httpRequest.uri())) {
                defaultHttp2Headers.path(new AsciiString((CharSequence) httpRequest.uri()));
                setHttp2Scheme(headers, defaultHttp2Headers);
            } else {
                URI create = URI.create(httpRequest.uri());
                defaultHttp2Headers.path(toHttp2Path(create));
                if (StringUtil.isNullOrEmpty(asString)) {
                    asString = create.getAuthority();
                }
                setHttp2Scheme(headers, create, defaultHttp2Headers);
            }
            setHttp2Authority(asString, defaultHttp2Headers);
            defaultHttp2Headers.method(httpRequest.method().asciiName());
        } else if (httpMessage instanceof HttpResponse) {
            defaultHttp2Headers.status(((HttpResponse) httpMessage).status().codeAsText());
        }
        toHttp2Headers(headers, (Http2Headers) defaultHttp2Headers);
        return defaultHttp2Headers;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0078, code lost:
        r2 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void toHttp2Headers(io.netty.handler.codec.http.HttpHeaders r7, io.netty.handler.codec.http2.Http2Headers r8) {
        /*
            java.util.Iterator r0 = r7.iteratorCharSequence()
            io.netty.util.AsciiString r1 = io.netty.handler.codec.http.HttpHeaderNames.CONNECTION
            java.util.Iterator r7 = r7.valueCharSequenceIterator(r1)
            r1 = 8
            io.netty.handler.codec.http2.CharSequenceMap r7 = toLowercaseMap(r7, r1)
        L_0x0010:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0088
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            io.netty.util.AsciiString r2 = io.netty.util.AsciiString.of(r2)
            io.netty.util.AsciiString r2 = r2.toLowerCase()
            io.netty.handler.codec.http2.CharSequenceMap<io.netty.util.AsciiString> r3 = HTTP_TO_HTTP2_HEADER_BLACKLIST
            boolean r3 = r3.contains(r2)
            if (r3 != 0) goto L_0x0010
            boolean r3 = r7.contains(r2)
            if (r3 != 0) goto L_0x0010
            io.netty.util.AsciiString r3 = io.netty.handler.codec.http.HttpHeaderNames.TE
            boolean r3 = r2.contentEqualsIgnoreCase(r3)
            if (r3 == 0) goto L_0x0044
            toHttp2HeadersFilterTE(r1, r8)
            goto L_0x0010
        L_0x0044:
            io.netty.util.AsciiString r3 = io.netty.handler.codec.http.HttpHeaderNames.COOKIE
            boolean r3 = r2.contentEqualsIgnoreCase(r3)
            java.lang.Object r1 = r1.getValue()
            if (r3 == 0) goto L_0x0080
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 0
            r3 = r2
        L_0x0054:
            int r4 = r1.length()
            if (r3 >= r4) goto L_0x007c
            char r4 = r1.charAt(r3)
            r5 = 59
            r6 = 1
            if (r4 != r5) goto L_0x0074
            int r3 = r3 + 1
            int r4 = r1.length()
            if (r3 >= r4) goto L_0x0078
            char r4 = r1.charAt(r3)
            r5 = 32
            if (r4 == r5) goto L_0x007a
            goto L_0x0078
        L_0x0074:
            r5 = 255(0xff, float:3.57E-43)
            if (r4 <= r5) goto L_0x007a
        L_0x0078:
            r2 = r6
            goto L_0x007c
        L_0x007a:
            int r3 = r3 + r6
            goto L_0x0054
        L_0x007c:
            if (r2 == 0) goto L_0x0084
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderNames.COOKIE
        L_0x0080:
            r8.add(r2, r1)
            goto L_0x0010
        L_0x0084:
            splitValidCookieHeader(r8, r1)
            goto L_0x0010
        L_0x0088:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.HttpConversionUtil.toHttp2Headers(io.netty.handler.codec.http.HttpHeaders, io.netty.handler.codec.http2.Http2Headers):void");
    }

    private static void toHttp2HeadersFilterTE(Map.Entry<CharSequence, CharSequence> entry, Http2Headers http2Headers) {
        int indexOf = AsciiString.indexOf(entry.getValue(), StringUtil.COMMA, 0);
        CharSequence value = entry.getValue();
        if (indexOf == -1) {
            CharSequence trim = AsciiString.trim(value);
            AsciiString asciiString = HttpHeaderValues.TRAILERS;
            if (AsciiString.contentEqualsIgnoreCase(trim, asciiString)) {
                http2Headers.add(HttpHeaderNames.TE, asciiString);
                return;
            }
            return;
        }
        for (CharSequence trim2 : StringUtil.unescapeCsvFields(value)) {
            CharSequence trim3 = AsciiString.trim(trim2);
            AsciiString asciiString2 = HttpHeaderValues.TRAILERS;
            if (AsciiString.contentEqualsIgnoreCase(trim3, asciiString2)) {
                http2Headers.add(HttpHeaderNames.TE, asciiString2);
                return;
            }
        }
    }

    private static AsciiString toHttp2Path(URI uri) {
        StringBuilder sb2 = new StringBuilder(StringUtil.length(uri.getRawPath()) + StringUtil.length(uri.getRawQuery()) + StringUtil.length(uri.getRawFragment()) + 2);
        if (!StringUtil.isNullOrEmpty(uri.getRawPath())) {
            sb2.append(uri.getRawPath());
        }
        if (!StringUtil.isNullOrEmpty(uri.getRawQuery())) {
            sb2.append('?');
            sb2.append(uri.getRawQuery());
        }
        if (!StringUtil.isNullOrEmpty(uri.getRawFragment())) {
            sb2.append('#');
            sb2.append(uri.getRawFragment());
        }
        String sb3 = sb2.toString();
        return sb3.isEmpty() ? EMPTY_REQUEST_PATH : new AsciiString((CharSequence) sb3);
    }

    public static HttpRequest toHttpRequest(int i10, Http2Headers http2Headers, boolean z10) throws Http2Exception {
        CharSequence charSequence = (CharSequence) ObjectUtil.checkNotNull(http2Headers.method(), "method header cannot be null in conversion to HTTP/1.x");
        DefaultHttpRequest defaultHttpRequest = new DefaultHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.valueOf(charSequence.toString()), extractPath(charSequence, http2Headers).toString(), z10);
        try {
            addHttp2ToHttpHeaders(i10, http2Headers, defaultHttpRequest.headers(), defaultHttpRequest.protocolVersion(), false, true);
            return defaultHttpRequest;
        } catch (Http2Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, th2, "HTTP/2 to HTTP/1.x headers conversion error", new Object[0]);
        }
    }

    public static HttpResponse toHttpResponse(int i10, Http2Headers http2Headers, boolean z10) throws Http2Exception {
        DefaultHttpResponse defaultHttpResponse = new DefaultHttpResponse(HttpVersion.HTTP_1_1, parseStatus(http2Headers.status()), z10);
        try {
            addHttp2ToHttpHeaders(i10, http2Headers, defaultHttpResponse.headers(), defaultHttpResponse.protocolVersion(), false, false);
            return defaultHttpResponse;
        } catch (Http2Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, th2, "HTTP/2 to HTTP/1.x headers conversion error", new Object[0]);
        }
    }

    private static CharSequenceMap<AsciiString> toLowercaseMap(Iterator<? extends CharSequence> it2, int i10) {
        AsciiString asciiString;
        CharSequenceMap<AsciiString> charSequenceMap = new CharSequenceMap<>(true, UnsupportedValueConverter.instance(), i10);
        while (it2.hasNext()) {
            AsciiString lowerCase = AsciiString.of((CharSequence) it2.next()).toLowerCase();
            try {
                int forEachByte = lowerCase.forEachByte(ByteProcessor.FIND_COMMA);
                if (forEachByte != -1) {
                    int i11 = 0;
                    do {
                        AsciiString trim = lowerCase.subSequence(i11, forEachByte, false).trim();
                        asciiString = AsciiString.EMPTY_STRING;
                        charSequenceMap.add(trim, asciiString);
                        i11 = forEachByte + 1;
                        if (i11 >= lowerCase.length() || (forEachByte = lowerCase.forEachByte(i11, lowerCase.length() - i11, ByteProcessor.FIND_COMMA)) == -1) {
                            charSequenceMap.add(lowerCase.subSequence(i11, lowerCase.length(), false).trim(), asciiString);
                        }
                        AsciiString trim2 = lowerCase.subSequence(i11, forEachByte, false).trim();
                        asciiString = AsciiString.EMPTY_STRING;
                        charSequenceMap.add(trim2, asciiString);
                        i11 = forEachByte + 1;
                        break;
                    } while ((forEachByte = lowerCase.forEachByte(i11, lowerCase.length() - i11, ByteProcessor.FIND_COMMA)) == -1);
                    charSequenceMap.add(lowerCase.subSequence(i11, lowerCase.length(), false).trim(), asciiString);
                } else {
                    charSequenceMap.add(lowerCase.trim(), AsciiString.EMPTY_STRING);
                }
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }
        return charSequenceMap;
    }
}
