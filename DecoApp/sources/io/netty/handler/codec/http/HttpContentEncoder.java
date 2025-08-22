package io.netty.handler.codec.http;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.MessageToMessageCodec;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import kl.c;

public abstract class HttpContentEncoder extends MessageToMessageCodec<HttpRequest, HttpObject> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final CharSequence ZERO_LENGTH_CONNECT = "CONNECT";
    private static final CharSequence ZERO_LENGTH_HEAD = c.f87119b;
    private final Queue<CharSequence> acceptEncodingQueue = new ArrayDeque();
    private EmbeddedChannel encoder;
    private State state = State.AWAIT_HEADERS;

    /* renamed from: io.netty.handler.codec.http.HttpContentEncoder$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http$HttpContentEncoder$State;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                io.netty.handler.codec.http.HttpContentEncoder$State[] r0 = io.netty.handler.codec.http.HttpContentEncoder.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$http$HttpContentEncoder$State = r0
                io.netty.handler.codec.http.HttpContentEncoder$State r1 = io.netty.handler.codec.http.HttpContentEncoder.State.AWAIT_HEADERS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$HttpContentEncoder$State     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.http.HttpContentEncoder$State r1 = io.netty.handler.codec.http.HttpContentEncoder.State.AWAIT_CONTENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$HttpContentEncoder$State     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.handler.codec.http.HttpContentEncoder$State r1 = io.netty.handler.codec.http.HttpContentEncoder.State.PASS_THROUGH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.HttpContentEncoder.AnonymousClass1.<clinit>():void");
        }
    }

    public static final class Result {
        private final EmbeddedChannel contentEncoder;
        private final String targetContentEncoding;

        public Result(String str, EmbeddedChannel embeddedChannel) {
            this.targetContentEncoding = (String) ObjectUtil.checkNotNull(str, "targetContentEncoding");
            this.contentEncoder = (EmbeddedChannel) ObjectUtil.checkNotNull(embeddedChannel, "contentEncoder");
        }

        public EmbeddedChannel contentEncoder() {
            return this.contentEncoder;
        }

        public String targetContentEncoding() {
            return this.targetContentEncoding;
        }
    }

    private enum State {
        PASS_THROUGH,
        AWAIT_HEADERS,
        AWAIT_CONTENT
    }

    private void cleanup() {
        EmbeddedChannel embeddedChannel = this.encoder;
        if (embeddedChannel != null) {
            embeddedChannel.finishAndReleaseAll();
            this.encoder = null;
        }
    }

    private void cleanupSafely(ChannelHandlerContext channelHandlerContext) {
        try {
            cleanup();
        } catch (Throwable th2) {
            channelHandlerContext.fireExceptionCaught(th2);
        }
    }

    private void encode(ByteBuf byteBuf, List<Object> list) {
        this.encoder.writeOutbound(byteBuf.retain());
        fetchEncoderOutput(list);
    }

    private boolean encodeContent(HttpContent httpContent, List<Object> list) {
        encode(httpContent.content(), list);
        if (!(httpContent instanceof LastHttpContent)) {
            return false;
        }
        finishEncode(list);
        HttpHeaders trailingHeaders = ((LastHttpContent) httpContent).trailingHeaders();
        if (trailingHeaders.isEmpty()) {
            list.add(LastHttpContent.EMPTY_LAST_CONTENT);
            return true;
        }
        list.add(new ComposedLastHttpContent(trailingHeaders, DecoderResult.SUCCESS));
        return true;
    }

    private void encodeFullResponse(HttpResponse httpResponse, HttpContent httpContent, List<Object> list) {
        encodeContent(httpContent, list);
        if (HttpUtil.isContentLengthSet(httpResponse)) {
            int i10 = 0;
            for (int size = list.size(); size < list.size(); size++) {
                Object obj = list.get(size);
                if (obj instanceof HttpContent) {
                    i10 += ((HttpContent) obj).content().readableBytes();
                }
            }
            HttpUtil.setContentLength(httpResponse, (long) i10);
            return;
        }
        httpResponse.headers().set((CharSequence) HttpHeaderNames.TRANSFER_ENCODING, (Object) HttpHeaderValues.CHUNKED);
    }

    private static void ensureContent(HttpObject httpObject) {
        if (!(httpObject instanceof HttpContent)) {
            throw new IllegalStateException("unexpected message type: " + httpObject.getClass().getName() + " (expected: " + HttpContent.class.getSimpleName() + ')');
        }
    }

    private static void ensureHeaders(HttpObject httpObject) {
        if (!(httpObject instanceof HttpResponse)) {
            throw new IllegalStateException("unexpected message type: " + httpObject.getClass().getName() + " (expected: " + HttpResponse.class.getSimpleName() + ')');
        }
    }

    private void fetchEncoderOutput(List<Object> list) {
        while (true) {
            ByteBuf byteBuf = (ByteBuf) this.encoder.readOutbound();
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

    private void finishEncode(List<Object> list) {
        if (this.encoder.finish()) {
            fetchEncoderOutput(list);
        }
        this.encoder = null;
    }

    private static boolean isPassthru(HttpVersion httpVersion, int i10, CharSequence charSequence) {
        return i10 < 200 || i10 == 204 || i10 == 304 || charSequence == ZERO_LENGTH_HEAD || (charSequence == ZERO_LENGTH_CONNECT && i10 == 200) || httpVersion == HttpVersion.HTTP_1_0;
    }

    public boolean acceptOutboundMessage(Object obj) throws Exception {
        return (obj instanceof HttpContent) || (obj instanceof HttpResponse);
    }

    /* access modifiers changed from: protected */
    public abstract Result beginEncode(HttpResponse httpResponse, String str) throws Exception;

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        cleanupSafely(channelHandlerContext);
        super.channelInactive(channelHandlerContext);
    }

    /* access modifiers changed from: protected */
    public void decode(ChannelHandlerContext channelHandlerContext, HttpRequest httpRequest, List<Object> list) throws Exception {
        List<String> all = httpRequest.headers().getAll((CharSequence) HttpHeaderNames.ACCEPT_ENCODING);
        int size = all.size();
        CharSequence join = size != 0 ? size != 1 ? StringUtil.join(AppInfo.f17638o, all) : all.get(0) : HttpContentDecoder.IDENTITY;
        HttpMethod method = httpRequest.method();
        if (HttpMethod.HEAD.equals(method)) {
            join = ZERO_LENGTH_HEAD;
        } else if (HttpMethod.CONNECT.equals(method)) {
            join = ZERO_LENGTH_CONNECT;
        }
        this.acceptEncodingQueue.add(join);
        list.add(ReferenceCountUtil.retain(httpRequest));
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0060, code lost:
        if (r5 != false) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0068, code lost:
        r7.add(io.netty.util.ReferenceCountUtil.retain(r0));
        r5 = io.netty.handler.codec.http.HttpContentEncoder.State.PASS_THROUGH;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008d, code lost:
        if (r5 != false) goto L_0x0062;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void encode(io.netty.channel.ChannelHandlerContext r5, io.netty.handler.codec.http.HttpObject r6, java.util.List<java.lang.Object> r7) throws java.lang.Exception {
        /*
            r4 = this;
            boolean r5 = r6 instanceof io.netty.handler.codec.http.HttpResponse
            r0 = 1
            if (r5 == 0) goto L_0x000b
            boolean r5 = r6 instanceof io.netty.handler.codec.http.LastHttpContent
            if (r5 == 0) goto L_0x000b
            r5 = r0
            goto L_0x000c
        L_0x000b:
            r5 = 0
        L_0x000c:
            int[] r1 = io.netty.handler.codec.http.HttpContentEncoder.AnonymousClass1.$SwitchMap$io$netty$handler$codec$http$HttpContentEncoder$State
            io.netty.handler.codec.http.HttpContentEncoder$State r2 = r4.state
            int r2 = r2.ordinal()
            r1 = r1[r2]
            if (r1 == r0) goto L_0x0030
            r5 = 2
            if (r1 == r5) goto L_0x00ed
            r5 = 3
            if (r1 == r5) goto L_0x0020
            goto L_0x010d
        L_0x0020:
            ensureContent(r6)
            java.lang.Object r5 = io.netty.util.ReferenceCountUtil.retain(r6)
            r7.add(r5)
            boolean r5 = r6 instanceof io.netty.handler.codec.http.LastHttpContent
            if (r5 == 0) goto L_0x010d
            goto L_0x00f8
        L_0x0030:
            ensureHeaders(r6)
            r0 = r6
            io.netty.handler.codec.http.HttpResponse r0 = (io.netty.handler.codec.http.HttpResponse) r0
            io.netty.handler.codec.http.HttpResponseStatus r1 = r0.status()
            int r1 = r1.code()
            io.netty.handler.codec.http.HttpResponseStatus r2 = r0.status()
            io.netty.handler.codec.http.HttpStatusClass r2 = r2.codeClass()
            io.netty.handler.codec.http.HttpStatusClass r3 = io.netty.handler.codec.http.HttpStatusClass.INFORMATIONAL
            if (r2 != r3) goto L_0x004c
            r2 = 0
            goto L_0x0056
        L_0x004c:
            java.util.Queue<java.lang.CharSequence> r2 = r4.acceptEncodingQueue
            java.lang.Object r2 = r2.poll()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto L_0x010e
        L_0x0056:
            io.netty.handler.codec.http.HttpVersion r3 = r0.protocolVersion()
            boolean r1 = isPassthru(r3, r1, r2)
            if (r1 == 0) goto L_0x0073
            if (r5 == 0) goto L_0x0068
        L_0x0062:
            java.lang.Object r5 = io.netty.util.ReferenceCountUtil.retain(r0)
            goto L_0x010a
        L_0x0068:
            java.lang.Object r5 = io.netty.util.ReferenceCountUtil.retain(r0)
            r7.add(r5)
            io.netty.handler.codec.http.HttpContentEncoder$State r5 = io.netty.handler.codec.http.HttpContentEncoder.State.PASS_THROUGH
            goto L_0x00fa
        L_0x0073:
            if (r5 == 0) goto L_0x0083
            r1 = r0
            io.netty.buffer.ByteBufHolder r1 = (io.netty.buffer.ByteBufHolder) r1
            io.netty.buffer.ByteBuf r1 = r1.content()
            boolean r1 = r1.isReadable()
            if (r1 != 0) goto L_0x0083
            goto L_0x0062
        L_0x0083:
            java.lang.String r1 = r2.toString()
            io.netty.handler.codec.http.HttpContentEncoder$Result r1 = r4.beginEncode(r0, r1)
            if (r1 != 0) goto L_0x0090
            if (r5 == 0) goto L_0x0068
            goto L_0x0062
        L_0x0090:
            io.netty.channel.embedded.EmbeddedChannel r2 = r1.contentEncoder()
            r4.encoder = r2
            io.netty.handler.codec.http.HttpHeaders r2 = r0.headers()
            io.netty.util.AsciiString r3 = io.netty.handler.codec.http.HttpHeaderNames.CONTENT_ENCODING
            java.lang.String r1 = r1.targetContentEncoding()
            r2.set((java.lang.CharSequence) r3, (java.lang.Object) r1)
            if (r5 == 0) goto L_0x00c9
            io.netty.handler.codec.http.DefaultHttpResponse r5 = new io.netty.handler.codec.http.DefaultHttpResponse
            io.netty.handler.codec.http.HttpVersion r6 = r0.protocolVersion()
            io.netty.handler.codec.http.HttpResponseStatus r1 = r0.status()
            r5.<init>(r6, r1)
            io.netty.handler.codec.http.HttpHeaders r6 = r5.headers()
            io.netty.handler.codec.http.HttpHeaders r1 = r0.headers()
            r6.set(r1)
            r7.add(r5)
            ensureContent(r0)
            io.netty.handler.codec.http.HttpContent r0 = (io.netty.handler.codec.http.HttpContent) r0
            r4.encodeFullResponse(r5, r0, r7)
            goto L_0x010d
        L_0x00c9:
            io.netty.handler.codec.http.HttpHeaders r5 = r0.headers()
            io.netty.util.AsciiString r1 = io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
            r5.remove((java.lang.CharSequence) r1)
            io.netty.handler.codec.http.HttpHeaders r5 = r0.headers()
            io.netty.util.AsciiString r1 = io.netty.handler.codec.http.HttpHeaderNames.TRANSFER_ENCODING
            io.netty.util.AsciiString r2 = io.netty.handler.codec.http.HttpHeaderValues.CHUNKED
            r5.set((java.lang.CharSequence) r1, (java.lang.Object) r2)
            java.lang.Object r5 = io.netty.util.ReferenceCountUtil.retain(r0)
            r7.add(r5)
            io.netty.handler.codec.http.HttpContentEncoder$State r5 = io.netty.handler.codec.http.HttpContentEncoder.State.AWAIT_CONTENT
            r4.state = r5
            boolean r5 = r6 instanceof io.netty.handler.codec.http.HttpContent
            if (r5 != 0) goto L_0x00ed
            goto L_0x010d
        L_0x00ed:
            ensureContent(r6)
            io.netty.handler.codec.http.HttpContent r6 = (io.netty.handler.codec.http.HttpContent) r6
            boolean r5 = r4.encodeContent(r6, r7)
            if (r5 == 0) goto L_0x00fd
        L_0x00f8:
            io.netty.handler.codec.http.HttpContentEncoder$State r5 = io.netty.handler.codec.http.HttpContentEncoder.State.AWAIT_HEADERS
        L_0x00fa:
            r4.state = r5
            goto L_0x010d
        L_0x00fd:
            boolean r5 = r7.isEmpty()
            if (r5 == 0) goto L_0x010d
            io.netty.handler.codec.http.DefaultHttpContent r5 = new io.netty.handler.codec.http.DefaultHttpContent
            io.netty.buffer.ByteBuf r6 = io.netty.buffer.Unpooled.EMPTY_BUFFER
            r5.<init>(r6)
        L_0x010a:
            r7.add(r5)
        L_0x010d:
            return
        L_0x010e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "cannot send more responses than requests"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.HttpContentEncoder.encode(io.netty.channel.ChannelHandlerContext, io.netty.handler.codec.http.HttpObject, java.util.List):void");
    }

    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        cleanupSafely(channelHandlerContext);
        super.handlerRemoved(channelHandlerContext);
    }
}
