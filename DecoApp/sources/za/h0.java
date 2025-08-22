package za;

import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.tplink.ata.common.ATAException;
import com.tplink.ata.common.ATAMethodType;
import com.tplink.ata.params.ATABaseParams;
import com.tplink.ata.params.ATAConnectParams;
import com.tplink.ata.params.ATATransferParams;
import com.tplink.ata.result.ATABaseResult;
import com.tplink.ata.result.ATATransferResult;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.passthrough.params.PassThroughParams;
import com.tplink.cloud.bean.passthrough.result.PassThroughResult;
import com.tplink.cloud.define.CloudException;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import io.reactivex.e0;
import io.reactivex.f0;
import io.reactivex.schedulers.b;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import io.reactivex.z;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import lb.o;
import mb.d;
import ol.g;

public class h0 {

    /* renamed from: r  reason: collision with root package name */
    private static final Gson f53412r = new Gson();

    /* renamed from: s  reason: collision with root package name */
    private static final int f53413s = 15000;

    /* renamed from: t  reason: collision with root package name */
    private static final int f53414t = 500;

    /* renamed from: u  reason: collision with root package name */
    private static final int f53415u = 30720;

    /* renamed from: a  reason: collision with root package name */
    private final String f53416a;

    /* renamed from: b  reason: collision with root package name */
    private final String f53417b;

    /* renamed from: c  reason: collision with root package name */
    private final String f53418c;

    /* renamed from: d  reason: collision with root package name */
    private final o f53419d;

    /* renamed from: e  reason: collision with root package name */
    private final a f53420e;

    /* renamed from: f  reason: collision with root package name */
    private long f53421f;

    /* renamed from: g  reason: collision with root package name */
    private long f53422g;

    /* renamed from: h  reason: collision with root package name */
    private Boolean f53423h;

    /* renamed from: i  reason: collision with root package name */
    private final c<byte[]> f53424i;

    /* renamed from: j  reason: collision with root package name */
    private final io.reactivex.disposables.a f53425j;

    /* renamed from: k  reason: collision with root package name */
    private final io.reactivex.disposables.a f53426k;

    /* renamed from: l  reason: collision with root package name */
    private final AtomicLong f53427l;

    /* renamed from: m  reason: collision with root package name */
    private final ReentrantLock f53428m;

    /* renamed from: n  reason: collision with root package name */
    private final AtomicBoolean f53429n;

    /* renamed from: o  reason: collision with root package name */
    private final c<Boolean> f53430o;

    /* renamed from: p  reason: collision with root package name */
    private final AtomicLong f53431p;

    /* renamed from: q  reason: collision with root package name */
    private final AtomicLong f53432q;

    public interface a {
        void b(Throwable th2);

        void g(byte[] bArr);
    }

    public h0(@NonNull String str, @NonNull String str2, @NonNull d dVar, @NonNull a aVar) {
        this(str, str2, dVar, aVar, Boolean.FALSE);
    }

    public h0(@NonNull String str, @NonNull String str2, @NonNull d dVar, @NonNull a aVar, @NonNull Boolean bool) {
        this.f53424i = PublishSubject.l().j();
        this.f53425j = new io.reactivex.disposables.a();
        this.f53426k = new io.reactivex.disposables.a();
        this.f53427l = new AtomicLong(0);
        this.f53428m = new ReentrantLock();
        this.f53429n = new AtomicBoolean(true);
        this.f53430o = PublishSubject.l().j();
        this.f53431p = new AtomicLong(-1);
        this.f53432q = new AtomicLong(0);
        this.f53416a = str;
        this.f53417b = str2;
        this.f53418c = dVar.d().getToken() + "-" + new Random().nextInt(16);
        this.f53419d = (o) dVar.h().m(o.class);
        this.f53420e = aVar;
        this.f53421f = 1;
        this.f53423h = bool;
    }

    private z<ATABaseResult> A0() {
        return this.f53419d.a(this.f53417b, J()).compose(I(ATABaseResult.class));
    }

    private z<ATABaseResult> B0() {
        return this.f53419d.a(this.f53417b, J()).compose(I(ATABaseResult.class));
    }

    private z<ATATransferResult> C0(long j10, byte[] bArr) {
        return this.f53419d.a(this.f53417b, L(j10, bArr)).compose(I(ATATransferResult.class));
    }

    private z<ATABaseResult> D0() {
        return this.f53419d.b(this.f53417b, J()).compose(I(ATABaseResult.class));
    }

    private void E0() {
        this.f53426k.b(z.timer(Q(), TimeUnit.MILLISECONDS).filter(new p(this)).flatMap(new q(this)).observeOn(b.i()).doOnDispose(new c0(this)).subscribe(new r(this), new s(this), new t(this)));
    }

    private void F0() {
        this.f53426k.e();
        E0();
    }

    @Deprecated
    private void G0() {
        this.f53425j.b(this.f53424i.buffer(100, TimeUnit.MILLISECONDS, 10).filter(new j()).observeOn(b.d()).flatMap(new k(this)).subscribe(new m(this)));
    }

    private z<ATATransferResult> H(long j10, byte[] bArr, int i10) {
        return C0(j10, bArr).flatMap(new f(this, i10));
    }

    @Deprecated
    private void H0() {
        this.f53425j.b(this.f53424i.buffer(100, TimeUnit.MILLISECONDS, 15).filter(new b()).observeOn(b.d()).flatMap(new c(this)).subscribe(new d(this)));
    }

    private <T extends ATABaseResult> f0<CloudResult<PassThroughResult>, T> I(Class<T> cls) {
        return new g0(this, cls);
    }

    private void I0() {
        this.f53425j.b(this.f53424i.buffer(this.f53430o).filter(new x()).observeOn(b.d()).flatMap(new y(this)).subscribe(new z(this)));
    }

    private PassThroughParams J() {
        return new PassThroughParams(this.f53416a, new ATAConnectParams(this.f53418c));
    }

    private void J0() {
        this.f53425j.b(z.timer(150, TimeUnit.MILLISECONDS).repeatUntil(new w(this)).subscribe(new a0(this)));
    }

    private PassThroughParams K() {
        return new PassThroughParams(this.f53416a, new ATABaseParams(this.f53418c, ATAMethodType.DISCONNECT));
    }

    @Deprecated
    private int K0(byte[] bArr) {
        this.f53427l.incrementAndGet();
        this.f53424i.onNext(bArr);
        return bArr.length;
    }

    private PassThroughParams L(long j10, byte[] bArr) {
        return new PassThroughParams(this.f53416a, new ATATransferParams(this.f53418c, j10, bArr));
    }

    /* access modifiers changed from: private */
    public void M0() {
        if (this.f53428m.isHeldByCurrentThread()) {
            this.f53428m.unlock();
        }
    }

    private long Q() {
        if (this.f53427l.get() > 0 || this.f53428m.isLocked()) {
            return AbstractTrafficShapingHandler.DEFAULT_MAX_TIME;
        }
        long j10 = this.f53422g;
        if (j10 <= 1) {
            return 500;
        }
        if (j10 <= 3) {
            return 1000;
        }
        if (j10 <= 6) {
            return j10 * 500;
        }
        long j11 = 3000 * (j10 - 5);
        return j11 > AbstractTrafficShapingHandler.DEFAULT_MAX_TIME ? AbstractTrafficShapingHandler.DEFAULT_MAX_TIME : j11;
    }

    private int R(int i10) {
        if (this.f53427l.get() > 0 || i10 <= 1) {
            return 500;
        }
        if (i10 <= 3) {
            return 1000;
        }
        if (i10 <= 6) {
            return i10 * 500;
        }
        int i11 = 3000 * (i10 - 5);
        if (i11 > 15000) {
            return 15000;
        }
        return i11;
    }

    private long S() {
        long j10 = this.f53421f;
        this.f53421f = 1 + j10;
        return j10;
    }

    /* access modifiers changed from: private */
    public void T(Throwable th2) {
        N();
        this.f53420e.b(th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 U(int i10, Long l10) throws Exception {
        return H(S(), new byte[0], i10 + 1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 V(int i10, ATATransferResult aTATransferResult) throws Exception {
        return (aTATransferResult.getRawData() == null || aTATransferResult.getRawData().length == 0) ? z.timer((long) R(i10), TimeUnit.MILLISECONDS, b.i()).flatMap(new e(this, i10)) : z.just(aTATransferResult);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ATABaseResult W(Class cls, CloudResult cloudResult) throws Exception {
        ATABaseResult aTABaseResult = (ATABaseResult) f53412r.i(((PassThroughResult) cloudResult.getResult()).getResponseData(), cls);
        if (aTABaseResult != null) {
            int errCode = aTABaseResult.getErrCode();
            if (errCode == 0 || errCode == 1) {
                return aTABaseResult;
            }
            throw new ATAException(errCode);
        }
        throw new ATAException(2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean X(Throwable th2) throws Exception {
        return (th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -20002;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 Y(Class cls, z zVar) {
        return zVar.map(new g(cls)).retry(1, new h()).doOnError(new i(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(ATABaseResult aTABaseResult) throws Exception {
        this.f53429n.set(false);
        I0();
        E0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(ATABaseResult aTABaseResult) throws Exception {
        this.f53429n.set(false);
        I0();
        E0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(io.reactivex.disposables.b bVar) throws Exception {
        N();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean d0(Long l10) throws Exception {
        return this.f53427l.get() <= 0 && this.f53428m.tryLock();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z e0(Long l10) throws Exception {
        return C0(S(), new byte[0]);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(ATATransferResult aTATransferResult) throws Exception {
        if (aTATransferResult.getRawData() == null || aTATransferResult.getRawData().length <= 0) {
            this.f53422g++;
            return;
        }
        this.f53422g = 0;
        M0();
        this.f53420e.g(aTATransferResult.getRawData());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(Throwable th2) throws Exception {
        M0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0() throws Exception {
        M0();
        if (!this.f53429n.get()) {
            E0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(ATATransferResult aTATransferResult) throws Exception {
        this.f53420e.g(aTATransferResult.getRawData());
        M0();
        if (this.f53427l.get() <= 0) {
            F0();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean j0(List list) throws Exception {
        return !list.isEmpty();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(List list, io.reactivex.disposables.b bVar) throws Exception {
        this.f53428m.lock();
        this.f53422g = 0;
        this.f53427l.addAndGet((long) (-list.size()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(Throwable th2) throws Exception {
        M0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 m0(List list) throws Exception {
        return H(S(), z0(list), 1).doOnLifecycle(new n(this, list), new c0(this)).doOnError(new o(this));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean n0(List list) throws Exception {
        return !list.isEmpty();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(List list, io.reactivex.disposables.b bVar) throws Exception {
        this.f53428m.lock();
        this.f53422g = 0;
        this.f53427l.addAndGet((long) (-list.size()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0(Throwable th2) throws Exception {
        M0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 q0(List list) throws Exception {
        return C0(S(), z0(list)).doOnLifecycle(new b0(this, list), new c0(this)).doOnError(new d0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0(ATATransferResult aTATransferResult) throws Exception {
        if (aTATransferResult.getRawData() != null && aTATransferResult.getRawData().length > 0) {
            this.f53420e.g(aTATransferResult.getRawData());
        }
        M0();
        if (this.f53427l.get() <= 0) {
            F0();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean s0(List list) throws Exception {
        return !list.isEmpty();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0(List list, io.reactivex.disposables.b bVar) throws Exception {
        this.f53428m.lock();
        this.f53422g = 0;
        this.f53429n.set(false);
        this.f53427l.addAndGet((long) (-list.size()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0(Throwable th2) throws Exception {
        M0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 v0(List list) throws Exception {
        return C0(S(), z0(list)).doOnLifecycle(new u(this, list), new c0(this)).doOnError(new v(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0(ATATransferResult aTATransferResult) throws Exception {
        M0();
        if (aTATransferResult.getRawData() != null && aTATransferResult.getRawData().length > 0) {
            this.f53420e.g(aTATransferResult.getRawData());
        }
        if (this.f53427l.get() <= 0) {
            F0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean x0() throws Exception {
        boolean z10 = this.f53432q.get() <= 0;
        if (z10) {
            this.f53431p.set(-1);
        }
        return z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0(Long l10) throws Exception {
        long currentTimeMillis = System.currentTimeMillis();
        long j10 = this.f53431p.get();
        long j11 = this.f53432q.get();
        if (currentTimeMillis - j10 >= 150) {
            this.f53431p.compareAndSet(j10, currentTimeMillis);
            this.f53432q.compareAndSet(j11, 0);
            this.f53430o.onNext(Boolean.TRUE);
        }
    }

    private byte[] z0(List<byte[]> list) {
        byte[] bArr;
        if (list.size() == 1) {
            bArr = list.get(0);
        } else {
            int i10 = 0;
            for (byte[] length : list) {
                i10 += length.length;
            }
            byte[] bArr2 = new byte[i10];
            int i11 = 0;
            for (byte[] next : list) {
                System.arraycopy(next, 0, bArr2, i11, next.length);
                i11 += next.length;
            }
            bArr = bArr2;
        }
        this.f53432q.addAndGet((long) (-bArr.length));
        return bArr;
    }

    public int L0(byte[] bArr) {
        if (this.f53431p.get() == -1) {
            this.f53431p.set(System.currentTimeMillis());
            J0();
        }
        long length = this.f53432q.get() + ((long) bArr.length);
        if (((long) Math.ceil(((double) length) / 3.0d)) * 4 > 30720) {
            this.f53432q.compareAndSet(length - ((long) bArr.length), 0);
            this.f53431p.set(System.currentTimeMillis());
            this.f53430o.onNext(Boolean.TRUE);
        } else {
            this.f53432q.addAndGet((long) bArr.length);
        }
        this.f53427l.incrementAndGet();
        this.f53424i.onNext(bArr);
        return bArr.length;
    }

    public void M() {
        this.f53429n.compareAndSet(false, true);
    }

    public void N() {
        this.f53429n.set(true);
        this.f53425j.e();
        this.f53426k.e();
        if (!this.f53424i.g() && !this.f53424i.i()) {
            this.f53424i.onComplete();
        }
        if (!this.f53430o.g() && !this.f53430o.i()) {
            this.f53430o.onComplete();
        }
    }

    public z<ATABaseResult> O() {
        z<ATABaseResult> A0;
        g lVar;
        if (this.f53423h.booleanValue()) {
            A0 = D0();
            lVar = new a(this);
        } else {
            A0 = A0();
            lVar = new l(this);
        }
        return A0.doOnNext(lVar);
    }

    public z<Boolean> P() {
        return B0().doOnSubscribe(new e0(this)).map(new f0());
    }
}
