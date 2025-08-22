package io.netty.handler.ssl.ocsp;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.ssl.SslHandler;
import io.netty.handler.ssl.SslHandshakeCompletionEvent;
import io.netty.handler.ssl.ocsp.OcspResponse;
import io.netty.resolver.dns.DnsNameResolver;
import io.netty.resolver.dns.DnsNameResolverBuilder;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.ObjectUtil;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Date;
import org.bouncycastle.cert.ocsp.OCSPException;
import org.bouncycastle.cert.ocsp.a;
import org.bouncycastle.cert.ocsp.m;
import org.bouncycastle.cert.ocsp.n;

public class OcspServerCertificateValidator extends ChannelInboundHandlerAdapter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final AttributeKey<Boolean> OCSP_PIPELINE_ATTRIBUTE = AttributeKey.newInstance("io.netty.handler.ssl.ocsp.pipeline");
    /* access modifiers changed from: private */
    public final boolean closeAndThrowIfNotValid;
    private final DnsNameResolver dnsNameResolver;
    private final IoTransport ioTransport;
    private final boolean validateNonce;

    public OcspServerCertificateValidator() {
        this(false);
    }

    public OcspServerCertificateValidator(boolean z10) {
        this(z10, IoTransport.DEFAULT);
    }

    public OcspServerCertificateValidator(boolean z10, IoTransport ioTransport2) {
        this(z10, ioTransport2, createDefaultResolver(ioTransport2));
    }

    public OcspServerCertificateValidator(boolean z10, IoTransport ioTransport2, DnsNameResolver dnsNameResolver2) {
        this(true, z10, ioTransport2, dnsNameResolver2);
    }

    public OcspServerCertificateValidator(boolean z10, boolean z11, IoTransport ioTransport2, DnsNameResolver dnsNameResolver2) {
        this.closeAndThrowIfNotValid = z10;
        this.validateNonce = z11;
        this.ioTransport = (IoTransport) ObjectUtil.checkNotNull(ioTransport2, "IoTransport");
        this.dnsNameResolver = (DnsNameResolver) ObjectUtil.checkNotNull(dnsNameResolver2, "DnsNameResolver");
    }

    protected static DnsNameResolver createDefaultResolver(IoTransport ioTransport2) {
        return new DnsNameResolverBuilder().eventLoop(ioTransport2.eventLoop()).channelFactory(ioTransport2.datagramChannel()).socketChannelFactory(ioTransport2.socketChannel()).build();
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) {
        channelHandlerContext.channel().close();
    }

    public void userEventTriggered(final ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        channelHandlerContext.fireUserEventTriggered(obj);
        if (obj instanceof SslHandshakeCompletionEvent) {
            if (((SslHandshakeCompletionEvent) obj).isSuccess()) {
                Certificate[] peerCertificates = ((SslHandler) channelHandlerContext.pipeline().get(SslHandler.class)).engine().getSession().getPeerCertificates();
                OcspClient.query((X509Certificate) peerCertificates[0], (X509Certificate) peerCertificates[1], this.validateNonce, this.ioTransport, this.dnsNameResolver).addListener(new GenericFutureListener<Future<a>>() {
                    public void operationComplete(Future<a> future) throws Exception {
                        if (future.isSuccess()) {
                            n nVar = future.get().h()[0];
                            Date date = new Date();
                            if (!date.after(nVar.h()) || !date.before(nVar.f())) {
                                channelHandlerContext.fireExceptionCaught(new IllegalStateException("OCSP Response is out-of-date"));
                            }
                            OcspResponse.Status status = nVar.b() == null ? OcspResponse.Status.VALID : nVar.b() instanceof m ? OcspResponse.Status.REVOKED : OcspResponse.Status.UNKNOWN;
                            channelHandlerContext.fireUserEventTriggered(new OcspValidationEvent(new OcspResponse(status, nVar.h(), nVar.f())));
                            if (status != OcspResponse.Status.VALID && OcspServerCertificateValidator.this.closeAndThrowIfNotValid) {
                                channelHandlerContext.channel().close();
                                ChannelHandlerContext channelHandlerContext = channelHandlerContext;
                                channelHandlerContext.fireExceptionCaught(new OCSPException("Certificate not valid. Status: " + status));
                                return;
                            }
                            return;
                        }
                        channelHandlerContext.fireExceptionCaught(future.cause());
                    }
                });
            }
            channelHandlerContext.pipeline().remove((ChannelHandler) this);
        }
    }
}
