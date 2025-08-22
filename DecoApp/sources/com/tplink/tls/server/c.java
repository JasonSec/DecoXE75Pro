package com.tplink.tls.server;

import com.google.gson.Gson;
import com.tplink.security.spake2p.b;
import com.tplink.security.spake2p.f;
import com.tplink.tls.codec.spake2p.bo.Spake2pBean;
import com.tplink.tls.codec.spake2p.bo.Spake2pRegisterParams;
import com.tplink.tls.codec.spake2p.bo.Spake2pRegisterResult;
import com.tplink.tls.codec.spake2p.bo.Spake2pShareParams;
import com.tplink.tls.codec.spake2p.bo.Spake2pShareResult;
import com.tplink.tls.codec.tslp.bo.TslpAuthRequest;
import com.tplink.tls.codec.tslp.bo.TslpAuthResponse;
import com.tplink.tls.session.e;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.logging.LoggingHandler;
import io.netty.util.internal.logging.InternalLoggerFactory;

public class c extends SimpleChannelInboundHandler<TslpAuthRequest> {

    /* renamed from: f  reason: collision with root package name */
    private static final int f57694f = 10000;

    /* renamed from: a  reason: collision with root package name */
    private final String f57695a;

    /* renamed from: b  reason: collision with root package name */
    private b f57696b;

    /* renamed from: c  reason: collision with root package name */
    private f f57697c;

    /* renamed from: d  reason: collision with root package name */
    private Spake2pRegisterParams f57698d;

    /* renamed from: e  reason: collision with root package name */
    private Spake2pRegisterResult f57699e;

    public c(String str) {
        this.f57695a = str;
    }

    private void c(String str) {
        InternalLoggerFactory.getInstance((Class<?>) LoggingHandler.class).debug(str);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void channelRead0(ChannelHandlerContext channelHandlerContext, TslpAuthRequest tslpAuthRequest) throws Exception {
        c("Server,接收到客户端发来的消息:" + tslpAuthRequest);
        if ("pake_register".equals(tslpAuthRequest.getMethod())) {
            this.f57698d = (Spake2pRegisterParams) e.f57743a.i(tslpAuthRequest.getParams(), Spake2pRegisterParams.class);
            Spake2pRegisterResult spake2pRegisterResult = new Spake2pRegisterResult();
            this.f57699e = spake2pRegisterResult;
            spake2pRegisterResult.setDevRandom(e.a());
            this.f57699e.setDevSalt(e.a());
            this.f57699e.setIterations(10000);
            this.f57699e.setCipherSuites(1);
            this.f57699e.setSessionExpired(0);
            byte[] bytes = Spake2pBean.SPAKE2P_CONTEXT_TAG.getBytes();
            byte[] c10 = org.bouncycastle.util.encoders.c.c(this.f57698d.getUserRandom());
            byte[] c11 = org.bouncycastle.util.encoders.c.c(this.f57699e.getDevRandom());
            byte[] bArr = new byte[(bytes.length + c10.length + c11.length)];
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            int length = bytes.length + 0;
            System.arraycopy(c10, 0, bArr, length, c10.length);
            System.arraycopy(c11, 0, bArr, length + c10.length, c11.length);
            f fVar = new f(new we.b(bArr, this.f57699e.getCipherSuites()), "", "", this.f57695a, org.bouncycastle.util.encoders.c.c(this.f57699e.getDevSalt()), this.f57699e.getIterations());
            this.f57697c = fVar;
            this.f57699e.setDevShare(org.bouncycastle.util.encoders.c.i(fVar.k().l(false)));
            channelHandlerContext.writeAndFlush(new TslpAuthResponse(0, (Object) null, "pakeRegister", tslpAuthRequest.getSequence(), (Object) this.f57699e));
        } else if ("pake_share".equals(tslpAuthRequest.getMethod())) {
            Gson gson = e.f57743a;
            Spake2pShareParams spake2pShareParams = (Spake2pShareParams) gson.i(tslpAuthRequest.getParams(), Spake2pShareParams.class);
            this.f57696b = this.f57697c.i(org.bouncycastle.util.encoders.c.c(spake2pShareParams.getUserShare()));
            TslpAuthResponse tslpAuthResponse = new TslpAuthResponse();
            if (org.bouncycastle.util.encoders.c.i(this.f57696b.a()).equals(spake2pShareParams.getUserConfirm())) {
                Spake2pShareResult spake2pShareResult = new Spake2pShareResult();
                spake2pShareResult.setDevConfirm(org.bouncycastle.util.encoders.c.i(this.f57696b.b()));
                spake2pShareResult.setSessionId("1111111111111");
                spake2pShareResult.setSessionExpired(0);
                spake2pShareResult.setStartSeq(0);
                tslpAuthResponse.setErrorCode(0);
                tslpAuthResponse.setMsg("pakeShare");
                tslpAuthResponse.setResult(gson.G(spake2pShareResult));
            } else {
                InternalLoggerFactory.getInstance((Class<?>) LoggingHandler.class).debug("different confirmP");
                tslpAuthResponse.setErrorCode(-1);
                tslpAuthResponse.setMsg("pakeShare different confirmP");
            }
            channelHandlerContext.writeAndFlush(tslpAuthResponse);
        }
    }

    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.channelActive(channelHandlerContext);
        c("Server,channelActive");
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.channelInactive(channelHandlerContext);
        c("Server,channelInactive");
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) throws Exception {
        super.exceptionCaught(channelHandlerContext, th2);
        c("Server,exceptionCaught " + th2.getMessage());
    }
}
