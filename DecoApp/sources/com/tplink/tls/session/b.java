package com.tplink.tls.session;

import com.tplink.tls.codec.tslp.a;
import com.tplink.tls.codec.tslp.c;
import com.tplink.tls.codec.tslp.d;
import com.tplink.tls.session.k;
import io.netty.channel.AbstractChannel;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.TrustManager;

public class b extends ChannelInitializer<AbstractChannel> {

    /* renamed from: a  reason: collision with root package name */
    private final d f57702a;

    /* renamed from: b  reason: collision with root package name */
    private final i f57703b;

    public b(d dVar, k.a aVar) {
        if (dVar != null) {
            this.f57702a = dVar;
            k d10 = dVar.d();
            if (d10 != null) {
                d10.e(aVar);
            }
            k g10 = dVar.g();
            if (g10 != null) {
                g10.e(aVar);
            }
            this.f57703b = new j(a(dVar));
            return;
        }
        throw new IllegalArgumentException("The TlaClientConfig config must be non-null");
    }

    private List<k> a(d dVar) {
        ArrayList arrayList = new ArrayList();
        List<String> a10 = dVar.a();
        if (dVar.a() != null && !dVar.a().isEmpty()) {
            for (String g10 : a10) {
                k g11 = g(g10, dVar);
                if (g11 != null) {
                    arrayList.add(g11);
                }
            }
        }
        return arrayList;
    }

    private k g(String str, d dVar) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return d.f57710j.equals(str) ? dVar.d() : dVar.g();
    }

    public i c() {
        return this.f57703b;
    }

    public d e() {
        return this.f57702a;
    }

    /* access modifiers changed from: protected */
    /* renamed from: h */
    public void initChannel(AbstractChannel abstractChannel) throws Exception {
        ChannelPipeline pipeline = abstractChannel.pipeline();
        pipeline.addLast(new f());
        if (abstractChannel instanceof NioSocketChannel) {
            SslContextBuilder forClient = SslContextBuilder.forClient();
            if (this.f57702a.h() == null) {
                forClient.trustManager(InsecureTrustManagerFactory.INSTANCE);
            } else {
                forClient.trustManager((TrustManager) new m(this.f57702a.h(), this.f57702a.i()));
            }
            pipeline.addLast(forClient.build().newHandler(abstractChannel.alloc()));
        }
        pipeline.addLast(new a());
        pipeline.addLast(new c());
        pipeline.addLast(new com.tplink.tls.codec.tslp.b());
        pipeline.addLast(new d());
        pipeline.addLast(new a(this.f57703b));
    }
}
