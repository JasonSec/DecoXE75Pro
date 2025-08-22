package com.tplink.ssh2;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.reactivex.disposables.a;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;

public class y extends SimpleChannelInboundHandler<byte[]> {

    /* renamed from: c  reason: collision with root package name */
    private static final long f57608c = 50;

    /* renamed from: a  reason: collision with root package name */
    private c f57609a;

    /* renamed from: b  reason: collision with root package name */
    private a f57610b;

    y(c cVar) {
        this.f57609a = cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(Long l10) throws Exception {
        this.f57609a.e(new o(10), EnumSSH2Status.SSH2_STATUS_DISCONNECTED);
    }

    /* access modifiers changed from: protected */
    /* renamed from: c */
    public void channelRead0(ChannelHandlerContext channelHandlerContext, byte[] bArr) throws Exception {
        c cVar = this.f57609a;
        if (cVar != null) {
            cVar.d(bArr);
        }
    }

    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.fireChannelActive();
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.f57609a != null) {
            if (this.f57610b == null) {
                this.f57610b = new a();
            }
            this.f57610b.b(z.timer(50, TimeUnit.MILLISECONDS).subscribeOn(b.d()).subscribe(new x(this)));
        }
        channelHandlerContext.fireChannelInactive();
    }

    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.fireChannelReadComplete();
    }

    public void e() {
        a aVar = this.f57610b;
        if (aVar != null) {
            aVar.e();
        }
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) throws Exception {
        channelHandlerContext.fireExceptionCaught(th2);
        if (this.f57609a != null) {
            o oVar = new o(9);
            if (th2 != null) {
                oVar.c(th2.getMessage());
            }
            this.f57609a.e(oVar, EnumSSH2Status.SSH2_STATUS_DISCONNECTED);
        }
        channelHandlerContext.channel().close();
    }
}
