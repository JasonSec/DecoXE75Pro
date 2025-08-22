package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteOrder;
import java.util.List;

public class WebSocket08FrameEncoder extends MessageToMessageEncoder<WebSocketFrame> implements b {
    private static final int GATHERING_WRITE_THRESHOLD = 1024;
    private static final byte OPCODE_BINARY = 2;
    private static final byte OPCODE_CLOSE = 8;
    private static final byte OPCODE_CONT = 0;
    private static final byte OPCODE_PING = 9;
    private static final byte OPCODE_PONG = 10;
    private static final byte OPCODE_TEXT = 1;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) WebSocket08FrameEncoder.class);
    private final boolean maskPayload;

    public WebSocket08FrameEncoder(boolean z10) {
        this.maskPayload = z10;
    }

    /* access modifiers changed from: protected */
    public void encode(ChannelHandlerContext channelHandlerContext, WebSocketFrame webSocketFrame, List<Object> list) throws Exception {
        byte b10;
        ByteBuf byteBuf;
        ByteBuf content = webSocketFrame.content();
        int i10 = 0;
        if (webSocketFrame instanceof TextWebSocketFrame) {
            b10 = 1;
        } else if (webSocketFrame instanceof PingWebSocketFrame) {
            b10 = 9;
        } else if (webSocketFrame instanceof PongWebSocketFrame) {
            b10 = 10;
        } else if (webSocketFrame instanceof CloseWebSocketFrame) {
            b10 = 8;
        } else if (webSocketFrame instanceof BinaryWebSocketFrame) {
            b10 = 2;
        } else if (webSocketFrame instanceof ContinuationWebSocketFrame) {
            b10 = 0;
        } else {
            throw new UnsupportedOperationException("Cannot encode frame of type: " + webSocketFrame.getClass().getName());
        }
        int readableBytes = content.readableBytes();
        InternalLogger internalLogger = logger;
        if (internalLogger.isTraceEnabled()) {
            internalLogger.trace("Encoding WebSocket Frame opCode={} length={}", Byte.valueOf(b10), Integer.valueOf(readableBytes));
        }
        int rsv = ((webSocketFrame.rsv() % 8) << 4) | (webSocketFrame.isFinalFragment() ? 128 : 0) | (b10 % 128);
        if (b10 != 9 || readableBytes <= 125) {
            ReferenceCounted referenceCounted = null;
            try {
                boolean z10 = this.maskPayload;
                int i11 = z10 ? 4 : 0;
                if (readableBytes <= 125) {
                    byteBuf = channelHandlerContext.alloc().buffer(i11 + 2 + readableBytes);
                    byteBuf.writeByte(rsv);
                    byteBuf.writeByte((byte) (this.maskPayload ? ((byte) readableBytes) | 128 : (byte) readableBytes));
                } else {
                    int i12 = 255;
                    if (readableBytes <= 65535) {
                        int i13 = i11 + 4;
                        if (z10 || readableBytes <= 1024) {
                            i13 += readableBytes;
                        }
                        byteBuf = channelHandlerContext.alloc().buffer(i13);
                        byteBuf.writeByte(rsv);
                        byteBuf.writeByte(this.maskPayload ? 254 : 126);
                        byteBuf.writeByte((readableBytes >>> 8) & 255);
                        byteBuf.writeByte(readableBytes & 255);
                    } else {
                        int i14 = i11 + 10;
                        if (z10) {
                            i14 += readableBytes;
                        }
                        byteBuf = channelHandlerContext.alloc().buffer(i14);
                        byteBuf.writeByte(rsv);
                        if (!this.maskPayload) {
                            i12 = 127;
                        }
                        byteBuf.writeByte(i12);
                        byteBuf.writeLong((long) readableBytes);
                    }
                }
                if (this.maskPayload) {
                    int nextInt = PlatformDependent.threadLocalRandom().nextInt(Integer.MAX_VALUE);
                    byteBuf.writeInt(nextInt);
                    if (content.isReadable()) {
                        ByteOrder order = content.order();
                        ByteOrder order2 = byteBuf.order();
                        int readerIndex = content.readerIndex();
                        int writerIndex = content.writerIndex();
                        if (order == order2) {
                            long j10 = ((long) nextInt) & 4294967295L;
                            long j11 = j10 | (j10 << 32);
                            if (order == ByteOrder.LITTLE_ENDIAN) {
                                j11 = Long.reverseBytes(j11);
                            }
                            int i15 = writerIndex - 7;
                            while (readerIndex < i15) {
                                byteBuf.writeLong(content.getLong(readerIndex) ^ j11);
                                readerIndex += 8;
                            }
                            if (readerIndex < writerIndex - 3) {
                                byteBuf.writeInt(content.getInt(readerIndex) ^ ((int) j11));
                                readerIndex += 4;
                            }
                        }
                        while (readerIndex < writerIndex) {
                            byteBuf.writeByte(content.getByte(readerIndex) ^ WebSocketUtil.byteAtIndex(nextInt, i10 & 3));
                            readerIndex++;
                            i10++;
                        }
                    }
                } else if (byteBuf.writableBytes() >= content.readableBytes()) {
                    byteBuf.writeBytes(content);
                } else {
                    list.add(byteBuf);
                    list.add(content.retain());
                    return;
                }
                list.add(byteBuf);
            } catch (Throwable th2) {
                if (referenceCounted != null) {
                    referenceCounted.release();
                }
                throw th2;
            }
        } else {
            throw new TooLongFrameException("invalid payload for PING (payload length must be <= 125, was " + readableBytes);
        }
    }
}
