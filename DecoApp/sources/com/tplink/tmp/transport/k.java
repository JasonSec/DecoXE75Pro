package com.tplink.tmp.transport;

import androidx.camera.view.o;
import com.tplink.tmp.business.v2.e;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import io.reactivex.b0;
import io.reactivex.g;
import io.reactivex.i0;
import io.reactivex.k0;
import io.reactivex.z;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public abstract class k {

    /* renamed from: k  reason: collision with root package name */
    private static final String f58023k = "TransportLayer";

    /* renamed from: a  reason: collision with root package name */
    private final String f58024a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f58025b;

    /* renamed from: c  reason: collision with root package name */
    protected final a f58026c;

    /* renamed from: d  reason: collision with root package name */
    private final ByteBuffer f58027d = ByteBuffer.allocate(1048576);

    /* renamed from: e  reason: collision with root package name */
    private final ExecutorService f58028e = Executors.newSingleThreadExecutor();

    /* renamed from: f  reason: collision with root package name */
    private final ExecutorService f58029f = Executors.newSingleThreadExecutor();

    /* renamed from: g  reason: collision with root package name */
    private final Semaphore f58030g = new Semaphore(1);

    /* renamed from: h  reason: collision with root package name */
    private final AtomicReference<EnumTransportStatus> f58031h = new AtomicReference<>(EnumTransportStatus.TRANSPORT_STATUS_IDLE);

    /* renamed from: i  reason: collision with root package name */
    private b f58032i;

    /* renamed from: j  reason: collision with root package name */
    private final List<b0<Boolean>> f58033j = new CopyOnWriteArrayList();

    public interface a {
        io.reactivex.a c(String str, String str2);

        io.reactivex.a i(String str, String str2);
    }

    public interface b {
        void h(k kVar, EnumTransportStatus enumTransportStatus, Throwable th2);
    }

    protected k(a aVar) {
        this.f58024a = aVar.e();
        this.f58026c = aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(b0 b0Var) throws Exception {
        this.f58033j.add(b0Var);
        this.f58030g.acquire();
        this.f58033j.remove(b0Var);
        if (!b0Var.isDisposed() && this.f58031h.get() != EnumTransportStatus.TRANSPORT_STATUS_CONNECTED) {
            b0Var.onNext(Boolean.FALSE);
        }
        if (!b0Var.isDisposed()) {
            b0Var.onComplete();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g F(Boolean bool) throws Exception {
        return this.f58026c.f57979f <= 0 ? w() : w().S0(this.f58026c.f57979f, TimeUnit.MILLISECONDS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(Throwable th2) throws Exception {
        com.tplink.tmp.util.a.b(1, f58023k, "connect reset");
        P();
        r(EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED, th2);
        if (TPGeneralNetworkException.isConnectionFatalException(th2)) {
            for (b0<Boolean> a10 : this.f58033j) {
                a10.a(th2);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H() throws Exception {
        com.tplink.tmp.util.a.b(1, f58023k, "disconnect reset");
        P();
        this.f58028e.shutdown();
        this.f58029f.shutdown();
        this.f58025b = true;
        r(EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED, (Throwable) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() throws Exception {
        r(EnumTransportStatus.TRANSPORT_STATUS_CONNECTED, (Throwable) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(io.reactivex.disposables.b bVar) throws Exception {
        this.f58026c.h();
        r(EnumTransportStatus.TRANSPORT_STATUS_CONNECTING, (Throwable) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(int i10, k0 k0Var) throws Exception {
        while (true) {
            synchronized (this.f58027d) {
                byte[] O = O(i10);
                if (O != null) {
                    k0Var.onSuccess(O);
                    this.f58027d.notifyAll();
                    return;
                }
                this.f58027d.notifyAll();
                this.f58027d.wait();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(Throwable th2) throws Exception {
        com.tplink.tmp.util.a.b(1, f58023k, "write reset");
        P();
        r(EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED, th2);
    }

    private byte[] O(int i10) {
        this.f58027d.flip();
        if (this.f58027d.limit() >= i10) {
            byte[] bArr = new byte[i10];
            this.f58027d.get(bArr);
            this.f58027d.compact();
            return bArr;
        }
        this.f58027d.compact();
        return null;
    }

    /* access modifiers changed from: private */
    /* renamed from: Y */
    public void L(byte[] bArr) throws InterruptedException {
        while (true) {
            synchronized (this.f58027d) {
                if (this.f58027d.remaining() >= bArr.length) {
                    this.f58027d.put(bArr);
                    this.f58027d.notifyAll();
                    return;
                }
                this.f58027d.notifyAll();
                this.f58027d.wait();
            }
        }
    }

    private io.reactivex.a w() {
        return S().M(new h(this)).R(new i(this));
    }

    public String A() {
        return this.f58024a;
    }

    public boolean B() {
        a aVar = this.f58026c;
        return aVar != null && aVar.f();
    }

    public boolean C() {
        a aVar = this.f58026c;
        return aVar == null || aVar.g();
    }

    public boolean D() {
        return this.f58025b;
    }

    public final i0<byte[]> N(int i10) {
        return i0.A(new g(this, i10)).c1(io.reactivex.schedulers.b.b(this.f58029f));
    }

    public abstract void P();

    public void Q(b bVar) {
        this.f58032i = bVar;
    }

    public final void R() {
        if (this.f58031h.get() == EnumTransportStatus.TRANSPORT_STATUS_CONNECTED) {
            W();
        }
    }

    /* access modifiers changed from: protected */
    public abstract io.reactivex.a S();

    /* access modifiers changed from: protected */
    public abstract io.reactivex.a T();

    /* access modifiers changed from: protected */
    public final void U(byte[] bArr) {
        io.reactivex.a.V(new c(this, bArr)).N0(io.reactivex.schedulers.b.b(this.f58028e)).J0();
    }

    /* access modifiers changed from: protected */
    public abstract io.reactivex.a V(byte[] bArr);

    /* access modifiers changed from: protected */
    public abstract void W();

    public final io.reactivex.a X(byte[] bArr) {
        return bArr == null ? io.reactivex.a.w() : V(bArr).O(new b(this));
    }

    /* access modifiers changed from: protected */
    public void r(EnumTransportStatus enumTransportStatus, Throwable th2) {
        EnumTransportStatus enumTransportStatus2 = this.f58031h.get();
        if (enumTransportStatus2 != enumTransportStatus && o.a(this.f58031h, enumTransportStatus2, enumTransportStatus)) {
            com.tplink.tmp.util.a.b(1, f58023k, "changeTransportStatus " + enumTransportStatus);
            b bVar = this.f58032i;
            if (bVar != null) {
                bVar.h(this, enumTransportStatus, th2);
            }
        }
    }

    public final io.reactivex.a s() {
        io.reactivex.a O = z.create(new d(this)).flatMapCompletable(new e(this)).O(new f(this));
        Semaphore semaphore = this.f58030g;
        Objects.requireNonNull(semaphore);
        return O.L(new e(semaphore));
    }

    public final io.reactivex.a t() {
        return T().s0().M(new j(this));
    }

    public String toString() {
        return "TransportLayer{transportType='" + this.f58024a + '\'' + ", transportStatus=" + this.f58031h + '}';
    }

    public int u() {
        a aVar = this.f58026c;
        if (aVar == null) {
            return -1;
        }
        return aVar.b();
    }

    public long v() {
        a aVar = this.f58026c;
        if (aVar != null) {
            long j10 = aVar.f57978e;
            if (j10 <= 0) {
                return 0;
            }
            return j10;
        }
        return 0;
    }

    public abstract a x();

    public a y() {
        return this.f58026c;
    }

    public EnumTransportStatus z() {
        return this.f58031h.get();
    }
}
