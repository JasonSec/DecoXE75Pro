package io.netty.handler.codec.http.multipart;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.codec.http.QueryStringDecoder;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import io.netty.handler.codec.http.multipart.HttpPostRequestDecoder;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.apache.commons.codec.language.l;

public class HttpPostMultipartRequestDecoder implements InterfaceHttpPostRequestDecoder {
    private static final String FILENAME_ENCODED = (HttpHeaderValues.FILENAME.toString() + '*');
    private final List<InterfaceHttpData> bodyListHttpData;
    private int bodyListHttpDataRank;
    private final Map<String, List<InterfaceHttpData>> bodyMapHttpData;
    private Charset charset;
    private Attribute currentAttribute;
    private Map<CharSequence, Attribute> currentFieldAttributes;
    private FileUpload currentFileUpload;
    private HttpPostRequestDecoder.MultiPartStatus currentStatus;
    private boolean destroyed;
    private int discardThreshold;
    private final HttpDataFactory factory;
    private boolean isLastChunk;
    private final int maxBufferedBytes;
    private final int maxFields;
    private final String multipartDataBoundary;
    private String multipartMixedBoundary;
    private final HttpRequest request;
    private ByteBuf undecodedChunk;

    /* renamed from: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus;

        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|(3:21|22|24)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(24:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|24) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus[] r0 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus = r0
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.NOTSTARTED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.PREAMBLE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.HEADERDELIMITER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus     // Catch:{ NoSuchFieldError -> 0x0033 }
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.DISPOSITION     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus     // Catch:{ NoSuchFieldError -> 0x003e }
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.FIELD     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus     // Catch:{ NoSuchFieldError -> 0x0049 }
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.FILEUPLOAD     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus     // Catch:{ NoSuchFieldError -> 0x0054 }
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.MIXEDDELIMITER     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus     // Catch:{ NoSuchFieldError -> 0x0060 }
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.MIXEDDISPOSITION     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus     // Catch:{ NoSuchFieldError -> 0x006c }
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.MIXEDFILEUPLOAD     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus     // Catch:{ NoSuchFieldError -> 0x0078 }
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus     // Catch:{ NoSuchFieldError -> 0x0084 }
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.EPILOGUE     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.AnonymousClass1.<clinit>():void");
        }
    }

    public HttpPostMultipartRequestDecoder(HttpRequest httpRequest) {
        this(new DefaultHttpDataFactory(16384), httpRequest, HttpConstants.DEFAULT_CHARSET);
    }

    public HttpPostMultipartRequestDecoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest) {
        this(httpDataFactory, httpRequest, HttpConstants.DEFAULT_CHARSET);
    }

    public HttpPostMultipartRequestDecoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest, Charset charset2) {
        this(httpDataFactory, httpRequest, charset2, 128, 1024);
    }

    public HttpPostMultipartRequestDecoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest, Charset charset2, int i10, int i11) {
        String str;
        this.bodyListHttpData = new ArrayList();
        this.bodyMapHttpData = new TreeMap(CaseIgnoringComparator.INSTANCE);
        this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.NOTSTARTED;
        this.discardThreshold = 10485760;
        HttpRequest httpRequest2 = (HttpRequest) ObjectUtil.checkNotNull(httpRequest, "request");
        this.request = httpRequest2;
        this.charset = (Charset) ObjectUtil.checkNotNull(charset2, "charset");
        this.factory = (HttpDataFactory) ObjectUtil.checkNotNull(httpDataFactory, "factory");
        this.maxFields = i10;
        this.maxBufferedBytes = i11;
        HttpHeaders headers = httpRequest2.headers();
        AsciiString asciiString = HttpHeaderNames.CONTENT_TYPE;
        String str2 = headers.get((CharSequence) asciiString);
        if (str2 != null) {
            String[] multipartDataBoundary2 = HttpPostRequestDecoder.getMultipartDataBoundary(str2);
            if (multipartDataBoundary2 != null) {
                this.multipartDataBoundary = multipartDataBoundary2[0];
                if (multipartDataBoundary2.length > 1 && (str = multipartDataBoundary2[1]) != null) {
                    try {
                        this.charset = Charset.forName(str);
                    } catch (IllegalCharsetNameException e10) {
                        throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e10);
                    }
                }
            } else {
                this.multipartDataBoundary = null;
            }
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.HEADERDELIMITER;
            try {
                if (httpRequest instanceof HttpContent) {
                    offer((HttpContent) httpRequest);
                } else {
                    parseBody();
                }
            } catch (Throwable th2) {
                destroy();
                PlatformDependent.throwException(th2);
            }
        } else {
            throw new HttpPostRequestDecoder.ErrorDataDecoderException("No '" + asciiString + "' header present.");
        }
    }

    private void checkDestroyed() {
        if (this.destroyed) {
            throw new IllegalStateException(HttpPostMultipartRequestDecoder.class.getSimpleName() + " was destroyed already");
        }
    }

    private void cleanMixedAttributes() {
        this.currentFieldAttributes.remove(HttpHeaderValues.CHARSET);
        this.currentFieldAttributes.remove(HttpHeaderNames.CONTENT_LENGTH);
        this.currentFieldAttributes.remove(HttpHeaderNames.CONTENT_TRANSFER_ENCODING);
        this.currentFieldAttributes.remove(HttpHeaderNames.CONTENT_TYPE);
        this.currentFieldAttributes.remove(HttpHeaderValues.FILENAME);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0026, code lost:
        if (r3 != ';') goto L_0x002b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String cleanString(java.lang.String r5) {
        /*
            int r0 = r5.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r2 = 0
        L_0x000a:
            if (r2 >= r0) goto L_0x0031
            char r3 = r5.charAt(r2)
            r4 = 9
            if (r3 == r4) goto L_0x0029
            r4 = 34
            if (r3 == r4) goto L_0x002e
            r4 = 44
            if (r3 == r4) goto L_0x0029
            r4 = 61
            if (r3 == r4) goto L_0x0029
            r4 = 58
            if (r3 == r4) goto L_0x0029
            r4 = 59
            if (r3 == r4) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r3 = 32
        L_0x002b:
            r1.append(r3)
        L_0x002e:
            int r2 = r2 + 1
            goto L_0x000a
        L_0x0031:
            java.lang.String r5 = r1.toString()
            java.lang.String r5 = r5.trim()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.cleanString(java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x008b A[SYNTHETIC, Splitter:B:37:0x008b] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x009e A[Catch:{ NullPointerException -> 0x00c5, IllegalArgumentException -> 0x00be, IOException -> 0x00b7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private io.netty.handler.codec.http.multipart.InterfaceHttpData decodeMultipart(io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus r8) {
        /*
            r7 = this;
            int[] r0 = io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.AnonymousClass1.$SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus
            int r8 = r8.ordinal()
            r8 = r0[r8]
            java.lang.String r0 = "Should not be called with the current getStatus"
            r1 = 0
            switch(r8) {
                case 1: goto L_0x00fa;
                case 2: goto L_0x00f4;
                case 3: goto L_0x00e9;
                case 4: goto L_0x00e4;
                case 5: goto L_0x0035;
                case 6: goto L_0x002e;
                case 7: goto L_0x0023;
                case 8: goto L_0x001e;
                case 9: goto L_0x0017;
                case 10: goto L_0x0016;
                case 11: goto L_0x0016;
                default: goto L_0x000e;
            }
        L_0x000e:
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r8 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            java.lang.String r0 = "Shouldn't reach here."
            r8.<init>((java.lang.String) r0)
            throw r8
        L_0x0016:
            return r1
        L_0x0017:
            java.lang.String r8 = r7.multipartMixedBoundary
            io.netty.handler.codec.http.multipart.InterfaceHttpData r8 = r7.getFileUpload(r8)
            return r8
        L_0x001e:
            io.netty.handler.codec.http.multipart.InterfaceHttpData r8 = r7.findMultipartDisposition()
            return r8
        L_0x0023:
            java.lang.String r8 = r7.multipartMixedBoundary
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r0 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.MIXEDDISPOSITION
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.HEADERDELIMITER
            io.netty.handler.codec.http.multipart.InterfaceHttpData r8 = r7.findMultipartDelimiter(r8, r0, r1)
            return r8
        L_0x002e:
            java.lang.String r8 = r7.multipartDataBoundary
            io.netty.handler.codec.http.multipart.InterfaceHttpData r8 = r7.getFileUpload(r8)
            return r8
        L_0x0035:
            java.util.Map<java.lang.CharSequence, io.netty.handler.codec.http.multipart.Attribute> r8 = r7.currentFieldAttributes
            io.netty.util.AsciiString r0 = io.netty.handler.codec.http.HttpHeaderValues.CHARSET
            java.lang.Object r8 = r8.get(r0)
            io.netty.handler.codec.http.multipart.Attribute r8 = (io.netty.handler.codec.http.multipart.Attribute) r8
            if (r8 == 0) goto L_0x0058
            java.lang.String r8 = r8.getValue()     // Catch:{ IOException -> 0x0051, UnsupportedCharsetException -> 0x004a }
            java.nio.charset.Charset r8 = java.nio.charset.Charset.forName(r8)     // Catch:{ IOException -> 0x0051, UnsupportedCharsetException -> 0x004a }
            goto L_0x0059
        L_0x004a:
            r8 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r0 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r0.<init>((java.lang.Throwable) r8)
            throw r0
        L_0x0051:
            r8 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r0 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r0.<init>((java.lang.Throwable) r8)
            throw r0
        L_0x0058:
            r8 = r1
        L_0x0059:
            java.util.Map<java.lang.CharSequence, io.netty.handler.codec.http.multipart.Attribute> r0 = r7.currentFieldAttributes
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderValues.NAME
            java.lang.Object r0 = r0.get(r2)
            io.netty.handler.codec.http.multipart.Attribute r0 = (io.netty.handler.codec.http.multipart.Attribute) r0
            io.netty.handler.codec.http.multipart.Attribute r2 = r7.currentAttribute
            if (r2 != 0) goto L_0x00cc
            java.util.Map<java.lang.CharSequence, io.netty.handler.codec.http.multipart.Attribute> r2 = r7.currentFieldAttributes
            io.netty.util.AsciiString r3 = io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
            java.lang.Object r2 = r2.get(r3)
            io.netty.handler.codec.http.multipart.Attribute r2 = (io.netty.handler.codec.http.multipart.Attribute) r2
            r3 = 0
            if (r2 == 0) goto L_0x007e
            java.lang.String r2 = r2.getValue()     // Catch:{ IOException -> 0x0080, NumberFormatException -> 0x007e }
            long r5 = java.lang.Long.parseLong(r2)     // Catch:{ IOException -> 0x0080, NumberFormatException -> 0x007e }
            goto L_0x0087
        L_0x007e:
            r5 = r3
            goto L_0x0087
        L_0x0080:
            r8 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r0 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r0.<init>((java.lang.Throwable) r8)
            throw r0
        L_0x0087:
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 <= 0) goto L_0x009e
            io.netty.handler.codec.http.multipart.HttpDataFactory r2 = r7.factory     // Catch:{ NullPointerException -> 0x00c5, IllegalArgumentException -> 0x00be, IOException -> 0x00b7 }
            io.netty.handler.codec.http.HttpRequest r3 = r7.request     // Catch:{ NullPointerException -> 0x00c5, IllegalArgumentException -> 0x00be, IOException -> 0x00b7 }
            java.lang.String r0 = r0.getValue()     // Catch:{ NullPointerException -> 0x00c5, IllegalArgumentException -> 0x00be, IOException -> 0x00b7 }
            java.lang.String r0 = cleanString(r0)     // Catch:{ NullPointerException -> 0x00c5, IllegalArgumentException -> 0x00be, IOException -> 0x00b7 }
            io.netty.handler.codec.http.multipart.Attribute r0 = r2.createAttribute((io.netty.handler.codec.http.HttpRequest) r3, (java.lang.String) r0, (long) r5)     // Catch:{ NullPointerException -> 0x00c5, IllegalArgumentException -> 0x00be, IOException -> 0x00b7 }
        L_0x009b:
            r7.currentAttribute = r0     // Catch:{ NullPointerException -> 0x00c5, IllegalArgumentException -> 0x00be, IOException -> 0x00b7 }
            goto L_0x00af
        L_0x009e:
            io.netty.handler.codec.http.multipart.HttpDataFactory r2 = r7.factory     // Catch:{ NullPointerException -> 0x00c5, IllegalArgumentException -> 0x00be, IOException -> 0x00b7 }
            io.netty.handler.codec.http.HttpRequest r3 = r7.request     // Catch:{ NullPointerException -> 0x00c5, IllegalArgumentException -> 0x00be, IOException -> 0x00b7 }
            java.lang.String r0 = r0.getValue()     // Catch:{ NullPointerException -> 0x00c5, IllegalArgumentException -> 0x00be, IOException -> 0x00b7 }
            java.lang.String r0 = cleanString(r0)     // Catch:{ NullPointerException -> 0x00c5, IllegalArgumentException -> 0x00be, IOException -> 0x00b7 }
            io.netty.handler.codec.http.multipart.Attribute r0 = r2.createAttribute(r3, r0)     // Catch:{ NullPointerException -> 0x00c5, IllegalArgumentException -> 0x00be, IOException -> 0x00b7 }
            goto L_0x009b
        L_0x00af:
            if (r8 == 0) goto L_0x00cc
            io.netty.handler.codec.http.multipart.Attribute r0 = r7.currentAttribute
            r0.setCharset(r8)
            goto L_0x00cc
        L_0x00b7:
            r8 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r0 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r0.<init>((java.lang.Throwable) r8)
            throw r0
        L_0x00be:
            r8 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r0 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r0.<init>((java.lang.Throwable) r8)
            throw r0
        L_0x00c5:
            r8 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r0 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r0.<init>((java.lang.Throwable) r8)
            throw r0
        L_0x00cc:
            io.netty.buffer.ByteBuf r8 = r7.undecodedChunk
            java.lang.String r0 = r7.multipartDataBoundary
            io.netty.handler.codec.http.multipart.Attribute r2 = r7.currentAttribute
            boolean r8 = loadDataMultipartOptimized(r8, r0, r2)
            if (r8 != 0) goto L_0x00d9
            return r1
        L_0x00d9:
            io.netty.handler.codec.http.multipart.Attribute r8 = r7.currentAttribute
            r7.currentAttribute = r1
            r7.currentFieldAttributes = r1
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r0 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.HEADERDELIMITER
            r7.currentStatus = r0
            return r8
        L_0x00e4:
            io.netty.handler.codec.http.multipart.InterfaceHttpData r8 = r7.findMultipartDisposition()
            return r8
        L_0x00e9:
            java.lang.String r8 = r7.multipartDataBoundary
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r0 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.DISPOSITION
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE
            io.netty.handler.codec.http.multipart.InterfaceHttpData r8 = r7.findMultipartDelimiter(r8, r0, r1)
            return r8
        L_0x00f4:
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r8 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r8.<init>((java.lang.String) r0)
            throw r8
        L_0x00fa:
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r8 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r8.<init>((java.lang.String) r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.decodeMultipart(io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus):io.netty.handler.codec.http.multipart.InterfaceHttpData");
    }

    private InterfaceHttpData findMultipartDelimiter(String str, HttpPostRequestDecoder.MultiPartStatus multiPartStatus, HttpPostRequestDecoder.MultiPartStatus multiPartStatus2) {
        int readerIndex = this.undecodedChunk.readerIndex();
        try {
            skipControlCharacters(this.undecodedChunk);
            skipOneLine();
            String readDelimiterOptimized = readDelimiterOptimized(this.undecodedChunk, str, this.charset);
            if (readDelimiterOptimized.equals(str)) {
                this.currentStatus = multiPartStatus;
                return decodeMultipart(multiPartStatus);
            }
            if (readDelimiterOptimized.equals(str + "--")) {
                this.currentStatus = multiPartStatus2;
                HttpPostRequestDecoder.MultiPartStatus multiPartStatus3 = HttpPostRequestDecoder.MultiPartStatus.HEADERDELIMITER;
                if (multiPartStatus2 != multiPartStatus3) {
                    return null;
                }
                this.currentFieldAttributes = null;
                return decodeMultipart(multiPartStatus3);
            }
            this.undecodedChunk.readerIndex(readerIndex);
            throw new HttpPostRequestDecoder.ErrorDataDecoderException("No Multipart delimiter found");
        } catch (HttpPostRequestDecoder.NotEnoughDataDecoderException unused) {
            this.undecodedChunk.readerIndex(readerIndex);
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v20, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v21, resolved type: io.netty.util.AsciiString} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v36, resolved type: io.netty.util.AsciiString} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v37, resolved type: io.netty.util.AsciiString} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private io.netty.handler.codec.http.multipart.InterfaceHttpData findMultipartDisposition() {
        /*
            r14 = this;
            io.netty.buffer.ByteBuf r0 = r14.undecodedChunk
            int r0 = r0.readerIndex()
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = r14.currentStatus
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r2 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.DISPOSITION
            if (r1 != r2) goto L_0x0015
            java.util.TreeMap r1 = new java.util.TreeMap
            io.netty.handler.codec.http.multipart.CaseIgnoringComparator r2 = io.netty.handler.codec.http.multipart.CaseIgnoringComparator.INSTANCE
            r1.<init>(r2)
            r14.currentFieldAttributes = r1
        L_0x0015:
            boolean r1 = r14.skipOneLine()
            if (r1 != 0) goto L_0x01cc
            io.netty.buffer.ByteBuf r1 = r14.undecodedChunk     // Catch:{ NotEnoughDataDecoderException -> 0x01c5 }
            skipControlCharacters(r1)     // Catch:{ NotEnoughDataDecoderException -> 0x01c5 }
            io.netty.buffer.ByteBuf r1 = r14.undecodedChunk     // Catch:{ NotEnoughDataDecoderException -> 0x01c5 }
            java.nio.charset.Charset r2 = r14.charset     // Catch:{ NotEnoughDataDecoderException -> 0x01c5 }
            java.lang.String r1 = readLineOptimized(r1, r2)     // Catch:{ NotEnoughDataDecoderException -> 0x01c5 }
            java.lang.String[] r1 = splitMultipartHeader(r1)
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderNames.CONTENT_DISPOSITION
            r3 = 0
            r4 = r1[r3]
            boolean r2 = r2.contentEqualsIgnoreCase(r4)
            java.lang.String r4 = "="
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x008a
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r2 = r14.currentStatus
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r7 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.DISPOSITION
            if (r2 != r7) goto L_0x004a
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderValues.FORM_DATA
            r3 = r1[r6]
            boolean r2 = r2.contentEqualsIgnoreCase(r3)
            goto L_0x0060
        L_0x004a:
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderValues.ATTACHMENT
            r7 = r1[r6]
            boolean r2 = r2.contentEqualsIgnoreCase(r7)
            if (r2 != 0) goto L_0x005e
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderValues.FILE
            r7 = r1[r6]
            boolean r2 = r2.contentEqualsIgnoreCase(r7)
            if (r2 == 0) goto L_0x005f
        L_0x005e:
            r3 = r6
        L_0x005f:
            r2 = r3
        L_0x0060:
            if (r2 == 0) goto L_0x0015
            r2 = r5
        L_0x0063:
            int r3 = r1.length
            if (r2 >= r3) goto L_0x0015
            r3 = r1[r2]
            java.lang.String[] r3 = r3.split(r4, r5)
            io.netty.handler.codec.http.multipart.Attribute r3 = r14.getContentDispositionAttribute(r3)     // Catch:{ NullPointerException -> 0x0083, IllegalArgumentException -> 0x007c }
            java.util.Map<java.lang.CharSequence, io.netty.handler.codec.http.multipart.Attribute> r6 = r14.currentFieldAttributes
            java.lang.String r7 = r3.getName()
            r6.put(r7, r3)
            int r2 = r2 + 1
            goto L_0x0063
        L_0x007c:
            r0 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r1 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r1.<init>((java.lang.Throwable) r0)
            throw r1
        L_0x0083:
            r0 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r1 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r1.<init>((java.lang.Throwable) r0)
            throw r1
        L_0x008a:
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderNames.CONTENT_TRANSFER_ENCODING
            r7 = r1[r3]
            boolean r7 = r2.contentEqualsIgnoreCase(r7)
            if (r7 == 0) goto L_0x00bb
            io.netty.handler.codec.http.multipart.HttpDataFactory r3 = r14.factory     // Catch:{ NullPointerException -> 0x00b4, IllegalArgumentException -> 0x00ad }
            io.netty.handler.codec.http.HttpRequest r4 = r14.request     // Catch:{ NullPointerException -> 0x00b4, IllegalArgumentException -> 0x00ad }
            java.lang.String r5 = r2.toString()     // Catch:{ NullPointerException -> 0x00b4, IllegalArgumentException -> 0x00ad }
            r1 = r1[r6]     // Catch:{ NullPointerException -> 0x00b4, IllegalArgumentException -> 0x00ad }
            java.lang.String r1 = cleanString(r1)     // Catch:{ NullPointerException -> 0x00b4, IllegalArgumentException -> 0x00ad }
            io.netty.handler.codec.http.multipart.Attribute r1 = r3.createAttribute((io.netty.handler.codec.http.HttpRequest) r4, (java.lang.String) r5, (java.lang.String) r1)     // Catch:{ NullPointerException -> 0x00b4, IllegalArgumentException -> 0x00ad }
        L_0x00a6:
            java.util.Map<java.lang.CharSequence, io.netty.handler.codec.http.multipart.Attribute> r3 = r14.currentFieldAttributes
            r3.put(r2, r1)
            goto L_0x0015
        L_0x00ad:
            r0 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r1 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r1.<init>((java.lang.Throwable) r0)
            throw r1
        L_0x00b4:
            r0 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r1 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r1.<init>((java.lang.Throwable) r0)
            throw r1
        L_0x00bb:
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
            r7 = r1[r3]
            boolean r7 = r2.contentEqualsIgnoreCase(r7)
            if (r7 == 0) goto L_0x00e6
            io.netty.handler.codec.http.multipart.HttpDataFactory r3 = r14.factory     // Catch:{ NullPointerException -> 0x00df, IllegalArgumentException -> 0x00d8 }
            io.netty.handler.codec.http.HttpRequest r4 = r14.request     // Catch:{ NullPointerException -> 0x00df, IllegalArgumentException -> 0x00d8 }
            java.lang.String r5 = r2.toString()     // Catch:{ NullPointerException -> 0x00df, IllegalArgumentException -> 0x00d8 }
            r1 = r1[r6]     // Catch:{ NullPointerException -> 0x00df, IllegalArgumentException -> 0x00d8 }
            java.lang.String r1 = cleanString(r1)     // Catch:{ NullPointerException -> 0x00df, IllegalArgumentException -> 0x00d8 }
            io.netty.handler.codec.http.multipart.Attribute r1 = r3.createAttribute((io.netty.handler.codec.http.HttpRequest) r4, (java.lang.String) r5, (java.lang.String) r1)     // Catch:{ NullPointerException -> 0x00df, IllegalArgumentException -> 0x00d8 }
            goto L_0x00a6
        L_0x00d8:
            r0 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r1 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r1.<init>((java.lang.Throwable) r0)
            throw r1
        L_0x00df:
            r0 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r1 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r1.<init>((java.lang.Throwable) r0)
            throw r1
        L_0x00e6:
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderNames.CONTENT_TYPE
            r7 = r1[r3]
            boolean r2 = r2.contentEqualsIgnoreCase(r7)
            if (r2 == 0) goto L_0x0015
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderValues.MULTIPART_MIXED
            r7 = r1[r6]
            boolean r2 = r2.contentEqualsIgnoreCase(r7)
            r7 = 61
            if (r2 == 0) goto L_0x012c
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r0 = r14.currentStatus
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r2 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.DISPOSITION
            if (r0 != r2) goto L_0x0124
            r0 = r1[r5]
            java.lang.String r0 = io.netty.util.internal.StringUtil.substringAfter(r0, r7)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "--"
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r14.multipartMixedBoundary = r0
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r0 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.MIXEDDELIMITER
            r14.currentStatus = r0
            io.netty.handler.codec.http.multipart.InterfaceHttpData r0 = r14.decodeMultipart(r0)
            return r0
        L_0x0124:
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r0 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            java.lang.String r1 = "Mixed Multipart found in a previous Mixed Multipart"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x012c:
            int r2 = r1.length
            if (r6 >= r2) goto L_0x0015
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderValues.CHARSET
            java.lang.String r5 = r2.toString()
            r8 = r1[r6]
            r9 = 1
            r10 = 0
            r12 = 0
            int r13 = r5.length()
            r11 = r5
            boolean r8 = r8.regionMatches(r9, r10, r11, r12, r13)
            if (r8 == 0) goto L_0x016b
            r8 = r1[r6]
            java.lang.String r8 = io.netty.util.internal.StringUtil.substringAfter(r8, r7)
            io.netty.handler.codec.http.multipart.HttpDataFactory r9 = r14.factory     // Catch:{ NullPointerException -> 0x0164, IllegalArgumentException -> 0x015d }
            io.netty.handler.codec.http.HttpRequest r10 = r14.request     // Catch:{ NullPointerException -> 0x0164, IllegalArgumentException -> 0x015d }
            java.lang.String r8 = cleanString(r8)     // Catch:{ NullPointerException -> 0x0164, IllegalArgumentException -> 0x015d }
            io.netty.handler.codec.http.multipart.Attribute r5 = r9.createAttribute((io.netty.handler.codec.http.HttpRequest) r10, (java.lang.String) r5, (java.lang.String) r8)     // Catch:{ NullPointerException -> 0x0164, IllegalArgumentException -> 0x015d }
        L_0x0157:
            java.util.Map<java.lang.CharSequence, io.netty.handler.codec.http.multipart.Attribute> r8 = r14.currentFieldAttributes
            r8.put(r2, r5)
            goto L_0x01b3
        L_0x015d:
            r0 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r1 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r1.<init>((java.lang.Throwable) r0)
            throw r1
        L_0x0164:
            r0 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r1 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r1.<init>((java.lang.Throwable) r0)
            throw r1
        L_0x016b:
            r2 = r1[r6]
            boolean r2 = r2.contains(r4)
            if (r2 == 0) goto L_0x019a
            r2 = r1[r6]
            java.lang.String r2 = io.netty.util.internal.StringUtil.substringBefore(r2, r7)
            r5 = r1[r6]
            java.lang.String r5 = io.netty.util.internal.StringUtil.substringAfter(r5, r7)
            io.netty.handler.codec.http.multipart.HttpDataFactory r8 = r14.factory     // Catch:{ NullPointerException -> 0x0193, IllegalArgumentException -> 0x018c }
            io.netty.handler.codec.http.HttpRequest r9 = r14.request     // Catch:{ NullPointerException -> 0x0193, IllegalArgumentException -> 0x018c }
            java.lang.String r10 = cleanString(r2)     // Catch:{ NullPointerException -> 0x0193, IllegalArgumentException -> 0x018c }
            io.netty.handler.codec.http.multipart.Attribute r5 = r8.createAttribute((io.netty.handler.codec.http.HttpRequest) r9, (java.lang.String) r10, (java.lang.String) r5)     // Catch:{ NullPointerException -> 0x0193, IllegalArgumentException -> 0x018c }
            goto L_0x0157
        L_0x018c:
            r0 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r1 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r1.<init>((java.lang.Throwable) r0)
            throw r1
        L_0x0193:
            r0 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r1 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r1.<init>((java.lang.Throwable) r0)
            throw r1
        L_0x019a:
            io.netty.handler.codec.http.multipart.HttpDataFactory r2 = r14.factory     // Catch:{ NullPointerException -> 0x01be, IllegalArgumentException -> 0x01b7 }
            io.netty.handler.codec.http.HttpRequest r5 = r14.request     // Catch:{ NullPointerException -> 0x01be, IllegalArgumentException -> 0x01b7 }
            r8 = r1[r3]     // Catch:{ NullPointerException -> 0x01be, IllegalArgumentException -> 0x01b7 }
            java.lang.String r8 = cleanString(r8)     // Catch:{ NullPointerException -> 0x01be, IllegalArgumentException -> 0x01b7 }
            r9 = r1[r6]     // Catch:{ NullPointerException -> 0x01be, IllegalArgumentException -> 0x01b7 }
            io.netty.handler.codec.http.multipart.Attribute r2 = r2.createAttribute((io.netty.handler.codec.http.HttpRequest) r5, (java.lang.String) r8, (java.lang.String) r9)     // Catch:{ NullPointerException -> 0x01be, IllegalArgumentException -> 0x01b7 }
            java.util.Map<java.lang.CharSequence, io.netty.handler.codec.http.multipart.Attribute> r5 = r14.currentFieldAttributes
            java.lang.String r8 = r2.getName()
            r5.put(r8, r2)
        L_0x01b3:
            int r6 = r6 + 1
            goto L_0x012c
        L_0x01b7:
            r0 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r1 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r1.<init>((java.lang.Throwable) r0)
            throw r1
        L_0x01be:
            r0 = move-exception
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r1 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            r1.<init>((java.lang.Throwable) r0)
            throw r1
        L_0x01c5:
            io.netty.buffer.ByteBuf r1 = r14.undecodedChunk
            r1.readerIndex(r0)
            r0 = 0
            return r0
        L_0x01cc:
            java.util.Map<java.lang.CharSequence, io.netty.handler.codec.http.multipart.Attribute> r0 = r14.currentFieldAttributes
            io.netty.util.AsciiString r1 = io.netty.handler.codec.http.HttpHeaderValues.FILENAME
            java.lang.Object r0 = r0.get(r1)
            io.netty.handler.codec.http.multipart.Attribute r0 = (io.netty.handler.codec.http.multipart.Attribute) r0
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = r14.currentStatus
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r2 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.DISPOSITION
            if (r1 != r2) goto L_0x01f0
            if (r0 == 0) goto L_0x01e7
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r0 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.FILEUPLOAD
            r14.currentStatus = r0
            io.netty.handler.codec.http.multipart.InterfaceHttpData r0 = r14.decodeMultipart(r0)
            return r0
        L_0x01e7:
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r0 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.FIELD
            r14.currentStatus = r0
            io.netty.handler.codec.http.multipart.InterfaceHttpData r0 = r14.decodeMultipart(r0)
            return r0
        L_0x01f0:
            if (r0 == 0) goto L_0x01fb
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r0 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.MIXEDFILEUPLOAD
            r14.currentStatus = r0
            io.netty.handler.codec.http.multipart.InterfaceHttpData r0 = r14.decodeMultipart(r0)
            return r0
        L_0x01fb:
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException r0 = new io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException
            java.lang.String r1 = "Filename not found"
            r0.<init>((java.lang.String) r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.findMultipartDisposition():io.netty.handler.codec.http.multipart.InterfaceHttpData");
    }

    private Attribute getContentDispositionAttribute(String... strArr) {
        String cleanString = cleanString(strArr[0]);
        String str = strArr[1];
        AsciiString asciiString = HttpHeaderValues.FILENAME;
        if (asciiString.contentEquals(cleanString)) {
            int length = str.length() - 1;
            if (length > 0 && str.charAt(0) == '\"' && str.charAt(length) == '\"') {
                str = str.substring(1, length);
            }
        } else if (FILENAME_ENCODED.equals(cleanString)) {
            try {
                cleanString = asciiString.toString();
                String[] split = cleanString(str).split("'", 3);
                str = QueryStringDecoder.decodeComponent(split[2], Charset.forName(split[0]));
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e10);
            } catch (UnsupportedCharsetException e11) {
                throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e11);
            }
        } else {
            str = cleanString(str);
        }
        return this.factory.createAttribute(this.request, cleanString, str);
    }

    private static boolean loadDataMultipartOptimized(ByteBuf byteBuf, String str, HttpData httpData) {
        if (!byteBuf.isReadable()) {
            return false;
        }
        int readerIndex = byteBuf.readerIndex();
        byte[] bytes = str.getBytes(httpData.getCharset());
        int findDelimiter = HttpPostBodyUtil.findDelimiter(byteBuf, readerIndex, bytes, true);
        if (findDelimiter < 0) {
            int readableBytes = byteBuf.readableBytes();
            int length = (readableBytes - bytes.length) - 1;
            if (length < 0) {
                length = 0;
            }
            int findLastLineBreak = HttpPostBodyUtil.findLastLineBreak(byteBuf, readerIndex + length);
            if (findLastLineBreak < 0 && httpData.definedLength() == (httpData.length() + ((long) readableBytes)) - 1 && byteBuf.getByte((readableBytes + readerIndex) - 1) == 13) {
                findLastLineBreak = readableBytes - 1;
                length = 0;
            }
            if (findLastLineBreak < 0) {
                try {
                    httpData.addContent(byteBuf.copy(), false);
                    byteBuf.readerIndex(readerIndex);
                    byteBuf.writerIndex(readerIndex);
                    return false;
                } catch (IOException e10) {
                    throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e10);
                }
            } else {
                int i10 = findLastLineBreak + length;
                if (i10 == 0) {
                    return false;
                }
                try {
                    httpData.addContent(byteBuf.copy(readerIndex, i10), false);
                    rewriteCurrentBuffer(byteBuf, i10);
                    return false;
                } catch (IOException e11) {
                    throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e11);
                }
            }
        } else {
            try {
                httpData.addContent(byteBuf.copy(readerIndex, findDelimiter), true);
                rewriteCurrentBuffer(byteBuf, findDelimiter);
                return true;
            } catch (IOException e12) {
                throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e12);
            }
        }
    }

    private void parseBody() {
        HttpPostRequestDecoder.MultiPartStatus multiPartStatus = this.currentStatus;
        if (multiPartStatus != HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE && multiPartStatus != HttpPostRequestDecoder.MultiPartStatus.EPILOGUE) {
            parseBodyMultipart();
        } else if (this.isLastChunk) {
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.EPILOGUE;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0020 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0013  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void parseBodyMultipart() {
        /*
            r2 = this;
            io.netty.buffer.ByteBuf r0 = r2.undecodedChunk
            if (r0 == 0) goto L_0x0020
            int r0 = r0.readableBytes()
            if (r0 != 0) goto L_0x000b
            goto L_0x0020
        L_0x000b:
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r0 = r2.currentStatus
        L_0x000d:
            io.netty.handler.codec.http.multipart.InterfaceHttpData r0 = r2.decodeMultipart(r0)
            if (r0 == 0) goto L_0x0020
            r2.addHttpData(r0)
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r0 = r2.currentStatus
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE
            if (r0 == r1) goto L_0x0020
            io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.EPILOGUE
            if (r0 != r1) goto L_0x000d
        L_0x0020:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.parseBodyMultipart():void");
    }

    private static String readDelimiterOptimized(ByteBuf byteBuf, String str, Charset charset2) {
        int readerIndex = byteBuf.readerIndex();
        byte[] bytes = str.getBytes(charset2);
        int length = bytes.length;
        try {
            int findDelimiter = HttpPostBodyUtil.findDelimiter(byteBuf, readerIndex, bytes, false);
            if (findDelimiter >= 0) {
                StringBuilder sb2 = new StringBuilder(str);
                byteBuf.readerIndex(findDelimiter + readerIndex + length);
                if (byteBuf.isReadable()) {
                    byte readByte = byteBuf.readByte();
                    if (readByte == 13) {
                        if (byteBuf.readByte() == 10) {
                            return sb2.toString();
                        }
                        byteBuf.readerIndex(readerIndex);
                        throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
                    } else if (readByte == 10) {
                        return sb2.toString();
                    } else {
                        if (readByte == 45) {
                            sb2.append(l.f94698d);
                            if (byteBuf.readByte() == 45) {
                                sb2.append(l.f94698d);
                                if (!byteBuf.isReadable()) {
                                    return sb2.toString();
                                }
                                byte readByte2 = byteBuf.readByte();
                                if (readByte2 == 13) {
                                    if (byteBuf.readByte() == 10) {
                                        return sb2.toString();
                                    }
                                    byteBuf.readerIndex(readerIndex);
                                    throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
                                } else if (readByte2 == 10) {
                                    return sb2.toString();
                                } else {
                                    byteBuf.readerIndex(byteBuf.readerIndex() - 1);
                                    return sb2.toString();
                                }
                            }
                        }
                    }
                }
                byteBuf.readerIndex(readerIndex);
                throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
            }
            byteBuf.readerIndex(readerIndex);
            throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
        } catch (IndexOutOfBoundsException e10) {
            byteBuf.readerIndex(readerIndex);
            throw new HttpPostRequestDecoder.NotEnoughDataDecoderException((Throwable) e10);
        }
    }

    private static String readLineOptimized(ByteBuf byteBuf, Charset charset2) {
        ReferenceCounted referenceCounted;
        int readerIndex = byteBuf.readerIndex();
        try {
            if (byteBuf.isReadable()) {
                int findLineBreak = HttpPostBodyUtil.findLineBreak(byteBuf, byteBuf.readerIndex());
                if (findLineBreak > 0) {
                    referenceCounted = null;
                    ByteBuf heapBuffer = byteBuf.alloc().heapBuffer(findLineBreak);
                    heapBuffer.writeBytes(byteBuf, findLineBreak);
                    if (byteBuf.readByte() == 13) {
                        byteBuf.readByte();
                    }
                    String byteBuf2 = heapBuffer.toString(charset2);
                    heapBuffer.release();
                    return byteBuf2;
                }
                throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
            }
            byteBuf.readerIndex(readerIndex);
            throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
        } catch (IndexOutOfBoundsException e10) {
            byteBuf.readerIndex(readerIndex);
            throw new HttpPostRequestDecoder.NotEnoughDataDecoderException((Throwable) e10);
        } catch (Throwable th2) {
            referenceCounted.release();
            throw th2;
        }
    }

    private static void rewriteCurrentBuffer(ByteBuf byteBuf, int i10) {
        if (i10 != 0) {
            int readerIndex = byteBuf.readerIndex();
            int readableBytes = byteBuf.readableBytes();
            if (readableBytes == i10) {
                byteBuf.readerIndex(readerIndex);
            } else {
                byteBuf.setBytes(readerIndex, byteBuf, readerIndex + i10, readableBytes - i10);
                byteBuf.readerIndex(readerIndex);
                readerIndex = (readerIndex + readableBytes) - i10;
            }
            byteBuf.writerIndex(readerIndex);
        }
    }

    private static void skipControlCharacters(ByteBuf byteBuf) {
        if (!byteBuf.hasArray()) {
            try {
                skipControlCharactersStandard(byteBuf);
            } catch (IndexOutOfBoundsException e10) {
                throw new HttpPostRequestDecoder.NotEnoughDataDecoderException((Throwable) e10);
            }
        } else {
            HttpPostBodyUtil.SeekAheadOptimize seekAheadOptimize = new HttpPostBodyUtil.SeekAheadOptimize(byteBuf);
            while (true) {
                int i10 = seekAheadOptimize.pos;
                if (i10 < seekAheadOptimize.limit) {
                    byte[] bArr = seekAheadOptimize.bytes;
                    seekAheadOptimize.pos = i10 + 1;
                    char c10 = (char) (bArr[i10] & 255);
                    if (!Character.isISOControl(c10) && !Character.isWhitespace(c10)) {
                        seekAheadOptimize.setReadPosition(1);
                        return;
                    }
                } else {
                    throw new HttpPostRequestDecoder.NotEnoughDataDecoderException("Access out of bounds");
                }
            }
        }
    }

    private static void skipControlCharactersStandard(ByteBuf byteBuf) {
        while (true) {
            char readUnsignedByte = (char) byteBuf.readUnsignedByte();
            if (!Character.isISOControl(readUnsignedByte) && !Character.isWhitespace(readUnsignedByte)) {
                byteBuf.readerIndex(byteBuf.readerIndex() - 1);
                return;
            }
        }
    }

    private boolean skipOneLine() {
        int i10;
        ByteBuf byteBuf;
        if (!this.undecodedChunk.isReadable()) {
            return false;
        }
        byte readByte = this.undecodedChunk.readByte();
        if (readByte == 13) {
            if (this.undecodedChunk.isReadable()) {
                if (this.undecodedChunk.readByte() == 10) {
                    return true;
                }
                byteBuf = this.undecodedChunk;
                i10 = byteBuf.readerIndex() - 2;
                byteBuf.readerIndex(i10);
                return false;
            }
        } else if (readByte == 10) {
            return true;
        }
        byteBuf = this.undecodedChunk;
        i10 = byteBuf.readerIndex() - 1;
        byteBuf.readerIndex(i10);
        return false;
    }

    private static String[] splitMultipartHeader(String str) {
        ArrayList arrayList = new ArrayList(1);
        int findNonWhitespace = HttpPostBodyUtil.findNonWhitespace(str, 0);
        int i10 = findNonWhitespace;
        while (i10 < str.length() && (r4 = str.charAt(i10)) != ':' && !Character.isWhitespace(r4)) {
            i10++;
        }
        int i11 = i10;
        while (i11 < str.length()) {
            char charAt = str.charAt(i11);
            i11++;
            if (charAt == ':') {
                break;
            }
        }
        int findNonWhitespace2 = HttpPostBodyUtil.findNonWhitespace(str, i11);
        int findEndOfString = HttpPostBodyUtil.findEndOfString(str);
        arrayList.add(str.substring(findNonWhitespace, i10));
        String substring = findNonWhitespace2 >= findEndOfString ? "" : str.substring(findNonWhitespace2, findEndOfString);
        for (String trim : substring.indexOf(59) >= 0 ? splitMultipartHeaderValues(substring) : substring.split(AppInfo.f17638o)) {
            arrayList.add(trim.trim());
        }
        String[] strArr = new String[arrayList.size()];
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            strArr[i12] = (String) arrayList.get(i12);
        }
        return strArr;
    }

    private static String[] splitMultipartHeaderValues(String str) {
        ArrayList arrayList = InternalThreadLocalMap.get().arrayList(1);
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char charAt = str.charAt(i11);
            if (z10) {
                if (z11) {
                    z11 = false;
                } else if (charAt == '\\') {
                    z11 = true;
                } else if (charAt == '\"') {
                    z10 = false;
                }
            } else if (charAt == '\"') {
                z10 = true;
            } else if (charAt == ';') {
                arrayList.add(str.substring(i10, i11));
                i10 = i11 + 1;
            }
        }
        arrayList.add(str.substring(i10));
        return (String[]) arrayList.toArray(EmptyArrays.EMPTY_STRINGS);
    }

    /* access modifiers changed from: protected */
    public void addHttpData(InterfaceHttpData interfaceHttpData) {
        if (interfaceHttpData != null) {
            if (this.maxFields <= 0 || this.bodyListHttpData.size() < this.maxFields) {
                List list = this.bodyMapHttpData.get(interfaceHttpData.getName());
                if (list == null) {
                    list = new ArrayList(1);
                    this.bodyMapHttpData.put(interfaceHttpData.getName(), list);
                }
                list.add(interfaceHttpData);
                this.bodyListHttpData.add(interfaceHttpData);
                return;
            }
            throw new HttpPostRequestDecoder.TooManyFormFieldsException();
        }
    }

    public void cleanFiles() {
        checkDestroyed();
        this.factory.cleanRequestHttpData(this.request);
    }

    public InterfaceHttpData currentPartialHttpData() {
        FileUpload fileUpload = this.currentFileUpload;
        return fileUpload != null ? fileUpload : this.currentAttribute;
    }

    public void destroy() {
        cleanFiles();
        for (InterfaceHttpData next : this.bodyListHttpData) {
            if (next.refCnt() > 0) {
                next.release();
            }
        }
        this.destroyed = true;
        ByteBuf byteBuf = this.undecodedChunk;
        if (byteBuf != null && byteBuf.refCnt() > 0) {
            this.undecodedChunk.release();
            this.undecodedChunk = null;
        }
    }

    public InterfaceHttpData getBodyHttpData(String str) {
        checkDestroyed();
        if (this.isLastChunk) {
            List list = this.bodyMapHttpData.get(str);
            if (list != null) {
                return (InterfaceHttpData) list.get(0);
            }
            return null;
        }
        throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
    }

    public List<InterfaceHttpData> getBodyHttpDatas() {
        checkDestroyed();
        if (this.isLastChunk) {
            return this.bodyListHttpData;
        }
        throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
    }

    public List<InterfaceHttpData> getBodyHttpDatas(String str) {
        checkDestroyed();
        if (this.isLastChunk) {
            return this.bodyMapHttpData.get(str);
        }
        throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
    }

    /* access modifiers changed from: package-private */
    public int getCurrentAllocatedCapacity() {
        return this.undecodedChunk.capacity();
    }

    public int getDiscardThreshold() {
        return this.discardThreshold;
    }

    /* access modifiers changed from: protected */
    public InterfaceHttpData getFileUpload(String str) {
        String str2;
        Attribute attribute = this.currentFieldAttributes.get(HttpHeaderNames.CONTENT_TRANSFER_ENCODING);
        Charset charset2 = this.charset;
        HttpPostBodyUtil.TransferEncodingMechanism transferEncodingMechanism = HttpPostBodyUtil.TransferEncodingMechanism.BIT7;
        if (attribute != null) {
            try {
                String lowerCase = attribute.getValue().toLowerCase();
                if (lowerCase.equals(transferEncodingMechanism.value())) {
                    charset2 = CharsetUtil.US_ASCII;
                } else {
                    transferEncodingMechanism = HttpPostBodyUtil.TransferEncodingMechanism.BIT8;
                    if (lowerCase.equals(transferEncodingMechanism.value())) {
                        charset2 = CharsetUtil.ISO_8859_1;
                    } else {
                        transferEncodingMechanism = HttpPostBodyUtil.TransferEncodingMechanism.BINARY;
                        if (!lowerCase.equals(transferEncodingMechanism.value())) {
                            throw new HttpPostRequestDecoder.ErrorDataDecoderException("TransferEncoding Unknown: " + lowerCase);
                        }
                    }
                }
            } catch (IOException e10) {
                throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e10);
            }
        }
        Attribute attribute2 = this.currentFieldAttributes.get(HttpHeaderValues.CHARSET);
        if (attribute2 != null) {
            try {
                charset2 = Charset.forName(attribute2.getValue());
            } catch (IOException e11) {
                throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e11);
            } catch (UnsupportedCharsetException e12) {
                throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e12);
            }
        }
        Charset charset3 = charset2;
        if (this.currentFileUpload == null) {
            Attribute attribute3 = this.currentFieldAttributes.get(HttpHeaderValues.FILENAME);
            Attribute attribute4 = this.currentFieldAttributes.get(HttpHeaderValues.NAME);
            Attribute attribute5 = this.currentFieldAttributes.get(HttpHeaderNames.CONTENT_TYPE);
            Attribute attribute6 = this.currentFieldAttributes.get(HttpHeaderNames.CONTENT_LENGTH);
            long j10 = 0;
            if (attribute6 != null) {
                try {
                    j10 = Long.parseLong(attribute6.getValue());
                } catch (IOException e13) {
                    throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e13);
                } catch (NumberFormatException unused) {
                }
            }
            long j11 = j10;
            if (attribute5 != null) {
                try {
                    str2 = attribute5.getValue();
                } catch (NullPointerException e14) {
                    throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e14);
                } catch (IllegalArgumentException e15) {
                    throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e15);
                } catch (IOException e16) {
                    throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e16);
                }
            } else {
                str2 = "application/octet-stream";
            }
            String str3 = str2;
            this.currentFileUpload = this.factory.createFileUpload(this.request, cleanString(attribute4.getValue()), cleanString(attribute3.getValue()), str3, transferEncodingMechanism.value(), charset3, j11);
        }
        if (!loadDataMultipartOptimized(this.undecodedChunk, str, this.currentFileUpload) || !this.currentFileUpload.isCompleted()) {
            return null;
        }
        if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.FILEUPLOAD) {
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.HEADERDELIMITER;
            this.currentFieldAttributes = null;
        } else {
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.MIXEDDELIMITER;
            cleanMixedAttributes();
        }
        FileUpload fileUpload = this.currentFileUpload;
        this.currentFileUpload = null;
        return fileUpload;
    }

    public boolean hasNext() {
        checkDestroyed();
        if (this.currentStatus != HttpPostRequestDecoder.MultiPartStatus.EPILOGUE || this.bodyListHttpDataRank < this.bodyListHttpData.size()) {
            return !this.bodyListHttpData.isEmpty() && this.bodyListHttpDataRank < this.bodyListHttpData.size();
        }
        throw new HttpPostRequestDecoder.EndOfDataDecoderException();
    }

    public boolean isMultipart() {
        checkDestroyed();
        return true;
    }

    public InterfaceHttpData next() {
        checkDestroyed();
        if (!hasNext()) {
            return null;
        }
        List<InterfaceHttpData> list = this.bodyListHttpData;
        int i10 = this.bodyListHttpDataRank;
        this.bodyListHttpDataRank = i10 + 1;
        return list.get(i10);
    }

    public HttpPostMultipartRequestDecoder offer(HttpContent httpContent) {
        ByteBuf byteBuf;
        checkDestroyed();
        if (httpContent instanceof LastHttpContent) {
            this.isLastChunk = true;
        }
        ByteBuf content = httpContent.content();
        ByteBuf byteBuf2 = this.undecodedChunk;
        if (byteBuf2 == null) {
            this.undecodedChunk = content.alloc().buffer(content.readableBytes()).writeBytes(content);
        } else {
            byteBuf2.writeBytes(content);
        }
        parseBody();
        if (this.maxBufferedBytes <= 0 || (byteBuf = this.undecodedChunk) == null || byteBuf.readableBytes() <= this.maxBufferedBytes) {
            ByteBuf byteBuf3 = this.undecodedChunk;
            if (byteBuf3 != null && byteBuf3.writerIndex() > this.discardThreshold) {
                if (this.undecodedChunk.refCnt() == 1) {
                    this.undecodedChunk.discardReadBytes();
                } else {
                    ByteBuf buffer = this.undecodedChunk.alloc().buffer(this.undecodedChunk.readableBytes());
                    buffer.writeBytes(this.undecodedChunk);
                    this.undecodedChunk.release();
                    this.undecodedChunk = buffer;
                }
            }
            return this;
        }
        throw new HttpPostRequestDecoder.TooLongFormFieldException();
    }

    public void removeHttpDataFromClean(InterfaceHttpData interfaceHttpData) {
        checkDestroyed();
        this.factory.removeHttpDataFromClean(this.request, interfaceHttpData);
    }

    public void setDiscardThreshold(int i10) {
        this.discardThreshold = ObjectUtil.checkPositiveOrZero(i10, "discardThreshold");
    }
}
