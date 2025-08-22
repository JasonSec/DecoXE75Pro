package io.netty.handler.ssl.ocsp;

import com.tplink.tpm5.component.more.wan.b;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoop;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.resolver.dns.DnsNameResolver;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.InetAddress;
import java.net.URL;
import java.security.SecureRandom;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import mj.a;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.ocsp.e;
import org.bouncycastle.asn1.x509.h;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import org.bouncycastle.cert.ocsp.OCSPException;
import org.bouncycastle.cert.ocsp.c;
import org.bouncycastle.cert.ocsp.f;
import org.bouncycastle.cert.ocsp.g;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.jcajce.d;

final class OcspClient {
    /* access modifiers changed from: private */
    public static final int OCSP_RESPONSE_MAX_SIZE;
    /* access modifiers changed from: private */
    public static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final InternalLogger logger;

    static final class Initializer extends ChannelInitializer<SocketChannel> {
        private final Promise<g> responsePromise;

        Initializer(Promise<g> promise) {
            this.responsePromise = (Promise) ObjectUtil.checkNotNull(promise, "ResponsePromise");
        }

        /* access modifiers changed from: protected */
        public void initChannel(SocketChannel socketChannel) {
            ChannelPipeline pipeline = socketChannel.pipeline();
            pipeline.addLast(new HttpClientCodec());
            pipeline.addLast(new HttpObjectAggregator(OcspClient.OCSP_RESPONSE_MAX_SIZE));
            pipeline.addLast(new OcspHttpHandler(this.responsePromise));
        }
    }

    static {
        InternalLogger instance = InternalLoggerFactory.getInstance((Class<?>) OcspClient.class);
        logger = instance;
        int i10 = SystemPropertyUtil.getInt("io.netty.ocsp.responseSize", a.f87194c);
        OCSP_RESPONSE_MAX_SIZE = i10;
        instance.debug("-Dio.netty.ocsp.responseSize: {} bytes", (Object) Integer.valueOf(i10));
    }

    private OcspClient() {
    }

    /* access modifiers changed from: private */
    public static String parseOcspUrlFromCertificate(X509Certificate x509Certificate) {
        try {
            for (org.bouncycastle.asn1.x509.a aVar : h.K(new JcaX509CertificateHolder(x509Certificate).getExtensions()).L()) {
                if (aVar.K().T(z1.f97700w8)) {
                    return aVar.J().Q().o().toString();
                }
            }
            throw new NullPointerException("Unable to find OCSP responder URL in Certificate");
        } catch (CertificateEncodingException e10) {
            throw new IllegalArgumentException("Error while parsing X509Certificate into JcaX509CertificateHolder", e10);
        }
    }

    /* access modifiers changed from: private */
    public static Promise<g> query(EventLoop eventLoop, ByteBuf byteBuf, String str, int i10, String str2, IoTransport ioTransport, DnsNameResolver dnsNameResolver) {
        Promise<g> newPromise = eventLoop.newPromise();
        try {
            ChannelOption<Boolean> channelOption = ChannelOption.TCP_NODELAY;
            Boolean bool = Boolean.TRUE;
            final Bootstrap bootstrap = (Bootstrap) ((Bootstrap) ((Bootstrap) ((Bootstrap) ((Bootstrap) new Bootstrap().group(ioTransport.eventLoop())).option(channelOption, bool)).channelFactory(ioTransport.socketChannel())).attr(OcspServerCertificateValidator.OCSP_PIPELINE_ATTRIBUTE, bool)).handler(new Initializer(newPromise));
            final int i11 = i10;
            final String str3 = str2;
            final ByteBuf byteBuf2 = byteBuf;
            final String str4 = str;
            final Promise<g> promise = newPromise;
            dnsNameResolver.resolve(str).addListener(new io.netty.util.concurrent.a<InetAddress>() {
                public void operationComplete(Future<InetAddress> future) throws Exception {
                    if (future.isSuccess()) {
                        final ChannelFuture connect = bootstrap.connect(future.get(), i11);
                        connect.addListener(new ChannelFutureListener() {
                            public void operationComplete(ChannelFuture channelFuture) {
                                if (channelFuture.isSuccess()) {
                                    HttpVersion httpVersion = HttpVersion.HTTP_1_1;
                                    HttpMethod httpMethod = HttpMethod.POST;
                                    AnonymousClass2 r22 = AnonymousClass2.this;
                                    DefaultFullHttpRequest defaultFullHttpRequest = new DefaultFullHttpRequest(httpVersion, httpMethod, str3, byteBuf2);
                                    defaultFullHttpRequest.headers().add((CharSequence) HttpHeaderNames.HOST, (Object) str4);
                                    defaultFullHttpRequest.headers().add((CharSequence) HttpHeaderNames.USER_AGENT, (Object) "Netty OCSP Client");
                                    defaultFullHttpRequest.headers().add((CharSequence) HttpHeaderNames.CONTENT_TYPE, (Object) OcspHttpHandler.OCSP_REQUEST_TYPE);
                                    defaultFullHttpRequest.headers().add((CharSequence) HttpHeaderNames.ACCEPT_ENCODING, (Object) OcspHttpHandler.OCSP_RESPONSE_TYPE);
                                    defaultFullHttpRequest.headers().add((CharSequence) HttpHeaderNames.CONTENT_LENGTH, (Object) Integer.valueOf(byteBuf2.readableBytes()));
                                    connect.channel().writeAndFlush(defaultFullHttpRequest);
                                    return;
                                }
                                promise.tryFailure(new IllegalStateException("Connection to OCSP Responder Failed", channelFuture.cause()));
                            }
                        });
                        return;
                    }
                    promise.tryFailure(future.cause());
                }
            });
        } catch (Exception e10) {
            newPromise.tryFailure(e10);
        }
        return newPromise;
    }

    static Promise<org.bouncycastle.cert.ocsp.a> query(X509Certificate x509Certificate, X509Certificate x509Certificate2, boolean z10, IoTransport ioTransport, DnsNameResolver dnsNameResolver) {
        EventLoop eventLoop = ioTransport.eventLoop();
        Promise<org.bouncycastle.cert.ocsp.a> newPromise = eventLoop.newPromise();
        final X509Certificate x509Certificate3 = x509Certificate2;
        final X509Certificate x509Certificate4 = x509Certificate;
        final EventLoop eventLoop2 = eventLoop;
        final IoTransport ioTransport2 = ioTransport;
        final DnsNameResolver dnsNameResolver2 = dnsNameResolver;
        final Promise<org.bouncycastle.cert.ocsp.a> promise = newPromise;
        final boolean z11 = z10;
        eventLoop.execute(new Runnable() {
            public void run() {
                try {
                    c cVar = new c(new d().b().a(c.f97978b), new JcaX509CertificateHolder(x509Certificate3), x509Certificate4.getSerialNumber());
                    f fVar = new f();
                    fVar.a(cVar);
                    byte[] bArr = new byte[16];
                    OcspClient.SECURE_RANDOM.nextBytes(bArr);
                    final f2 f2Var = new f2(bArr);
                    fVar.f(new z(new y(e.f96641c, false, (org.bouncycastle.asn1.z) f2Var)));
                    URL url = new URL(OcspClient.parseOcspUrlFromCertificate(x509Certificate4));
                    int port = url.getPort();
                    if (port == -1) {
                        port = url.getDefaultPort();
                    }
                    int i10 = port;
                    String path = url.getPath();
                    if (path.isEmpty()) {
                        path = b.K;
                    } else if (url.getQuery() != null) {
                        path = path + '?' + url.getQuery();
                    }
                    OcspClient.query(eventLoop2, Unpooled.wrappedBuffer(fVar.c().c()), url.getHost(), i10, path, ioTransport2, dnsNameResolver2).addListener(new GenericFutureListener<Future<g>>() {
                        public void operationComplete(Future<g> future) throws Exception {
                            if (future.isSuccess()) {
                                AnonymousClass1 r02 = AnonymousClass1.this;
                                OcspClient.validateResponse(promise, (org.bouncycastle.cert.ocsp.a) future.get().b(), f2Var, x509Certificate3, z11);
                                return;
                            }
                            promise.tryFailure(future.cause());
                        }
                    });
                } catch (Exception e10) {
                    promise.tryFailure(e10);
                }
            }
        });
        return newPromise;
    }

    private static void validateNonce(org.bouncycastle.cert.ocsp.a aVar, f2 f2Var) throws OCSPException {
        y c10 = aVar.c(e.f96641c);
        if (c10 == null) {
            throw new IllegalArgumentException("Nonce is not present");
        } else if (!((f2) c10.Q()).T(f2Var)) {
            throw new OCSPException("Nonce does not match");
        }
    }

    /* access modifiers changed from: private */
    public static void validateResponse(Promise<org.bouncycastle.cert.ocsp.a> promise, org.bouncycastle.cert.ocsp.a aVar, f2 f2Var, X509Certificate x509Certificate, boolean z10) {
        try {
            int length = aVar.h().length;
            if (length == 1) {
                if (z10) {
                    validateNonce(aVar, f2Var);
                }
                validateSignature(aVar, x509Certificate);
                promise.trySuccess(aVar);
                return;
            }
            throw new IllegalArgumentException("Expected number of responses was 1 but got: " + length);
        } catch (Exception e10) {
            promise.tryFailure(e10);
        }
    }

    private static void validateSignature(org.bouncycastle.cert.ocsp.a aVar, X509Certificate x509Certificate) throws OCSPException {
        try {
            if (!aVar.o(new org.bouncycastle.operator.jcajce.c().f(x509Certificate))) {
                throw new OCSPException("OCSP signature is not valid");
            }
        } catch (OperatorCreationException e10) {
            throw new OCSPException("Error validating OCSP-Signature", e10);
        }
    }
}
