package io.netty.handler.codec.spdy;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.spdy.SpdySession;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.ObjectUtil;
import java.util.concurrent.atomic.AtomicInteger;

public class SpdySessionHandler extends ChannelDuplexHandler {
    private static final int DEFAULT_MAX_CONCURRENT_STREAMS = Integer.MAX_VALUE;
    private static final int DEFAULT_WINDOW_SIZE = 65536;
    private static final SpdyProtocolException PROTOCOL_EXCEPTION;
    private static final SpdyProtocolException STREAM_CLOSED;
    private ChannelFutureListener closeSessionFutureListener;
    private int initialReceiveWindowSize = 65536;
    private int initialSendWindowSize = 65536;
    private volatile int initialSessionReceiveWindowSize = 65536;
    private int lastGoodStreamId;
    private int localConcurrentStreams = Integer.MAX_VALUE;
    private final int minorVersion;
    private final AtomicInteger pings = new AtomicInteger();
    private boolean receivedGoAwayFrame;
    private int remoteConcurrentStreams = Integer.MAX_VALUE;
    private boolean sentGoAwayFrame;
    private final boolean server;
    private final SpdySession spdySession = new SpdySession(this.initialSendWindowSize, this.initialReceiveWindowSize);

    private static final class ClosingChannelFutureListener implements ChannelFutureListener {
        private final ChannelHandlerContext ctx;
        private final ChannelPromise promise;

        ClosingChannelFutureListener(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
            this.ctx = channelHandlerContext;
            this.promise = channelPromise;
        }

        public void operationComplete(ChannelFuture channelFuture) throws Exception {
            this.ctx.close(this.promise);
        }
    }

    static {
        Class<SpdySessionHandler> cls = SpdySessionHandler.class;
        PROTOCOL_EXCEPTION = SpdyProtocolException.newStatic((String) null, cls, "handleOutboundMessage(...)");
        STREAM_CLOSED = SpdyProtocolException.newStatic("Stream closed", cls, "removeStream(...)");
    }

    public SpdySessionHandler(SpdyVersion spdyVersion, boolean z10) {
        this.minorVersion = ((SpdyVersion) ObjectUtil.checkNotNull(spdyVersion, "version")).getMinorVersion();
        this.server = z10;
    }

    private boolean acceptStream(int i10, byte b10, boolean z10, boolean z11) {
        if (this.receivedGoAwayFrame || this.sentGoAwayFrame) {
            return false;
        }
        boolean isRemoteInitiatedId = isRemoteInitiatedId(i10);
        if (this.spdySession.numActiveStreams(isRemoteInitiatedId) >= (isRemoteInitiatedId ? this.localConcurrentStreams : this.remoteConcurrentStreams)) {
            return false;
        }
        this.spdySession.acceptStream(i10, b10, z10, z11, this.initialSendWindowSize, this.initialReceiveWindowSize, isRemoteInitiatedId);
        if (!isRemoteInitiatedId) {
            return true;
        }
        this.lastGoodStreamId = i10;
        return true;
    }

    private void halfCloseStream(int i10, boolean z10, ChannelFuture channelFuture) {
        if (z10) {
            this.spdySession.closeRemoteSide(i10, isRemoteInitiatedId(i10));
        } else {
            this.spdySession.closeLocalSide(i10, isRemoteInitiatedId(i10));
        }
        if (this.closeSessionFutureListener != null && this.spdySession.noActiveStreams()) {
            channelFuture.addListener(this.closeSessionFutureListener);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x008c, code lost:
        if (r0.isLast() != false) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00e0, code lost:
        if (r0.isLast() != false) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x018c, code lost:
        if (r0.isLast() != false) goto L_0x008e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void handleOutboundMessage(final io.netty.channel.ChannelHandlerContext r7, java.lang.Object r8, io.netty.channel.ChannelPromise r9) throws java.lang.Exception {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.netty.handler.codec.spdy.SpdyDataFrame
            r1 = 0
            if (r0 == 0) goto L_0x0093
            r0 = r8
            io.netty.handler.codec.spdy.SpdyDataFrame r0 = (io.netty.handler.codec.spdy.SpdyDataFrame) r0
            int r2 = r0.streamId()
            io.netty.handler.codec.spdy.SpdySession r3 = r6.spdySession
            boolean r3 = r3.isLocalSideClosed(r2)
            if (r3 == 0) goto L_0x001d
            r0.release()
            io.netty.handler.codec.spdy.SpdyProtocolException r7 = PROTOCOL_EXCEPTION
            r9.setFailure(r7)
            return
        L_0x001d:
            io.netty.buffer.ByteBuf r3 = r0.content()
            int r3 = r3.readableBytes()
            io.netty.handler.codec.spdy.SpdySession r4 = r6.spdySession
            int r4 = r4.getSendWindowSize(r2)
            io.netty.handler.codec.spdy.SpdySession r5 = r6.spdySession
            int r5 = r5.getSendWindowSize(r1)
            int r4 = java.lang.Math.min(r4, r5)
            if (r4 > 0) goto L_0x0042
            io.netty.handler.codec.spdy.SpdySession r7 = r6.spdySession
            io.netty.handler.codec.spdy.SpdySession$PendingWrite r8 = new io.netty.handler.codec.spdy.SpdySession$PendingWrite
            r8.<init>(r0, r9)
            r7.putPendingWrite(r2, r8)
            return
        L_0x0042:
            if (r4 >= r3) goto L_0x0074
            io.netty.handler.codec.spdy.SpdySession r8 = r6.spdySession
            int r3 = r4 * -1
            r8.updateSendWindowSize(r2, r3)
            io.netty.handler.codec.spdy.SpdySession r8 = r6.spdySession
            r8.updateSendWindowSize(r1, r3)
            io.netty.handler.codec.spdy.DefaultSpdyDataFrame r8 = new io.netty.handler.codec.spdy.DefaultSpdyDataFrame
            io.netty.buffer.ByteBuf r1 = r0.content()
            io.netty.buffer.ByteBuf r1 = r1.readRetainedSlice(r4)
            r8.<init>(r2, r1)
            io.netty.handler.codec.spdy.SpdySession r1 = r6.spdySession
            io.netty.handler.codec.spdy.SpdySession$PendingWrite r3 = new io.netty.handler.codec.spdy.SpdySession$PendingWrite
            r3.<init>(r0, r9)
            r1.putPendingWrite(r2, r3)
            io.netty.channel.ChannelFuture r8 = r7.write(r8)
            io.netty.handler.codec.spdy.SpdySessionHandler$1 r9 = new io.netty.handler.codec.spdy.SpdySessionHandler$1
            r9.<init>(r7)
            r8.addListener(r9)
            return
        L_0x0074:
            io.netty.handler.codec.spdy.SpdySession r4 = r6.spdySession
            int r3 = r3 * -1
            r4.updateSendWindowSize(r2, r3)
            io.netty.handler.codec.spdy.SpdySession r4 = r6.spdySession
            r4.updateSendWindowSize(r1, r3)
            io.netty.handler.codec.spdy.SpdySessionHandler$2 r3 = new io.netty.handler.codec.spdy.SpdySessionHandler$2
            r3.<init>(r7)
            r9.addListener(r3)
            boolean r0 = r0.isLast()
            if (r0 == 0) goto L_0x019a
        L_0x008e:
            r6.halfCloseStream(r2, r1, r9)
            goto L_0x019a
        L_0x0093:
            boolean r0 = r8 instanceof io.netty.handler.codec.spdy.SpdySynStreamFrame
            if (r0 == 0) goto L_0x00c2
            r0 = r8
            io.netty.handler.codec.spdy.SpdySynStreamFrame r0 = (io.netty.handler.codec.spdy.SpdySynStreamFrame) r0
            int r1 = r0.streamId()
            boolean r2 = r6.isRemoteInitiatedId(r1)
            if (r2 == 0) goto L_0x00aa
            io.netty.handler.codec.spdy.SpdyProtocolException r7 = PROTOCOL_EXCEPTION
            r9.setFailure(r7)
            return
        L_0x00aa:
            byte r2 = r0.priority()
            boolean r3 = r0.isUnidirectional()
            boolean r0 = r0.isLast()
            boolean r0 = r6.acceptStream(r1, r2, r3, r0)
            if (r0 != 0) goto L_0x019a
            io.netty.handler.codec.spdy.SpdyProtocolException r7 = PROTOCOL_EXCEPTION
            r9.setFailure(r7)
            return
        L_0x00c2:
            boolean r0 = r8 instanceof io.netty.handler.codec.spdy.SpdySynReplyFrame
            if (r0 == 0) goto L_0x00e9
            r0 = r8
            io.netty.handler.codec.spdy.SpdySynReplyFrame r0 = (io.netty.handler.codec.spdy.SpdySynReplyFrame) r0
            int r2 = r0.streamId()
            boolean r3 = r6.isRemoteInitiatedId(r2)
            if (r3 == 0) goto L_0x00e3
            io.netty.handler.codec.spdy.SpdySession r3 = r6.spdySession
            boolean r3 = r3.isLocalSideClosed(r2)
            if (r3 == 0) goto L_0x00dc
            goto L_0x00e3
        L_0x00dc:
            boolean r0 = r0.isLast()
            if (r0 == 0) goto L_0x019a
            goto L_0x008e
        L_0x00e3:
            io.netty.handler.codec.spdy.SpdyProtocolException r7 = PROTOCOL_EXCEPTION
            r9.setFailure(r7)
            return
        L_0x00e9:
            boolean r0 = r8 instanceof io.netty.handler.codec.spdy.SpdyRstStreamFrame
            if (r0 == 0) goto L_0x00f9
            r0 = r8
            io.netty.handler.codec.spdy.SpdyRstStreamFrame r0 = (io.netty.handler.codec.spdy.SpdyRstStreamFrame) r0
            int r0 = r0.streamId()
            r6.removeStream(r0, r9)
            goto L_0x019a
        L_0x00f9:
            boolean r0 = r8 instanceof io.netty.handler.codec.spdy.SpdySettingsFrame
            if (r0 == 0) goto L_0x0130
            r0 = r8
            io.netty.handler.codec.spdy.SpdySettingsFrame r0 = (io.netty.handler.codec.spdy.SpdySettingsFrame) r0
            int r2 = r0.getValue(r1)
            if (r2 < 0) goto L_0x0110
            int r3 = r6.minorVersion
            if (r2 == r3) goto L_0x0110
            io.netty.handler.codec.spdy.SpdyProtocolException r7 = PROTOCOL_EXCEPTION
            r9.setFailure(r7)
            return
        L_0x0110:
            r2 = 4
            int r2 = r0.getValue(r2)
            if (r2 < 0) goto L_0x0119
            r6.localConcurrentStreams = r2
        L_0x0119:
            r2 = 7
            boolean r3 = r0.isPersisted(r2)
            if (r3 == 0) goto L_0x0123
            r0.removeValue(r2)
        L_0x0123:
            r0.setPersistValue(r2, r1)
            int r0 = r0.getValue(r2)
            if (r0 < 0) goto L_0x019a
            r6.updateInitialReceiveWindowSize(r0)
            goto L_0x019a
        L_0x0130:
            boolean r0 = r8 instanceof io.netty.handler.codec.spdy.SpdyPingFrame
            if (r0 == 0) goto L_0x0165
            r0 = r8
            io.netty.handler.codec.spdy.SpdyPingFrame r0 = (io.netty.handler.codec.spdy.SpdyPingFrame) r0
            int r1 = r0.id()
            boolean r1 = r6.isRemoteInitiatedId(r1)
            if (r1 == 0) goto L_0x015f
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r1 = "invalid PING ID: "
            r9.append(r1)
            int r0 = r0.id()
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            r7.fireExceptionCaught(r8)
            return
        L_0x015f:
            java.util.concurrent.atomic.AtomicInteger r0 = r6.pings
            r0.getAndIncrement()
            goto L_0x019a
        L_0x0165:
            boolean r0 = r8 instanceof io.netty.handler.codec.spdy.SpdyGoAwayFrame
            if (r0 == 0) goto L_0x016f
            io.netty.handler.codec.spdy.SpdyProtocolException r7 = PROTOCOL_EXCEPTION
            r9.setFailure(r7)
            return
        L_0x016f:
            boolean r0 = r8 instanceof io.netty.handler.codec.spdy.SpdyHeadersFrame
            if (r0 == 0) goto L_0x0190
            r0 = r8
            io.netty.handler.codec.spdy.SpdyHeadersFrame r0 = (io.netty.handler.codec.spdy.SpdyHeadersFrame) r0
            int r2 = r0.streamId()
            io.netty.handler.codec.spdy.SpdySession r3 = r6.spdySession
            boolean r3 = r3.isLocalSideClosed(r2)
            if (r3 == 0) goto L_0x0188
            io.netty.handler.codec.spdy.SpdyProtocolException r7 = PROTOCOL_EXCEPTION
            r9.setFailure(r7)
            return
        L_0x0188:
            boolean r0 = r0.isLast()
            if (r0 == 0) goto L_0x019a
            goto L_0x008e
        L_0x0190:
            boolean r0 = r8 instanceof io.netty.handler.codec.spdy.SpdyWindowUpdateFrame
            if (r0 == 0) goto L_0x019a
            io.netty.handler.codec.spdy.SpdyProtocolException r7 = PROTOCOL_EXCEPTION
            r9.setFailure(r7)
            return
        L_0x019a:
            r7.write(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.spdy.SpdySessionHandler.handleOutboundMessage(io.netty.channel.ChannelHandlerContext, java.lang.Object, io.netty.channel.ChannelPromise):void");
    }

    private boolean isRemoteInitiatedId(int i10) {
        boolean isServerId = SpdyCodecUtil.isServerId(i10);
        boolean z10 = this.server;
        return (z10 && !isServerId) || (!z10 && isServerId);
    }

    /* access modifiers changed from: private */
    public void issueSessionError(ChannelHandlerContext channelHandlerContext, SpdySessionStatus spdySessionStatus) {
        sendGoAwayFrame(channelHandlerContext, spdySessionStatus).addListener(new ClosingChannelFutureListener(channelHandlerContext, channelHandlerContext.newPromise()));
    }

    private void issueStreamError(ChannelHandlerContext channelHandlerContext, int i10, SpdyStreamStatus spdyStreamStatus) {
        boolean z10 = !this.spdySession.isRemoteSideClosed(i10);
        ChannelPromise newPromise = channelHandlerContext.newPromise();
        removeStream(i10, newPromise);
        DefaultSpdyRstStreamFrame defaultSpdyRstStreamFrame = new DefaultSpdyRstStreamFrame(i10, spdyStreamStatus);
        channelHandlerContext.writeAndFlush(defaultSpdyRstStreamFrame, newPromise);
        if (z10) {
            channelHandlerContext.fireChannelRead(defaultSpdyRstStreamFrame);
        }
    }

    private void removeStream(int i10, ChannelFuture channelFuture) {
        this.spdySession.removeStream(i10, STREAM_CLOSED, isRemoteInitiatedId(i10));
        if (this.closeSessionFutureListener != null && this.spdySession.noActiveStreams()) {
            channelFuture.addListener(this.closeSessionFutureListener);
        }
    }

    private ChannelFuture sendGoAwayFrame(ChannelHandlerContext channelHandlerContext, SpdySessionStatus spdySessionStatus) {
        if (this.sentGoAwayFrame) {
            return channelHandlerContext.newSucceededFuture();
        }
        this.sentGoAwayFrame = true;
        return channelHandlerContext.writeAndFlush(new DefaultSpdyGoAwayFrame(this.lastGoodStreamId, spdySessionStatus));
    }

    private void sendGoAwayFrame(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        if (!channelHandlerContext.channel().isActive()) {
            channelHandlerContext.close(channelPromise);
            return;
        }
        ChannelFuture sendGoAwayFrame = sendGoAwayFrame(channelHandlerContext, SpdySessionStatus.OK);
        if (this.spdySession.noActiveStreams()) {
            sendGoAwayFrame.addListener(new ClosingChannelFutureListener(channelHandlerContext, channelPromise));
        } else {
            this.closeSessionFutureListener = new ClosingChannelFutureListener(channelHandlerContext, channelPromise);
        }
    }

    private void updateInitialReceiveWindowSize(int i10) {
        int i11 = i10 - this.initialReceiveWindowSize;
        this.initialReceiveWindowSize = i10;
        this.spdySession.updateAllReceiveWindowSizes(i11);
    }

    private void updateInitialSendWindowSize(int i10) {
        int i11 = i10 - this.initialSendWindowSize;
        this.initialSendWindowSize = i10;
        this.spdySession.updateAllSendWindowSizes(i11);
    }

    private void updateSendWindowSize(final ChannelHandlerContext channelHandlerContext, int i10, int i11) {
        ChannelFuture writeAndFlush;
        GenericFutureListener r02;
        this.spdySession.updateSendWindowSize(i10, i11);
        while (true) {
            SpdySession.PendingWrite pendingWrite = this.spdySession.getPendingWrite(i10);
            if (pendingWrite != null) {
                SpdyDataFrame spdyDataFrame = pendingWrite.spdyDataFrame;
                int readableBytes = spdyDataFrame.content().readableBytes();
                int streamId = spdyDataFrame.streamId();
                int min = Math.min(this.spdySession.getSendWindowSize(streamId), this.spdySession.getSendWindowSize(0));
                if (min > 0) {
                    if (min < readableBytes) {
                        int i12 = min * -1;
                        this.spdySession.updateSendWindowSize(streamId, i12);
                        this.spdySession.updateSendWindowSize(0, i12);
                        writeAndFlush = channelHandlerContext.writeAndFlush(new DefaultSpdyDataFrame(streamId, spdyDataFrame.content().readRetainedSlice(min)));
                        r02 = new ChannelFutureListener() {
                            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                                if (!channelFuture.isSuccess()) {
                                    SpdySessionHandler.this.issueSessionError(channelHandlerContext, SpdySessionStatus.INTERNAL_ERROR);
                                }
                            }
                        };
                    } else {
                        this.spdySession.removePendingWrite(streamId);
                        int i13 = readableBytes * -1;
                        this.spdySession.updateSendWindowSize(streamId, i13);
                        this.spdySession.updateSendWindowSize(0, i13);
                        if (spdyDataFrame.isLast()) {
                            halfCloseStream(streamId, false, pendingWrite.promise);
                        }
                        writeAndFlush = channelHandlerContext.writeAndFlush(spdyDataFrame, pendingWrite.promise);
                        r02 = new ChannelFutureListener() {
                            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                                if (!channelFuture.isSuccess()) {
                                    SpdySessionHandler.this.issueSessionError(channelHandlerContext, SpdySessionStatus.INTERNAL_ERROR);
                                }
                            }
                        };
                    }
                    writeAndFlush.addListener(r02);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        for (Integer intValue : this.spdySession.activeStreams().keySet()) {
            removeStream(intValue.intValue(), channelHandlerContext.newSucceededFuture());
        }
        channelHandlerContext.fireChannelInactive();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0213, code lost:
        if (r0.isLast() != false) goto L_0x0164;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0162, code lost:
        if (r0.isLast() != false) goto L_0x0164;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void channelRead(io.netty.channel.ChannelHandlerContext r8, java.lang.Object r9) throws java.lang.Exception {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.netty.handler.codec.spdy.SpdyDataFrame
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x00e3
            r0 = r9
            io.netty.handler.codec.spdy.SpdyDataFrame r0 = (io.netty.handler.codec.spdy.SpdyDataFrame) r0
            int r3 = r0.streamId()
            io.netty.buffer.ByteBuf r4 = r0.content()
            int r4 = r4.readableBytes()
            int r4 = r4 * -1
            io.netty.handler.codec.spdy.SpdySession r5 = r7.spdySession
            int r5 = r5.updateReceiveWindowSize(r2, r4)
            if (r5 >= 0) goto L_0x0025
            io.netty.handler.codec.spdy.SpdySessionStatus r9 = io.netty.handler.codec.spdy.SpdySessionStatus.PROTOCOL_ERROR
            r7.issueSessionError(r8, r9)
            return
        L_0x0025:
            int r6 = r7.initialSessionReceiveWindowSize
            int r6 = r6 / 2
            if (r5 > r6) goto L_0x003b
            int r6 = r7.initialSessionReceiveWindowSize
            int r6 = r6 - r5
            io.netty.handler.codec.spdy.SpdySession r5 = r7.spdySession
            r5.updateReceiveWindowSize(r2, r6)
            io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame r5 = new io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame
            r5.<init>(r2, r6)
            r8.writeAndFlush(r5)
        L_0x003b:
            io.netty.handler.codec.spdy.SpdySession r2 = r7.spdySession
            boolean r2 = r2.isActiveStream(r3)
            if (r2 != 0) goto L_0x0058
            r0.release()
            int r9 = r7.lastGoodStreamId
            if (r3 > r9) goto L_0x0050
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.PROTOCOL_ERROR
        L_0x004c:
            r7.issueStreamError(r8, r3, r9)
            goto L_0x0057
        L_0x0050:
            boolean r9 = r7.sentGoAwayFrame
            if (r9 != 0) goto L_0x0057
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.INVALID_STREAM
            goto L_0x004c
        L_0x0057:
            return
        L_0x0058:
            io.netty.handler.codec.spdy.SpdySession r2 = r7.spdySession
            boolean r2 = r2.isRemoteSideClosed(r3)
            if (r2 == 0) goto L_0x0069
            r0.release()
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.STREAM_ALREADY_CLOSED
            r7.issueStreamError(r8, r3, r9)
            return
        L_0x0069:
            boolean r2 = r7.isRemoteInitiatedId(r3)
            if (r2 != 0) goto L_0x0080
            io.netty.handler.codec.spdy.SpdySession r2 = r7.spdySession
            boolean r2 = r2.hasReceivedReply(r3)
            if (r2 != 0) goto L_0x0080
            r0.release()
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.PROTOCOL_ERROR
            r7.issueStreamError(r8, r3, r9)
            return
        L_0x0080:
            io.netty.handler.codec.spdy.SpdySession r2 = r7.spdySession
            int r2 = r2.updateReceiveWindowSize(r3, r4)
            io.netty.handler.codec.spdy.SpdySession r4 = r7.spdySession
            int r4 = r4.getReceiveWindowSizeLowerBound(r3)
            if (r2 >= r4) goto L_0x0097
            r0.release()
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.FLOW_CONTROL_ERROR
            r7.issueStreamError(r8, r3, r9)
            return
        L_0x0097:
            if (r2 >= 0) goto L_0x00b8
        L_0x0099:
            io.netty.buffer.ByteBuf r4 = r0.content()
            int r4 = r4.readableBytes()
            int r5 = r7.initialReceiveWindowSize
            if (r4 <= r5) goto L_0x00b8
            io.netty.handler.codec.spdy.DefaultSpdyDataFrame r4 = new io.netty.handler.codec.spdy.DefaultSpdyDataFrame
            io.netty.buffer.ByteBuf r5 = r0.content()
            int r6 = r7.initialReceiveWindowSize
            io.netty.buffer.ByteBuf r5 = r5.readRetainedSlice(r6)
            r4.<init>(r3, r5)
            r8.writeAndFlush(r4)
            goto L_0x0099
        L_0x00b8:
            int r4 = r7.initialReceiveWindowSize
            int r4 = r4 / 2
            if (r2 > r4) goto L_0x00d4
            boolean r4 = r0.isLast()
            if (r4 != 0) goto L_0x00d4
            int r4 = r7.initialReceiveWindowSize
            int r4 = r4 - r2
            io.netty.handler.codec.spdy.SpdySession r2 = r7.spdySession
            r2.updateReceiveWindowSize(r3, r4)
            io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame r2 = new io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame
            r2.<init>(r3, r4)
            r8.writeAndFlush(r2)
        L_0x00d4:
            boolean r0 = r0.isLast()
            if (r0 == 0) goto L_0x024e
            io.netty.channel.ChannelFuture r0 = r8.newSucceededFuture()
            r7.halfCloseStream(r3, r1, r0)
            goto L_0x024e
        L_0x00e3:
            boolean r0 = r9 instanceof io.netty.handler.codec.spdy.SpdySynStreamFrame
            if (r0 == 0) goto L_0x012b
            r0 = r9
            io.netty.handler.codec.spdy.SpdySynStreamFrame r0 = (io.netty.handler.codec.spdy.SpdySynStreamFrame) r0
            int r1 = r0.streamId()
            boolean r2 = r0.isInvalid()
            if (r2 != 0) goto L_0x0125
            boolean r2 = r7.isRemoteInitiatedId(r1)
            if (r2 == 0) goto L_0x0125
            io.netty.handler.codec.spdy.SpdySession r2 = r7.spdySession
            boolean r2 = r2.isActiveStream(r1)
            if (r2 == 0) goto L_0x0103
            goto L_0x0125
        L_0x0103:
            int r2 = r7.lastGoodStreamId
            if (r1 > r2) goto L_0x010d
            io.netty.handler.codec.spdy.SpdySessionStatus r9 = io.netty.handler.codec.spdy.SpdySessionStatus.PROTOCOL_ERROR
            r7.issueSessionError(r8, r9)
            return
        L_0x010d:
            byte r2 = r0.priority()
            boolean r3 = r0.isLast()
            boolean r0 = r0.isUnidirectional()
            boolean r0 = r7.acceptStream(r1, r2, r3, r0)
            if (r0 != 0) goto L_0x024e
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.REFUSED_STREAM
            r7.issueStreamError(r8, r1, r9)
            return
        L_0x0125:
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.PROTOCOL_ERROR
            r7.issueStreamError(r8, r1, r9)
            return
        L_0x012b:
            boolean r0 = r9 instanceof io.netty.handler.codec.spdy.SpdySynReplyFrame
            if (r0 == 0) goto L_0x0173
            r0 = r9
            io.netty.handler.codec.spdy.SpdySynReplyFrame r0 = (io.netty.handler.codec.spdy.SpdySynReplyFrame) r0
            int r2 = r0.streamId()
            boolean r3 = r0.isInvalid()
            if (r3 != 0) goto L_0x016d
            boolean r3 = r7.isRemoteInitiatedId(r2)
            if (r3 != 0) goto L_0x016d
            io.netty.handler.codec.spdy.SpdySession r3 = r7.spdySession
            boolean r3 = r3.isRemoteSideClosed(r2)
            if (r3 == 0) goto L_0x014b
            goto L_0x016d
        L_0x014b:
            io.netty.handler.codec.spdy.SpdySession r3 = r7.spdySession
            boolean r3 = r3.hasReceivedReply(r2)
            if (r3 == 0) goto L_0x0159
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.STREAM_IN_USE
            r7.issueStreamError(r8, r2, r9)
            return
        L_0x0159:
            io.netty.handler.codec.spdy.SpdySession r3 = r7.spdySession
            r3.receivedReply(r2)
            boolean r0 = r0.isLast()
            if (r0 == 0) goto L_0x024e
        L_0x0164:
            io.netty.channel.ChannelFuture r0 = r8.newSucceededFuture()
            r7.halfCloseStream(r2, r1, r0)
            goto L_0x024e
        L_0x016d:
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.INVALID_STREAM
            r7.issueStreamError(r8, r2, r9)
            return
        L_0x0173:
            boolean r0 = r9 instanceof io.netty.handler.codec.spdy.SpdyRstStreamFrame
            if (r0 == 0) goto L_0x0187
            r0 = r9
            io.netty.handler.codec.spdy.SpdyRstStreamFrame r0 = (io.netty.handler.codec.spdy.SpdyRstStreamFrame) r0
            int r0 = r0.streamId()
            io.netty.channel.ChannelFuture r1 = r8.newSucceededFuture()
            r7.removeStream(r0, r1)
            goto L_0x024e
        L_0x0187:
            boolean r0 = r9 instanceof io.netty.handler.codec.spdy.SpdySettingsFrame
            if (r0 == 0) goto L_0x01bf
            r0 = r9
            io.netty.handler.codec.spdy.SpdySettingsFrame r0 = (io.netty.handler.codec.spdy.SpdySettingsFrame) r0
            int r1 = r0.getValue(r2)
            if (r1 < 0) goto L_0x019e
            int r3 = r7.minorVersion
            if (r1 == r3) goto L_0x019e
            io.netty.handler.codec.spdy.SpdySessionStatus r9 = io.netty.handler.codec.spdy.SpdySessionStatus.PROTOCOL_ERROR
            r7.issueSessionError(r8, r9)
            return
        L_0x019e:
            r1 = 4
            int r1 = r0.getValue(r1)
            if (r1 < 0) goto L_0x01a7
            r7.remoteConcurrentStreams = r1
        L_0x01a7:
            r1 = 7
            boolean r3 = r0.isPersisted(r1)
            if (r3 == 0) goto L_0x01b1
            r0.removeValue(r1)
        L_0x01b1:
            r0.setPersistValue(r1, r2)
            int r0 = r0.getValue(r1)
            if (r0 < 0) goto L_0x024e
            r7.updateInitialSendWindowSize(r0)
            goto L_0x024e
        L_0x01bf:
            boolean r0 = r9 instanceof io.netty.handler.codec.spdy.SpdyPingFrame
            if (r0 == 0) goto L_0x01e3
            r0 = r9
            io.netty.handler.codec.spdy.SpdyPingFrame r0 = (io.netty.handler.codec.spdy.SpdyPingFrame) r0
            int r1 = r0.id()
            boolean r1 = r7.isRemoteInitiatedId(r1)
            if (r1 == 0) goto L_0x01d4
            r8.writeAndFlush(r0)
            return
        L_0x01d4:
            java.util.concurrent.atomic.AtomicInteger r0 = r7.pings
            int r0 = r0.get()
            if (r0 != 0) goto L_0x01dd
            return
        L_0x01dd:
            java.util.concurrent.atomic.AtomicInteger r0 = r7.pings
            r0.getAndDecrement()
            goto L_0x024e
        L_0x01e3:
            boolean r0 = r9 instanceof io.netty.handler.codec.spdy.SpdyGoAwayFrame
            if (r0 == 0) goto L_0x01ea
            r7.receivedGoAwayFrame = r1
            goto L_0x024e
        L_0x01ea:
            boolean r0 = r9 instanceof io.netty.handler.codec.spdy.SpdyHeadersFrame
            if (r0 == 0) goto L_0x0217
            r0 = r9
            io.netty.handler.codec.spdy.SpdyHeadersFrame r0 = (io.netty.handler.codec.spdy.SpdyHeadersFrame) r0
            int r2 = r0.streamId()
            boolean r3 = r0.isInvalid()
            if (r3 == 0) goto L_0x0201
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.PROTOCOL_ERROR
            r7.issueStreamError(r8, r2, r9)
            return
        L_0x0201:
            io.netty.handler.codec.spdy.SpdySession r3 = r7.spdySession
            boolean r3 = r3.isRemoteSideClosed(r2)
            if (r3 == 0) goto L_0x020f
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.INVALID_STREAM
            r7.issueStreamError(r8, r2, r9)
            return
        L_0x020f:
            boolean r0 = r0.isLast()
            if (r0 == 0) goto L_0x024e
            goto L_0x0164
        L_0x0217:
            boolean r0 = r9 instanceof io.netty.handler.codec.spdy.SpdyWindowUpdateFrame
            if (r0 == 0) goto L_0x024e
            r0 = r9
            io.netty.handler.codec.spdy.SpdyWindowUpdateFrame r0 = (io.netty.handler.codec.spdy.SpdyWindowUpdateFrame) r0
            int r1 = r0.streamId()
            int r0 = r0.deltaWindowSize()
            if (r1 == 0) goto L_0x0231
            io.netty.handler.codec.spdy.SpdySession r2 = r7.spdySession
            boolean r2 = r2.isLocalSideClosed(r1)
            if (r2 == 0) goto L_0x0231
            return
        L_0x0231:
            io.netty.handler.codec.spdy.SpdySession r2 = r7.spdySession
            int r2 = r2.getSendWindowSize(r1)
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r3 = r3 - r0
            if (r2 <= r3) goto L_0x024b
            if (r1 != 0) goto L_0x0245
            io.netty.handler.codec.spdy.SpdySessionStatus r9 = io.netty.handler.codec.spdy.SpdySessionStatus.PROTOCOL_ERROR
            r7.issueSessionError(r8, r9)
            goto L_0x024a
        L_0x0245:
            io.netty.handler.codec.spdy.SpdyStreamStatus r9 = io.netty.handler.codec.spdy.SpdyStreamStatus.FLOW_CONTROL_ERROR
            r7.issueStreamError(r8, r1, r9)
        L_0x024a:
            return
        L_0x024b:
            r7.updateSendWindowSize(r8, r1, r0)
        L_0x024e:
            r8.fireChannelRead(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.spdy.SpdySessionHandler.channelRead(io.netty.channel.ChannelHandlerContext, java.lang.Object):void");
    }

    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        sendGoAwayFrame(channelHandlerContext, channelPromise);
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) throws Exception {
        if (th2 instanceof SpdyProtocolException) {
            issueSessionError(channelHandlerContext, SpdySessionStatus.PROTOCOL_ERROR);
        }
        channelHandlerContext.fireExceptionCaught(th2);
    }

    public void setSessionReceiveWindowSize(int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "sessionReceiveWindowSize");
        this.initialSessionReceiveWindowSize = i10;
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        if ((obj instanceof SpdyDataFrame) || (obj instanceof SpdySynStreamFrame) || (obj instanceof SpdySynReplyFrame) || (obj instanceof SpdyRstStreamFrame) || (obj instanceof SpdySettingsFrame) || (obj instanceof SpdyPingFrame) || (obj instanceof SpdyGoAwayFrame) || (obj instanceof SpdyHeadersFrame) || (obj instanceof SpdyWindowUpdateFrame)) {
            handleOutboundMessage(channelHandlerContext, obj, channelPromise);
        } else {
            channelHandlerContext.write(obj, channelPromise);
        }
    }
}
