package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpScheme;
import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.handler.codec.http2.HttpConversionUtil;

public class HttpToHttp2ConnectionHandler extends Http2ConnectionHandler {
    private int currentStreamId;
    private HttpScheme httpScheme;
    private final boolean validateHeaders;

    protected HttpToHttp2ConnectionHandler(Http2ConnectionDecoder http2ConnectionDecoder, Http2ConnectionEncoder http2ConnectionEncoder, Http2Settings http2Settings, boolean z10) {
        super(http2ConnectionDecoder, http2ConnectionEncoder, http2Settings);
        this.validateHeaders = z10;
    }

    protected HttpToHttp2ConnectionHandler(Http2ConnectionDecoder http2ConnectionDecoder, Http2ConnectionEncoder http2ConnectionEncoder, Http2Settings http2Settings, boolean z10, boolean z11) {
        this(http2ConnectionDecoder, http2ConnectionEncoder, http2Settings, z10, z11, (HttpScheme) null);
    }

    protected HttpToHttp2ConnectionHandler(Http2ConnectionDecoder http2ConnectionDecoder, Http2ConnectionEncoder http2ConnectionEncoder, Http2Settings http2Settings, boolean z10, boolean z11, HttpScheme httpScheme2) {
        super(http2ConnectionDecoder, http2ConnectionEncoder, http2Settings, z11);
        this.validateHeaders = z10;
        this.httpScheme = httpScheme2;
    }

    protected HttpToHttp2ConnectionHandler(Http2ConnectionDecoder http2ConnectionDecoder, Http2ConnectionEncoder http2ConnectionEncoder, Http2Settings http2Settings, boolean z10, boolean z11, boolean z12, HttpScheme httpScheme2) {
        super(http2ConnectionDecoder, http2ConnectionEncoder, http2Settings, z11, z12);
        this.validateHeaders = z10;
        this.httpScheme = httpScheme2;
    }

    private int getStreamId(HttpHeaders httpHeaders) throws Exception {
        return httpHeaders.getInt(HttpConversionUtil.ExtensionHeaderNames.STREAM_ID.text(), connection().local().incrementAndGetNextStreamId());
    }

    private static void writeHeaders(ChannelHandlerContext channelHandlerContext, Http2ConnectionEncoder http2ConnectionEncoder, int i10, HttpHeaders httpHeaders, Http2Headers http2Headers, boolean z10, Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator) {
        HttpHeaders httpHeaders2 = httpHeaders;
        http2ConnectionEncoder.writeHeaders(channelHandlerContext, i10, http2Headers, httpHeaders2.getInt(HttpConversionUtil.ExtensionHeaderNames.STREAM_DEPENDENCY_ID.text(), 0), httpHeaders2.getShort(HttpConversionUtil.ExtensionHeaderNames.STREAM_WEIGHT.text(), 16), false, 0, z10, simpleChannelPromiseAggregator.newPromise());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00d3, code lost:
        if (r15 != false) goto L_0x00e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e6, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void write(io.netty.channel.ChannelHandlerContext r13, java.lang.Object r14, io.netty.channel.ChannelPromise r15) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof io.netty.handler.codec.http.HttpMessage
            if (r0 != 0) goto L_0x000c
            boolean r0 = r14 instanceof io.netty.handler.codec.http.HttpContent
            if (r0 != 0) goto L_0x000c
            r13.write(r14, r15)
            return
        L_0x000c:
            io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator r0 = new io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator
            io.netty.channel.Channel r1 = r13.channel()
            io.netty.util.concurrent.EventExecutor r2 = r13.executor()
            r0.<init>(r15, r1, r2)
            r15 = 1
            io.netty.handler.codec.http2.Http2ConnectionEncoder r8 = r12.encoder()     // Catch:{ all -> 0x00d6 }
            boolean r1 = r14 instanceof io.netty.handler.codec.http.HttpMessage     // Catch:{ all -> 0x00d6 }
            r9 = 0
            if (r1 == 0) goto L_0x007d
            r1 = r14
            io.netty.handler.codec.http.HttpMessage r1 = (io.netty.handler.codec.http.HttpMessage) r1     // Catch:{ all -> 0x00d6 }
            io.netty.handler.codec.http.HttpHeaders r2 = r1.headers()     // Catch:{ all -> 0x00d6 }
            int r2 = r12.getStreamId(r2)     // Catch:{ all -> 0x00d6 }
            r12.currentStreamId = r2     // Catch:{ all -> 0x00d6 }
            io.netty.handler.codec.http.HttpScheme r2 = r12.httpScheme     // Catch:{ all -> 0x00d6 }
            if (r2 == 0) goto L_0x0055
            io.netty.handler.codec.http.HttpHeaders r2 = r1.headers()     // Catch:{ all -> 0x00d6 }
            io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames r3 = io.netty.handler.codec.http2.HttpConversionUtil.ExtensionHeaderNames.SCHEME     // Catch:{ all -> 0x00d6 }
            io.netty.util.AsciiString r4 = r3.text()     // Catch:{ all -> 0x00d6 }
            boolean r2 = r2.contains((java.lang.CharSequence) r4)     // Catch:{ all -> 0x00d6 }
            if (r2 != 0) goto L_0x0055
            io.netty.handler.codec.http.HttpHeaders r2 = r1.headers()     // Catch:{ all -> 0x00d6 }
            io.netty.util.AsciiString r3 = r3.text()     // Catch:{ all -> 0x00d6 }
            io.netty.handler.codec.http.HttpScheme r4 = r12.httpScheme     // Catch:{ all -> 0x00d6 }
            io.netty.util.AsciiString r4 = r4.name()     // Catch:{ all -> 0x00d6 }
            r2.set((java.lang.CharSequence) r3, (java.lang.Object) r4)     // Catch:{ all -> 0x00d6 }
        L_0x0055:
            boolean r2 = r12.validateHeaders     // Catch:{ all -> 0x00d6 }
            io.netty.handler.codec.http2.Http2Headers r5 = io.netty.handler.codec.http2.HttpConversionUtil.toHttp2Headers((io.netty.handler.codec.http.HttpMessage) r1, (boolean) r2)     // Catch:{ all -> 0x00d6 }
            boolean r2 = r14 instanceof io.netty.handler.codec.http.FullHttpMessage     // Catch:{ all -> 0x00d6 }
            if (r2 == 0) goto L_0x006e
            r2 = r14
            io.netty.handler.codec.http.FullHttpMessage r2 = (io.netty.handler.codec.http.FullHttpMessage) r2     // Catch:{ all -> 0x00d6 }
            io.netty.buffer.ByteBuf r2 = r2.content()     // Catch:{ all -> 0x00d6 }
            boolean r2 = r2.isReadable()     // Catch:{ all -> 0x00d6 }
            if (r2 != 0) goto L_0x006e
            r10 = r15
            goto L_0x006f
        L_0x006e:
            r10 = r9
        L_0x006f:
            int r3 = r12.currentStreamId     // Catch:{ all -> 0x00d6 }
            io.netty.handler.codec.http.HttpHeaders r4 = r1.headers()     // Catch:{ all -> 0x00d6 }
            r1 = r13
            r2 = r8
            r6 = r10
            r7 = r0
            writeHeaders(r1, r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x00d6 }
            goto L_0x007e
        L_0x007d:
            r10 = r9
        L_0x007e:
            if (r10 != 0) goto L_0x00d3
            boolean r1 = r14 instanceof io.netty.handler.codec.http.HttpContent     // Catch:{ all -> 0x00d6 }
            if (r1 == 0) goto L_0x00d3
            io.netty.handler.codec.http.EmptyHttpHeaders r1 = io.netty.handler.codec.http.EmptyHttpHeaders.INSTANCE     // Catch:{ all -> 0x00d6 }
            io.netty.handler.codec.http2.EmptyHttp2Headers r2 = io.netty.handler.codec.http2.EmptyHttp2Headers.INSTANCE     // Catch:{ all -> 0x00d6 }
            boolean r3 = r14 instanceof io.netty.handler.codec.http.LastHttpContent     // Catch:{ all -> 0x00d6 }
            if (r3 == 0) goto L_0x009d
            r1 = r14
            io.netty.handler.codec.http.LastHttpContent r1 = (io.netty.handler.codec.http.LastHttpContent) r1     // Catch:{ all -> 0x00d6 }
            io.netty.handler.codec.http.HttpHeaders r1 = r1.trailingHeaders()     // Catch:{ all -> 0x00d6 }
            boolean r2 = r12.validateHeaders     // Catch:{ all -> 0x00d6 }
            io.netty.handler.codec.http2.Http2Headers r2 = io.netty.handler.codec.http2.HttpConversionUtil.toHttp2Headers((io.netty.handler.codec.http.HttpHeaders) r1, (boolean) r2)     // Catch:{ all -> 0x00d6 }
            r10 = r1
            r11 = r2
            r1 = r15
            goto L_0x00a0
        L_0x009d:
            r10 = r1
            r11 = r2
            r1 = r9
        L_0x00a0:
            r2 = r14
            io.netty.handler.codec.http.HttpContent r2 = (io.netty.handler.codec.http.HttpContent) r2     // Catch:{ all -> 0x00d6 }
            io.netty.buffer.ByteBuf r4 = r2.content()     // Catch:{ all -> 0x00d6 }
            if (r1 == 0) goto L_0x00b1
            boolean r1 = r10.isEmpty()     // Catch:{ all -> 0x00d6 }
            if (r1 == 0) goto L_0x00b1
            r6 = r15
            goto L_0x00b2
        L_0x00b1:
            r6 = r9
        L_0x00b2:
            int r3 = r12.currentStreamId     // Catch:{ all -> 0x00d6 }
            r5 = 0
            io.netty.channel.ChannelPromise r7 = r0.newPromise()     // Catch:{ all -> 0x00d6 }
            r1 = r8
            r2 = r13
            r1.writeData(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x00d6 }
            boolean r1 = r10.isEmpty()     // Catch:{ all -> 0x00d1 }
            if (r1 != 0) goto L_0x00cf
            int r3 = r12.currentStreamId     // Catch:{ all -> 0x00d1 }
            r6 = 1
            r1 = r13
            r2 = r8
            r4 = r10
            r5 = r11
            r7 = r0
            writeHeaders(r1, r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x00d1 }
        L_0x00cf:
            r15 = r9
            goto L_0x00d3
        L_0x00d1:
            r1 = move-exception
            goto L_0x00d8
        L_0x00d3:
            if (r15 == 0) goto L_0x00e3
            goto L_0x00e0
        L_0x00d6:
            r1 = move-exception
            r9 = r15
        L_0x00d8:
            r12.onError(r13, r15, r1)     // Catch:{ all -> 0x00e7 }
            r0.setFailure((java.lang.Throwable) r1)     // Catch:{ all -> 0x00e7 }
            if (r9 == 0) goto L_0x00e3
        L_0x00e0:
            io.netty.util.ReferenceCountUtil.release(r14)
        L_0x00e3:
            r0.doneAllocatingPromises()
            return
        L_0x00e7:
            r13 = move-exception
            if (r9 == 0) goto L_0x00ed
            io.netty.util.ReferenceCountUtil.release(r14)
        L_0x00ed:
            r0.doneAllocatingPromises()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.HttpToHttp2ConnectionHandler.write(io.netty.channel.ChannelHandlerContext, java.lang.Object, io.netty.channel.ChannelPromise):void");
    }
}
