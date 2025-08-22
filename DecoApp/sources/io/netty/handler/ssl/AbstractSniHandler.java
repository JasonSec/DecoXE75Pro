package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.CharsetUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.c;
import io.netty.util.internal.ObjectUtil;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public abstract class AbstractSniHandler<T> extends SslClientHelloHandler<T> {
    protected final long handshakeTimeoutMillis;
    private String hostname;
    private c<?> timeoutFuture;

    public AbstractSniHandler() {
        this(0, 0);
    }

    protected AbstractSniHandler(int i10, long j10) {
        super(i10);
        this.handshakeTimeoutMillis = ObjectUtil.checkPositiveOrZero(j10, "handshakeTimeoutMillis");
    }

    protected AbstractSniHandler(long j10) {
        this(0, j10);
    }

    private void checkStartTimeout(final ChannelHandlerContext channelHandlerContext) {
        if (this.handshakeTimeoutMillis > 0 && this.timeoutFuture == null) {
            this.timeoutFuture = channelHandlerContext.executor().schedule((Runnable) new Runnable() {
                public void run() {
                    if (channelHandlerContext.channel().isActive()) {
                        channelHandlerContext.fireUserEventTriggered(new SniCompletionEvent((Throwable) new SslHandshakeTimeoutException("handshake timed out after " + AbstractSniHandler.this.handshakeTimeoutMillis + "ms")));
                        channelHandlerContext.close();
                    }
                }
            }, this.handshakeTimeoutMillis, TimeUnit.MILLISECONDS);
        }
    }

    private static String extractSniHostname(ByteBuf byteBuf) {
        int readerIndex = byteBuf.readerIndex();
        int writerIndex = byteBuf.writerIndex();
        int i10 = readerIndex + 34;
        if (writerIndex - i10 < 6) {
            return null;
        }
        int unsignedByte = i10 + byteBuf.getUnsignedByte(i10) + 1;
        int unsignedShort = unsignedByte + byteBuf.getUnsignedShort(unsignedByte) + 2;
        int unsignedByte2 = unsignedShort + byteBuf.getUnsignedByte(unsignedShort) + 1;
        int unsignedShort2 = byteBuf.getUnsignedShort(unsignedByte2);
        int i11 = unsignedByte2 + 2;
        int i12 = unsignedShort2 + i11;
        if (i12 > writerIndex) {
            return null;
        }
        while (i12 - i11 >= 4) {
            int unsignedShort3 = byteBuf.getUnsignedShort(i11);
            int i13 = i11 + 2;
            int unsignedShort4 = byteBuf.getUnsignedShort(i13);
            int i14 = i13 + 2;
            if (i12 - i14 < unsignedShort4) {
                return null;
            }
            if (unsignedShort3 == 0) {
                int i15 = i14 + 2;
                if (i12 - i15 < 3) {
                    return null;
                }
                short unsignedByte3 = byteBuf.getUnsignedByte(i15);
                int i16 = i15 + 1;
                if (unsignedByte3 != 0) {
                    return null;
                }
                int unsignedShort5 = byteBuf.getUnsignedShort(i16);
                int i17 = i16 + 2;
                if (i12 - i17 < unsignedShort5) {
                    return null;
                }
                return byteBuf.toString(i17, unsignedShort5, CharsetUtil.US_ASCII).toLowerCase(Locale.US);
            }
            i11 = i14 + unsignedShort4;
        }
        return null;
    }

    private static void fireSniCompletionEvent(ChannelHandlerContext channelHandlerContext, String str, Future<?> future) {
        Throwable cause = future.cause();
        if (cause == null) {
            channelHandlerContext.fireUserEventTriggered(new SniCompletionEvent(str));
        } else {
            channelHandlerContext.fireUserEventTriggered(new SniCompletionEvent(str, cause));
        }
    }

    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.fireChannelActive();
        checkStartTimeout(channelHandlerContext);
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (channelHandlerContext.channel().isActive()) {
            checkStartTimeout(channelHandlerContext);
        }
    }

    /* access modifiers changed from: protected */
    public Future<T> lookup(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        String extractSniHostname = byteBuf == null ? null : extractSniHostname(byteBuf);
        this.hostname = extractSniHostname;
        return lookup(channelHandlerContext, extractSniHostname);
    }

    /* access modifiers changed from: protected */
    public abstract Future<T> lookup(ChannelHandlerContext channelHandlerContext, String str) throws Exception;

    /* access modifiers changed from: protected */
    public void onLookupComplete(ChannelHandlerContext channelHandlerContext, Future<T> future) throws Exception {
        c<?> cVar = this.timeoutFuture;
        if (cVar != null) {
            cVar.cancel(false);
        }
        try {
            onLookupComplete(channelHandlerContext, this.hostname, future);
        } finally {
            fireSniCompletionEvent(channelHandlerContext, this.hostname, future);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void onLookupComplete(ChannelHandlerContext channelHandlerContext, String str, Future<T> future) throws Exception;
}
