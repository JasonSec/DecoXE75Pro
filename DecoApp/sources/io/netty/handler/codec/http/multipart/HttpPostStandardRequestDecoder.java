package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.codec.http.QueryStringDecoder;
import io.netty.handler.codec.http.multipart.HttpPostRequestDecoder;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class HttpPostStandardRequestDecoder implements InterfaceHttpPostRequestDecoder {
    private final List<InterfaceHttpData> bodyListHttpData;
    private int bodyListHttpDataRank;
    private final Map<String, List<InterfaceHttpData>> bodyMapHttpData;
    private final Charset charset;
    private Attribute currentAttribute;
    private HttpPostRequestDecoder.MultiPartStatus currentStatus;
    private boolean destroyed;
    private int discardThreshold;
    private final HttpDataFactory factory;
    private boolean isLastChunk;
    private final int maxBufferedBytes;
    private final int maxFields;
    private final HttpRequest request;
    private ByteBuf undecodedChunk;

    /* renamed from: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus[] r0 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus = r0
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.DISPOSITION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus r1 = io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.MultiPartStatus.FIELD     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.AnonymousClass1.<clinit>():void");
        }
    }

    private static final class UrlDecoder implements ByteProcessor {
        private byte hiByte;
        /* access modifiers changed from: private */
        public int nextEscapedIdx;
        private final ByteBuf output;

        UrlDecoder(ByteBuf byteBuf) {
            this.output = byteBuf;
        }

        public boolean process(byte b10) {
            int i10 = this.nextEscapedIdx;
            if (i10 != 0) {
                if (i10 == 1) {
                    this.hiByte = b10;
                    this.nextEscapedIdx = i10 + 1;
                } else {
                    int decodeHexNibble = StringUtil.decodeHexNibble((char) this.hiByte);
                    int decodeHexNibble2 = StringUtil.decodeHexNibble((char) b10);
                    if (decodeHexNibble == -1 || decodeHexNibble2 == -1) {
                        this.nextEscapedIdx++;
                        return false;
                    }
                    this.output.writeByte((decodeHexNibble << 4) + decodeHexNibble2);
                    this.nextEscapedIdx = 0;
                }
            } else if (b10 == 37) {
                this.nextEscapedIdx = 1;
            } else if (b10 == 43) {
                this.output.writeByte(32);
            } else {
                this.output.writeByte(b10);
            }
            return true;
        }
    }

    private static final class UrlEncodedDetector implements ByteProcessor {
        private UrlEncodedDetector() {
        }

        /* synthetic */ UrlEncodedDetector(AnonymousClass1 r12) {
            this();
        }

        public boolean process(byte b10) throws Exception {
            return (b10 == 37 || b10 == 43) ? false : true;
        }
    }

    public HttpPostStandardRequestDecoder(HttpRequest httpRequest) {
        this(new DefaultHttpDataFactory(16384), httpRequest, HttpConstants.DEFAULT_CHARSET);
    }

    public HttpPostStandardRequestDecoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest) {
        this(httpDataFactory, httpRequest, HttpConstants.DEFAULT_CHARSET);
    }

    public HttpPostStandardRequestDecoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest, Charset charset2) {
        this(httpDataFactory, httpRequest, charset2, 128, 1024);
    }

    public HttpPostStandardRequestDecoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest, Charset charset2, int i10, int i11) {
        this.bodyListHttpData = new ArrayList();
        this.bodyMapHttpData = new TreeMap(CaseIgnoringComparator.INSTANCE);
        this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.NOTSTARTED;
        this.discardThreshold = 10485760;
        this.request = (HttpRequest) ObjectUtil.checkNotNull(httpRequest, "request");
        this.charset = (Charset) ObjectUtil.checkNotNull(charset2, "charset");
        this.factory = (HttpDataFactory) ObjectUtil.checkNotNull(httpDataFactory, "factory");
        this.maxFields = i10;
        this.maxBufferedBytes = i11;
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
    }

    private void checkDestroyed() {
        if (this.destroyed) {
            throw new IllegalStateException(HttpPostStandardRequestDecoder.class.getSimpleName() + " was destroyed already");
        }
    }

    private static ByteBuf decodeAttribute(ByteBuf byteBuf, Charset charset2) {
        if (byteBuf.forEachByte(new UrlEncodedDetector((AnonymousClass1) null)) == -1) {
            return null;
        }
        ByteBuf buffer = byteBuf.alloc().buffer(byteBuf.readableBytes());
        UrlDecoder urlDecoder = new UrlDecoder(buffer);
        int forEachByte = byteBuf.forEachByte(urlDecoder);
        if (urlDecoder.nextEscapedIdx == 0) {
            return buffer;
        }
        if (forEachByte == -1) {
            forEachByte = byteBuf.readableBytes() - 1;
        }
        int access$100 = forEachByte - (urlDecoder.nextEscapedIdx - 1);
        buffer.release();
        throw new HttpPostRequestDecoder.ErrorDataDecoderException(String.format("Invalid hex byte at index '%d' in string: '%s'", new Object[]{Integer.valueOf(access$100), byteBuf.toString(charset2)}));
    }

    private static String decodeAttribute(String str, Charset charset2) {
        try {
            return QueryStringDecoder.decodeComponent(str, charset2);
        } catch (IllegalArgumentException e10) {
            throw new HttpPostRequestDecoder.ErrorDataDecoderException("Bad string: '" + str + '\'', e10);
        }
    }

    private boolean hasFormBody() {
        String str = this.request.headers().get((CharSequence) HttpHeaderNames.CONTENT_TYPE);
        if (str == null) {
            return false;
        }
        return HttpHeaderValues.APPLICATION_X_WWW_FORM_URLENCODED.contentEquals(str) || HttpHeaderValues.MULTIPART_FORM_DATA.contentEquals(str);
    }

    private void parseBody() {
        HttpPostRequestDecoder.MultiPartStatus multiPartStatus = this.currentStatus;
        if (multiPartStatus != HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE && multiPartStatus != HttpPostRequestDecoder.MultiPartStatus.EPILOGUE) {
            parseBodyAttributes();
        } else if (this.isLastChunk) {
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.EPILOGUE;
        }
    }

    private void parseBodyAttributes() {
        if (this.undecodedChunk != null) {
            parseBodyAttributesStandard();
        }
    }

    private void parseBodyAttributesStandard() {
        int i10;
        boolean z10;
        Attribute attribute;
        ByteBuf byteBuf;
        ByteBuf byteBuf2;
        int readerIndex = this.undecodedChunk.readerIndex();
        if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.NOTSTARTED) {
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.DISPOSITION;
        }
        loop0:
        while (true) {
            i10 = readerIndex;
            z10 = true;
            while (this.undecodedChunk.isReadable() && z10) {
                try {
                    char readUnsignedByte = (char) this.undecodedChunk.readUnsignedByte();
                    readerIndex++;
                    int i11 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus[this.currentStatus.ordinal()];
                    if (i11 != 1) {
                        if (i11 == 2) {
                            if (readUnsignedByte == '&') {
                                this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.DISPOSITION;
                                setFinalBuffer(this.undecodedChunk.retainedSlice(i10, (readerIndex - 1) - i10));
                            } else {
                                if (readUnsignedByte == 13) {
                                    if (this.undecodedChunk.isReadable()) {
                                        readerIndex++;
                                        if (((char) this.undecodedChunk.readUnsignedByte()) == 10) {
                                            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE;
                                            byteBuf2 = this.undecodedChunk.retainedSlice(i10, (readerIndex - 2) - i10);
                                        } else {
                                            throw new HttpPostRequestDecoder.ErrorDataDecoderException("Bad end of line");
                                        }
                                    } else {
                                        readerIndex--;
                                    }
                                } else if (readUnsignedByte == 10) {
                                    this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE;
                                    byteBuf2 = this.undecodedChunk.retainedSlice(i10, (readerIndex - 1) - i10);
                                }
                                setFinalBuffer(byteBuf2);
                                i10 = readerIndex;
                            }
                        }
                        z10 = false;
                    } else if (readUnsignedByte == '=') {
                        this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.FIELD;
                        this.currentAttribute = this.factory.createAttribute(this.request, decodeAttribute(this.undecodedChunk.toString(i10, (readerIndex - 1) - i10, this.charset), this.charset));
                        i10 = readerIndex;
                    } else if (readUnsignedByte == '&' || (this.isLastChunk && !this.undecodedChunk.isReadable() && hasFormBody())) {
                        this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.DISPOSITION;
                        String decodeAttribute = decodeAttribute(this.undecodedChunk.toString(i10, (readUnsignedByte == '&' ? readerIndex - 1 : readerIndex) - i10, this.charset), this.charset);
                        if (!decodeAttribute.isEmpty()) {
                            Attribute createAttribute = this.factory.createAttribute(this.request, decodeAttribute);
                            this.currentAttribute = createAttribute;
                            createAttribute.setValue("");
                            addHttpData(this.currentAttribute);
                        }
                        this.currentAttribute = null;
                    }
                } catch (HttpPostRequestDecoder.ErrorDataDecoderException e10) {
                    e = e10;
                    this.undecodedChunk.readerIndex(i10);
                    throw e;
                } catch (IOException e11) {
                    e = e11;
                    this.undecodedChunk.readerIndex(i10);
                    throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e);
                } catch (IllegalArgumentException e12) {
                    e = e12;
                    this.undecodedChunk.readerIndex(i10);
                    throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e);
                }
            }
        }
        if (!this.isLastChunk || (attribute = this.currentAttribute) == null) {
            if (z10) {
                Attribute attribute2 = this.currentAttribute;
                if (attribute2 != null && this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.FIELD) {
                    attribute2.addContent(this.undecodedChunk.retainedSlice(i10, readerIndex - i10), false);
                }
            }
            readerIndex = i10;
        } else {
            if (readerIndex > i10) {
                byteBuf = this.undecodedChunk.retainedSlice(i10, readerIndex - i10);
            } else {
                if (!attribute.isCompleted()) {
                    byteBuf = Unpooled.EMPTY_BUFFER;
                }
                this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.EPILOGUE;
            }
            setFinalBuffer(byteBuf);
            try {
                this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.EPILOGUE;
            } catch (HttpPostRequestDecoder.ErrorDataDecoderException e13) {
                i10 = readerIndex;
                e = e13;
            } catch (IOException e14) {
                i10 = readerIndex;
                e = e14;
                this.undecodedChunk.readerIndex(i10);
                throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e);
            } catch (IllegalArgumentException e15) {
                i10 = readerIndex;
                e = e15;
                this.undecodedChunk.readerIndex(i10);
                throw new HttpPostRequestDecoder.ErrorDataDecoderException((Throwable) e);
            }
        }
        this.undecodedChunk.readerIndex(readerIndex);
    }

    private void setFinalBuffer(ByteBuf byteBuf) throws IOException {
        this.currentAttribute.addContent(byteBuf, true);
        ByteBuf decodeAttribute = decodeAttribute(this.currentAttribute.getByteBuf(), this.charset);
        if (decodeAttribute != null) {
            this.currentAttribute.setContent(decodeAttribute);
        }
        addHttpData(this.currentAttribute);
        this.currentAttribute = null;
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
        return this.currentAttribute;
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

    public int getDiscardThreshold() {
        return this.discardThreshold;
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
        return false;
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

    public HttpPostStandardRequestDecoder offer(HttpContent httpContent) {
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
