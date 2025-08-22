package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.a;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.util.List;

public abstract class SslClientHelloHandler<T> extends ByteToMessageDecoder implements ChannelOutboundHandler {
    public static final int MAX_CLIENT_HELLO_LENGTH = 16777215;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) SslClientHelloHandler.class);
    private ByteBuf handshakeBuffer;
    private boolean handshakeFailed;
    private final int maxClientHelloLength;
    /* access modifiers changed from: private */
    public boolean readPending;
    /* access modifiers changed from: private */
    public boolean suppressRead;

    public SslClientHelloHandler() {
        this(16777215);
    }

    protected SslClientHelloHandler(int i10) {
        this.maxClientHelloLength = ObjectUtil.checkInRange(i10, 0, 16777215, "maxClientHelloLength");
    }

    private void releaseHandshakeBuffer() {
        releaseIfNotNull(this.handshakeBuffer);
        this.handshakeBuffer = null;
    }

    /* access modifiers changed from: private */
    public static void releaseIfNotNull(ByteBuf byteBuf) {
        if (byteBuf != null) {
            byteBuf.release();
        }
    }

    private void select(final ChannelHandlerContext channelHandlerContext, final ByteBuf byteBuf) throws Exception {
        try {
            Future lookup = lookup(channelHandlerContext, byteBuf);
            if (lookup.isDone()) {
                onLookupComplete(channelHandlerContext, lookup);
            } else {
                this.suppressRead = true;
                lookup.addListener(new a<T>() {
                    /* JADX WARNING: Removed duplicated region for block: B:15:0x0032  */
                    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public void operationComplete(io.netty.util.concurrent.Future<T> r4) {
                        /*
                            r3 = this;
                            io.netty.buffer.ByteBuf r0 = r4
                            io.netty.handler.ssl.SslClientHelloHandler.releaseIfNotNull(r0)
                            r0 = 0
                            io.netty.handler.ssl.SslClientHelloHandler r1 = io.netty.handler.ssl.SslClientHelloHandler.this     // Catch:{ all -> 0x003d }
                            boolean unused = r1.suppressRead = r0     // Catch:{ all -> 0x003d }
                            io.netty.handler.ssl.SslClientHelloHandler r1 = io.netty.handler.ssl.SslClientHelloHandler.this     // Catch:{ DecoderException -> 0x0026, Exception -> 0x001a, all -> 0x0013 }
                            io.netty.channel.ChannelHandlerContext r2 = r3     // Catch:{ DecoderException -> 0x0026, Exception -> 0x001a, all -> 0x0013 }
                            r1.onLookupComplete(r2, r4)     // Catch:{ DecoderException -> 0x0026, Exception -> 0x001a, all -> 0x0013 }
                            goto L_0x002a
                        L_0x0013:
                            r4 = move-exception
                            io.netty.channel.ChannelHandlerContext r1 = r3     // Catch:{ all -> 0x003d }
                        L_0x0016:
                            r1.fireExceptionCaught(r4)     // Catch:{ all -> 0x003d }
                            goto L_0x002a
                        L_0x001a:
                            r4 = move-exception
                            io.netty.channel.ChannelHandlerContext r1 = r3     // Catch:{ all -> 0x003d }
                            io.netty.handler.codec.DecoderException r2 = new io.netty.handler.codec.DecoderException     // Catch:{ all -> 0x003d }
                            r2.<init>((java.lang.Throwable) r4)     // Catch:{ all -> 0x003d }
                            r1.fireExceptionCaught(r2)     // Catch:{ all -> 0x003d }
                            goto L_0x002a
                        L_0x0026:
                            r4 = move-exception
                            io.netty.channel.ChannelHandlerContext r1 = r3     // Catch:{ all -> 0x003d }
                            goto L_0x0016
                        L_0x002a:
                            io.netty.handler.ssl.SslClientHelloHandler r4 = io.netty.handler.ssl.SslClientHelloHandler.this
                            boolean r4 = r4.readPending
                            if (r4 == 0) goto L_0x003c
                            io.netty.handler.ssl.SslClientHelloHandler r4 = io.netty.handler.ssl.SslClientHelloHandler.this
                            boolean unused = r4.readPending = r0
                            io.netty.channel.ChannelHandlerContext r4 = r3
                            r4.read()
                        L_0x003c:
                            return
                        L_0x003d:
                            r4 = move-exception
                            io.netty.handler.ssl.SslClientHelloHandler r1 = io.netty.handler.ssl.SslClientHelloHandler.this
                            boolean r1 = r1.readPending
                            if (r1 == 0) goto L_0x0050
                            io.netty.handler.ssl.SslClientHelloHandler r1 = io.netty.handler.ssl.SslClientHelloHandler.this
                            boolean unused = r1.readPending = r0
                            io.netty.channel.ChannelHandlerContext r0 = r3
                            r0.read()
                        L_0x0050:
                            throw r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.SslClientHelloHandler.AnonymousClass1.operationComplete(io.netty.util.concurrent.Future):void");
                    }
                });
                byteBuf = null;
            }
        } catch (Throwable th2) {
            releaseIfNotNull(byteBuf);
            throw th2;
        }
        releaseIfNotNull(byteBuf);
    }

    public void bind(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.bind(socketAddress, channelPromise);
    }

    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.close(channelPromise);
    }

    public void connect(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.connect(socketAddress, socketAddress2, channelPromise);
    }

    /* access modifiers changed from: protected */
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        if (!this.suppressRead && !this.handshakeFailed) {
            try {
                int readerIndex = byteBuf.readerIndex();
                int readableBytes = byteBuf.readableBytes();
                int i10 = -1;
                while (readableBytes >= 5) {
                    switch (byteBuf.getUnsignedByte(readerIndex)) {
                        case 20:
                        case 21:
                            int encryptedPacketLength = SslUtils.getEncryptedPacketLength(byteBuf, readerIndex);
                            if (encryptedPacketLength == -2) {
                                this.handshakeFailed = true;
                                NotSslRecordException notSslRecordException = new NotSslRecordException("not an SSL/TLS record: " + ByteBufUtil.hexDump(byteBuf));
                                byteBuf.skipBytes(byteBuf.readableBytes());
                                channelHandlerContext.fireUserEventTriggered(new SniCompletionEvent((Throwable) notSslRecordException));
                                SslUtils.handleHandshakeFailure(channelHandlerContext, notSslRecordException, true);
                                throw notSslRecordException;
                            } else if (encryptedPacketLength != -1) {
                                select(channelHandlerContext, (ByteBuf) null);
                                return;
                            } else {
                                return;
                            }
                        case 22:
                            if (byteBuf.getUnsignedByte(readerIndex + 1) != 3) {
                                break;
                            } else {
                                int unsignedShort = byteBuf.getUnsignedShort(readerIndex + 3) + 5;
                                if (readableBytes >= unsignedShort) {
                                    if (unsignedShort == 5) {
                                        select(channelHandlerContext, (ByteBuf) null);
                                        return;
                                    }
                                    int i11 = readerIndex + unsignedShort;
                                    if (i10 == -1) {
                                        int i12 = readerIndex + 4;
                                        if (i12 <= i11) {
                                            int i13 = readerIndex + 5;
                                            if (byteBuf.getUnsignedByte(i13) != 1) {
                                                select(channelHandlerContext, (ByteBuf) null);
                                                return;
                                            }
                                            int unsignedMedium = byteBuf.getUnsignedMedium(i13 + 1);
                                            int i14 = this.maxClientHelloLength;
                                            if (unsignedMedium > i14) {
                                                if (i14 != 0) {
                                                    TooLongFrameException tooLongFrameException = new TooLongFrameException("ClientHello length exceeds " + this.maxClientHelloLength + kl.a.f87086c + unsignedMedium);
                                                    byteBuf.skipBytes(byteBuf.readableBytes());
                                                    channelHandlerContext.fireUserEventTriggered(new SniCompletionEvent((Throwable) tooLongFrameException));
                                                    SslUtils.handleHandshakeFailure(channelHandlerContext, tooLongFrameException, true);
                                                    throw tooLongFrameException;
                                                }
                                            }
                                            unsignedShort -= 4;
                                            if (unsignedMedium + 4 + 5 <= unsignedShort) {
                                                select(channelHandlerContext, byteBuf.retainedSlice(i12 + 5, unsignedMedium));
                                                return;
                                            }
                                            ByteBuf byteBuf2 = this.handshakeBuffer;
                                            if (byteBuf2 == null) {
                                                this.handshakeBuffer = channelHandlerContext.alloc().buffer(unsignedMedium);
                                            } else {
                                                byteBuf2.clear();
                                            }
                                            int i15 = i12;
                                            i10 = unsignedMedium;
                                            readerIndex = i15;
                                        } else {
                                            return;
                                        }
                                    }
                                    this.handshakeBuffer.writeBytes(byteBuf, readerIndex + 5, unsignedShort - 5);
                                    readerIndex += unsignedShort;
                                    readableBytes -= unsignedShort;
                                    if (i10 <= this.handshakeBuffer.readableBytes()) {
                                        ByteBuf index = this.handshakeBuffer.setIndex(0, i10);
                                        this.handshakeBuffer = null;
                                        select(channelHandlerContext, index);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                    }
                    select(channelHandlerContext, (ByteBuf) null);
                    return;
                }
            } catch (NotSslRecordException e10) {
                throw e10;
            } catch (TooLongFrameException e11) {
                throw e11;
            } catch (Exception e12) {
                InternalLogger internalLogger = logger;
                if (internalLogger.isDebugEnabled()) {
                    internalLogger.debug("Unexpected client hello packet: " + ByteBufUtil.hexDump(byteBuf), (Throwable) e12);
                }
                select(channelHandlerContext, (ByteBuf) null);
            }
        }
    }

    public void deregister(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.deregister(channelPromise);
    }

    public void disconnect(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.disconnect(channelPromise);
    }

    public void flush(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.flush();
    }

    /* access modifiers changed from: protected */
    public void handlerRemoved0(ChannelHandlerContext channelHandlerContext) throws Exception {
        releaseHandshakeBuffer();
        super.handlerRemoved0(channelHandlerContext);
    }

    /* access modifiers changed from: protected */
    public abstract Future<T> lookup(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception;

    /* access modifiers changed from: protected */
    public abstract void onLookupComplete(ChannelHandlerContext channelHandlerContext, Future<T> future) throws Exception;

    public void read(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.suppressRead) {
            this.readPending = true;
        } else {
            channelHandlerContext.read();
        }
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.write(obj, channelPromise);
    }
}
