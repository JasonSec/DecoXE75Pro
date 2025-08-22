package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http2.Http2FrameLogger;
import io.netty.handler.codec.http2.Http2FrameReader;
import io.netty.util.internal.ObjectUtil;

public class Http2InboundFrameLogger implements Http2FrameReader {
    /* access modifiers changed from: private */
    public final Http2FrameLogger logger;
    private final Http2FrameReader reader;

    public Http2InboundFrameLogger(Http2FrameReader http2FrameReader, Http2FrameLogger http2FrameLogger) {
        this.reader = (Http2FrameReader) ObjectUtil.checkNotNull(http2FrameReader, "reader");
        this.logger = (Http2FrameLogger) ObjectUtil.checkNotNull(http2FrameLogger, "logger");
    }

    public void close() {
        this.reader.close();
    }

    public Http2FrameReader.Configuration configuration() {
        return this.reader.configuration();
    }

    public void readFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, final Http2FrameListener http2FrameListener) throws Http2Exception {
        this.reader.readFrame(channelHandlerContext, byteBuf, new Http2FrameListener() {
            public int onDataRead(ChannelHandlerContext channelHandlerContext, int i10, ByteBuf byteBuf, int i11, boolean z10) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logData(Http2FrameLogger.Direction.INBOUND, channelHandlerContext, i10, byteBuf, i11, z10);
                return http2FrameListener.onDataRead(channelHandlerContext, i10, byteBuf, i11, z10);
            }

            public void onGoAwayRead(ChannelHandlerContext channelHandlerContext, int i10, long j10, ByteBuf byteBuf) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logGoAway(Http2FrameLogger.Direction.INBOUND, channelHandlerContext, i10, j10, byteBuf);
                http2FrameListener.onGoAwayRead(channelHandlerContext, i10, j10, byteBuf);
            }

            public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i10, Http2Headers http2Headers, int i11, short s10, boolean z10, int i12, boolean z11) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logHeaders(Http2FrameLogger.Direction.INBOUND, channelHandlerContext, i10, http2Headers, i11, s10, z10, i12, z11);
                http2FrameListener.onHeadersRead(channelHandlerContext, i10, http2Headers, i11, s10, z10, i12, z11);
            }

            public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i10, Http2Headers http2Headers, int i11, boolean z10) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logHeaders(Http2FrameLogger.Direction.INBOUND, channelHandlerContext, i10, http2Headers, i11, z10);
                http2FrameListener.onHeadersRead(channelHandlerContext, i10, http2Headers, i11, z10);
            }

            public void onPingAckRead(ChannelHandlerContext channelHandlerContext, long j10) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logPingAck(Http2FrameLogger.Direction.INBOUND, channelHandlerContext, j10);
                http2FrameListener.onPingAckRead(channelHandlerContext, j10);
            }

            public void onPingRead(ChannelHandlerContext channelHandlerContext, long j10) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logPing(Http2FrameLogger.Direction.INBOUND, channelHandlerContext, j10);
                http2FrameListener.onPingRead(channelHandlerContext, j10);
            }

            public void onPriorityRead(ChannelHandlerContext channelHandlerContext, int i10, int i11, short s10, boolean z10) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logPriority(Http2FrameLogger.Direction.INBOUND, channelHandlerContext, i10, i11, s10, z10);
                http2FrameListener.onPriorityRead(channelHandlerContext, i10, i11, s10, z10);
            }

            public void onPushPromiseRead(ChannelHandlerContext channelHandlerContext, int i10, int i11, Http2Headers http2Headers, int i12) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logPushPromise(Http2FrameLogger.Direction.INBOUND, channelHandlerContext, i10, i11, http2Headers, i12);
                http2FrameListener.onPushPromiseRead(channelHandlerContext, i10, i11, http2Headers, i12);
            }

            public void onRstStreamRead(ChannelHandlerContext channelHandlerContext, int i10, long j10) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logRstStream(Http2FrameLogger.Direction.INBOUND, channelHandlerContext, i10, j10);
                http2FrameListener.onRstStreamRead(channelHandlerContext, i10, j10);
            }

            public void onSettingsAckRead(ChannelHandlerContext channelHandlerContext) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logSettingsAck(Http2FrameLogger.Direction.INBOUND, channelHandlerContext);
                http2FrameListener.onSettingsAckRead(channelHandlerContext);
            }

            public void onSettingsRead(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logSettings(Http2FrameLogger.Direction.INBOUND, channelHandlerContext, http2Settings);
                http2FrameListener.onSettingsRead(channelHandlerContext, http2Settings);
            }

            public void onUnknownFrame(ChannelHandlerContext channelHandlerContext, byte b10, int i10, Http2Flags http2Flags, ByteBuf byteBuf) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logUnknownFrame(Http2FrameLogger.Direction.INBOUND, channelHandlerContext, b10, i10, http2Flags, byteBuf);
                http2FrameListener.onUnknownFrame(channelHandlerContext, b10, i10, http2Flags, byteBuf);
            }

            public void onWindowUpdateRead(ChannelHandlerContext channelHandlerContext, int i10, int i11) throws Http2Exception {
                Http2InboundFrameLogger.this.logger.logWindowsUpdate(Http2FrameLogger.Direction.INBOUND, channelHandlerContext, i10, i11);
                http2FrameListener.onWindowUpdateRead(channelHandlerContext, i10, i11);
            }
        });
    }
}
