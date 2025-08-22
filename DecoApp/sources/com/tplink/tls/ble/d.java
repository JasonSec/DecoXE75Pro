package com.tplink.tls.ble;

import com.tplink.tpble.k;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFactory;
import te.a;

public class d implements ChannelFactory<b> {

    /* renamed from: a  reason: collision with root package name */
    private final k f57684a;

    public d(com.tplink.tls.session.d dVar) {
        this.f57684a = a(dVar);
    }

    private k a(com.tplink.tls.session.d dVar) {
        a b10 = dVar.b();
        return new k(b10.a(), b10.d(), b10.c(), b10.e(), b10.b());
    }

    /* renamed from: b */
    public b newChannel() {
        return new b((Channel) null, this.f57684a);
    }
}
