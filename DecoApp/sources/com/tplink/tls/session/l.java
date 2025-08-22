package com.tplink.tls.session;

import android.net.Network;
import io.netty.channel.ReflectiveChannelFactory;
import io.netty.channel.socket.nio.NioSocketChannel;
import java.io.IOException;
import java.net.Socket;

public final class l extends ReflectiveChannelFactory<NioSocketChannel> {

    /* renamed from: a  reason: collision with root package name */
    private final Network f57782a;

    private static final class b extends NioSocketChannel {
        private b() {
        }

        public Socket a() {
            return javaChannel().socket();
        }
    }

    public l(Network network) {
        super(NioSocketChannel.class);
        this.f57782a = network;
    }

    /* renamed from: a */
    public NioSocketChannel newChannel() {
        if (this.f57782a != null) {
            try {
                b bVar = new b();
                this.f57782a.bindSocket(bVar.a());
                return bVar;
            } catch (IOException unused) {
                g.b(3, "TlaSocketChannel", "TlaSocketChannelFactory getSocketChannel network bind failed");
            }
        }
        return (NioSocketChannel) super.newChannel();
    }
}
