package com.tplink.tls.ble;

import com.tplink.tls.exception.TlaException;
import com.tplink.tls.session.g;
import com.tplink.tpble.EnumBLEStatus;
import com.tplink.tpble.d;
import com.tplink.tpble.i;
import com.tplink.tpble.k;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.DefaultEventLoop;
import io.netty.channel.EventLoop;
import io.reactivex.z;
import java.net.SocketAddress;
import java.util.concurrent.TimeUnit;

public class b extends AbstractChannel {
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final String f57672e = "com.tplink.tls.ble.b";

    /* renamed from: f  reason: collision with root package name */
    private static final ChannelMetadata f57673f = new ChannelMetadata(false, 16);

    /* renamed from: g  reason: collision with root package name */
    private static final int f57674g = 1000;

    /* renamed from: h  reason: collision with root package name */
    private static final int f57675h = 150;

    /* renamed from: a  reason: collision with root package name */
    private final DefaultChannelConfig f57676a = new DefaultChannelConfig(this);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final k f57677b;

    /* renamed from: c  reason: collision with root package name */
    private io.reactivex.disposables.b f57678c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public d f57679d;

    /* renamed from: com.tplink.tls.ble.b$b  reason: collision with other inner class name */
    private final class C0462b extends AbstractChannel.AbstractUnsafe {

        /* renamed from: com.tplink.tls.ble.b$b$a */
        class a implements com.tplink.tpble.b {
            a() {
            }

            public void a(i iVar, EnumBLEStatus enumBLEStatus) {
                String c10 = b.f57672e;
                g.b(1, c10, "updateBLEStatus " + enumBLEStatus);
                if (enumBLEStatus == EnumBLEStatus.BLE_STATUS_DISCONNECTED) {
                    b.this.f57679d.c();
                    b.this.m();
                }
            }

            public void f(byte[] bArr) {
                g.b(1, b.f57672e, "receiveBLEData");
                b.this.pipeline().fireChannelRead(Unpooled.wrappedBuffer(bArr));
            }
        }

        private C0462b() {
            super();
        }

        /* access modifiers changed from: private */
        public /* synthetic */ io.reactivex.g b(ChannelPromise channelPromise, i iVar) throws Exception {
            if (iVar.a() == 0) {
                g.b(1, b.f57672e, "promise.setSuccess()");
                channelPromise.setSuccess();
                b.this.pipeline().fireChannelActive();
                b.this.pipeline().fireUserEventTriggered(e.f57685b);
            } else {
                b.this.pipeline().fireUserEventTriggered(new e(new TlaException(-2007, iVar.b())));
            }
            return io.reactivex.a.w();
        }

        public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
            if (!channelPromise.isDone() && ensureOpen(channelPromise)) {
                try {
                    g.b(1, b.f57672e, "bleClient connect");
                    b bVar = b.this;
                    d unused = bVar.f57679d = new d(bVar.f57677b, new a());
                    b.this.f57679d.d().flatMapCompletable(new c(this, channelPromise)).J0();
                } catch (Exception e10) {
                    b.this.pipeline().fireUserEventTriggered(new e(new TlaException(-2007, e10.getMessage())));
                }
            }
        }
    }

    protected b(Channel channel, k kVar) {
        super(channel);
        this.f57677b = kVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(Long l10) throws Exception {
        this.f57679d.e();
    }

    /* access modifiers changed from: private */
    public void m() {
        io.reactivex.disposables.b bVar = this.f57678c;
        if (bVar != null) {
            bVar.dispose();
            this.f57678c = null;
        }
        g.b(1, f57672e, "stopIntervalBlePullData");
    }

    public ChannelConfig config() {
        return this.f57676a;
    }

    /* access modifiers changed from: protected */
    public void doBeginRead() throws Exception {
        if (this.f57679d != null) {
            this.f57678c = z.interval(1000, 150, TimeUnit.MILLISECONDS).subscribe(new a(this));
            g.b(1, f57672e, "doBeginRead");
        }
    }

    /* access modifiers changed from: protected */
    public void doBind(SocketAddress socketAddress) throws Exception {
    }

    /* access modifiers changed from: protected */
    public void doClose() throws Exception {
        d dVar = this.f57679d;
        if (dVar != null) {
            dVar.b();
            g.b(1, f57672e, "BleChannel bleClient doClose");
        }
    }

    /* access modifiers changed from: protected */
    public void doDisconnect() throws Exception {
        doClose();
    }

    /* access modifiers changed from: protected */
    public void doWrite(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        Object current = channelOutboundBuffer.current();
        if (this.f57679d != null && current != null) {
            ByteBuf byteBuf = (ByteBuf) current;
            byte[] bArr = new byte[byteBuf.readableBytes()];
            byteBuf.readBytes(bArr);
            this.f57679d.g(bArr).subscribe();
            channelOutboundBuffer.remove();
            g.b(1, f57672e, "doWrite");
        }
    }

    public boolean isActive() {
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean isCompatible(EventLoop eventLoop) {
        return eventLoop instanceof DefaultEventLoop;
    }

    public boolean isOpen() {
        return isActive();
    }

    /* renamed from: k */
    public DefaultEventLoop eventLoop() {
        return (DefaultEventLoop) super.eventLoop();
    }

    /* access modifiers changed from: protected */
    public SocketAddress localAddress0() {
        return null;
    }

    public ChannelMetadata metadata() {
        return f57673f;
    }

    /* access modifiers changed from: protected */
    public AbstractChannel.AbstractUnsafe newUnsafe() {
        return new C0462b();
    }

    /* access modifiers changed from: protected */
    public SocketAddress remoteAddress0() {
        return new BleAddress(this.f57677b.a());
    }
}
