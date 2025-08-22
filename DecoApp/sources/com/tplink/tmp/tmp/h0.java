package com.tplink.tmp.tmp;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.tmp.business.v2.e;
import io.reactivex.annotations.NonNull;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.i0;
import io.reactivex.j;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import io.reactivex.z;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.CRC32;
import kotlin.z0;
import org.reactivestreams.o;

public abstract class h0 {

    /* renamed from: o  reason: collision with root package name */
    private static final String f57937o = "TMPLayer";

    /* renamed from: a  reason: collision with root package name */
    private final byte f57938a;

    /* renamed from: b  reason: collision with root package name */
    private final byte f57939b;

    /* renamed from: c  reason: collision with root package name */
    private final b f57940c;

    /* renamed from: d  reason: collision with root package name */
    private final AtomicInteger f57941d = new AtomicInteger(1);

    /* renamed from: e  reason: collision with root package name */
    private final AtomicInteger f57942e = new AtomicInteger(0);

    /* renamed from: f  reason: collision with root package name */
    private final io.reactivex.disposables.a f57943f = new io.reactivex.disposables.a();

    /* renamed from: g  reason: collision with root package name */
    private boolean f57944g = false;

    /* renamed from: h  reason: collision with root package name */
    private EnumTMPLayerStatus f57945h = EnumTMPLayerStatus.TMP_LAYER_STATUS_IDLE;

    /* renamed from: i  reason: collision with root package name */
    private final Semaphore f57946i = new Semaphore(1);

    /* renamed from: j  reason: collision with root package name */
    private a f57947j;

    /* renamed from: k  reason: collision with root package name */
    private c<af.c> f57948k = PublishSubject.l().j();

    /* renamed from: l  reason: collision with root package name */
    private final ExecutorService f57949l = Executors.newSingleThreadExecutor();

    /* renamed from: m  reason: collision with root package name */
    private final ExecutorService f57950m = Executors.newFixedThreadPool(4);

    /* renamed from: n  reason: collision with root package name */
    private io.reactivex.disposables.b f57951n = null;

    public interface a {
        void c(Throwable th2);
    }

    public interface b {
        boolean a();

        long b();

        void close();

        int d();

        void e(h0 h0Var);

        void f();

        i0<byte[]> g(int i10);

        void reset();

        io.reactivex.a write(byte[] bArr);
    }

    protected h0(byte b10, byte b11, @NonNull b bVar) {
        this.f57938a = b10;
        this.f57939b = b11;
        this.f57940c = bVar;
        bVar.e(this);
    }

    private io.reactivex.a A0(byte b10) {
        z flatMap = z.fromCallable(new u(this, b10)).flatMap(new v(this));
        b bVar = this.f57940c;
        Objects.requireNonNull(bVar);
        return flatMap.flatMapCompletable(new x(bVar));
    }

    /* access modifiers changed from: private */
    public z<af.c> E0(af.c cVar) {
        return t0(cVar).flatMapCompletable(new s(this, cVar)).O(new t(this)).o(G(cVar));
    }

    private z<af.c> G(af.c cVar) {
        return cVar.d() ? z.empty() : z.fromCallable(new o(cVar)).flatMap(new p(this, cVar));
    }

    private void H(EnumTMPLayerStatus enumTMPLayerStatus) {
        if (this.f57945h != enumTMPLayerStatus) {
            this.f57945h = enumTMPLayerStatus;
            com.tplink.tmp.util.a.b(1, f57937o, "changeTmpStatus " + enumTMPLayerStatus);
        }
    }

    private int I0(byte b10) {
        if (b10 != 0) {
            return b10 != 2 ? b10 != 3 ? b10 != 4 ? b10 != 5 ? TMPLayerException.ERR_TMP_GENERAL_CONFIG_FAILED : TMPLayerException.ERR_TMP_GENERAL_CONFIG_CHECKSUM : TMPLayerException.ERR_TMP_GENERAL_CONFIG_SN : TMPLayerException.ERR_TMP_GENERAL_CONFIG_PAYLOAD_LEN : TMPLayerException.ERR_TMP_GENERAL_CONFIG_VERSION;
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public void J() {
        if (this.f57942e.decrementAndGet() <= 0) {
            this.f57940c.f();
            if (this.f57940c.d() > 0 && this.f57945h == EnumTMPLayerStatus.TMP_LAYER_STATUS_CONNECTED) {
                w0(this.f57940c.d());
            }
        }
    }

    /* access modifiers changed from: private */
    public boolean K0(af.c cVar) throws TMPLayerException {
        int i10 = 0;
        if (com.tplink.tmp.util.a.a(0)) {
            com.tplink.tmp.util.a.b(0, f57937o, "ReceivedTmpPacket：" + Arrays.toString(cVar.e()));
        }
        if (L0(cVar)) {
            af.a b10 = cVar.b();
            if (b10 instanceof af.b) {
                i10 = I0(((af.b) b10).k());
            }
            if (i10 == 0) {
                return true;
            }
            throw new TMPLayerException(i10);
        }
        throw new TMPLayerException(-2004);
    }

    private z<af.c> L(af.c cVar) {
        return this.f57948k.filter(new q(this, cVar)).takeUntil(new r(this));
    }

    private int M() {
        return this.f57941d.getAndIncrement();
    }

    private void N() {
        this.f57942e.incrementAndGet();
        if (this.f57943f.g() > 0 && !this.f57940c.a()) {
            this.f57943f.e();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g O(af.c cVar) throws Exception {
        TMPLayerException tMPLayerException;
        if (cVar.b().a() == 2 && cVar.b().b() == this.f57938a && cVar.b().d() == this.f57939b) {
            return x0();
        }
        if (cVar.b().a() == 3) {
            tMPLayerException = new TMPLayerException(TMPLayerException.ERR_TMP_VER_ASSOC_REFUSE);
        } else {
            y0().J0();
            tMPLayerException = new TMPLayerException(TMPLayerException.ERR_TMP_VER_ASSOC_FAIL);
        }
        return io.reactivex.a.T(tMPLayerException);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ af.c Q(af.c cVar) throws Exception {
        return cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 R(af.c cVar, af.c cVar2) throws Exception {
        int i10 = (this.f57940c.b() > 0 ? 1 : (this.f57940c.b() == 0 ? 0 : -1));
        z<af.c> L = L(cVar);
        return i10 <= 0 ? L : L.timeout(this.f57940c.b(), TimeUnit.MILLISECONDS);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ byte[] T(af.c cVar) throws Exception {
        byte[] e10 = cVar.e();
        if (e10.length > 4) {
            CRC32 crc32 = new CRC32();
            crc32.update(e10);
            System.arraycopy(com.tplink.tmp.util.b.a((int) crc32.getValue()), 0, e10, 12, 4);
        }
        if (com.tplink.tmp.util.a.a(0)) {
            com.tplink.tmp.util.a.b(0, f57937o, "sendTmpPacket：" + Arrays.toString(e10));
        }
        return e10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g U(Long l10) throws Exception {
        return D0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o V(j jVar) throws Exception {
        return jVar.o2(new z(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ af.c W() throws Exception {
        return n0((byte) 1, (byte[]) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ af.c X(byte b10) throws Exception {
        return n0(b10, (byte[]) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ af.c Y() throws Exception {
        return n0((byte) 6, new byte[0]);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ af.c Z(byte[] bArr) throws Exception {
        return n0((byte) 5, bArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(io.reactivex.disposables.b bVar) throws Exception {
        N();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ af.c b0() throws Exception {
        return n0((byte) 4, new byte[0]);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(io.reactivex.disposables.b bVar) throws Exception {
        this.f57942e.incrementAndGet();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g d0(af.c cVar, byte[] bArr) throws Exception {
        b bVar = this.f57940c;
        if (cVar.d()) {
            bArr = null;
        }
        return bVar.write(bArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(Throwable th2) throws Exception {
        H(EnumTMPLayerStatus.TMP_LAYER_STATUS_DISCONNECTED);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean f0() throws Exception {
        return this.f57945h == EnumTMPLayerStatus.TMP_LAYER_STATUS_DISCONNECTED;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(Throwable th2) throws Exception {
        r0(th2);
        H(EnumTMPLayerStatus.TMP_LAYER_STATUS_DISCONNECTED);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0() throws Exception {
        if (this.f57945h != EnumTMPLayerStatus.TMP_LAYER_STATUS_CONNECTED) {
            H(EnumTMPLayerStatus.TMP_LAYER_STATUS_CONNECTING);
            throw new TMPLayerException(-2000);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0() throws Exception {
        H(EnumTMPLayerStatus.TMP_LAYER_STATUS_CONNECTED);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g j0(Throwable th2) throws Exception {
        this.f57948k = PublishSubject.l().j();
        return F().M(new y(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(Throwable th2) throws Exception {
        H(EnumTMPLayerStatus.TMP_LAYER_STATUS_DISCONNECTED);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(io.reactivex.disposables.b bVar) throws Exception {
        this.f57946i.acquire();
    }

    /* access modifiers changed from: private */
    /* renamed from: m0 */
    public boolean S(af.c cVar, af.c cVar2) {
        af.a b10 = cVar.b();
        af.a b11 = cVar2.b();
        byte a10 = b10.a();
        byte a11 = b11.a();
        boolean z10 = b10 instanceof af.b;
        if (z10 && (b11 instanceof af.b)) {
            return ((af.b) b10).n() == ((af.b) b11).n();
        }
        if (z10 || (b11 instanceof af.b)) {
            return false;
        }
        if (a10 == 1 && (a11 == 2 || a11 == 3)) {
            return true;
        }
        return a10 == a11;
    }

    /* access modifiers changed from: private */
    public af.c p0() throws TMPLayerException {
        af.a aVar = new af.a(this.f57940c.g(4).i());
        if (this.f57938a != aVar.b()) {
            throw new TMPLayerException(-2001);
        } else if (this.f57939b == aVar.d()) {
            af.c cVar = new af.c();
            int K = K(aVar.a()) - 4;
            if (K > 0) {
                af.b bVar = new af.b(aVar.b(), aVar.d(), aVar.a(), aVar.c(), this.f57940c.g(K).i());
                cVar.g(bVar);
                short m10 = bVar.m() & z0.f92958d;
                cVar.f(m10 > 0 ? this.f57940c.g(m10).i() : null);
            } else {
                cVar.g(aVar);
            }
            if (aVar.a() == 6) {
                v0(cVar);
            }
            return cVar;
        } else {
            throw new TMPLayerException(-2002);
        }
    }

    /* access modifiers changed from: private */
    public void q0(af.c cVar) {
        c<af.c> cVar2 = this.f57948k;
        if (cVar2 != null && !cVar2.g() && !this.f57948k.i()) {
            this.f57948k.onNext(cVar);
        }
    }

    private void r0(Throwable th2) {
        c<af.c> cVar = this.f57948k;
        if (cVar != null && !cVar.g() && !this.f57948k.i()) {
            com.tplink.tmp.util.a.b(3, f57937o, "receivedTMPPacket " + th2);
            this.f57948k.onError(th2);
        }
    }

    /* access modifiers changed from: private */
    public boolean s0(Throwable th2) throws Exception {
        if ((th2 instanceof TMPLayerException) && ((TMPLayerException) th2).getErrCode() != -2000) {
            return true;
        }
        throw ((Exception) th2);
    }

    /* access modifiers changed from: private */
    public z<byte[]> t0(af.c cVar) {
        return z.fromCallable(new n(cVar));
    }

    private void w0(int i10) {
        if (this.f57943f.g() <= 0) {
            this.f57943f.b(z.timer((long) i10, TimeUnit.MILLISECONDS).flatMapCompletable(new h(this)).w0().F0(new i(this)).J0());
        }
    }

    /* access modifiers changed from: protected */
    public final io.reactivex.a B0() {
        return z.fromCallable(new b0(this)).flatMap(new l(this)).ignoreElements();
    }

    /* access modifiers changed from: protected */
    public final z<byte[]> C0(byte[] bArr) {
        return z.fromCallable(new j(this, bArr)).flatMap(new l(this)).map(new k()).doFinally(new w(this)).doOnSubscribe(new m(this));
    }

    /* access modifiers changed from: protected */
    public final io.reactivex.a D0() {
        return z.fromCallable(new a(this)).flatMap(new l(this)).ignoreElements().L(new w(this)).R(new a0(this));
    }

    /* access modifiers changed from: protected */
    public io.reactivex.a F() {
        return z0().flatMapCompletable(new e(this)).u0(new f());
    }

    public void F0(a aVar) {
        this.f57947j = aVar;
    }

    public final void G0() {
        io.reactivex.disposables.b bVar = this.f57951n;
        if (bVar == null || bVar.isDisposed()) {
            com.tplink.tmp.util.a.b(1, f57937o, "startPacketReceiveTask");
            this.f57951n = z.fromCallable(new c0(this)).subscribeOn(io.reactivex.schedulers.b.b(this.f57949l)).observeOn(io.reactivex.schedulers.b.b(this.f57950m)).repeatUntil(new d0(this)).subscribe(new e0(this), new f0(this));
        }
    }

    public final io.reactivex.a H0() {
        io.reactivex.a O = io.reactivex.a.V(new g0(this)).u0(new b(this)).O(new c(this));
        Semaphore semaphore = this.f57946i;
        Objects.requireNonNull(semaphore);
        return O.L(new e(semaphore)).R(new d(this));
    }

    public void I() {
        com.tplink.tmp.util.a.b(2, f57937o, "close");
        if (this.f57945h == EnumTMPLayerStatus.TMP_LAYER_STATUS_CONNECTED) {
            B0().J0();
        }
        this.f57949l.shutdown();
        this.f57950m.shutdown();
        this.f57940c.close();
        H(EnumTMPLayerStatus.TMP_LAYER_STATUS_DISCONNECTED);
    }

    /* access modifiers changed from: protected */
    public void J0() {
        if (this.f57940c != null) {
            com.tplink.tmp.util.a.b(2, f57937o, "reset transport");
            this.f57940c.reset();
        }
    }

    /* access modifiers changed from: protected */
    public int K(byte b10) throws TMPLayerException {
        switch (b10) {
            case 1:
            case 2:
            case 3:
                return 4;
            case 4:
            case 5:
            case 6:
                return 16;
            default:
                throw new TMPLayerException(-2003);
        }
    }

    /* access modifiers changed from: protected */
    public boolean L0(af.c cVar) {
        if (!(cVar.b() instanceof af.b)) {
            return true;
        }
        af.b bVar = (af.b) cVar.b();
        int j10 = bVar.j();
        bVar.o(1516993677);
        byte[] e10 = cVar.e();
        CRC32 crc32 = new CRC32();
        crc32.update(e10);
        bVar.o(j10);
        return j10 == ((int) crc32.getValue());
    }

    /* access modifiers changed from: protected */
    public af.c n0(byte b10, byte[] bArr) {
        if (bArr == null) {
            return new af.c(new af.a(this.f57938a, this.f57939b, b10, (byte) 0));
        }
        return new af.c(new af.b(this.f57938a, this.f57939b, b10, (byte) 0, (short) bArr.length, (byte) 0, (byte) 0, M(), 1516993677), bArr);
    }

    public final z<byte[]> o0(byte[] bArr) {
        return H0().o(C0(bArr));
    }

    public void u0(Throwable th2) {
        a aVar;
        if (!this.f57944g) {
            this.f57944g = true;
            com.tplink.tmp.util.a.b(2, f57937o, AbstractSmartDevice.RESET_DEVICE);
            if (th2 != null) {
                r0(th2);
            }
            io.reactivex.disposables.b bVar = this.f57951n;
            if (bVar != null && !bVar.isDisposed()) {
                this.f57951n.dispose();
            }
            this.f57942e.set(0);
            this.f57945h = EnumTMPLayerStatus.TMP_LAYER_STATUS_DISCONNECTED;
            this.f57943f.e();
            if (!(th2 == null || (aVar = this.f57947j) == null)) {
                aVar.c(th2);
            }
            if (th2 == null) {
                J0();
            }
            this.f57944g = false;
        }
    }

    /* access modifiers changed from: protected */
    public abstract void v0(af.c cVar) throws TMPLayerException;

    /* access modifiers changed from: protected */
    public final io.reactivex.a x0() {
        return A0((byte) 2);
    }

    /* access modifiers changed from: protected */
    public final io.reactivex.a y0() {
        return A0((byte) 3);
    }

    /* access modifiers changed from: protected */
    public final z<af.c> z0() {
        return z.fromCallable(new g(this)).flatMap(new l(this));
    }
}
