package io.netty.handler.codec.http;

import androidx.room.RoomDatabase;
import io.netty.buffer.Unpooled;

public class HttpResponseDecoder extends HttpObjectDecoder {
    private static final HttpResponseStatus UNKNOWN_STATUS = new HttpResponseStatus(RoomDatabase.f13841p, "Unknown");

    public HttpResponseDecoder() {
    }

    public HttpResponseDecoder(int i10, int i11, int i12) {
        super(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12));
    }

    @Deprecated
    public HttpResponseDecoder(int i10, int i11, int i12, boolean z10) {
        super(i10, i11, i12, true, z10);
    }

    @Deprecated
    public HttpResponseDecoder(int i10, int i11, int i12, boolean z10, int i13) {
        super(i10, i11, i12, true, z10, i13);
    }

    @Deprecated
    public HttpResponseDecoder(int i10, int i11, int i12, boolean z10, int i13, boolean z11) {
        super(i10, i11, i12, true, z10, i13, z11);
    }

    @Deprecated
    public HttpResponseDecoder(int i10, int i11, int i12, boolean z10, int i13, boolean z11, boolean z12) {
        super(i10, i11, i12, true, z10, i13, z11, z12);
    }

    public HttpResponseDecoder(HttpDecoderConfig httpDecoderConfig) {
        super(httpDecoderConfig);
    }

    /* access modifiers changed from: protected */
    public HttpMessage createInvalidMessage() {
        return new DefaultFullHttpResponse(HttpVersion.HTTP_1_0, UNKNOWN_STATUS, Unpooled.buffer(0), this.headersFactory, this.trailersFactory);
    }

    /* access modifiers changed from: protected */
    public HttpMessage createMessage(String[] strArr) {
        return new DefaultHttpResponse(HttpVersion.valueOf(strArr[0]), HttpResponseStatus.valueOf(Integer.parseInt(strArr[1]), strArr[2]), this.headersFactory);
    }

    /* access modifiers changed from: protected */
    public boolean isDecodingRequest() {
        return false;
    }
}
