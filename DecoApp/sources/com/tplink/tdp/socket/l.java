package com.tplink.tdp.socket;

import android.util.Pair;
import androidx.camera.view.o;
import io.reactivex.b0;
import io.reactivex.e0;
import io.reactivex.h0;
import io.reactivex.schedulers.b;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import io.reactivex.z;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import pe.g;
import pe.k;

public class l {

    /* renamed from: i  reason: collision with root package name */
    private static final String f57656i = "broadcast";

    /* renamed from: j  reason: collision with root package name */
    private static final String f57657j = "unicast";

    /* renamed from: k  reason: collision with root package name */
    private static final int f57658k = 16;

    /* renamed from: l  reason: collision with root package name */
    private static final int f57659l = 8192;

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, g<?>> f57660a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, DatagramChannel> f57661b = new ConcurrentHashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, DatagramChannel> f57662c = new ConcurrentHashMap(2);

    /* renamed from: d  reason: collision with root package name */
    private final AtomicInteger f57663d = new AtomicInteger(0);

    /* renamed from: e  reason: collision with root package name */
    private final AtomicReference<Selector> f57664e = new AtomicReference<>((Object) null);

    /* renamed from: f  reason: collision with root package name */
    private final io.reactivex.disposables.a f57665f = new io.reactivex.disposables.a();

    /* renamed from: g  reason: collision with root package name */
    private final c<a> f57666g = PublishSubject.l();

    /* renamed from: h  reason: collision with root package name */
    private final h0 f57667h = b.b(Executors.newSingleThreadExecutor());

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        final DatagramChannel f57668a;

        /* renamed from: b  reason: collision with root package name */
        final g<?> f57669b;

        /* renamed from: c  reason: collision with root package name */
        final byte[] f57670c;

        public a(DatagramChannel datagramChannel, g<?> gVar, byte[] bArr) {
            this.f57668a = datagramChannel;
            this.f57669b = gVar;
            this.f57670c = bArr;
        }
    }

    private void A(Selector selector, b0<a> b0Var) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(8192);
        while (selector.select() > 0) {
            Iterator<SelectionKey> it2 = selector.selectedKeys().iterator();
            while (it2.hasNext()) {
                SelectionKey next = it2.next();
                if (next.isReadable()) {
                    for (a onNext : w((DatagramChannel) next.channel(), allocate)) {
                        b0Var.onNext(onNext);
                    }
                }
                it2.remove();
            }
        }
        b0Var.onComplete();
    }

    private void E() {
        if (this.f57665f.g() <= 0) {
            io.reactivex.disposables.a aVar = this.f57665f;
            z subscribeOn = z.create(new i(this)).retry(1, new j(InterruptedException.class)).repeatWhen(new k()).subscribeOn(this.f57667h);
            c<a> cVar = this.f57666g;
            Objects.requireNonNull(cVar);
            aVar.b(subscribeOn.subscribe(new b(cVar)));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer m(boolean z10) throws Exception {
        td.a.e("TDP", "DatagramChannel.open");
        int incrementAndGet = this.f57663d.incrementAndGet();
        this.f57661b.put(Integer.valueOf(incrementAndGet), x(z10));
        return Integer.valueOf(incrementAndGet);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 n(k.a aVar, Integer num) throws Exception {
        DatagramChannel datagramChannel = this.f57661b.get(num);
        return (aVar == null || datagramChannel == null) ? z.just(num) : aVar.b(datagramChannel.socket()).o(z.just(num));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(io.reactivex.disposables.b bVar) throws Exception {
        E();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean p(int i10, a aVar) throws Exception {
        return aVar.f57668a == this.f57661b.get(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(int i10, io.reactivex.disposables.b bVar) throws Exception {
        DatagramChannel datagramChannel = this.f57661b.get(Integer.valueOf(i10));
        Selector selector = this.f57664e.get();
        td.a.e("TDP", "receive " + selector);
        if (selector != null && datagramChannel != null && !datagramChannel.isRegistered()) {
            td.a.e("TDP", "receive register " + selector);
            selector.wakeup();
            datagramChannel.register(selector, 1);
            td.a.e("TDP", "receive register 1111111" + selector);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(b0 b0Var) throws Exception {
        if (this.f57664e.get() == null) {
            Selector open = Selector.open();
            if (!o.a(this.f57664e, (Object) null, open)) {
                open.close();
            }
        }
        Selector selector = this.f57664e.get();
        if (selector != null) {
            A(selector, b0Var);
        } else {
            b0Var.onComplete();
        }
    }

    private List<a> w(DatagramChannel datagramChannel, ByteBuffer byteBuffer) throws IOException {
        SocketAddress receive = datagramChannel.receive(byteBuffer);
        ArrayList arrayList = new ArrayList();
        if (receive instanceof InetSocketAddress) {
            byte[] array = byteBuffer.array();
            byteBuffer.flip();
            int i10 = 0;
            while (i10 < array.length) {
                if (byteBuffer.remaining() < 16) {
                    byteBuffer.compact();
                    return arrayList;
                }
                com.tplink.tdp.packet.b bVar = new com.tplink.tdp.packet.b(byteBuffer);
                if (!bVar.x(array, i10)) {
                    byteBuffer.clear();
                    return arrayList;
                }
                int i11 = i10 + 16;
                byte j10 = bVar.j();
                if (j10 == 0 || j10 == 1) {
                    byte[] bArr = new byte[bVar.h()];
                    byteBuffer.get(bArr);
                    Map<String, g<?>> map = this.f57660a;
                    g gVar = map.get(String.valueOf(bVar.k()) + bVar.l());
                    if (gVar != null) {
                        arrayList.add(new a(datagramChannel, gVar, bArr));
                    }
                }
                i10 = i11 + bVar.h();
            }
            byteBuffer.compact();
        }
        return arrayList;
    }

    private DatagramChannel x(boolean z10) {
        String str = z10 ? f57656i : "unicast";
        DatagramChannel datagramChannel = this.f57662c.get(str);
        if (datagramChannel != null && datagramChannel.isOpen()) {
            return datagramChannel;
        }
        y(z10);
        try {
            datagramChannel = DatagramChannel.open();
            datagramChannel.socket().setReuseAddress(true);
            datagramChannel.socket().setSoTimeout(8000);
            datagramChannel.configureBlocking(false);
            datagramChannel.socket().setBroadcast(z10);
            this.f57662c.put(str, datagramChannel);
            return datagramChannel;
        } catch (IOException unused) {
            return datagramChannel;
        }
    }

    public void B() {
        this.f57660a.clear();
        this.f57665f.e();
        for (Integer intValue : this.f57661b.keySet()) {
            j(intValue.intValue());
        }
        this.f57661b.clear();
        try {
            Selector selector = this.f57664e.get();
            if (selector != null && selector.isOpen()) {
                selector.close();
                o.a(this.f57664e, selector, (Object) null);
            }
        } catch (IOException e10) {
            td.a.h("TDP", e10, "resetChannelAndSelector", new Object[0]);
        }
    }

    public void C(int i10, g<?> gVar) throws IOException {
        DatagramChannel datagramChannel = this.f57661b.get(Integer.valueOf(i10));
        if (datagramChannel != null && gVar != null) {
            Pair<String, byte[]> b10 = gVar.b(datagramChannel.socket().getBroadcast());
            this.f57660a.put((String) b10.first, gVar);
            datagramChannel.send(ByteBuffer.wrap((byte[]) b10.second), gVar.c());
        }
    }

    public void D() {
        td.a.e("TDP", "shutdown");
        this.f57660a.clear();
        this.f57665f.e();
        if (!this.f57666g.g() && !this.f57666g.i()) {
            this.f57666g.onComplete();
        }
        for (Integer intValue : this.f57661b.keySet()) {
            j(intValue.intValue());
        }
        this.f57661b.clear();
        try {
            Selector selector = this.f57664e.get();
            if (selector != null && selector.isOpen()) {
                selector.close();
                o.a(this.f57664e, selector, (Object) null);
            }
        } catch (IOException e10) {
            td.a.h("TDP", e10, "shutdown", new Object[0]);
        }
        this.f57667h.shutdown();
    }

    public void j(int i10) {
        td.a.e("TDP", "mDatagramChannel.close");
        DatagramChannel k10 = k(i10);
        if (k10 != null) {
            try {
                if (k10.isOpen()) {
                    k10.close();
                    y(k10.socket().getBroadcast());
                }
            } catch (IOException e10) {
                td.a.h("TDP", e10, "closeTDPDataChannel", new Object[0]);
            }
        }
    }

    public DatagramChannel k(int i10) {
        return this.f57661b.remove(Integer.valueOf(i10));
    }

    public z<Pair<g<?>, byte[]>> u() {
        return this.f57666g.map(new e());
    }

    public z<Integer> v(boolean z10, k.a aVar) {
        return z.fromCallable(new a(this, z10)).flatMap(new c(this, aVar)).doOnSubscribe(new d(this));
    }

    public void y(boolean z10) {
        try {
            DatagramChannel remove = this.f57662c.remove(z10 ? f57656i : "unicast");
            if (remove != null && remove.isOpen()) {
                remove.close();
            }
        } catch (IOException unused) {
        }
    }

    public z<Pair<g<?>, byte[]>> z(int i10) {
        return this.f57666g.filter(new f(this, i10)).map(new g()).doOnSubscribe(new h(this, i10)).subscribeOn(b.d());
    }
}
