package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.UnsupportedMessageTypeException;
import java.net.SocketAddress;
import java.util.List;

public class SpdyFrameCodec extends ByteToMessageDecoder implements SpdyFrameDecoderDelegate, ChannelOutboundHandler {
    private static final SpdyProtocolException INVALID_FRAME = new SpdyProtocolException("Received invalid frame");
    private ChannelHandlerContext ctx;
    private boolean read;
    private final SpdyFrameDecoder spdyFrameDecoder;
    private final SpdyFrameEncoder spdyFrameEncoder;
    /* access modifiers changed from: private */
    public final SpdyHeaderBlockDecoder spdyHeaderBlockDecoder;
    /* access modifiers changed from: private */
    public final SpdyHeaderBlockEncoder spdyHeaderBlockEncoder;
    private SpdyHeadersFrame spdyHeadersFrame;
    private SpdySettingsFrame spdySettingsFrame;
    private final boolean validateHeaders;

    public SpdyFrameCodec(SpdyVersion spdyVersion) {
        this(spdyVersion, true);
    }

    public SpdyFrameCodec(SpdyVersion spdyVersion, int i10, int i11, int i12, int i13, int i14) {
        this(spdyVersion, i10, i11, i12, i13, i14, true);
    }

    public SpdyFrameCodec(SpdyVersion spdyVersion, int i10, int i11, int i12, int i13, int i14, boolean z10) {
        this(spdyVersion, i10, SpdyHeaderBlockDecoder.newInstance(spdyVersion, i11), SpdyHeaderBlockEncoder.newInstance(spdyVersion, i12, i13, i14), z10);
    }

    protected SpdyFrameCodec(SpdyVersion spdyVersion, int i10, SpdyHeaderBlockDecoder spdyHeaderBlockDecoder2, SpdyHeaderBlockEncoder spdyHeaderBlockEncoder2, boolean z10) {
        this.spdyFrameDecoder = new SpdyFrameDecoder(spdyVersion, this, i10);
        this.spdyFrameEncoder = new SpdyFrameEncoder(spdyVersion);
        this.spdyHeaderBlockDecoder = spdyHeaderBlockDecoder2;
        this.spdyHeaderBlockEncoder = spdyHeaderBlockEncoder2;
        this.validateHeaders = z10;
    }

    public SpdyFrameCodec(SpdyVersion spdyVersion, boolean z10) {
        this(spdyVersion, 8192, 16384, 6, 15, 8, z10);
    }

    public void bind(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.bind(socketAddress, channelPromise);
    }

    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (!this.read && !channelHandlerContext.channel().config().isAutoRead()) {
            channelHandlerContext.read();
        }
        this.read = false;
        super.channelReadComplete(channelHandlerContext);
    }

    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.close(channelPromise);
    }

    public void connect(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.connect(socketAddress, socketAddress2, channelPromise);
    }

    /* access modifiers changed from: protected */
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        this.spdyFrameDecoder.decode(byteBuf);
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

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.handlerAdded(channelHandlerContext);
        this.ctx = channelHandlerContext;
        channelHandlerContext.channel().closeFuture().addListener(new ChannelFutureListener() {
            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                SpdyFrameCodec.this.spdyHeaderBlockDecoder.end();
                SpdyFrameCodec.this.spdyHeaderBlockEncoder.end();
            }
        });
    }

    public void read(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.read();
    }

    public void readDataFrame(int i10, boolean z10, ByteBuf byteBuf) {
        this.read = true;
        DefaultSpdyDataFrame defaultSpdyDataFrame = new DefaultSpdyDataFrame(i10, byteBuf);
        defaultSpdyDataFrame.setLast(z10);
        this.ctx.fireChannelRead(defaultSpdyDataFrame);
    }

    public void readFrameError(String str) {
        this.ctx.fireExceptionCaught(INVALID_FRAME);
    }

    public void readGoAwayFrame(int i10, int i11) {
        this.read = true;
        this.ctx.fireChannelRead(new DefaultSpdyGoAwayFrame(i10, i11));
    }

    public void readHeaderBlock(ByteBuf byteBuf) {
        try {
            this.spdyHeaderBlockDecoder.decode(this.ctx.alloc(), byteBuf, this.spdyHeadersFrame);
        } catch (Exception e10) {
            this.ctx.fireExceptionCaught(e10);
        } catch (Throwable th2) {
            byteBuf.release();
            throw th2;
        }
        byteBuf.release();
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void readHeaderBlockEnd() {
        /*
            r4 = this;
            r0 = 0
            io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder r1 = r4.spdyHeaderBlockDecoder     // Catch:{ Exception -> 0x000f }
            io.netty.handler.codec.spdy.SpdyHeadersFrame r2 = r4.spdyHeadersFrame     // Catch:{ Exception -> 0x000f }
            r1.endHeaderBlock(r2)     // Catch:{ Exception -> 0x000f }
            io.netty.handler.codec.spdy.SpdyHeadersFrame r1 = r4.spdyHeadersFrame     // Catch:{ Exception -> 0x000f }
            r4.spdyHeadersFrame = r0     // Catch:{ Exception -> 0x000d }
            goto L_0x0018
        L_0x000d:
            r0 = move-exception
            goto L_0x0013
        L_0x000f:
            r1 = move-exception
            r3 = r1
            r1 = r0
            r0 = r3
        L_0x0013:
            io.netty.channel.ChannelHandlerContext r2 = r4.ctx
            r2.fireExceptionCaught(r0)
        L_0x0018:
            if (r1 == 0) goto L_0x0022
            r0 = 1
            r4.read = r0
            io.netty.channel.ChannelHandlerContext r0 = r4.ctx
            r0.fireChannelRead(r1)
        L_0x0022:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.spdy.SpdyFrameCodec.readHeaderBlockEnd():void");
    }

    public void readHeadersFrame(int i10, boolean z10) {
        DefaultSpdyHeadersFrame defaultSpdyHeadersFrame = new DefaultSpdyHeadersFrame(i10, this.validateHeaders);
        this.spdyHeadersFrame = defaultSpdyHeadersFrame;
        defaultSpdyHeadersFrame.setLast(z10);
    }

    public void readPingFrame(int i10) {
        this.read = true;
        this.ctx.fireChannelRead(new DefaultSpdyPingFrame(i10));
    }

    public void readRstStreamFrame(int i10, int i11) {
        this.read = true;
        this.ctx.fireChannelRead(new DefaultSpdyRstStreamFrame(i10, i11));
    }

    public void readSetting(int i10, int i11, boolean z10, boolean z11) {
        this.spdySettingsFrame.setValue(i10, i11, z10, z11);
    }

    public void readSettingsEnd() {
        this.read = true;
        SpdySettingsFrame spdySettingsFrame2 = this.spdySettingsFrame;
        this.spdySettingsFrame = null;
        this.ctx.fireChannelRead(spdySettingsFrame2);
    }

    public void readSettingsFrame(boolean z10) {
        this.read = true;
        DefaultSpdySettingsFrame defaultSpdySettingsFrame = new DefaultSpdySettingsFrame();
        this.spdySettingsFrame = defaultSpdySettingsFrame;
        defaultSpdySettingsFrame.setClearPreviouslyPersistedSettings(z10);
    }

    public void readSynReplyFrame(int i10, boolean z10) {
        DefaultSpdySynReplyFrame defaultSpdySynReplyFrame = new DefaultSpdySynReplyFrame(i10, this.validateHeaders);
        defaultSpdySynReplyFrame.setLast(z10);
        this.spdyHeadersFrame = defaultSpdySynReplyFrame;
    }

    public void readSynStreamFrame(int i10, int i11, byte b10, boolean z10, boolean z11) {
        DefaultSpdySynStreamFrame defaultSpdySynStreamFrame = new DefaultSpdySynStreamFrame(i10, i11, b10, this.validateHeaders);
        defaultSpdySynStreamFrame.setLast(z10);
        defaultSpdySynStreamFrame.setUnidirectional(z11);
        this.spdyHeadersFrame = defaultSpdySynStreamFrame;
    }

    public void readWindowUpdateFrame(int i10, int i11) {
        this.read = true;
        this.ctx.fireChannelRead(new DefaultSpdyWindowUpdateFrame(i10, i11));
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        ByteBuf byteBuf;
        ByteBuf encode;
        if (obj instanceof SpdyDataFrame) {
            SpdyDataFrame spdyDataFrame = (SpdyDataFrame) obj;
            ByteBuf encodeDataFrame = this.spdyFrameEncoder.encodeDataFrame(channelHandlerContext.alloc(), spdyDataFrame.streamId(), spdyDataFrame.isLast(), spdyDataFrame.content());
            spdyDataFrame.release();
            channelHandlerContext.write(encodeDataFrame, channelPromise);
            return;
        }
        if (obj instanceof SpdySynStreamFrame) {
            SpdySynStreamFrame spdySynStreamFrame = (SpdySynStreamFrame) obj;
            encode = this.spdyHeaderBlockEncoder.encode(channelHandlerContext.alloc(), spdySynStreamFrame);
            try {
                byteBuf = this.spdyFrameEncoder.encodeSynStreamFrame(channelHandlerContext.alloc(), spdySynStreamFrame.streamId(), spdySynStreamFrame.associatedStreamId(), spdySynStreamFrame.priority(), spdySynStreamFrame.isLast(), spdySynStreamFrame.isUnidirectional(), encode);
            } catch (Throwable th2) {
                encode.release();
                throw th2;
            }
        } else if (obj instanceof SpdySynReplyFrame) {
            SpdySynReplyFrame spdySynReplyFrame = (SpdySynReplyFrame) obj;
            encode = this.spdyHeaderBlockEncoder.encode(channelHandlerContext.alloc(), spdySynReplyFrame);
            try {
                byteBuf = this.spdyFrameEncoder.encodeSynReplyFrame(channelHandlerContext.alloc(), spdySynReplyFrame.streamId(), spdySynReplyFrame.isLast(), encode);
            } catch (Throwable th3) {
                encode.release();
                throw th3;
            }
        } else {
            if (obj instanceof SpdyRstStreamFrame) {
                SpdyRstStreamFrame spdyRstStreamFrame = (SpdyRstStreamFrame) obj;
                byteBuf = this.spdyFrameEncoder.encodeRstStreamFrame(channelHandlerContext.alloc(), spdyRstStreamFrame.streamId(), spdyRstStreamFrame.status().code());
            } else if (obj instanceof SpdySettingsFrame) {
                byteBuf = this.spdyFrameEncoder.encodeSettingsFrame(channelHandlerContext.alloc(), (SpdySettingsFrame) obj);
            } else if (obj instanceof SpdyPingFrame) {
                byteBuf = this.spdyFrameEncoder.encodePingFrame(channelHandlerContext.alloc(), ((SpdyPingFrame) obj).id());
            } else if (obj instanceof SpdyGoAwayFrame) {
                SpdyGoAwayFrame spdyGoAwayFrame = (SpdyGoAwayFrame) obj;
                byteBuf = this.spdyFrameEncoder.encodeGoAwayFrame(channelHandlerContext.alloc(), spdyGoAwayFrame.lastGoodStreamId(), spdyGoAwayFrame.status().code());
            } else if (obj instanceof SpdyHeadersFrame) {
                SpdyHeadersFrame spdyHeadersFrame2 = (SpdyHeadersFrame) obj;
                encode = this.spdyHeaderBlockEncoder.encode(channelHandlerContext.alloc(), spdyHeadersFrame2);
                try {
                    byteBuf = this.spdyFrameEncoder.encodeHeadersFrame(channelHandlerContext.alloc(), spdyHeadersFrame2.streamId(), spdyHeadersFrame2.isLast(), encode);
                } catch (Throwable th4) {
                    encode.release();
                    throw th4;
                }
            } else if (obj instanceof SpdyWindowUpdateFrame) {
                SpdyWindowUpdateFrame spdyWindowUpdateFrame = (SpdyWindowUpdateFrame) obj;
                byteBuf = this.spdyFrameEncoder.encodeWindowUpdateFrame(channelHandlerContext.alloc(), spdyWindowUpdateFrame.streamId(), spdyWindowUpdateFrame.deltaWindowSize());
            } else {
                throw new UnsupportedMessageTypeException(obj, (Class<?>[]) new Class[0]);
            }
            channelHandlerContext.write(byteBuf, channelPromise);
        }
        encode.release();
        channelHandlerContext.write(byteBuf, channelPromise);
    }
}
