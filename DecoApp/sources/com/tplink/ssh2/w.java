package com.tplink.ssh2;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.FixedRecvByteBufAllocator;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.reactivex.e0;
import io.reactivex.z;
import java.net.InetSocketAddress;

public class w implements c {

    /* renamed from: i  reason: collision with root package name */
    private static final int f57596i = 10000;

    /* renamed from: j  reason: collision with root package name */
    private static final int f57597j = 10240;

    /* renamed from: a  reason: collision with root package name */
    private String f57598a;

    /* renamed from: b  reason: collision with root package name */
    private int f57599b;

    /* renamed from: c  reason: collision with root package name */
    private Bootstrap f57600c;

    /* renamed from: d  reason: collision with root package name */
    private EventLoopGroup f57601d;

    /* renamed from: e  reason: collision with root package name */
    private Channel f57602e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f57603f;

    /* renamed from: g  reason: collision with root package name */
    private c f57604g;

    /* renamed from: h  reason: collision with root package name */
    private y f57605h;

    class a extends ChannelInitializer<SocketChannel> {
        a() {
        }

        /* access modifiers changed from: protected */
        public void initChannel(SocketChannel socketChannel) throws Exception {
            socketChannel.pipeline().addLast(new l()).addLast(new n()).addLast(w.this.p());
        }
    }

    w(String str, int i10, c cVar) {
        this.f57598a = str;
        this.f57599b = i10;
        this.f57604g = cVar;
    }

    private void k() {
        y yVar = this.f57605h;
        if (yVar != null) {
            yVar.e();
            this.f57605h = null;
        }
    }

    private o n() {
        ChannelFuture connect = this.f57600c.connect(new InetSocketAddress(this.f57598a, this.f57599b));
        connect.awaitUninterruptibly();
        Channel channel = connect.channel();
        this.f57602e = channel;
        channel.config().setRecvByteBufAllocator(new FixedRecvByteBufAllocator(10240));
        return new o(0);
    }

    /* access modifiers changed from: private */
    public Bootstrap o() {
        this.f57601d = new NioEventLoopGroup();
        Bootstrap bootstrap = (Bootstrap) ((Bootstrap) ((Bootstrap) ((Bootstrap) ((Bootstrap) new Bootstrap().group(this.f57601d)).channel(NioSocketChannel.class)).option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 10000)).option(ChannelOption.RCVBUF_ALLOCATOR, new FixedRecvByteBufAllocator(10240))).handler(new a());
        this.f57600c = bootstrap;
        return bootstrap;
    }

    /* access modifiers changed from: private */
    public y p() {
        k();
        y yVar = new y(this);
        this.f57605h = yVar;
        return yVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o r() throws Exception {
        EventLoopGroup eventLoopGroup;
        Channel channel = this.f57602e;
        if (channel != null) {
            channel.closeFuture().awaitUninterruptibly(1000);
        }
        if (!(this.f57600c == null || (eventLoopGroup = this.f57601d) == null)) {
            eventLoopGroup.shutdownGracefully();
        }
        return new o(0);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ o s(Throwable th2) throws Exception {
        return new o(8, th2.toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(o oVar) throws Exception {
        this.f57603f = false;
        this.f57602e = null;
        this.f57600c = null;
        k();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o u(Bootstrap bootstrap) throws Exception {
        return n();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o v(o oVar) throws Exception {
        this.f57603f = oVar.a() == 0;
        return oVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o w(byte[] bArr) throws Exception {
        if (!this.f57603f) {
            return new o(4, "ssh2 nio socket is disconnected");
        }
        Channel channel = this.f57602e;
        if (channel == null) {
            return new o(7, "ssh2 nio socket session is null");
        }
        channel.writeAndFlush(bArr);
        return new o(0);
    }

    public void d(byte[] bArr) {
        c cVar = this.f57604g;
        if (cVar != null) {
            cVar.d(bArr);
        }
    }

    public void e(o oVar, EnumSSH2Status enumSSH2Status) {
        c cVar = this.f57604g;
        if (cVar != null) {
            cVar.e(oVar, enumSSH2Status);
        }
    }

    /* access modifiers changed from: package-private */
    public z<o> l() {
        return z.fromCallable(new s(this)).onErrorReturn(new t()).doOnNext(new u(this));
    }

    /* access modifiers changed from: package-private */
    public e0<o> m() {
        return z.fromCallable(new p(this)).map(new q(this)).onErrorReturnItem(new o(5, "nio socket address connect fail")).map(new r(this));
    }

    public boolean q() {
        return this.f57603f;
    }

    /* access modifiers changed from: package-private */
    public e0<o> x(byte[] bArr) {
        return z.just(bArr).map(new v(this));
    }
}
