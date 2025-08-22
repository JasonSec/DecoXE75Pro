package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import io.netty.util.internal.ObjectUtil;
import java.util.List;
import java.util.concurrent.Executor;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSessionContext;

public abstract class DelegatingSslContext extends SslContext {
    private final SslContext ctx;

    protected DelegatingSslContext(SslContext sslContext) {
        this.ctx = (SslContext) ObjectUtil.checkNotNull(sslContext, "ctx");
    }

    public final ApplicationProtocolNegotiator applicationProtocolNegotiator() {
        return this.ctx.applicationProtocolNegotiator();
    }

    public final List<String> cipherSuites() {
        return this.ctx.cipherSuites();
    }

    /* access modifiers changed from: protected */
    public abstract void initEngine(SSLEngine sSLEngine);

    /* access modifiers changed from: protected */
    public void initHandler(SslHandler sslHandler) {
        initEngine(sslHandler.engine());
    }

    public final boolean isClient() {
        return this.ctx.isClient();
    }

    public final SSLEngine newEngine(ByteBufAllocator byteBufAllocator) {
        SSLEngine newEngine = this.ctx.newEngine(byteBufAllocator);
        initEngine(newEngine);
        return newEngine;
    }

    public final SSLEngine newEngine(ByteBufAllocator byteBufAllocator, String str, int i10) {
        SSLEngine newEngine = this.ctx.newEngine(byteBufAllocator, str, i10);
        initEngine(newEngine);
        return newEngine;
    }

    /* access modifiers changed from: protected */
    public final SslHandler newHandler(ByteBufAllocator byteBufAllocator, String str, int i10, boolean z10) {
        SslHandler newHandler = this.ctx.newHandler(byteBufAllocator, str, i10, z10);
        initHandler(newHandler);
        return newHandler;
    }

    /* access modifiers changed from: protected */
    public SslHandler newHandler(ByteBufAllocator byteBufAllocator, String str, int i10, boolean z10, Executor executor) {
        SslHandler newHandler = this.ctx.newHandler(byteBufAllocator, str, i10, z10, executor);
        initHandler(newHandler);
        return newHandler;
    }

    /* access modifiers changed from: protected */
    public final SslHandler newHandler(ByteBufAllocator byteBufAllocator, boolean z10) {
        SslHandler newHandler = this.ctx.newHandler(byteBufAllocator, z10);
        initHandler(newHandler);
        return newHandler;
    }

    /* access modifiers changed from: protected */
    public SslHandler newHandler(ByteBufAllocator byteBufAllocator, boolean z10, Executor executor) {
        SslHandler newHandler = this.ctx.newHandler(byteBufAllocator, z10, executor);
        initHandler(newHandler);
        return newHandler;
    }

    public final long sessionCacheSize() {
        return this.ctx.sessionCacheSize();
    }

    public final SSLSessionContext sessionContext() {
        return this.ctx.sessionContext();
    }

    public final long sessionTimeout() {
        return this.ctx.sessionTimeout();
    }
}
