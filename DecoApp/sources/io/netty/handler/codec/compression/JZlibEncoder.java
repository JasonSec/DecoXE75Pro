package io.netty.handler.codec.compression;

import com.jcraft.jzlib.Deflater;
import com.jcraft.jzlib.JZlib;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.PromiseNotifier;
import io.netty.util.concurrent.c;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import java.util.concurrent.TimeUnit;

public class JZlibEncoder extends ZlibEncoder {
    private static final int THREAD_POOL_DELAY_SECONDS = 10;
    private volatile ChannelHandlerContext ctx;
    private volatile boolean finished;
    private final int wrapperOverhead;

    /* renamed from: z  reason: collision with root package name */
    private final Deflater f87880z;

    public JZlibEncoder() {
        this(6);
    }

    public JZlibEncoder(int i10) {
        this(ZlibWrapper.ZLIB, i10);
    }

    public JZlibEncoder(int i10, int i11, int i12, byte[] bArr) {
        String str;
        Deflater deflater = new Deflater();
        this.f87880z = deflater;
        ObjectUtil.checkInRange(i10, 0, 9, "compressionLevel");
        ObjectUtil.checkInRange(i11, 9, 15, "windowBits");
        ObjectUtil.checkInRange(i12, 1, 9, "memLevel");
        ObjectUtil.checkNotNull(bArr, "dictionary");
        int deflateInit = deflater.deflateInit(i10, i11, i12, JZlib.W_ZLIB);
        if (deflateInit != 0) {
            str = "initialization failure";
        } else {
            deflateInit = deflater.deflateSetDictionary(bArr, bArr.length);
            str = deflateInit != 0 ? "failed to set the dictionary" : str;
            this.wrapperOverhead = ZlibUtil.wrapperOverhead(ZlibWrapper.ZLIB);
        }
        ZlibUtil.fail(deflater, str, deflateInit);
        this.wrapperOverhead = ZlibUtil.wrapperOverhead(ZlibWrapper.ZLIB);
    }

    public JZlibEncoder(int i10, byte[] bArr) {
        this(i10, 15, 8, bArr);
    }

    public JZlibEncoder(ZlibWrapper zlibWrapper) {
        this(zlibWrapper, 6);
    }

    public JZlibEncoder(ZlibWrapper zlibWrapper, int i10) {
        this(zlibWrapper, i10, 15, 8);
    }

    public JZlibEncoder(ZlibWrapper zlibWrapper, int i10, int i11, int i12) {
        Deflater deflater = new Deflater();
        this.f87880z = deflater;
        ObjectUtil.checkInRange(i10, 0, 9, "compressionLevel");
        ObjectUtil.checkInRange(i11, 9, 15, "windowBits");
        ObjectUtil.checkInRange(i12, 1, 9, "memLevel");
        ObjectUtil.checkNotNull(zlibWrapper, "wrapper");
        ZlibWrapper zlibWrapper2 = ZlibWrapper.ZLIB_OR_NONE;
        if (zlibWrapper != zlibWrapper2) {
            int init = deflater.init(i10, i11, i12, ZlibUtil.convertWrapperType(zlibWrapper));
            if (init != 0) {
                ZlibUtil.fail(deflater, "initialization failure", init);
            }
            this.wrapperOverhead = ZlibUtil.wrapperOverhead(zlibWrapper);
            return;
        }
        throw new IllegalArgumentException("wrapper '" + zlibWrapper2 + "' is not allowed for compression.");
    }

    public JZlibEncoder(byte[] bArr) {
        this(6, bArr);
    }

    /* access modifiers changed from: private */
    public ChannelHandlerContext ctx() {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext != null) {
            return channelHandlerContext;
        }
        throw new IllegalStateException("not added to a pipeline");
    }

    /* access modifiers changed from: private */
    public ChannelFuture finishEncode(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        if (this.finished) {
            channelPromise.setSuccess();
            return channelPromise;
        }
        this.finished = true;
        try {
            this.f87880z.next_in = EmptyArrays.EMPTY_BYTES;
            this.f87880z.next_in_index = 0;
            this.f87880z.avail_in = 0;
            byte[] bArr = new byte[32];
            this.f87880z.next_out = bArr;
            this.f87880z.next_out_index = 0;
            this.f87880z.avail_out = 32;
            int deflate = this.f87880z.deflate(4);
            if (deflate == 0 || deflate == 1) {
                ByteBuf wrappedBuffer = this.f87880z.next_out_index != 0 ? Unpooled.wrappedBuffer(bArr, 0, this.f87880z.next_out_index) : Unpooled.EMPTY_BUFFER;
                this.f87880z.deflateEnd();
                this.f87880z.next_in = null;
                this.f87880z.next_out = null;
                return channelHandlerContext.writeAndFlush(wrappedBuffer, channelPromise);
            }
            channelPromise.setFailure(ZlibUtil.deflaterException(this.f87880z, "compression failure", deflate));
            return channelPromise;
        } finally {
            this.f87880z.deflateEnd();
            this.f87880z.next_in = null;
            this.f87880z.next_out = null;
        }
    }

    public ChannelFuture close() {
        return close(ctx().channel().newPromise());
    }

    public ChannelFuture close(final ChannelPromise channelPromise) {
        ChannelHandlerContext ctx2 = ctx();
        EventExecutor executor = ctx2.executor();
        if (executor.inEventLoop()) {
            return finishEncode(ctx2, channelPromise);
        }
        final ChannelPromise newPromise = ctx2.newPromise();
        executor.execute(new Runnable() {
            public void run() {
                JZlibEncoder jZlibEncoder = JZlibEncoder.this;
                PromiseNotifier.cascade(jZlibEncoder.finishEncode(jZlibEncoder.ctx(), newPromise), channelPromise);
            }
        });
        return newPromise;
    }

    public void close(final ChannelHandlerContext channelHandlerContext, final ChannelPromise channelPromise) {
        ChannelFuture finishEncode = finishEncode(channelHandlerContext, channelHandlerContext.newPromise());
        if (!finishEncode.isDone()) {
            final c<?> schedule = channelHandlerContext.executor().schedule((Runnable) new Runnable() {
                public void run() {
                    if (!channelPromise.isDone()) {
                        channelHandlerContext.close(channelPromise);
                    }
                }
            }, 10, TimeUnit.SECONDS);
            finishEncode.addListener(new ChannelFutureListener() {
                public void operationComplete(ChannelFuture channelFuture) {
                    schedule.cancel(true);
                    if (!channelPromise.isDone()) {
                        channelHandlerContext.close(channelPromise);
                    }
                }
            });
            return;
        }
        channelHandlerContext.close(channelPromise);
    }

    /* access modifiers changed from: protected */
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        int i10;
        if (this.finished) {
            byteBuf2.writeBytes(byteBuf);
            return;
        }
        int readableBytes = byteBuf.readableBytes();
        if (readableBytes != 0) {
            try {
                boolean hasArray = byteBuf.hasArray();
                this.f87880z.avail_in = readableBytes;
                if (hasArray) {
                    this.f87880z.next_in = byteBuf.array();
                    this.f87880z.next_in_index = byteBuf.arrayOffset() + byteBuf.readerIndex();
                } else {
                    byte[] bArr = new byte[readableBytes];
                    byteBuf.getBytes(byteBuf.readerIndex(), bArr);
                    this.f87880z.next_in = bArr;
                    this.f87880z.next_in_index = 0;
                }
                i10 = this.f87880z.next_in_index;
                int ceil = ((int) Math.ceil(((double) readableBytes) * 1.001d)) + 12 + this.wrapperOverhead;
                byteBuf2.ensureWritable(ceil);
                this.f87880z.avail_out = ceil;
                this.f87880z.next_out = byteBuf2.array();
                this.f87880z.next_out_index = byteBuf2.arrayOffset() + byteBuf2.writerIndex();
                int i11 = this.f87880z.next_out_index;
                int deflate = this.f87880z.deflate(2);
                byteBuf.skipBytes(this.f87880z.next_in_index - i10);
                if (deflate != 0) {
                    ZlibUtil.fail(this.f87880z, "compression failure", deflate);
                }
                int i12 = this.f87880z.next_out_index - i11;
                if (i12 > 0) {
                    byteBuf2.writerIndex(byteBuf2.writerIndex() + i12);
                }
                this.f87880z.next_in = null;
                this.f87880z.next_out = null;
            } catch (Throwable th2) {
                this.f87880z.next_in = null;
                this.f87880z.next_out = null;
                throw th2;
            }
        }
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    public boolean isClosed() {
        return this.finished;
    }
}
