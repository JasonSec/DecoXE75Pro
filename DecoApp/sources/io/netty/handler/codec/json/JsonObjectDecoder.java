package io.netty.handler.codec.json;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.internal.ObjectUtil;
import java.util.List;
import kl.a;

public class JsonObjectDecoder extends ByteToMessageDecoder {
    private static final int ST_CORRUPTED = -1;
    private static final int ST_DECODING_ARRAY_STREAM = 2;
    private static final int ST_DECODING_NORMAL = 1;
    private static final int ST_INIT = 0;
    private int idx;
    private boolean insideString;
    private int lastReaderIndex;
    private final int maxObjectLength;
    private int openBraces;
    private int state;
    private final boolean streamArrayElements;

    public JsonObjectDecoder() {
        this(1048576);
    }

    public JsonObjectDecoder(int i10) {
        this(i10, false);
    }

    public JsonObjectDecoder(int i10, boolean z10) {
        this.maxObjectLength = ObjectUtil.checkPositive(i10, "maxObjectLength");
        this.streamArrayElements = z10;
    }

    public JsonObjectDecoder(boolean z10) {
        this(1048576, z10);
    }

    private void decodeByte(byte b10, ByteBuf byteBuf, int i10) {
        int i11;
        if ((b10 == 123 || b10 == 91) && !this.insideString) {
            i11 = this.openBraces + 1;
        } else if ((b10 == 125 || b10 == 93) && !this.insideString) {
            i11 = this.openBraces - 1;
        } else if (b10 != 34) {
            return;
        } else {
            if (!this.insideString) {
                this.insideString = true;
                return;
            }
            int i12 = i10 - 1;
            int i13 = 0;
            while (i12 >= 0 && byteBuf.getByte(i12) == 92) {
                i13++;
                i12--;
            }
            if (i13 % 2 == 0) {
                this.insideString = false;
                return;
            }
            return;
        }
        this.openBraces = i11;
    }

    private void initDecoding(byte b10) {
        this.openBraces = 1;
        if (b10 != 91 || !this.streamArrayElements) {
            this.state = 1;
        } else {
            this.state = 2;
        }
    }

    private void reset() {
        this.insideString = false;
        this.state = 0;
        this.openBraces = 0;
    }

    /* access modifiers changed from: protected */
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i10;
        if (this.state == -1) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            return;
        }
        if (this.idx > byteBuf.readerIndex() && this.lastReaderIndex != byteBuf.readerIndex()) {
            this.idx = byteBuf.readerIndex() + (this.idx - this.lastReaderIndex);
        }
        int i11 = this.idx;
        int writerIndex = byteBuf.writerIndex();
        if (writerIndex <= this.maxObjectLength) {
            while (i11 < writerIndex) {
                byte b10 = byteBuf.getByte(i11);
                int i12 = this.state;
                if (i12 == 1) {
                    decodeByte(b10, byteBuf, i11);
                    if (this.openBraces == 0) {
                        int i13 = i11 + 1;
                        ByteBuf extractObject = extractObject(channelHandlerContext, byteBuf, byteBuf.readerIndex(), i13 - byteBuf.readerIndex());
                        if (extractObject != null) {
                            list.add(extractObject);
                        }
                        byteBuf.readerIndex(i13);
                    } else {
                        i11++;
                    }
                } else {
                    if (i12 == 2) {
                        decodeByte(b10, byteBuf, i11);
                        if (!this.insideString && (((i10 = this.openBraces) == 1 && b10 == 44) || (i10 == 0 && b10 == 93))) {
                            for (int readerIndex = byteBuf.readerIndex(); Character.isWhitespace(byteBuf.getByte(readerIndex)); readerIndex++) {
                                byteBuf.skipBytes(1);
                            }
                            int i14 = i11 - 1;
                            while (i14 >= byteBuf.readerIndex() && Character.isWhitespace(byteBuf.getByte(i14))) {
                                i14--;
                            }
                            ByteBuf extractObject2 = extractObject(channelHandlerContext, byteBuf, byteBuf.readerIndex(), (i14 + 1) - byteBuf.readerIndex());
                            if (extractObject2 != null) {
                                list.add(extractObject2);
                            }
                            byteBuf.readerIndex(i11 + 1);
                            if (b10 != 93) {
                            }
                        }
                    } else {
                        if (b10 == 123 || b10 == 91) {
                            initDecoding(b10);
                            if (this.state != 2) {
                            }
                        } else if (!Character.isWhitespace(b10)) {
                            this.state = -1;
                            throw new CorruptedFrameException("invalid JSON received at byte position " + i11 + a.f87086c + ByteBufUtil.hexDump(byteBuf));
                        }
                        byteBuf.skipBytes(1);
                    }
                    i11++;
                }
                reset();
                i11++;
            }
            if (byteBuf.readableBytes() == 0) {
                this.idx = 0;
            } else {
                this.idx = i11;
            }
            this.lastReaderIndex = byteBuf.readerIndex();
            return;
        }
        byteBuf.skipBytes(byteBuf.readableBytes());
        reset();
        throw new TooLongFrameException("object length exceeds " + this.maxObjectLength + a.f87086c + writerIndex + " bytes discarded");
    }

    /* access modifiers changed from: protected */
    public ByteBuf extractObject(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, int i10, int i11) {
        return byteBuf.retainedSlice(i10, i11);
    }
}
