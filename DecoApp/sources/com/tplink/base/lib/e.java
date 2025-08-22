package com.tplink.base.lib;

import com.tplink.base.lib.model.ComputationMethod;
import com.tplink.base.lib.model.FtpMode;
import com.tplink.base.lib.model.SpeedTestMode;
import com.tplink.base.lib.model.UploadStorageType;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class e implements eb.c {

    /* renamed from: n  reason: collision with root package name */
    private static final int f45086n = 1000;

    /* renamed from: a  reason: collision with root package name */
    private int f45087a = 4;

    /* renamed from: b  reason: collision with root package name */
    private RoundingMode f45088b = c.f45067m;

    /* renamed from: c  reason: collision with root package name */
    private FtpMode f45089c = FtpMode.PASSIVE;

    /* renamed from: d  reason: collision with root package name */
    private UploadStorageType f45090d = UploadStorageType.RAM_STORAGE;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final List<eb.b> f45091e;

    /* renamed from: f  reason: collision with root package name */
    private int f45092f;

    /* renamed from: g  reason: collision with root package name */
    private int f45093g;

    /* renamed from: h  reason: collision with root package name */
    private final a f45094h;

    /* renamed from: i  reason: collision with root package name */
    private final k f45095i;

    /* renamed from: j  reason: collision with root package name */
    private long f45096j;

    /* renamed from: k  reason: collision with root package name */
    private long f45097k;

    /* renamed from: l  reason: collision with root package name */
    private int f45098l;

    /* renamed from: m  reason: collision with root package name */
    private ComputationMethod f45099m;

    class a implements Runnable {
        a() {
        }

        public void run() {
            d o10 = e.this.o();
            for (eb.b c10 : e.this.f45091e) {
                c10.c(o10.a(), o10);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            e.this.f();
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            e.this.f();
        }
    }

    public e() {
        ArrayList arrayList = new ArrayList();
        this.f45091e = arrayList;
        this.f45092f = 65535;
        this.f45093g = 10000;
        this.f45094h = new a(this);
        this.f45095i = new k(this, arrayList);
        this.f45096j = 0;
        this.f45097k = 0;
        this.f45098l = -1;
        this.f45099m = ComputationMethod.MEDIAN_ALL_TIME;
    }

    public e(int i10) {
        ArrayList arrayList = new ArrayList();
        this.f45091e = arrayList;
        this.f45092f = 65535;
        this.f45093g = 10000;
        this.f45094h = new a(this);
        this.f45095i = new k(this, arrayList);
        this.f45096j = 0;
        this.f45097k = 0;
        this.f45098l = -1;
        this.f45099m = ComputationMethod.MEDIAN_ALL_TIME;
        this.f45098l = i10;
    }

    private void y(int i10) {
        this.f45095i.U();
        long j10 = (long) i10;
        this.f45095i.L().scheduleAtFixedRate(new a(), j10, j10, TimeUnit.MILLISECONDS);
    }

    public void A(int i10) {
        this.f45087a = i10;
    }

    public void B(long j10) {
        this.f45096j = j10;
    }

    public void C(FtpMode ftpMode) {
        this.f45089c = ftpMode;
    }

    public void D(int i10) {
        if (i10 >= 0) {
            this.f45093g = i10;
        }
    }

    public void E(int i10) {
        this.f45092f = i10;
    }

    public void F(long j10) {
        this.f45097k = j10;
    }

    public void G(String str, int i10) {
        y(i10);
        this.f45095i.W(true);
        a(str);
    }

    public void H(String str, int i10, int i11, eb.a aVar) {
        this.f45094h.v(str, i10, i11, aVar);
    }

    public void I(String str, int i10, eb.a aVar) {
        int i11 = this.f45098l;
        if (i11 == -1) {
            i11 = 1000;
        }
        H(str, i10, i11, aVar);
    }

    public void J(String str, int i10) {
        if (this.f45098l != -1 && !this.f45095i.O()) {
            y(this.f45098l);
            this.f45095i.W(true);
        }
        this.f45095i.U();
        this.f45095i.L().schedule(new b(), (long) i10, TimeUnit.MILLISECONDS);
        a(str);
    }

    public void K(String str, int i10, int i11) {
        y(i11);
        this.f45095i.W(true);
        J(str, i10);
    }

    public void L(String str, int i10, int i11) {
        if (this.f45098l != -1 && !this.f45095i.O()) {
            y(this.f45098l);
            this.f45095i.W(true);
        }
        this.f45095i.U();
        this.f45095i.L().schedule(new c(), (long) i11, TimeUnit.MILLISECONDS);
        s(str, i10);
    }

    public void M(String str, int i10, int i11, int i12) {
        y(i12);
        this.f45095i.W(true);
        L(str, i10, i11);
    }

    public void N(String str, int i10, int i11) {
        y(i11);
        this.f45095i.W(true);
        s(str, i10);
    }

    public void O(String str, int i10, int i11, int i12, eb.a aVar) {
        this.f45094h.x(str, i10, i11, i12, aVar);
    }

    public void P(String str, int i10, int i11, eb.a aVar) {
        int i12 = this.f45098l;
        if (i12 == -1) {
            i12 = 1000;
        }
        O(str, i10, i12, i11, aVar);
    }

    public void a(String str) {
        if (this.f45098l != -1 && !this.f45095i.O()) {
            y(this.f45098l);
            this.f45095i.W(true);
        }
        this.f45095i.Z(str);
    }

    public long b() {
        return this.f45097k;
    }

    public FtpMode c() {
        return this.f45089c;
    }

    public void d(eb.b bVar) {
        this.f45091e.add(bVar);
    }

    public int e() {
        return this.f45092f;
    }

    public void f() {
        this.f45094h.h();
        this.f45095i.I();
        this.f45095i.D();
        r();
    }

    public long g() {
        return this.f45096j;
    }

    public ComputationMethod h() {
        return this.f45099m;
    }

    public RoundingMode i() {
        return this.f45088b;
    }

    public void j(UploadStorageType uploadStorageType) {
        this.f45090d = uploadStorageType;
    }

    public UploadStorageType k() {
        return this.f45090d;
    }

    public int l() {
        return this.f45087a;
    }

    public void m() {
        this.f45095i.D();
    }

    public boolean n(String str) {
        return this.f45095i.V(str);
    }

    public d o() {
        k kVar;
        SpeedTestMode x10 = x();
        SpeedTestMode speedTestMode = SpeedTestMode.DOWNLOAD;
        if (x10 == speedTestMode) {
            kVar = this.f45095i;
        } else {
            kVar = this.f45095i;
            speedTestMode = SpeedTestMode.UPLOAD;
        }
        return kVar.K(speedTestMode);
    }

    public int p() {
        return this.f45093g;
    }

    public void q(eb.b bVar) {
        this.f45091e.remove(bVar);
    }

    public void r() {
        this.f45095i.Y();
    }

    public void s(String str, int i10) {
        if (this.f45098l != -1 && !this.f45095i.O()) {
            y(this.f45098l);
            this.f45095i.W(true);
        }
        this.f45095i.e0(str, i10);
    }

    public void t(ComputationMethod computationMethod) {
        this.f45099m = computationMethod;
    }

    public a u() {
        return this.f45094h;
    }

    public void w() {
        this.f45091e.clear();
    }

    public SpeedTestMode x() {
        return this.f45095i.M();
    }

    public void z(RoundingMode roundingMode) {
        this.f45088b = roundingMode;
    }
}
