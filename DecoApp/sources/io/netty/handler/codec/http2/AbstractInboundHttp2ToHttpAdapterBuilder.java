package io.netty.handler.codec.http2;

import io.netty.handler.codec.http2.AbstractInboundHttp2ToHttpAdapterBuilder;
import io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter;
import io.netty.util.internal.ObjectUtil;

public abstract class AbstractInboundHttp2ToHttpAdapterBuilder<T extends InboundHttp2ToHttpAdapter, B extends AbstractInboundHttp2ToHttpAdapterBuilder<T, B>> {
    private final Http2Connection connection;
    private int maxContentLength;
    private boolean propagateSettings;
    private boolean validateHttpHeaders;

    protected AbstractInboundHttp2ToHttpAdapterBuilder(Http2Connection http2Connection) {
        this.connection = (Http2Connection) ObjectUtil.checkNotNull(http2Connection, "connection");
    }

    /* access modifiers changed from: protected */
    public T build() {
        try {
            T build = build(connection(), maxContentLength(), isValidateHttpHeaders(), isPropagateSettings());
            this.connection.addListener(build);
            return build;
        } catch (Throwable th2) {
            throw new IllegalStateException("failed to create a new InboundHttp2ToHttpAdapter", th2);
        }
    }

    /* access modifiers changed from: protected */
    public abstract T build(Http2Connection http2Connection, int i10, boolean z10, boolean z11) throws Exception;

    /* access modifiers changed from: protected */
    public Http2Connection connection() {
        return this.connection;
    }

    /* access modifiers changed from: protected */
    public boolean isPropagateSettings() {
        return this.propagateSettings;
    }

    /* access modifiers changed from: protected */
    public boolean isValidateHttpHeaders() {
        return this.validateHttpHeaders;
    }

    /* access modifiers changed from: protected */
    public int maxContentLength() {
        return this.maxContentLength;
    }

    /* access modifiers changed from: protected */
    public B maxContentLength(int i10) {
        this.maxContentLength = i10;
        return self();
    }

    /* access modifiers changed from: protected */
    public B propagateSettings(boolean z10) {
        this.propagateSettings = z10;
        return self();
    }

    /* access modifiers changed from: protected */
    public final B self() {
        return this;
    }

    /* access modifiers changed from: protected */
    public B validateHttpHeaders(boolean z10) {
        this.validateHttpHeaders = z10;
        return self();
    }
}
