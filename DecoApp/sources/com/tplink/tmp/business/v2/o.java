package com.tplink.tmp.business.v2;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.tmp.business.AppBusinessLayerException;
import com.tplink.tmp.business.g;
import com.tplink.tmp.business.v2.transaction.a;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import io.reactivex.b0;
import io.reactivex.c;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class o extends g {

    /* renamed from: l  reason: collision with root package name */
    private static final String f57813l = "AppBusinessV2Layer";

    /* renamed from: m  reason: collision with root package name */
    public static final short f57814m = 1;

    /* renamed from: n  reason: collision with root package name */
    public static final short f57815n = 2;

    /* renamed from: o  reason: collision with root package name */
    public static final short f57816o = 3;

    /* renamed from: g  reason: collision with root package name */
    private final b f57817g;

    /* renamed from: h  reason: collision with root package name */
    private final Semaphore f57818h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f57819i;

    /* renamed from: j  reason: collision with root package name */
    private String f57820j;

    /* renamed from: k  reason: collision with root package name */
    private final List<c> f57821k;

    private static final class b {

        /* renamed from: d  reason: collision with root package name */
        private static final int f57822d = 0;

        /* renamed from: e  reason: collision with root package name */
        private static final int f57823e = 65535;

        /* renamed from: f  reason: collision with root package name */
        private static final int f57824f = 20;

        /* renamed from: a  reason: collision with root package name */
        private final o f57825a;

        /* renamed from: b  reason: collision with root package name */
        private final AtomicInteger f57826b;

        /* renamed from: c  reason: collision with root package name */
        private int f57827c;

        private b(o oVar) {
            this.f57826b = new AtomicInteger(0);
            this.f57827c = 0;
            this.f57825a = oVar;
        }

        /* access modifiers changed from: private */
        /* renamed from: f */
        public void k(com.tplink.tmp.business.v2.transaction.a aVar, Throwable th2) {
            synchronized (this) {
                int i10 = this.f57827c - 1;
                this.f57827c = i10;
                if (i10 < 0) {
                    this.f57827c = 0;
                }
                notifyAll();
            }
            aVar.f(th2);
        }

        /* access modifiers changed from: private */
        /* renamed from: g */
        public void j(com.tplink.tmp.business.v2.transaction.a aVar, ze.b bVar, ze.b bVar2) {
            synchronized (this) {
                int i10 = this.f57827c - 1;
                this.f57827c = i10;
                if (i10 < 0) {
                    this.f57827c = 0;
                }
                notifyAll();
            }
            aVar.g(bVar, bVar2);
        }

        private short h() {
            if (this.f57826b.compareAndSet(65535, 0)) {
                return -1;
            }
            return (short) this.f57826b.getAndIncrement();
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void i(com.tplink.tmp.business.v2.transaction.a aVar) throws Exception {
            synchronized (aVar) {
                aVar.notifyAll();
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ a.b l(short s10, byte[] bArr) throws Exception {
            short h10 = h();
            if (com.tplink.tmp.util.a.a(0)) {
                com.tplink.tmp.util.a.b(0, o.f57813l, "openRequestTransaction：" + h10 + "OpCode:" + Integer.toHexString(s10));
            }
            com.tplink.tmp.business.v2.transaction.a aVar = new com.tplink.tmp.business.v2.transaction.a(this.f57825a.i().byteValue(), s10, h10, bArr);
            while (!aVar.j()) {
                if (aVar.h()) {
                    synchronized (this) {
                        if (this.f57827c < 20) {
                            ze.b l10 = aVar.l();
                            if (l10 != null) {
                                this.f57827c++;
                                this.f57825a.v(l10).doFinally(new q(aVar)).subscribe(new r(this, aVar, l10), new s(this, aVar));
                            }
                        } else {
                            notifyAll();
                            wait();
                        }
                    }
                } else {
                    synchronized (aVar) {
                        aVar.wait();
                    }
                }
            }
            if (com.tplink.tmp.util.a.a(0)) {
                com.tplink.tmp.util.a.b(0, o.f57813l, "finishRequestTransaction " + aVar);
            }
            return aVar.b();
        }

        /* access modifiers changed from: private */
        public void n() {
            synchronized (this) {
                this.f57827c = 0;
                notifyAll();
            }
        }

        public z<a.b> m(short s10, byte[] bArr) {
            return z.fromCallable(new p(this, s10, bArr));
        }
    }

    protected o(byte b10, g.b bVar) {
        super((byte) 1, b10, bVar);
        this.f57818h = new Semaphore(1);
        this.f57819i = false;
        this.f57821k = new CopyOnWriteArrayList();
        this.f57817g = new b();
    }

    protected o(g.b bVar) {
        this((byte) 2, bVar);
    }

    private z<String> N() {
        return this.f57817g.m(1, (byte[]) null).map(new l(this));
    }

    private void O(Throwable th2, boolean z10) {
        com.tplink.tmp.util.a.b(2, f57813l, "fatalTransactionRequest：" + th2 + ", forced: " + z10);
        if (TPGeneralNetworkException.isConnectionFatalException(th2) || z10) {
            for (c a10 : this.f57821k) {
                a10.a(th2);
            }
        }
    }

    private io.reactivex.a P() {
        return z.create(new m(this)).flatMapCompletable(new n(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Q(a.b bVar) throws Exception {
        if (bVar.a() != null) {
            this.f57819i = true;
            this.f57820j = new String(bVar.a());
            com.tplink.tmp.util.a.b(1, f57813l, "allocToken：" + this.f57820j);
            return this.f57820j;
        }
        com.tplink.tmp.util.a.b(2, f57813l, "allocToken：" + bVar);
        this.f57820j = null;
        this.f57819i = false;
        throw ((Exception) bVar.b());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        super.g();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(b0 b0Var) throws Exception {
        com.tplink.tmp.util.a.b(1, f57813l, "freeToken：" + this.f57820j);
        String str = this.f57820j;
        this.f57819i = false;
        this.f57820j = null;
        if (str != null) {
            b0Var.onNext(str.getBytes());
        }
        b0Var.onComplete();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g T(byte[] bArr) throws Exception {
        return this.f57817g.m(3, bArr).ignoreElements();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ byte[] U(a.b bVar) throws Exception {
        if (bVar.a() != null) {
            return bVar.a();
        }
        throw ((Exception) bVar.b());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(Throwable th2) throws Exception {
        O(th2, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(Throwable th2) throws Exception {
        super.t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g X(Throwable th2) throws Exception {
        com.tplink.tmp.util.a.b(2, f57813l, "requireSessionToken：" + th2);
        if (!(th2 instanceof AppBusinessV2LayerException) || ((AppBusinessV2LayerException) th2).getErrCode() != -3220) {
            this.f57820j = null;
            super.t();
            return io.reactivex.a.T(th2);
        }
        com.tplink.tmp.util.a.b(1, f57813l, "allocToken");
        return N().doOnError(new k(this)).ignoreElements();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(Throwable th2) throws Exception {
        O(th2, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(c cVar) throws Exception {
        this.f57821k.add(cVar);
        this.f57818h.acquire();
        this.f57821k.remove(cVar);
        io.reactivex.a O = d0().O(new d(this));
        Semaphore semaphore = this.f57818h;
        Objects.requireNonNull(semaphore);
        O.L(new e(semaphore)).r();
        if (!cVar.isDisposed()) {
            cVar.onComplete();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g a0(a.b bVar) throws Exception {
        com.tplink.tmp.util.a.b(1, f57813l, "verifyTokenResult：" + bVar);
        if (bVar.a() == null) {
            this.f57819i = false;
            return io.reactivex.a.T(bVar.b());
        }
        this.f57819i = true;
        return io.reactivex.a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(b0 b0Var) throws Exception {
        if (!this.f57819i || this.f57820j == null) {
            if (this.f57820j != null) {
                com.tplink.tmp.util.a.b(1, f57813l, "verifyToken：" + this.f57820j);
                b0Var.onNext(this.f57820j.getBytes());
            } else {
                b0Var.onError(new AppBusinessV2LayerException(AppBusinessV2LayerException.ERR_APP_V2_TOKEN_EXPIRED));
                return;
            }
        }
        b0Var.onComplete();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 c0(byte[] bArr) throws Exception {
        return this.f57817g.m(2, bArr);
    }

    private io.reactivex.a d0() {
        return g0().u0(new c(this));
    }

    private io.reactivex.a e0() {
        return io.reactivex.a.D(new b(this));
    }

    private int f0(byte b10) {
        if (b10 == 0) {
            return 0;
        }
        switch (b10) {
            case 2:
                return AppBusinessV2LayerException.ERR_APP_V2_BUSINESS_TYPE;
            case 3:
                return AppBusinessV2LayerException.ERR_APP_V2_BUSINESS_VERSION;
            case 4:
                return AppBusinessV2LayerException.ERR_APP_V2_OPERATION;
            case 5:
                return AppBusinessV2LayerException.ERR_APP_V2_FLAGS;
            case 6:
                return AppBusinessV2LayerException.ERR_APP_V2_TRANS_ID;
            case 7:
                return AppBusinessV2LayerException.ERR_APP_V2_TRANS_CRC32;
            case 8:
                return AppBusinessV2LayerException.ERR_APP_V2_TRANS_TOTAL_BYTES;
            case 9:
                return AppBusinessV2LayerException.ERR_APP_V2_TRANS_START_BYTE;
            case 10:
                return AppBusinessV2LayerException.ERR_APP_V2_TOKEN_EXPIRED;
            case 11:
                return AppBusinessV2LayerException.ERR_APP_V2_TOKEN_ALLOC;
            case 12:
                return AppBusinessV2LayerException.ERR_APP_V2_BUSINESS_FAILED;
            default:
                return AppBusinessV2LayerException.ERR_APP_V2_UNKNOWN;
        }
    }

    private io.reactivex.a g0() {
        return z.create(new g(this)).flatMap(new h(this)).flatMapCompletable(new i(this));
    }

    public void g() {
        P().L(new j(this)).J0();
    }

    /* access modifiers changed from: protected */
    public ze.b o(short s10, byte[] bArr) {
        throw new UnsupportedOperationException("newRealBusinessPacketParams Not needed for AppBusinessV2Layer");
    }

    /* access modifiers changed from: protected */
    public ze.b p(ze.b bVar) throws AppBusinessLayerException {
        byte[] b10 = bVar.b();
        if (b10 == null || b10.length < 18) {
            throw new AppBusinessV2LayerException(AppBusinessV2LayerException.ERR_APP_V2_CONFIG_INFO_LACKED);
        }
        u uVar = new u(bVar.a(), bVar.b());
        int f02 = f0(uVar.g());
        if (f02 == 0) {
            ze.b bVar2 = new ze.b(uVar, (byte[]) null);
            if (b10.length > 18) {
                int length = b10.length - 18;
                byte[] bArr = new byte[length];
                System.arraycopy(b10, 18, bArr, 0, length);
                bVar2.e(bArr);
            }
            return bVar2;
        }
        throw new AppBusinessV2LayerException(f02);
    }

    public z<byte[]> r(short s10, byte[] bArr) {
        return e0().o((s10 == 0 && bArr == null) ? z.empty() : this.f57817g.m(s10, bArr)).map(new a()).doOnError(new f(this)).subscribeOn(io.reactivex.schedulers.b.d());
    }

    public void t() {
        com.tplink.tmp.util.a.b(2, f57813l, AbstractSmartDevice.RESET_DEVICE);
        if (this.f57818h.tryAcquire()) {
            this.f57819i = false;
            this.f57818h.release();
        }
        this.f57817g.n();
        super.t();
    }
}
