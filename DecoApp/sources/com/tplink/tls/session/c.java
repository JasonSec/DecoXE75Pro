package com.tplink.tls.session;

import com.tplink.tls.ble.BleAddress;
import com.tplink.tls.ble.d;
import com.tplink.tls.codec.tslp.bo.TslpBusinessRequest;
import com.tplink.tls.exception.TlaException;
import com.tplink.tls.session.k;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.PooledByteBufAllocator;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFactory;
import io.netty.channel.ChannelOption;
import io.netty.channel.DefaultEventLoop;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import java.util.concurrent.atomic.AtomicInteger;

public class c {

    /* renamed from: f  reason: collision with root package name */
    private static final int f57704f = 5000;

    /* renamed from: a  reason: collision with root package name */
    private final EventLoopGroup f57705a;

    /* renamed from: b  reason: collision with root package name */
    private final b f57706b;

    /* renamed from: c  reason: collision with root package name */
    private Channel f57707c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f57708d = true;

    /* renamed from: e  reason: collision with root package name */
    private final AtomicInteger f57709e = new AtomicInteger(0);

    public c(d dVar, k.a aVar) {
        this.f57706b = new b(dVar, aVar);
        this.f57705a = c();
    }

    private EventLoopGroup c() {
        return this.f57706b.e().b() == null ? new NioEventLoopGroup(Runtime.getRuntime().availableProcessors()) : new DefaultEventLoop();
    }

    private void f(TslpBusinessRequest tslpBusinessRequest) {
        Channel channel = this.f57707c;
        if (channel != null) {
            channel.writeAndFlush(this.f57706b.c().a(tslpBusinessRequest));
            return;
        }
        throw new TlaException(-2000);
    }

    public h a() throws InterruptedException {
        ChannelFactory channelFactory;
        Bootstrap bootstrap;
        AtomicInteger atomicInteger;
        Bootstrap bootstrap2 = new Bootstrap();
        if (this.f57706b.e().b() == null) {
            bootstrap = ((Bootstrap) bootstrap2.group(this.f57705a)).remoteAddress(this.f57706b.e().c(), this.f57706b.e().e());
            channelFactory = new l(this.f57706b.e().f());
        } else {
            bootstrap = ((Bootstrap) bootstrap2.group(this.f57705a)).remoteAddress(new BleAddress(this.f57706b.e().b().a()));
            channelFactory = new d(this.f57706b.e());
        }
        bootstrap.channelFactory(channelFactory);
        ((Bootstrap) ((Bootstrap) ((Bootstrap) ((Bootstrap) bootstrap2.option(ChannelOption.SO_KEEPALIVE, Boolean.TRUE)).option(ChannelOption.ALLOCATOR, PooledByteBufAllocator.DEFAULT)).option(ChannelOption.RCVBUF_ALLOCATOR, new AdaptiveRecvByteBufAllocator())).option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000)).handler(this.f57706b);
        this.f57707c = bootstrap2.connect().syncUninterruptibly().channel();
        h connect = this.f57706b.c().connect();
        int i10 = 0;
        if (connect.e() == null) {
            this.f57708d = true;
            atomicInteger = this.f57709e;
        } else {
            this.f57708d = false;
            atomicInteger = this.f57709e;
            i10 = connect.e().intValue();
        }
        atomicInteger.set(i10);
        return connect;
    }

    public void b() {
        Channel channel = this.f57707c;
        if (channel != null) {
            channel.disconnect().syncUninterruptibly();
            this.f57707c.close().syncUninterruptibly();
            this.f57707c = null;
        }
        EventLoopGroup eventLoopGroup = this.f57705a;
        if (eventLoopGroup != null) {
            eventLoopGroup.shutdownGracefully();
        }
    }

    public void d(String str, byte[] bArr, int i10) {
        f(new TslpBusinessRequest(str, bArr, i10));
    }

    public void e(String str, byte[] bArr) {
        f(this.f57708d ? new TslpBusinessRequest(str, bArr) : new TslpBusinessRequest(str, bArr, this.f57709e.incrementAndGet()));
    }
}
