package io.netty.resolver.dns;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.dns.AbstractDnsOptPseudoRrRecord;
import io.netty.handler.codec.dns.DnsQuery;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.handler.codec.dns.DnsSection;
import io.netty.handler.codec.dns.TcpDnsQueryEncoder;
import io.netty.handler.codec.dns.TcpDnsResponseDecoder;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.a;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.InetSocketAddress;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;

abstract class DnsQueryContext {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    /* access modifiers changed from: private */
    public static final long ID_REUSE_ON_TIMEOUT_DELAY_MILLIS;
    /* access modifiers changed from: private */
    public static final TcpDnsQueryEncoder TCP_ENCODER = new TcpDnsQueryEncoder();
    /* access modifiers changed from: private */
    public static final InternalLogger logger;
    /* access modifiers changed from: private */
    public final DnsRecord[] additionals;
    /* access modifiers changed from: private */
    public final Channel channel;
    /* access modifiers changed from: private */
    public final Future<? extends Channel> channelReadyFuture;
    /* access modifiers changed from: private */

    /* renamed from: id  reason: collision with root package name */
    public int f87916id = Integer.MIN_VALUE;
    /* access modifiers changed from: private */
    public final InetSocketAddress nameServerAddr;
    private final DnsRecord optResource;
    /* access modifiers changed from: private */
    public final Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> promise;
    /* access modifiers changed from: private */
    public final DnsQueryContextManager queryContextManager;
    /* access modifiers changed from: private */
    public final long queryTimeoutMillis;
    private final DnsQuestion question;
    /* access modifiers changed from: private */
    public final boolean recursionDesired;
    private final boolean retryWithTcpOnTimeout;
    private final Bootstrap socketBootstrap;
    /* access modifiers changed from: private */
    public volatile Future<?> timeoutFuture;

    private static final class AddressedEnvelopeAdapter implements AddressedEnvelope<DnsResponse, InetSocketAddress> {
        private final InetSocketAddress recipient;
        private final DnsResponse response;
        private final InetSocketAddress sender;

        AddressedEnvelopeAdapter(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, DnsResponse dnsResponse) {
            this.sender = inetSocketAddress;
            this.recipient = inetSocketAddress2;
            this.response = dnsResponse;
        }

        public DnsResponse content() {
            return this.response;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AddressedEnvelope)) {
                return false;
            }
            AddressedEnvelope addressedEnvelope = (AddressedEnvelope) obj;
            if (sender() == null) {
                if (addressedEnvelope.sender() != null) {
                    return false;
                }
            } else if (!sender().equals(addressedEnvelope.sender())) {
                return false;
            }
            if (recipient() == null) {
                if (addressedEnvelope.recipient() != null) {
                    return false;
                }
            } else if (!recipient().equals(addressedEnvelope.recipient())) {
                return false;
            }
            return this.response.equals(obj);
        }

        public int hashCode() {
            int hashCode = this.response.hashCode();
            if (sender() != null) {
                hashCode = (hashCode * 31) + sender().hashCode();
            }
            return recipient() != null ? (hashCode * 31) + recipient().hashCode() : hashCode;
        }

        public InetSocketAddress recipient() {
            return this.recipient;
        }

        public int refCnt() {
            return this.response.refCnt();
        }

        public boolean release() {
            return this.response.release();
        }

        public boolean release(int i10) {
            return this.response.release(i10);
        }

        public AddressedEnvelope<DnsResponse, InetSocketAddress> retain() {
            this.response.retain();
            return this;
        }

        public AddressedEnvelope<DnsResponse, InetSocketAddress> retain(int i10) {
            this.response.retain(i10);
            return this;
        }

        public InetSocketAddress sender() {
            return this.sender;
        }

        public AddressedEnvelope<DnsResponse, InetSocketAddress> touch() {
            this.response.touch();
            return this;
        }

        public AddressedEnvelope<DnsResponse, InetSocketAddress> touch(Object obj) {
            this.response.touch(obj);
            return this;
        }
    }

    static {
        InternalLogger instance = InternalLoggerFactory.getInstance((Class<?>) DnsQueryContext.class);
        logger = instance;
        long j10 = SystemPropertyUtil.getLong("io.netty.resolver.dns.idReuseOnTimeoutDelayMillis", 10000);
        ID_REUSE_ON_TIMEOUT_DELAY_MILLIS = j10;
        instance.debug("-Dio.netty.resolver.dns.idReuseOnTimeoutDelayMillis: {}", (Object) Long.valueOf(j10));
    }

    DnsQueryContext(Channel channel2, Future<? extends Channel> future, InetSocketAddress inetSocketAddress, DnsQueryContextManager dnsQueryContextManager, int i10, boolean z10, long j10, DnsQuestion dnsQuestion, DnsRecord[] dnsRecordArr, Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> promise2, Bootstrap bootstrap, boolean z11) {
        this.channel = (Channel) ObjectUtil.checkNotNull(channel2, "channel");
        this.queryContextManager = (DnsQueryContextManager) ObjectUtil.checkNotNull(dnsQueryContextManager, "queryContextManager");
        this.channelReadyFuture = (Future) ObjectUtil.checkNotNull(future, "channelReadyFuture");
        this.nameServerAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress, "nameServerAddr");
        this.question = (DnsQuestion) ObjectUtil.checkNotNull(dnsQuestion, "question");
        this.additionals = (DnsRecord[]) ObjectUtil.checkNotNull(dnsRecordArr, "additionals");
        this.promise = (Promise) ObjectUtil.checkNotNull(promise2, "promise");
        this.recursionDesired = z10;
        this.queryTimeoutMillis = j10;
        this.socketBootstrap = bootstrap;
        this.retryWithTcpOnTimeout = z11;
        this.optResource = (i10 <= 0 || hasOptRecord(dnsRecordArr)) ? null : new AbstractDnsOptPseudoRrRecord(i10, 0, 0) {
        };
    }

    /* access modifiers changed from: private */
    public void failQuery(DnsQuery dnsQuery, Throwable th2, ChannelPromise channelPromise) {
        try {
            this.promise.tryFailure(th2);
            channelPromise.tryFailure(th2);
        } finally {
            ReferenceCountUtil.release(dnsQuery);
        }
    }

    /* access modifiers changed from: private */
    public void finishOriginal(Object obj, Future<?> future) {
        if (obj instanceof Throwable) {
            Throwable th2 = (Throwable) obj;
            ThrowableUtil.addSuppressed(th2, future.cause());
            this.promise.tryFailure(th2);
            return;
        }
        finishSuccess((AddressedEnvelope) obj, false);
    }

    private static boolean hasOptRecord(DnsRecord[] dnsRecordArr) {
        if (dnsRecordArr != null && dnsRecordArr.length > 0) {
            for (DnsRecord type : dnsRecordArr) {
                if (type.type() == DnsRecordType.OPT) {
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void onQueryWriteCompletion(final long j10, ChannelFuture channelFuture) {
        if (!channelFuture.isSuccess()) {
            finishFailure("failed to send a query '" + this.f87916id + "' via " + protocol(), channelFuture.cause(), false);
        } else if (j10 > 0) {
            this.timeoutFuture = this.channel.eventLoop().schedule((Runnable) new Runnable() {
                public void run() {
                    if (!DnsQueryContext.this.promise.isDone()) {
                        DnsQueryContext dnsQueryContext = DnsQueryContext.this;
                        dnsQueryContext.finishFailure("query '" + DnsQueryContext.this.f87916id + "' via " + DnsQueryContext.this.protocol() + " timed out after " + j10 + " milliseconds", (Throwable) null, true);
                    }
                }
            }, j10, TimeUnit.MILLISECONDS);
        }
    }

    /* access modifiers changed from: private */
    public void removeFromContextManager(InetSocketAddress inetSocketAddress) {
        this.queryContextManager.remove(inetSocketAddress, this.f87916id);
    }

    private boolean retryWithTcp(final Object obj) {
        Bootstrap bootstrap = this.socketBootstrap;
        if (bootstrap == null) {
            return false;
        }
        bootstrap.connect(this.nameServerAddr).addListener(new ChannelFutureListener() {
            public void operationComplete(ChannelFuture channelFuture) {
                if (!channelFuture.isSuccess()) {
                    DnsQueryContext.logger.debug("{} Unable to fallback to TCP [{}: {}]", channelFuture.channel(), Integer.valueOf(DnsQueryContext.this.f87916id), DnsQueryContext.this.nameServerAddr, channelFuture.cause());
                    DnsQueryContext.this.finishOriginal(obj, channelFuture);
                    return;
                }
                ChannelFuture channelFuture2 = channelFuture;
                final Channel channel = channelFuture.channel();
                Promise newPromise = channel.eventLoop().newPromise();
                TcpDnsQueryContext tcpDnsQueryContext = r4;
                TcpDnsQueryContext tcpDnsQueryContext2 = new TcpDnsQueryContext(channel, DnsQueryContext.this.channelReadyFuture, (InetSocketAddress) channel.remoteAddress(), DnsQueryContext.this.queryContextManager, 0, DnsQueryContext.this.recursionDesired, DnsQueryContext.this.queryTimeoutMillis, DnsQueryContext.this.question(), DnsQueryContext.this.additionals, newPromise);
                channel.pipeline().addLast(DnsQueryContext.TCP_ENCODER);
                channel.pipeline().addLast(new TcpDnsResponseDecoder());
                final TcpDnsQueryContext tcpDnsQueryContext3 = tcpDnsQueryContext;
                channel.pipeline().addLast(new ChannelInboundHandlerAdapter() {
                    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) {
                        Channel channel = channelHandlerContext.channel();
                        DnsResponse dnsResponse = (DnsResponse) obj;
                        int id2 = dnsResponse.id();
                        if (DnsQueryContext.logger.isDebugEnabled()) {
                            DnsQueryContext.logger.debug("{} RECEIVED: TCP [{}: {}], {}", channel, Integer.valueOf(id2), channel.remoteAddress(), dnsResponse);
                        }
                        DnsQueryContext dnsQueryContext = DnsQueryContext.this.queryContextManager.get(DnsQueryContext.this.nameServerAddr, id2);
                        if (dnsQueryContext == null || !dnsQueryContext.isDone()) {
                            TcpDnsQueryContext tcpDnsQueryContext = tcpDnsQueryContext3;
                            if (dnsQueryContext == tcpDnsQueryContext) {
                                tcpDnsQueryContext.finishSuccess(new AddressedEnvelopeAdapter((InetSocketAddress) channelHandlerContext.channel().remoteAddress(), (InetSocketAddress) channelHandlerContext.channel().localAddress(), dnsResponse), false);
                                return;
                            }
                            dnsResponse.release();
                            tcpDnsQueryContext3.finishFailure("Received TCP DNS response with unexpected ID", (Throwable) null, false);
                            if (DnsQueryContext.logger.isDebugEnabled()) {
                                DnsQueryContext.logger.debug("{} Received a DNS response with an unexpected ID: TCP [{}: {}]", channel, Integer.valueOf(id2), channel.remoteAddress());
                                return;
                            }
                            return;
                        }
                        DnsQueryContext.logger.debug("{} Received a DNS response for a query that was timed out or cancelled : TCP [{}: {}]", channel, Integer.valueOf(id2), DnsQueryContext.this.nameServerAddr);
                        dnsResponse.release();
                    }

                    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) {
                        if (tcpDnsQueryContext3.finishFailure("TCP fallback error", th2, false) && DnsQueryContext.logger.isDebugEnabled()) {
                            DnsQueryContext.logger.debug("{} Error during processing response: TCP [{}: {}]", channelHandlerContext.channel(), Integer.valueOf(DnsQueryContext.this.f87916id), channelHandlerContext.channel().remoteAddress(), th2);
                        }
                    }
                });
                newPromise.addListener(new a<AddressedEnvelope<DnsResponse, InetSocketAddress>>() {
                    public void operationComplete(Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> future) {
                        if (future.isSuccess()) {
                            DnsQueryContext.this.finishSuccess(future.getNow(), false);
                            ReferenceCountUtil.release(obj);
                        } else {
                            AnonymousClass6 r02 = AnonymousClass6.this;
                            DnsQueryContext.this.finishOriginal(obj, future);
                        }
                        channel.close();
                    }
                });
                tcpDnsQueryContext3.writeQuery(true);
            }
        });
        return true;
    }

    private ChannelFuture sendQuery(final DnsQuery dnsQuery, boolean z10) {
        final ChannelPromise newPromise = this.channel.newPromise();
        if (this.channelReadyFuture.isSuccess()) {
            writeQuery(dnsQuery, z10, newPromise);
        } else {
            Throwable cause = this.channelReadyFuture.cause();
            if (cause != null) {
                failQuery(dnsQuery, cause, newPromise);
            } else {
                this.channelReadyFuture.addListener(new GenericFutureListener<Future<? super Channel>>() {
                    public void operationComplete(Future<? super Channel> future) {
                        if (future.isSuccess()) {
                            DnsQueryContext.this.writeQuery(dnsQuery, true, newPromise);
                            return;
                        }
                        DnsQueryContext.this.failQuery(dnsQuery, future.cause(), newPromise);
                    }
                });
            }
        }
        return newPromise;
    }

    private boolean trySuccess(AddressedEnvelope<? extends DnsResponse, InetSocketAddress> addressedEnvelope) {
        return this.promise.trySuccess(addressedEnvelope);
    }

    /* access modifiers changed from: private */
    public void writeQuery(DnsQuery dnsQuery, boolean z10, ChannelPromise channelPromise) {
        final ChannelFuture writeAndFlush = z10 ? this.channel.writeAndFlush(dnsQuery, channelPromise) : this.channel.write(dnsQuery, channelPromise);
        if (writeAndFlush.isDone()) {
            onQueryWriteCompletion(this.queryTimeoutMillis, writeAndFlush);
        } else {
            writeAndFlush.addListener(new ChannelFutureListener() {
                public void operationComplete(ChannelFuture channelFuture) {
                    DnsQueryContext dnsQueryContext = DnsQueryContext.this;
                    dnsQueryContext.onQueryWriteCompletion(dnsQueryContext.queryTimeoutMillis, writeAndFlush);
                }
            });
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean finishFailure(String str, Throwable th2, boolean z10) {
        Throwable th3;
        if (this.promise.isDone()) {
            return false;
        }
        DnsQuestion question2 = question();
        StringBuilder sb2 = new StringBuilder(str.length() + 128);
        sb2.append('[');
        sb2.append(this.f87916id);
        sb2.append(kl.a.f87086c);
        sb2.append(this.nameServerAddr);
        sb2.append("] ");
        sb2.append(question2);
        sb2.append(' ');
        sb2.append(str);
        sb2.append(" (no stack trace available)");
        if (z10) {
            th3 = new DnsNameResolverTimeoutException(this.nameServerAddr, question2, sb2.toString());
            if (this.retryWithTcpOnTimeout && retryWithTcp(th3)) {
                return false;
            }
        } else {
            th3 = new DnsNameResolverException(this.nameServerAddr, question2, sb2.toString(), th2);
        }
        return this.promise.tryFailure(th3);
    }

    /* access modifiers changed from: package-private */
    public void finishSuccess(AddressedEnvelope<? extends DnsResponse, InetSocketAddress> addressedEnvelope, boolean z10) {
        if (!z10 || !retryWithTcp(addressedEnvelope)) {
            DnsResponse dnsResponse = (DnsResponse) addressedEnvelope.content();
            DnsSection dnsSection = DnsSection.QUESTION;
            if (dnsResponse.count(dnsSection) != 1) {
                logger.warn("{} Received a DNS response with invalid number of questions. Expected: 1, found: {}", this.channel, addressedEnvelope);
            } else if (!question().equals(dnsResponse.recordAt(dnsSection))) {
                logger.warn("{} Received a mismatching DNS response. Expected: [{}], found: {}", this.channel, question(), addressedEnvelope);
            } else if (trySuccess(addressedEnvelope)) {
                return;
            }
            addressedEnvelope.release();
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean isDone() {
        return this.promise.isDone();
    }

    /* access modifiers changed from: protected */
    public abstract DnsQuery newQuery(int i10, InetSocketAddress inetSocketAddress);

    /* access modifiers changed from: protected */
    public abstract String protocol();

    /* access modifiers changed from: package-private */
    public final DnsQuestion question() {
        return this.question;
    }

    /* access modifiers changed from: package-private */
    public final ChannelFuture writeQuery(boolean z10) {
        int add = this.queryContextManager.add(this.nameServerAddr, this);
        this.f87916id = add;
        if (add == -1) {
            IllegalStateException illegalStateException = new IllegalStateException("query ID space exhausted: " + question());
            finishFailure("failed to send a query via " + protocol(), illegalStateException, false);
            return this.channel.newFailedFuture(illegalStateException);
        }
        this.promise.addListener(new a<AddressedEnvelope<DnsResponse, InetSocketAddress>>() {
            public void operationComplete(Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> future) {
                Future access$000 = DnsQueryContext.this.timeoutFuture;
                if (access$000 != null) {
                    Future unused = DnsQueryContext.this.timeoutFuture = null;
                    access$000.cancel(false);
                }
                Throwable cause = future.cause();
                if ((cause instanceof DnsNameResolverTimeoutException) || (cause instanceof CancellationException)) {
                    DnsQueryContext.this.channel.eventLoop().schedule((Runnable) new Runnable() {
                        public void run() {
                            DnsQueryContext dnsQueryContext = DnsQueryContext.this;
                            dnsQueryContext.removeFromContextManager(dnsQueryContext.nameServerAddr);
                        }
                    }, DnsQueryContext.ID_REUSE_ON_TIMEOUT_DELAY_MILLIS, TimeUnit.MILLISECONDS);
                    return;
                }
                DnsQueryContext dnsQueryContext = DnsQueryContext.this;
                dnsQueryContext.removeFromContextManager(dnsQueryContext.nameServerAddr);
            }
        });
        DnsQuestion question2 = question();
        DnsQuery newQuery = newQuery(this.f87916id, this.nameServerAddr);
        newQuery.setRecursionDesired(this.recursionDesired);
        newQuery.addRecord(DnsSection.QUESTION, question2);
        for (DnsRecord addRecord : this.additionals) {
            newQuery.addRecord(DnsSection.ADDITIONAL, addRecord);
        }
        DnsRecord dnsRecord = this.optResource;
        if (dnsRecord != null) {
            newQuery.addRecord(DnsSection.ADDITIONAL, dnsRecord);
        }
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            internalLogger.debug("{} WRITE: {}, [{}: {}], {}", this.channel, protocol(), Integer.valueOf(this.f87916id), this.nameServerAddr, question2);
        }
        return sendQuery(newQuery, z10);
    }
}
