package com.tplink.tls.session;

import com.tplink.tls.ble.e;
import com.tplink.tls.codec.tslp.bo.TslpAuthRequest;
import com.tplink.tls.codec.tslp.bo.TslpAuthResponse;
import com.tplink.tls.codec.tslp.bo.TslpBusinessResponse;
import com.tplink.tls.codec.tslp.bo.TslpResponse;
import com.tplink.tls.exception.TlaException;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.ssl.SslHandshakeCompletionEvent;

public class a extends SimpleChannelInboundHandler<TslpResponse> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f57700b = "TlaChannelHandler";

    /* renamed from: a  reason: collision with root package name */
    private final i f57701a;

    public a(i iVar) {
        this.f57701a = iVar;
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void channelRead0(ChannelHandlerContext channelHandlerContext, TslpResponse tslpResponse) throws Exception {
        if (tslpResponse instanceof TslpAuthResponse) {
            TslpAuthRequest d10 = this.f57701a.d((TslpAuthResponse) tslpResponse);
            if (d10 != null) {
                channelHandlerContext.writeAndFlush(d10);
            } else {
                this.f57701a.c((TlaException) null);
            }
        } else if (tslpResponse instanceof TslpBusinessResponse) {
            this.f57701a.b((TslpBusinessResponse) tslpResponse);
        } else {
            g.b(1, f57700b, "Unsupported type tslp msg");
        }
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.channelInactive(channelHandlerContext);
        g.b(1, f57700b, "TlaChannelHandler channelInactive");
        this.f57701a.c(new TlaException(-2001));
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) throws Exception {
        super.exceptionCaught(channelHandlerContext, th2);
        g.b(3, f57700b, "TlaChannelHandler exceptionCaught " + th2);
        this.f57701a.c(th2 instanceof TlaException ? (TlaException) th2 : new TlaException(-2002, th2));
        this.f57701a.clear();
        channelHandlerContext.close();
    }

    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        i iVar;
        TlaException tlaException;
        super.userEventTriggered(channelHandlerContext, obj);
        if (obj instanceof SslHandshakeCompletionEvent) {
            SslHandshakeCompletionEvent sslHandshakeCompletionEvent = (SslHandshakeCompletionEvent) obj;
            if (!sslHandshakeCompletionEvent.isSuccess()) {
                iVar = this.f57701a;
                tlaException = new TlaException(-2003, sslHandshakeCompletionEvent.cause());
                iVar.c(tlaException);
                return;
            }
        } else if (obj instanceof e) {
            e eVar = (e) obj;
            if (!eVar.b()) {
                iVar = this.f57701a;
                tlaException = new TlaException(-2007, eVar.a());
                iVar.c(tlaException);
                return;
            }
        } else {
            return;
        }
        channelHandlerContext.writeAndFlush(this.f57701a.d((TslpAuthResponse) null));
    }
}
