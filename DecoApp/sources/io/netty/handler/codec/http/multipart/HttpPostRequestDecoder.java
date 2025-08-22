package io.netty.handler.codec.http.multipart;

import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.nio.charset.Charset;
import java.util.List;

public class HttpPostRequestDecoder implements InterfaceHttpPostRequestDecoder {
    static final int DEFAULT_DISCARD_THRESHOLD = 10485760;
    static final int DEFAULT_MAX_BUFFERED_BYTES = 1024;
    static final int DEFAULT_MAX_FIELDS = 128;
    private final InterfaceHttpPostRequestDecoder decoder;

    public static class EndOfDataDecoderException extends DecoderException {
        private static final long serialVersionUID = 1336267941020800769L;
    }

    public static class ErrorDataDecoderException extends DecoderException {
        private static final long serialVersionUID = 5020247425493164465L;

        public ErrorDataDecoderException() {
        }

        public ErrorDataDecoderException(String str) {
            super(str);
        }

        public ErrorDataDecoderException(String str, Throwable th2) {
            super(str, th2);
        }

        public ErrorDataDecoderException(Throwable th2) {
            super(th2);
        }
    }

    protected enum MultiPartStatus {
        NOTSTARTED,
        PREAMBLE,
        HEADERDELIMITER,
        DISPOSITION,
        FIELD,
        FILEUPLOAD,
        MIXEDPREAMBLE,
        MIXEDDELIMITER,
        MIXEDDISPOSITION,
        MIXEDFILEUPLOAD,
        MIXEDCLOSEDELIMITER,
        CLOSEDELIMITER,
        PREEPILOGUE,
        EPILOGUE
    }

    public static class NotEnoughDataDecoderException extends DecoderException {
        private static final long serialVersionUID = -7846841864603865638L;

        public NotEnoughDataDecoderException() {
        }

        public NotEnoughDataDecoderException(String str) {
            super(str);
        }

        public NotEnoughDataDecoderException(String str, Throwable th2) {
            super(str, th2);
        }

        public NotEnoughDataDecoderException(Throwable th2) {
            super(th2);
        }
    }

    public static final class TooLongFormFieldException extends DecoderException {
        private static final long serialVersionUID = 1336267941020800769L;
    }

    public static final class TooManyFormFieldsException extends DecoderException {
        private static final long serialVersionUID = 1336267941020800769L;
    }

    public HttpPostRequestDecoder(HttpRequest httpRequest) {
        this((HttpDataFactory) new DefaultHttpDataFactory(16384), httpRequest, HttpConstants.DEFAULT_CHARSET);
    }

    public HttpPostRequestDecoder(HttpRequest httpRequest, int i10, int i11) {
        this(new DefaultHttpDataFactory(16384), httpRequest, HttpConstants.DEFAULT_CHARSET, i10, i11);
    }

    public HttpPostRequestDecoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest) {
        this(httpDataFactory, httpRequest, HttpConstants.DEFAULT_CHARSET);
    }

    public HttpPostRequestDecoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest, Charset charset) {
        ObjectUtil.checkNotNull(httpDataFactory, "factory");
        ObjectUtil.checkNotNull(httpRequest, "request");
        ObjectUtil.checkNotNull(charset, "charset");
        this.decoder = isMultipart(httpRequest) ? new HttpPostMultipartRequestDecoder(httpDataFactory, httpRequest, charset) : new HttpPostStandardRequestDecoder(httpDataFactory, httpRequest, charset);
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder] */
    /* JADX WARNING: type inference failed for: r1v2, types: [io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder] */
    /* JADX WARNING: type inference failed for: r1v3, types: [io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public HttpPostRequestDecoder(io.netty.handler.codec.http.multipart.HttpDataFactory r8, io.netty.handler.codec.http.HttpRequest r9, java.nio.charset.Charset r10, int r11, int r12) {
        /*
            r7 = this;
            r7.<init>()
            java.lang.String r0 = "factory"
            io.netty.util.internal.ObjectUtil.checkNotNull(r8, r0)
            java.lang.String r0 = "request"
            io.netty.util.internal.ObjectUtil.checkNotNull(r9, r0)
            java.lang.String r0 = "charset"
            io.netty.util.internal.ObjectUtil.checkNotNull(r10, r0)
            boolean r0 = isMultipart(r9)
            if (r0 == 0) goto L_0x0024
            io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder r0 = new io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            goto L_0x002f
        L_0x0024:
            io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder r0 = new io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
        L_0x002f:
            r7.decoder = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.<init>(io.netty.handler.codec.http.multipart.HttpDataFactory, io.netty.handler.codec.http.HttpRequest, java.nio.charset.Charset, int, int):void");
    }

    protected static String[] getMultipartDataBoundary(String str) {
        char c10;
        char c11;
        String substringAfter;
        String[] splitHeaderContentType = splitHeaderContentType(str);
        String asciiString = HttpHeaderValues.MULTIPART_FORM_DATA.toString();
        if (splitHeaderContentType[0].regionMatches(true, 0, asciiString, 0, asciiString.length())) {
            String asciiString2 = HttpHeaderValues.BOUNDARY.toString();
            if (splitHeaderContentType[1].regionMatches(true, 0, asciiString2, 0, asciiString2.length())) {
                c11 = 1;
                c10 = 2;
            } else {
                if (splitHeaderContentType[2].regionMatches(true, 0, asciiString2, 0, asciiString2.length())) {
                    c10 = 1;
                    c11 = 2;
                }
            }
            String substringAfter2 = StringUtil.substringAfter(splitHeaderContentType[c11], '=');
            if (substringAfter2 != null) {
                if (substringAfter2.charAt(0) == '\"') {
                    String trim = substringAfter2.trim();
                    int length = trim.length() - 1;
                    if (trim.charAt(length) == '\"') {
                        substringAfter2 = trim.substring(1, length);
                    }
                }
                String asciiString3 = HttpHeaderValues.CHARSET.toString();
                if (!splitHeaderContentType[c10].regionMatches(true, 0, asciiString3, 0, asciiString3.length()) || (substringAfter = StringUtil.substringAfter(splitHeaderContentType[c10], '=')) == null) {
                    return new String[]{"--" + substringAfter2};
                }
                return new String[]{"--" + substringAfter2, substringAfter};
            }
            throw new ErrorDataDecoderException("Needs a boundary value");
        }
        return null;
    }

    public static boolean isMultipart(HttpRequest httpRequest) {
        String str = httpRequest.headers().get((CharSequence) HttpHeaderNames.CONTENT_TYPE);
        return (str == null || !str.startsWith(HttpHeaderValues.MULTIPART_FORM_DATA.toString()) || getMultipartDataBoundary(str) == null) ? false : true;
    }

    private static String[] splitHeaderContentType(String str) {
        int findNonWhitespace = HttpPostBodyUtil.findNonWhitespace(str, 0);
        int indexOf = str.indexOf(59);
        if (indexOf == -1) {
            return new String[]{str, "", ""};
        }
        int findNonWhitespace2 = HttpPostBodyUtil.findNonWhitespace(str, indexOf + 1);
        if (str.charAt(indexOf - 1) == ' ') {
            indexOf--;
        }
        int indexOf2 = str.indexOf(59, findNonWhitespace2);
        if (indexOf2 == -1) {
            return new String[]{str.substring(findNonWhitespace, indexOf), str.substring(findNonWhitespace2, HttpPostBodyUtil.findEndOfString(str)), ""};
        }
        int findNonWhitespace3 = HttpPostBodyUtil.findNonWhitespace(str, indexOf2 + 1);
        if (str.charAt(indexOf2 - 1) == ' ') {
            indexOf2--;
        }
        return new String[]{str.substring(findNonWhitespace, indexOf), str.substring(findNonWhitespace2, indexOf2), str.substring(findNonWhitespace3, HttpPostBodyUtil.findEndOfString(str))};
    }

    public void cleanFiles() {
        this.decoder.cleanFiles();
    }

    public InterfaceHttpData currentPartialHttpData() {
        return this.decoder.currentPartialHttpData();
    }

    public void destroy() {
        this.decoder.destroy();
    }

    public InterfaceHttpData getBodyHttpData(String str) {
        return this.decoder.getBodyHttpData(str);
    }

    public List<InterfaceHttpData> getBodyHttpDatas() {
        return this.decoder.getBodyHttpDatas();
    }

    public List<InterfaceHttpData> getBodyHttpDatas(String str) {
        return this.decoder.getBodyHttpDatas(str);
    }

    public int getDiscardThreshold() {
        return this.decoder.getDiscardThreshold();
    }

    public boolean hasNext() {
        return this.decoder.hasNext();
    }

    public boolean isMultipart() {
        return this.decoder.isMultipart();
    }

    public InterfaceHttpData next() {
        return this.decoder.next();
    }

    public InterfaceHttpPostRequestDecoder offer(HttpContent httpContent) {
        return this.decoder.offer(httpContent);
    }

    public void removeHttpDataFromClean(InterfaceHttpData interfaceHttpData) {
        this.decoder.removeHttpDataFromClean(interfaceHttpData);
    }

    public void setDiscardThreshold(int i10) {
        this.decoder.setDiscardThreshold(i10);
    }
}
