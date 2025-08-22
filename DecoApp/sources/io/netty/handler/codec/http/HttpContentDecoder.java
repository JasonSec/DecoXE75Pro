package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;

public abstract class HttpContentDecoder extends MessageToMessageDecoder<HttpObject> {
    static final String IDENTITY = HttpHeaderValues.IDENTITY.toString();
    private boolean continueResponse;
    protected ChannelHandlerContext ctx;
    private EmbeddedChannel decoder;
    private boolean needRead = true;

    private void cleanup() {
        EmbeddedChannel embeddedChannel = this.decoder;
        if (embeddedChannel != null) {
            embeddedChannel.finishAndReleaseAll();
            this.decoder = null;
        }
    }

    private void cleanupSafely(ChannelHandlerContext channelHandlerContext) {
        try {
            cleanup();
        } catch (Throwable th2) {
            channelHandlerContext.fireExceptionCaught(th2);
        }
    }

    private void decode(ByteBuf byteBuf, List<Object> list) {
        this.decoder.writeInbound(byteBuf.retain());
        fetchDecoderOutput(list);
    }

    private void decodeContent(HttpContent httpContent, List<Object> list) {
        decode(httpContent.content(), list);
        if (httpContent instanceof LastHttpContent) {
            finishDecode(list);
            HttpHeaders trailingHeaders = ((LastHttpContent) httpContent).trailingHeaders();
            if (trailingHeaders.isEmpty()) {
                list.add(LastHttpContent.EMPTY_LAST_CONTENT);
            } else {
                list.add(new ComposedLastHttpContent(trailingHeaders, DecoderResult.SUCCESS));
            }
        }
    }

    private void fetchDecoderOutput(List<Object> list) {
        while (true) {
            ByteBuf byteBuf = (ByteBuf) this.decoder.readInbound();
            if (byteBuf != null) {
                if (!byteBuf.isReadable()) {
                    byteBuf.release();
                } else {
                    list.add(new DefaultHttpContent(byteBuf));
                }
            } else {
                return;
            }
        }
    }

    private void finishDecode(List<Object> list) {
        if (this.decoder.finish()) {
            fetchDecoderOutput(list);
        }
        this.decoder = null;
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        cleanupSafely(channelHandlerContext);
        super.channelInactive(channelHandlerContext);
    }

    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        boolean z10 = this.needRead;
        this.needRead = true;
        try {
            channelHandlerContext.fireChannelReadComplete();
        } finally {
            if (z10 && !channelHandlerContext.channel().config().isAutoRead()) {
                channelHandlerContext.read();
            }
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0077 A[Catch:{ all -> 0x0131 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0082 A[Catch:{ all -> 0x0131 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void decode(io.netty.channel.ChannelHandlerContext r7, io.netty.handler.codec.http.HttpObject r8, java.util.List<java.lang.Object> r9) throws java.lang.Exception {
        /*
            r6 = this;
            boolean r7 = r8 instanceof io.netty.handler.codec.http.HttpResponse     // Catch:{ all -> 0x0131 }
            if (r7 == 0) goto L_0x0028
            r7 = r8
            io.netty.handler.codec.http.HttpResponse r7 = (io.netty.handler.codec.http.HttpResponse) r7     // Catch:{ all -> 0x0131 }
            io.netty.handler.codec.http.HttpResponseStatus r7 = r7.status()     // Catch:{ all -> 0x0131 }
            int r7 = r7.code()     // Catch:{ all -> 0x0131 }
            r0 = 100
            if (r7 != r0) goto L_0x0028
            boolean r7 = r8 instanceof io.netty.handler.codec.http.LastHttpContent     // Catch:{ all -> 0x0131 }
            if (r7 != 0) goto L_0x001a
            r7 = 1
            r6.continueResponse = r7     // Catch:{ all -> 0x0131 }
        L_0x001a:
            java.lang.Object r7 = io.netty.util.ReferenceCountUtil.retain(r8)     // Catch:{ all -> 0x0131 }
        L_0x001e:
            r9.add(r7)     // Catch:{ all -> 0x0131 }
            boolean r7 = r9.isEmpty()
            r6.needRead = r7
            return
        L_0x0028:
            boolean r7 = r6.continueResponse     // Catch:{ all -> 0x0131 }
            r0 = 0
            if (r7 == 0) goto L_0x0038
            boolean r7 = r8 instanceof io.netty.handler.codec.http.LastHttpContent     // Catch:{ all -> 0x0131 }
            if (r7 == 0) goto L_0x0033
            r6.continueResponse = r0     // Catch:{ all -> 0x0131 }
        L_0x0033:
            java.lang.Object r7 = io.netty.util.ReferenceCountUtil.retain(r8)     // Catch:{ all -> 0x0131 }
            goto L_0x001e
        L_0x0038:
            boolean r7 = r8 instanceof io.netty.handler.codec.http.HttpMessage     // Catch:{ all -> 0x0131 }
            if (r7 == 0) goto L_0x0115
            r6.cleanup()     // Catch:{ all -> 0x0131 }
            r7 = r8
            io.netty.handler.codec.http.HttpMessage r7 = (io.netty.handler.codec.http.HttpMessage) r7     // Catch:{ all -> 0x0131 }
            io.netty.handler.codec.http.HttpHeaders r1 = r7.headers()     // Catch:{ all -> 0x0131 }
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderNames.CONTENT_ENCODING     // Catch:{ all -> 0x0131 }
            java.lang.String r3 = r1.get((java.lang.CharSequence) r2)     // Catch:{ all -> 0x0131 }
            if (r3 == 0) goto L_0x0053
        L_0x004e:
            java.lang.String r0 = r3.trim()     // Catch:{ all -> 0x0131 }
            goto L_0x006f
        L_0x0053:
            io.netty.util.AsciiString r3 = io.netty.handler.codec.http.HttpHeaderNames.TRANSFER_ENCODING     // Catch:{ all -> 0x0131 }
            java.lang.String r3 = r1.get((java.lang.CharSequence) r3)     // Catch:{ all -> 0x0131 }
            if (r3 == 0) goto L_0x006d
            java.lang.String r4 = ","
            int r4 = r3.indexOf(r4)     // Catch:{ all -> 0x0131 }
            r5 = -1
            if (r4 == r5) goto L_0x004e
            java.lang.String r0 = r3.substring(r0, r4)     // Catch:{ all -> 0x0131 }
            java.lang.String r0 = r0.trim()     // Catch:{ all -> 0x0131 }
            goto L_0x006f
        L_0x006d:
            java.lang.String r0 = IDENTITY     // Catch:{ all -> 0x0131 }
        L_0x006f:
            io.netty.channel.embedded.EmbeddedChannel r3 = r6.newContentDecoder(r0)     // Catch:{ all -> 0x0131 }
            r6.decoder = r3     // Catch:{ all -> 0x0131 }
            if (r3 != 0) goto L_0x0082
            boolean r8 = r7 instanceof io.netty.handler.codec.http.HttpContent     // Catch:{ all -> 0x0131 }
            if (r8 == 0) goto L_0x001e
            r8 = r7
            io.netty.handler.codec.http.HttpContent r8 = (io.netty.handler.codec.http.HttpContent) r8     // Catch:{ all -> 0x0131 }
            r8.retain()     // Catch:{ all -> 0x0131 }
            goto L_0x001e
        L_0x0082:
            io.netty.util.AsciiString r3 = io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH     // Catch:{ all -> 0x0131 }
            boolean r4 = r1.contains((java.lang.CharSequence) r3)     // Catch:{ all -> 0x0131 }
            if (r4 == 0) goto L_0x0094
            r1.remove((java.lang.CharSequence) r3)     // Catch:{ all -> 0x0131 }
            io.netty.util.AsciiString r3 = io.netty.handler.codec.http.HttpHeaderNames.TRANSFER_ENCODING     // Catch:{ all -> 0x0131 }
            io.netty.util.AsciiString r4 = io.netty.handler.codec.http.HttpHeaderValues.CHUNKED     // Catch:{ all -> 0x0131 }
            r1.set((java.lang.CharSequence) r3, (java.lang.Object) r4)     // Catch:{ all -> 0x0131 }
        L_0x0094:
            java.lang.String r0 = r6.getTargetContentEncoding(r0)     // Catch:{ all -> 0x0131 }
            io.netty.util.AsciiString r3 = io.netty.handler.codec.http.HttpHeaderValues.IDENTITY     // Catch:{ all -> 0x0131 }
            boolean r3 = r3.contentEquals(r0)     // Catch:{ all -> 0x0131 }
            if (r3 == 0) goto L_0x00a4
            r1.remove((java.lang.CharSequence) r2)     // Catch:{ all -> 0x0131 }
            goto L_0x00a7
        L_0x00a4:
            r1.set((java.lang.CharSequence) r2, (java.lang.Object) r0)     // Catch:{ all -> 0x0131 }
        L_0x00a7:
            boolean r0 = r7 instanceof io.netty.handler.codec.http.HttpContent     // Catch:{ all -> 0x0131 }
            if (r0 == 0) goto L_0x0112
            boolean r0 = r7 instanceof io.netty.handler.codec.http.HttpRequest     // Catch:{ all -> 0x0131 }
            if (r0 == 0) goto L_0x00c4
            r0 = r7
            io.netty.handler.codec.http.HttpRequest r0 = (io.netty.handler.codec.http.HttpRequest) r0     // Catch:{ all -> 0x0131 }
            io.netty.handler.codec.http.DefaultHttpRequest r1 = new io.netty.handler.codec.http.DefaultHttpRequest     // Catch:{ all -> 0x0131 }
            io.netty.handler.codec.http.HttpVersion r2 = r0.protocolVersion()     // Catch:{ all -> 0x0131 }
            io.netty.handler.codec.http.HttpMethod r3 = r0.method()     // Catch:{ all -> 0x0131 }
            java.lang.String r0 = r0.uri()     // Catch:{ all -> 0x0131 }
            r1.<init>(r2, r3, r0)     // Catch:{ all -> 0x0131 }
            goto L_0x00d8
        L_0x00c4:
            boolean r0 = r7 instanceof io.netty.handler.codec.http.HttpResponse     // Catch:{ all -> 0x0131 }
            if (r0 == 0) goto L_0x00ee
            r0 = r7
            io.netty.handler.codec.http.HttpResponse r0 = (io.netty.handler.codec.http.HttpResponse) r0     // Catch:{ all -> 0x0131 }
            io.netty.handler.codec.http.DefaultHttpResponse r1 = new io.netty.handler.codec.http.DefaultHttpResponse     // Catch:{ all -> 0x0131 }
            io.netty.handler.codec.http.HttpVersion r2 = r0.protocolVersion()     // Catch:{ all -> 0x0131 }
            io.netty.handler.codec.http.HttpResponseStatus r0 = r0.status()     // Catch:{ all -> 0x0131 }
            r1.<init>(r2, r0)     // Catch:{ all -> 0x0131 }
        L_0x00d8:
            io.netty.handler.codec.http.HttpHeaders r0 = r1.headers()     // Catch:{ all -> 0x0131 }
            io.netty.handler.codec.http.HttpHeaders r2 = r7.headers()     // Catch:{ all -> 0x0131 }
            r0.set(r2)     // Catch:{ all -> 0x0131 }
            io.netty.handler.codec.DecoderResult r7 = r7.decoderResult()     // Catch:{ all -> 0x0131 }
            r1.setDecoderResult(r7)     // Catch:{ all -> 0x0131 }
            r9.add(r1)     // Catch:{ all -> 0x0131 }
            goto L_0x0115
        L_0x00ee:
            io.netty.handler.codec.CodecException r8 = new io.netty.handler.codec.CodecException     // Catch:{ all -> 0x0131 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0131 }
            r0.<init>()     // Catch:{ all -> 0x0131 }
            java.lang.String r1 = "Object of class "
            r0.append(r1)     // Catch:{ all -> 0x0131 }
            java.lang.Class r7 = r7.getClass()     // Catch:{ all -> 0x0131 }
            java.lang.String r7 = r7.getName()     // Catch:{ all -> 0x0131 }
            r0.append(r7)     // Catch:{ all -> 0x0131 }
            java.lang.String r7 = " is not an HttpRequest or HttpResponse"
            r0.append(r7)     // Catch:{ all -> 0x0131 }
            java.lang.String r7 = r0.toString()     // Catch:{ all -> 0x0131 }
            r8.<init>((java.lang.String) r7)     // Catch:{ all -> 0x0131 }
            throw r8     // Catch:{ all -> 0x0131 }
        L_0x0112:
            r9.add(r7)     // Catch:{ all -> 0x0131 }
        L_0x0115:
            boolean r7 = r8 instanceof io.netty.handler.codec.http.HttpContent     // Catch:{ all -> 0x0131 }
            if (r7 == 0) goto L_0x012a
            io.netty.handler.codec.http.HttpContent r8 = (io.netty.handler.codec.http.HttpContent) r8     // Catch:{ all -> 0x0131 }
            io.netty.channel.embedded.EmbeddedChannel r7 = r6.decoder     // Catch:{ all -> 0x0131 }
            if (r7 != 0) goto L_0x0127
            io.netty.handler.codec.http.HttpContent r7 = r8.retain()     // Catch:{ all -> 0x0131 }
            r9.add(r7)     // Catch:{ all -> 0x0131 }
            goto L_0x012a
        L_0x0127:
            r6.decodeContent(r8, r9)     // Catch:{ all -> 0x0131 }
        L_0x012a:
            boolean r7 = r9.isEmpty()
            r6.needRead = r7
            return
        L_0x0131:
            r7 = move-exception
            boolean r8 = r9.isEmpty()
            r6.needRead = r8
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.HttpContentDecoder.decode(io.netty.channel.ChannelHandlerContext, io.netty.handler.codec.http.HttpObject, java.util.List):void");
    }

    /* access modifiers changed from: protected */
    public String getTargetContentEncoding(String str) throws Exception {
        return IDENTITY;
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
        super.handlerAdded(channelHandlerContext);
    }

    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        cleanupSafely(channelHandlerContext);
        super.handlerRemoved(channelHandlerContext);
    }

    /* access modifiers changed from: protected */
    public abstract EmbeddedChannel newContentDecoder(String str) throws Exception;
}
