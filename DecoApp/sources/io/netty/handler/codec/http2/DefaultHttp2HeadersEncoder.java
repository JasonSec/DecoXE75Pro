package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http2.Http2HeadersEncoder;
import io.netty.util.internal.ObjectUtil;
import java.io.Closeable;

public class DefaultHttp2HeadersEncoder implements Http2HeadersEncoder, Http2HeadersEncoder.Configuration, Closeable {
    private final HpackEncoder hpackEncoder;
    private final Http2HeadersEncoder.SensitivityDetector sensitivityDetector;
    private ByteBuf tableSizeChangeOutput;

    public DefaultHttp2HeadersEncoder() {
        this(Http2HeadersEncoder.NEVER_SENSITIVE);
    }

    public DefaultHttp2HeadersEncoder(Http2HeadersEncoder.SensitivityDetector sensitivityDetector2) {
        this(sensitivityDetector2, new HpackEncoder());
    }

    DefaultHttp2HeadersEncoder(Http2HeadersEncoder.SensitivityDetector sensitivityDetector2, HpackEncoder hpackEncoder2) {
        this.sensitivityDetector = (Http2HeadersEncoder.SensitivityDetector) ObjectUtil.checkNotNull(sensitivityDetector2, "sensitiveDetector");
        this.hpackEncoder = (HpackEncoder) ObjectUtil.checkNotNull(hpackEncoder2, "hpackEncoder");
    }

    public DefaultHttp2HeadersEncoder(Http2HeadersEncoder.SensitivityDetector sensitivityDetector2, boolean z10) {
        this(sensitivityDetector2, new HpackEncoder(z10));
    }

    public DefaultHttp2HeadersEncoder(Http2HeadersEncoder.SensitivityDetector sensitivityDetector2, boolean z10, int i10) {
        this(sensitivityDetector2, z10, i10, 512);
    }

    public DefaultHttp2HeadersEncoder(Http2HeadersEncoder.SensitivityDetector sensitivityDetector2, boolean z10, int i10, int i11) {
        this(sensitivityDetector2, new HpackEncoder(z10, i10, i11));
    }

    public void close() {
        ByteBuf byteBuf = this.tableSizeChangeOutput;
        if (byteBuf != null) {
            byteBuf.release();
            this.tableSizeChangeOutput = null;
        }
    }

    public Http2HeadersEncoder.Configuration configuration() {
        return this;
    }

    public void encodeHeaders(int i10, Http2Headers http2Headers, ByteBuf byteBuf) throws Http2Exception {
        try {
            ByteBuf byteBuf2 = this.tableSizeChangeOutput;
            if (byteBuf2 != null && byteBuf2.isReadable()) {
                byteBuf.writeBytes(this.tableSizeChangeOutput);
                this.tableSizeChangeOutput.clear();
            }
            this.hpackEncoder.encodeHeaders(i10, byteBuf, http2Headers, this.sensitivityDetector);
        } catch (Http2Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, th2, "Failed encoding headers block: %s", th2.getMessage());
        }
    }

    public long maxHeaderListSize() {
        return this.hpackEncoder.getMaxHeaderListSize();
    }

    public void maxHeaderListSize(long j10) throws Http2Exception {
        this.hpackEncoder.setMaxHeaderListSize(j10);
    }

    public long maxHeaderTableSize() {
        return this.hpackEncoder.getMaxHeaderTableSize();
    }

    public void maxHeaderTableSize(long j10) throws Http2Exception {
        if (this.tableSizeChangeOutput == null) {
            this.tableSizeChangeOutput = Unpooled.buffer();
        }
        this.hpackEncoder.setMaxHeaderTableSize(this.tableSizeChangeOutput, j10);
    }
}
