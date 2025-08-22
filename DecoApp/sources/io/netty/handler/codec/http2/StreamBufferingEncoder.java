package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.TreeMap;

public class StreamBufferingEncoder extends DecoratingHttp2ConnectionEncoder {
    private boolean closed;
    /* access modifiers changed from: private */
    public GoAwayDetail goAwayDetail;
    private int maxConcurrentStreams;
    private final TreeMap<Integer, PendingStream> pendingStreams;

    private final class DataFrame extends Frame {
        final ByteBuf data;
        final boolean endOfStream;
        final int padding;

        DataFrame(ByteBuf byteBuf, int i10, boolean z10, ChannelPromise channelPromise) {
            super(channelPromise);
            this.data = byteBuf;
            this.padding = i10;
            this.endOfStream = z10;
        }

        /* access modifiers changed from: package-private */
        public void release(Throwable th2) {
            super.release(th2);
            ReferenceCountUtil.safeRelease(this.data);
        }

        /* access modifiers changed from: package-private */
        public void send(ChannelHandlerContext channelHandlerContext, int i10) {
            StreamBufferingEncoder.this.writeData(channelHandlerContext, i10, this.data, this.padding, this.endOfStream, this.promise);
        }
    }

    private static abstract class Frame {
        final ChannelPromise promise;

        Frame(ChannelPromise channelPromise) {
            this.promise = channelPromise;
        }

        /* access modifiers changed from: package-private */
        public void release(Throwable th2) {
            if (th2 == null) {
                this.promise.setSuccess();
            } else {
                this.promise.setFailure(th2);
            }
        }

        /* access modifiers changed from: package-private */
        public abstract void send(ChannelHandlerContext channelHandlerContext, int i10);
    }

    private static final class GoAwayDetail {
        /* access modifiers changed from: private */
        public final byte[] debugData;
        /* access modifiers changed from: private */
        public final long errorCode;
        /* access modifiers changed from: private */
        public final int lastStreamId;

        GoAwayDetail(int i10, long j10, byte[] bArr) {
            this.lastStreamId = i10;
            this.errorCode = j10;
            this.debugData = (byte[]) bArr.clone();
        }
    }

    private final class HeadersFrame extends Frame {
        final boolean endOfStream;
        final boolean exclusive;
        final Http2Headers headers;
        final int padding;
        final int streamDependency;
        final short weight;

        HeadersFrame(Http2Headers http2Headers, int i10, short s10, boolean z10, int i11, boolean z11, ChannelPromise channelPromise) {
            super(channelPromise);
            this.headers = http2Headers;
            this.streamDependency = i10;
            this.weight = s10;
            this.exclusive = z10;
            this.padding = i11;
            this.endOfStream = z11;
        }

        /* access modifiers changed from: package-private */
        public void send(ChannelHandlerContext channelHandlerContext, int i10) {
            StreamBufferingEncoder.this.writeHeaders(channelHandlerContext, i10, this.headers, this.streamDependency, this.weight, this.exclusive, this.padding, this.endOfStream, this.promise);
        }
    }

    public static final class Http2ChannelClosedException extends Http2Exception {
        private static final long serialVersionUID = 4768543442094476971L;

        public Http2ChannelClosedException() {
            super(Http2Error.REFUSED_STREAM, "Connection closed");
        }
    }

    public static final class Http2GoAwayException extends Http2Exception {
        private static final long serialVersionUID = 1326785622777291198L;
        private final GoAwayDetail goAwayDetail;

        public Http2GoAwayException(int i10, long j10, byte[] bArr) {
            this(new GoAwayDetail(i10, j10, bArr));
        }

        Http2GoAwayException(GoAwayDetail goAwayDetail2) {
            super(Http2Error.STREAM_CLOSED);
            this.goAwayDetail = goAwayDetail2;
        }

        public byte[] debugData() {
            return (byte[]) this.goAwayDetail.debugData.clone();
        }

        public long errorCode() {
            return this.goAwayDetail.errorCode;
        }

        public int lastStreamId() {
            return this.goAwayDetail.lastStreamId;
        }
    }

    private static final class PendingStream {
        final ChannelHandlerContext ctx;
        final Queue<Frame> frames = new ArrayDeque(2);
        final int streamId;

        PendingStream(ChannelHandlerContext channelHandlerContext, int i10) {
            this.ctx = channelHandlerContext;
            this.streamId = i10;
        }

        /* access modifiers changed from: package-private */
        public void close(Throwable th2) {
            for (Frame release : this.frames) {
                release.release(th2);
            }
        }

        /* access modifiers changed from: package-private */
        public void sendFrames() {
            for (Frame send : this.frames) {
                send.send(this.ctx, this.streamId);
            }
        }
    }

    public StreamBufferingEncoder(Http2ConnectionEncoder http2ConnectionEncoder) {
        this(http2ConnectionEncoder, 100);
    }

    public StreamBufferingEncoder(Http2ConnectionEncoder http2ConnectionEncoder, int i10) {
        super(http2ConnectionEncoder);
        this.pendingStreams = new TreeMap<>();
        this.maxConcurrentStreams = i10;
        connection().addListener(new Http2ConnectionAdapter() {
            public void onGoAwayReceived(int i10, long j10, ByteBuf byteBuf) {
                GoAwayDetail unused = StreamBufferingEncoder.this.goAwayDetail = new GoAwayDetail(i10, j10, ByteBufUtil.getBytes(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), false));
                StreamBufferingEncoder streamBufferingEncoder = StreamBufferingEncoder.this;
                streamBufferingEncoder.cancelGoAwayStreams(streamBufferingEncoder.goAwayDetail);
            }

            public void onStreamClosed(Http2Stream http2Stream) {
                StreamBufferingEncoder.this.tryCreatePendingStreams();
            }
        });
    }

    private boolean canCreateStream() {
        return connection().local().numActiveStreams() < this.maxConcurrentStreams;
    }

    /* access modifiers changed from: private */
    public void cancelGoAwayStreams(GoAwayDetail goAwayDetail2) {
        Iterator<PendingStream> it2 = this.pendingStreams.values().iterator();
        Http2GoAwayException http2GoAwayException = new Http2GoAwayException(goAwayDetail2);
        while (it2.hasNext()) {
            PendingStream next = it2.next();
            if (next.streamId > goAwayDetail2.lastStreamId) {
                it2.remove();
                next.close(http2GoAwayException);
            }
        }
    }

    private boolean isExistingStream(int i10) {
        return i10 <= connection().local().lastStreamCreated();
    }

    /* access modifiers changed from: private */
    public void tryCreatePendingStreams() {
        while (!this.pendingStreams.isEmpty() && canCreateStream()) {
            PendingStream value = this.pendingStreams.pollFirstEntry().getValue();
            try {
                value.sendFrames();
            } catch (Throwable th2) {
                value.close(th2);
            }
        }
    }

    public void close() {
        try {
            if (!this.closed) {
                this.closed = true;
                Http2ChannelClosedException http2ChannelClosedException = new Http2ChannelClosedException();
                while (!this.pendingStreams.isEmpty()) {
                    this.pendingStreams.pollFirstEntry().getValue().close(http2ChannelClosedException);
                }
            }
        } finally {
            super.close();
        }
    }

    public int numBufferedStreams() {
        return this.pendingStreams.size();
    }

    public void remoteSettings(Http2Settings http2Settings) throws Http2Exception {
        super.remoteSettings(http2Settings);
        this.maxConcurrentStreams = connection().local().maxActiveStreams();
        tryCreatePendingStreams();
    }

    public ChannelFuture writeData(ChannelHandlerContext channelHandlerContext, int i10, ByteBuf byteBuf, int i11, boolean z10, ChannelPromise channelPromise) {
        if (isExistingStream(i10)) {
            return super.writeData(channelHandlerContext, i10, byteBuf, i11, z10, channelPromise);
        }
        PendingStream pendingStream = this.pendingStreams.get(Integer.valueOf(i10));
        if (pendingStream != null) {
            pendingStream.frames.add(new DataFrame(byteBuf, i11, z10, channelPromise));
        } else {
            ReferenceCountUtil.safeRelease(byteBuf);
            channelPromise.setFailure(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream does not exist %d", Integer.valueOf(i10)));
        }
        return channelPromise;
    }

    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i10, Http2Headers http2Headers, int i11, short s10, boolean z10, int i12, boolean z11, ChannelPromise channelPromise) {
        Throwable http2GoAwayException;
        int i13 = i10;
        ChannelPromise channelPromise2 = channelPromise;
        if (this.closed) {
            http2GoAwayException = new Http2ChannelClosedException();
        } else if (isExistingStream(i10) || canCreateStream()) {
            ChannelHandlerContext channelHandlerContext2 = channelHandlerContext;
            return super.writeHeaders(channelHandlerContext, i10, http2Headers, i11, s10, z10, i12, z11, channelPromise);
        } else if (this.goAwayDetail != null) {
            http2GoAwayException = new Http2GoAwayException(this.goAwayDetail);
        } else {
            PendingStream pendingStream = this.pendingStreams.get(Integer.valueOf(i10));
            if (pendingStream == null) {
                ChannelHandlerContext channelHandlerContext3 = channelHandlerContext;
                pendingStream = new PendingStream(channelHandlerContext, i10);
                this.pendingStreams.put(Integer.valueOf(i10), pendingStream);
            }
            pendingStream.frames.add(new HeadersFrame(http2Headers, i11, s10, z10, i12, z11, channelPromise));
            return channelPromise2;
        }
        return channelPromise2.setFailure(http2GoAwayException);
    }

    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i10, Http2Headers http2Headers, int i11, boolean z10, ChannelPromise channelPromise) {
        return writeHeaders(channelHandlerContext, i10, http2Headers, 0, 16, false, i11, z10, channelPromise);
    }

    public ChannelFuture writeRstStream(ChannelHandlerContext channelHandlerContext, int i10, long j10, ChannelPromise channelPromise) {
        if (isExistingStream(i10)) {
            return super.writeRstStream(channelHandlerContext, i10, j10, channelPromise);
        }
        PendingStream remove = this.pendingStreams.remove(Integer.valueOf(i10));
        if (remove != null) {
            remove.close((Throwable) null);
            channelPromise.setSuccess();
        } else {
            channelPromise.setFailure(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream does not exist %d", Integer.valueOf(i10)));
        }
        return channelPromise;
    }
}
