package io.netty.handler.codec.compression;

import com.jcraft.jzlib.Inflater;
import com.jcraft.jzlib.JZlib;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.util.List;

public class JZlibDecoder extends ZlibDecoder {
    private byte[] dictionary;
    private volatile boolean finished;

    /* renamed from: z  reason: collision with root package name */
    private final Inflater f87879z;

    public JZlibDecoder() {
        this(ZlibWrapper.ZLIB, 0);
    }

    public JZlibDecoder(int i10) {
        this(ZlibWrapper.ZLIB, i10);
    }

    public JZlibDecoder(ZlibWrapper zlibWrapper) {
        this(zlibWrapper, 0);
    }

    public JZlibDecoder(ZlibWrapper zlibWrapper, int i10) {
        super(i10);
        Inflater inflater = new Inflater();
        this.f87879z = inflater;
        ObjectUtil.checkNotNull(zlibWrapper, "wrapper");
        int init = inflater.init(ZlibUtil.convertWrapperType(zlibWrapper));
        if (init != 0) {
            ZlibUtil.fail(inflater, "initialization failure", init);
        }
    }

    public JZlibDecoder(byte[] bArr) {
        this(bArr, 0);
    }

    public JZlibDecoder(byte[] bArr, int i10) {
        super(i10);
        Inflater inflater = new Inflater();
        this.f87879z = inflater;
        this.dictionary = (byte[]) ObjectUtil.checkNotNull(bArr, "dictionary");
        int inflateInit = inflater.inflateInit(JZlib.W_ZLIB);
        if (inflateInit != 0) {
            ZlibUtil.fail(inflater, "initialization failure", inflateInit);
        }
    }

    /* access modifiers changed from: protected */
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i10;
        ByteBuf prepareDecompressBuffer;
        Inflater inflater;
        if (this.finished) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            return;
        }
        int readableBytes = byteBuf.readableBytes();
        if (readableBytes != 0) {
            try {
                this.f87879z.avail_in = readableBytes;
                if (byteBuf.hasArray()) {
                    this.f87879z.next_in = byteBuf.array();
                    this.f87879z.next_in_index = byteBuf.arrayOffset() + byteBuf.readerIndex();
                } else {
                    byte[] bArr = new byte[readableBytes];
                    byteBuf.getBytes(byteBuf.readerIndex(), bArr);
                    this.f87879z.next_in = bArr;
                    this.f87879z.next_in_index = 0;
                }
                i10 = this.f87879z.next_in_index;
                prepareDecompressBuffer = prepareDecompressBuffer(channelHandlerContext, (ByteBuf) null, readableBytes << 1);
                while (true) {
                    prepareDecompressBuffer = prepareDecompressBuffer(channelHandlerContext, prepareDecompressBuffer, this.f87879z.avail_in << 1);
                    this.f87879z.avail_out = prepareDecompressBuffer.writableBytes();
                    this.f87879z.next_out = prepareDecompressBuffer.array();
                    this.f87879z.next_out_index = prepareDecompressBuffer.arrayOffset() + prepareDecompressBuffer.writerIndex();
                    int i11 = this.f87879z.next_out_index;
                    int inflate = this.f87879z.inflate(2);
                    int i12 = this.f87879z.next_out_index - i11;
                    if (i12 > 0) {
                        prepareDecompressBuffer.writerIndex(prepareDecompressBuffer.writerIndex() + i12);
                    }
                    if (inflate != -5) {
                        if (inflate != 0) {
                            if (inflate == 1) {
                                this.finished = true;
                                this.f87879z.inflateEnd();
                                break;
                            }
                            if (inflate != 2) {
                                inflater = this.f87879z;
                            } else {
                                byte[] bArr2 = this.dictionary;
                                if (bArr2 == null) {
                                    inflater = this.f87879z;
                                } else {
                                    int inflateSetDictionary = this.f87879z.inflateSetDictionary(bArr2, bArr2.length);
                                    if (inflateSetDictionary != 0) {
                                        ZlibUtil.fail(this.f87879z, "failed to set the dictionary", inflateSetDictionary);
                                    }
                                }
                            }
                            ZlibUtil.fail(inflater, "decompression failure", inflate);
                        } else {
                            continue;
                        }
                    } else if (this.f87879z.avail_in > 0) {
                    }
                }
                byteBuf.skipBytes(this.f87879z.next_in_index - i10);
                if (prepareDecompressBuffer.isReadable()) {
                    list.add(prepareDecompressBuffer);
                } else {
                    prepareDecompressBuffer.release();
                }
                this.f87879z.next_in = null;
                this.f87879z.next_out = null;
            } catch (Throwable th2) {
                this.f87879z.next_in = null;
                this.f87879z.next_out = null;
                throw th2;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void decompressionBufferExhausted(ByteBuf byteBuf) {
        this.finished = true;
    }

    public boolean isClosed() {
        return this.finished;
    }
}
