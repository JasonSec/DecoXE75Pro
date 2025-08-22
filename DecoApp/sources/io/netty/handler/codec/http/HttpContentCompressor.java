package io.netty.handler.codec.http;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.handler.codec.compression.Brotli;
import io.netty.handler.codec.compression.BrotliEncoder;
import io.netty.handler.codec.compression.BrotliOptions;
import io.netty.handler.codec.compression.DeflateOptions;
import io.netty.handler.codec.compression.GzipOptions;
import io.netty.handler.codec.compression.SnappyFrameEncoder;
import io.netty.handler.codec.compression.SnappyOptions;
import io.netty.handler.codec.compression.StandardCompressionOptions;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.compression.ZlibWrapper;
import io.netty.handler.codec.compression.Zstd;
import io.netty.handler.codec.compression.ZstdEncoder;
import io.netty.handler.codec.compression.ZstdOptions;
import io.netty.handler.codec.compression.a;
import io.netty.handler.codec.http.HttpContentEncoder;
import io.netty.util.internal.ObjectUtil;
import java.util.HashMap;
import java.util.Map;

public class HttpContentCompressor extends HttpContentEncoder {
    /* access modifiers changed from: private */
    public final BrotliOptions brotliOptions;
    private final int compressionLevel;
    private final int contentSizeThreshold;
    private ChannelHandlerContext ctx;
    /* access modifiers changed from: private */
    public final DeflateOptions deflateOptions;
    private final Map<String, CompressionEncoderFactory> factories;
    /* access modifiers changed from: private */
    public final GzipOptions gzipOptions;
    private final int memLevel;
    private final SnappyOptions snappyOptions;
    private final boolean supportsCompressionOptions;
    private final int windowBits;
    /* access modifiers changed from: private */
    public final ZstdOptions zstdOptions;

    /* renamed from: io.netty.handler.codec.http.HttpContentCompressor$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                io.netty.handler.codec.compression.ZlibWrapper[] r0 = io.netty.handler.codec.compression.ZlibWrapper.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper = r0
                io.netty.handler.codec.compression.ZlibWrapper r1 = io.netty.handler.codec.compression.ZlibWrapper.GZIP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.compression.ZlibWrapper r1 = io.netty.handler.codec.compression.ZlibWrapper.ZLIB     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.HttpContentCompressor.AnonymousClass1.<clinit>():void");
        }
    }

    private final class BrEncoderFactory implements CompressionEncoderFactory {
        private BrEncoderFactory() {
        }

        /* synthetic */ BrEncoderFactory(HttpContentCompressor httpContentCompressor, AnonymousClass1 r22) {
            this();
        }

        public MessageToByteEncoder<ByteBuf> createEncoder() {
            return new BrotliEncoder(HttpContentCompressor.this.brotliOptions.parameters());
        }
    }

    private final class DeflateEncoderFactory implements CompressionEncoderFactory {
        private DeflateEncoderFactory() {
        }

        /* synthetic */ DeflateEncoderFactory(HttpContentCompressor httpContentCompressor, AnonymousClass1 r22) {
            this();
        }

        public MessageToByteEncoder<ByteBuf> createEncoder() {
            return ZlibCodecFactory.newZlibEncoder(ZlibWrapper.ZLIB, HttpContentCompressor.this.deflateOptions.compressionLevel(), HttpContentCompressor.this.deflateOptions.windowBits(), HttpContentCompressor.this.deflateOptions.memLevel());
        }
    }

    private final class GzipEncoderFactory implements CompressionEncoderFactory {
        private GzipEncoderFactory() {
        }

        /* synthetic */ GzipEncoderFactory(HttpContentCompressor httpContentCompressor, AnonymousClass1 r22) {
            this();
        }

        public MessageToByteEncoder<ByteBuf> createEncoder() {
            return ZlibCodecFactory.newZlibEncoder(ZlibWrapper.GZIP, HttpContentCompressor.this.gzipOptions.compressionLevel(), HttpContentCompressor.this.gzipOptions.windowBits(), HttpContentCompressor.this.gzipOptions.memLevel());
        }
    }

    private static final class SnappyEncoderFactory implements CompressionEncoderFactory {
        private SnappyEncoderFactory() {
        }

        /* synthetic */ SnappyEncoderFactory(AnonymousClass1 r12) {
            this();
        }

        public MessageToByteEncoder<ByteBuf> createEncoder() {
            return new SnappyFrameEncoder();
        }
    }

    private final class ZstdEncoderFactory implements CompressionEncoderFactory {
        private ZstdEncoderFactory() {
        }

        /* synthetic */ ZstdEncoderFactory(HttpContentCompressor httpContentCompressor, AnonymousClass1 r22) {
            this();
        }

        public MessageToByteEncoder<ByteBuf> createEncoder() {
            return new ZstdEncoder(HttpContentCompressor.this.zstdOptions.compressionLevel(), HttpContentCompressor.this.zstdOptions.blockSize(), HttpContentCompressor.this.zstdOptions.maxEncodeSize());
        }
    }

    public HttpContentCompressor() {
        this(6);
    }

    @Deprecated
    public HttpContentCompressor(int i10) {
        this(i10, 15, 8, 0);
    }

    @Deprecated
    public HttpContentCompressor(int i10, int i11, int i12) {
        this(i10, i11, i12, 0);
    }

    @Deprecated
    public HttpContentCompressor(int i10, int i11, int i12, int i13) {
        this.compressionLevel = ObjectUtil.checkInRange(i10, 0, 9, "compressionLevel");
        this.windowBits = ObjectUtil.checkInRange(i11, 9, 15, "windowBits");
        this.memLevel = ObjectUtil.checkInRange(i12, 1, 9, "memLevel");
        this.contentSizeThreshold = ObjectUtil.checkPositiveOrZero(i13, "contentSizeThreshold");
        this.brotliOptions = null;
        this.gzipOptions = null;
        this.deflateOptions = null;
        this.zstdOptions = null;
        this.snappyOptions = null;
        this.factories = null;
        this.supportsCompressionOptions = false;
    }

    public HttpContentCompressor(int i10, a... aVarArr) {
        SnappyOptions snappyOptions2;
        ZstdOptions zstdOptions2;
        DeflateOptions deflateOptions2;
        GzipOptions gzipOptions2;
        BrotliOptions brotliOptions2;
        this.contentSizeThreshold = ObjectUtil.checkPositiveOrZero(i10, "contentSizeThreshold");
        if (aVarArr == null || aVarArr.length == 0) {
            brotliOptions2 = Brotli.isAvailable() ? StandardCompressionOptions.brotli() : null;
            gzipOptions2 = StandardCompressionOptions.gzip();
            deflateOptions2 = StandardCompressionOptions.deflate();
            zstdOptions2 = Zstd.isAvailable() ? StandardCompressionOptions.zstd() : null;
            snappyOptions2 = StandardCompressionOptions.snappy();
        } else {
            ObjectUtil.deepCheckNotNull("compressionOptions", aVarArr);
            brotliOptions2 = null;
            gzipOptions2 = null;
            deflateOptions2 = null;
            zstdOptions2 = null;
            snappyOptions2 = null;
            for (BrotliOptions brotliOptions3 : aVarArr) {
                if (Brotli.isAvailable() && (brotliOptions3 instanceof BrotliOptions)) {
                    brotliOptions2 = brotliOptions3;
                } else if (brotliOptions3 instanceof GzipOptions) {
                    gzipOptions2 = brotliOptions3;
                } else if (brotliOptions3 instanceof DeflateOptions) {
                    deflateOptions2 = brotliOptions3;
                } else if (brotliOptions3 instanceof ZstdOptions) {
                    zstdOptions2 = brotliOptions3;
                } else if (brotliOptions3 instanceof SnappyOptions) {
                    snappyOptions2 = brotliOptions3;
                } else {
                    throw new IllegalArgumentException("Unsupported " + a.class.getSimpleName() + kl.a.f87086c + brotliOptions3);
                }
            }
        }
        this.gzipOptions = gzipOptions2;
        this.deflateOptions = deflateOptions2;
        this.brotliOptions = brotliOptions2;
        this.zstdOptions = zstdOptions2;
        this.snappyOptions = snappyOptions2;
        HashMap hashMap = new HashMap();
        this.factories = hashMap;
        if (gzipOptions2 != null) {
            hashMap.put("gzip", new GzipEncoderFactory(this, (AnonymousClass1) null));
        }
        if (deflateOptions2 != null) {
            hashMap.put("deflate", new DeflateEncoderFactory(this, (AnonymousClass1) null));
        }
        if (Brotli.isAvailable() && brotliOptions2 != null) {
            hashMap.put("br", new BrEncoderFactory(this, (AnonymousClass1) null));
        }
        if (zstdOptions2 != null) {
            hashMap.put("zstd", new ZstdEncoderFactory(this, (AnonymousClass1) null));
        }
        if (snappyOptions2 != null) {
            hashMap.put("snappy", new SnappyEncoderFactory((AnonymousClass1) null));
        }
        this.compressionLevel = -1;
        this.windowBits = -1;
        this.memLevel = -1;
        this.supportsCompressionOptions = true;
    }

    public HttpContentCompressor(a... aVarArr) {
        this(0, aVarArr);
    }

    /* access modifiers changed from: protected */
    public HttpContentEncoder.Result beginEncode(HttpResponse httpResponse, String str) throws Exception {
        String str2;
        if ((this.contentSizeThreshold > 0 && (httpResponse instanceof HttpContent) && ((HttpContent) httpResponse).content().readableBytes() < this.contentSizeThreshold) || httpResponse.headers().get((CharSequence) HttpHeaderNames.CONTENT_ENCODING) != null) {
            return null;
        }
        if (this.supportsCompressionOptions) {
            String determineEncoding = determineEncoding(str);
            if (determineEncoding == null) {
                return null;
            }
            CompressionEncoderFactory compressionEncoderFactory = this.factories.get(determineEncoding);
            if (compressionEncoderFactory != null) {
                return new HttpContentEncoder.Result(determineEncoding, new EmbeddedChannel(this.ctx.channel().id(), this.ctx.channel().metadata().hasDisconnect(), this.ctx.channel().config(), compressionEncoderFactory.createEncoder()));
            }
            throw new Error();
        }
        ZlibWrapper determineWrapper = determineWrapper(str);
        if (determineWrapper == null) {
            return null;
        }
        int i10 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[determineWrapper.ordinal()];
        if (i10 == 1) {
            str2 = "gzip";
        } else if (i10 == 2) {
            str2 = "deflate";
        } else {
            throw new Error();
        }
        return new HttpContentEncoder.Result(str2, new EmbeddedChannel(this.ctx.channel().id(), this.ctx.channel().metadata().hasDisconnect(), this.ctx.channel().config(), ZlibCodecFactory.newZlibEncoder(determineWrapper, this.compressionLevel, this.windowBits, this.memLevel)));
    }

    /* access modifiers changed from: protected */
    public String determineEncoding(String str) {
        float f10;
        String[] split = str.split(AppInfo.f17638o);
        int length = split.length;
        int i10 = 0;
        float f11 = -1.0f;
        float f12 = -1.0f;
        float f13 = -1.0f;
        float f14 = -1.0f;
        float f15 = -1.0f;
        float f16 = -1.0f;
        while (true) {
            float f17 = 0.0f;
            if (i10 >= length) {
                break;
            }
            String str2 = split[i10];
            String[] strArr = split;
            int indexOf = str2.indexOf(61);
            int i11 = length;
            if (indexOf != -1) {
                try {
                    f17 = Float.parseFloat(str2.substring(indexOf + 1));
                } catch (NumberFormatException unused) {
                }
            } else {
                f17 = 1.0f;
            }
            if (str2.contains("*")) {
                f16 = f17;
            } else if (str2.contains("br") && f17 > f11) {
                f11 = f17;
            } else if (str2.contains("zstd") && f17 > f12) {
                f12 = f17;
            } else if (str2.contains("snappy") && f17 > f13) {
                f13 = f17;
            } else if (str2.contains("gzip") && f17 > f14) {
                f14 = f17;
            } else if (str2.contains("deflate") && f17 > f15) {
                f15 = f17;
            }
            i10++;
            split = strArr;
            length = i11;
        }
        if (f11 > 0.0f || f12 > 0.0f || f13 > 0.0f || f14 > 0.0f || f15 > 0.0f) {
            f10 = -1.0f;
            if (f11 != -1.0f && f11 >= f12 && this.brotliOptions != null) {
                return "br";
            }
            if (f12 != -1.0f && f12 >= f13 && this.zstdOptions != null) {
                return "zstd";
            }
            if (f13 != -1.0f && f13 >= f14 && this.snappyOptions != null) {
                return "snappy";
            }
            if (f14 != -1.0f && f14 >= f15 && this.gzipOptions != null) {
                return "gzip";
            }
            if (!(f15 == -1.0f || this.deflateOptions == null)) {
                return "deflate";
            }
        } else {
            f10 = -1.0f;
        }
        if (f16 <= 0.0f) {
            return null;
        }
        if (f11 == f10 && this.brotliOptions != null) {
            return "br";
        }
        if (f12 == f10 && this.zstdOptions != null) {
            return "zstd";
        }
        if (f13 == f10 && this.snappyOptions != null) {
            return "snappy";
        }
        if (f14 == f10 && this.gzipOptions != null) {
            return "gzip";
        }
        if (f15 != f10 || this.deflateOptions == null) {
            return null;
        }
        return "deflate";
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public ZlibWrapper determineWrapper(String str) {
        String[] split = str.split(AppInfo.f17638o);
        int length = split.length;
        int i10 = 0;
        float f10 = -1.0f;
        float f11 = -1.0f;
        float f12 = -1.0f;
        while (true) {
            float f13 = 0.0f;
            if (i10 >= length) {
                break;
            }
            String str2 = split[i10];
            int indexOf = str2.indexOf(61);
            if (indexOf != -1) {
                try {
                    f13 = Float.parseFloat(str2.substring(indexOf + 1));
                } catch (NumberFormatException unused) {
                }
            } else {
                f13 = 1.0f;
            }
            if (str2.contains("*")) {
                f12 = f13;
            } else if (str2.contains("gzip") && f13 > f10) {
                f10 = f13;
            } else if (str2.contains("deflate") && f13 > f11) {
                f11 = f13;
            }
            i10++;
        }
        if (f10 > 0.0f || f11 > 0.0f) {
            return f10 >= f11 ? ZlibWrapper.GZIP : ZlibWrapper.ZLIB;
        }
        if (f12 <= 0.0f) {
            return null;
        }
        if (f10 == -1.0f) {
            return ZlibWrapper.GZIP;
        }
        if (f11 == -1.0f) {
            return ZlibWrapper.ZLIB;
        }
        return null;
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }
}
