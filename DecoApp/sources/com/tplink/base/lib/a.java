package com.tplink.base.lib;

import com.tplink.base.lib.model.SpeedTestError;
import com.tplink.base.lib.model.SpeedTestMode;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;

public class a {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public List<BigDecimal> f45023a = Collections.synchronizedList(new CopyOnWriteArrayList());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f45024b;

    /* renamed from: c  reason: collision with root package name */
    private long f45025c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f45026d;

    /* renamed from: e  reason: collision with root package name */
    private long f45027e;

    /* renamed from: f  reason: collision with root package name */
    private int f45028f;

    /* renamed from: g  reason: collision with root package name */
    private int f45029g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f45030h;

    /* renamed from: i  reason: collision with root package name */
    private BigDecimal f45031i = BigDecimal.ZERO;

    /* renamed from: j  reason: collision with root package name */
    private boolean f45032j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f45033k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final eb.c f45034l;

    /* renamed from: m  reason: collision with root package name */
    private Timer f45035m;

    /* renamed from: com.tplink.base.lib.a$a  reason: collision with other inner class name */
    class C0385a implements eb.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f45036a;

        C0385a(String str) {
            this.f45036a = str;
        }

        public void a(d dVar) {
            a.this.f45023a.add(dVar.i());
            a.this.u(this.f45036a);
            a.c(a.this);
        }

        public void b(SpeedTestError speedTestError, String str) {
            a.this.i(this);
        }

        public void c(float f10, d dVar) {
        }
    }

    class b extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ eb.b f45038a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ eb.a f45039b;

        b(eb.b bVar, eb.a aVar) {
            this.f45038a = bVar;
            this.f45039b = aVar;
        }

        public void run() {
            a.this.f45034l.q(this.f45038a);
            a.this.f45034l.f();
            a.this.h();
            boolean unused = a.this.f45024b = true;
            eb.a aVar = this.f45039b;
            if (aVar != null) {
                aVar.a(a.this.f45034l.o());
            }
        }
    }

    class c extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ eb.a f45041a;

        c(eb.a aVar) {
            this.f45041a = aVar;
        }

        public void run() {
            eb.a aVar = this.f45041a;
            if (aVar != null) {
                aVar.b(a.this.f45034l.o());
            }
        }
    }

    class d implements eb.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f45043a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f45044b;

        d(String str, int i10) {
            this.f45043a = str;
            this.f45044b = i10;
        }

        public void a(d dVar) {
            a.this.f45023a.add(dVar.i());
            a.this.w(this.f45043a, this.f45044b);
            a.c(a.this);
        }

        public void b(SpeedTestError speedTestError, String str) {
            a.this.i(this);
        }

        public void c(float f10, d dVar) {
        }
    }

    class e extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ eb.b f45046a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ eb.a f45047b;

        e(eb.b bVar, eb.a aVar) {
            this.f45046a = bVar;
            this.f45047b = aVar;
        }

        public void run() {
            a.this.f45034l.q(this.f45046a);
            a.this.f45034l.f();
            a.this.h();
            boolean unused = a.this.f45024b = true;
            eb.a aVar = this.f45047b;
            if (aVar != null) {
                aVar.a(a.this.f45034l.o());
            }
        }
    }

    class f extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ eb.a f45049a;

        f(eb.a aVar) {
            this.f45049a = aVar;
        }

        public void run() {
            eb.a aVar = this.f45049a;
            if (aVar != null) {
                aVar.b(a.this.f45034l.o());
            }
        }
    }

    public a(eb.c cVar) {
        this.f45034l = cVar;
    }

    static /* synthetic */ int c(a aVar) {
        int i10 = aVar.f45029g;
        aVar.f45029g = i10 + 1;
        return i10;
    }

    /* access modifiers changed from: private */
    public void i(eb.b bVar) {
        this.f45034l.q(bVar);
        h();
        this.f45024b = true;
        this.f45034l.m();
        this.f45034l.r();
    }

    private void k(boolean z10) {
        this.f45030h = z10;
        this.f45032j = z10;
        this.f45026d = !z10;
        this.f45033k = !z10;
        l();
    }

    private void l() {
        this.f45029g = 0;
        this.f45031i = BigDecimal.ZERO;
        this.f45025c = 0;
        this.f45024b = false;
        this.f45027e = 0;
        this.f45023a = new CopyOnWriteArrayList();
    }

    /* access modifiers changed from: private */
    public void u(String str) {
        this.f45030h = true;
        this.f45034l.a(str);
    }

    /* access modifiers changed from: private */
    public void w(String str, int i10) {
        this.f45034l.s(str, i10);
    }

    public void h() {
        Timer timer = this.f45035m;
        if (timer != null) {
            timer.cancel();
            this.f45035m.purge();
        }
    }

    public d j(int i10, RoundingMode roundingMode, SpeedTestMode speedTestMode, long j10, BigDecimal bigDecimal) {
        long j11;
        long j12;
        int i11 = i10;
        RoundingMode roundingMode2 = roundingMode;
        BigDecimal bigDecimal2 = BigDecimal.ZERO;
        if (this.f45027e != 0) {
            bigDecimal2 = !this.f45024b ? new BigDecimal(System.nanoTime() - this.f45027e).multiply(c.f45061g).divide(new BigDecimal(this.f45028f).multiply(new BigDecimal(kotlin.time.f.f92937a)), i11, roundingMode2) : c.f45061g;
        }
        BigDecimal bigDecimal3 = BigDecimal.ZERO;
        for (BigDecimal add : this.f45023a) {
            bigDecimal3 = bigDecimal3.add(add);
        }
        BigDecimal divide = !this.f45023a.isEmpty() ? bigDecimal3.add(bigDecimal).divide(new BigDecimal(this.f45023a.size()).add(new BigDecimal(this.f45025c).divide(this.f45031i, i11, roundingMode2)), i11, roundingMode2) : bigDecimal;
        BigDecimal multiply = divide.multiply(c.f45063i);
        if (!this.f45024b) {
            j12 = j10;
            j11 = this.f45025c;
        } else {
            long j13 = this.f45025c;
            j12 = new BigDecimal(this.f45027e).add(new BigDecimal(this.f45028f).multiply(new BigDecimal(kotlin.time.f.f92937a))).longValue();
            j11 = j13;
        }
        return new d(speedTestMode, bigDecimal2.floatValue(), this.f45027e, j12, j11, this.f45031i.longValueExact(), divide, multiply, this.f45029g);
    }

    public boolean m() {
        return this.f45032j && this.f45030h;
    }

    public boolean n() {
        return this.f45033k && this.f45026d;
    }

    public boolean o() {
        return this.f45030h || this.f45026d;
    }

    public boolean p() {
        return this.f45030h;
    }

    public boolean q() {
        return this.f45026d;
    }

    public void r(boolean z10) {
        this.f45032j = z10;
    }

    public void s(boolean z10) {
        this.f45033k = z10;
    }

    public void t(long j10) {
        this.f45027e = j10;
    }

    public void v(String str, int i10, int i11, eb.a aVar) {
        k(true);
        this.f45035m = new Timer();
        C0385a aVar2 = new C0385a(str);
        this.f45034l.d(aVar2);
        this.f45028f = i10;
        this.f45035m.schedule(new b(aVar2, aVar), (long) i10);
        long j10 = (long) i11;
        this.f45035m.scheduleAtFixedRate(new c(aVar), j10, j10);
        u(str);
    }

    public void x(String str, int i10, int i11, int i12, eb.a aVar) {
        String str2 = str;
        int i13 = i10;
        int i14 = i12;
        eb.a aVar2 = aVar;
        k(false);
        this.f45035m = new Timer();
        d dVar = new d(str2, i14);
        this.f45034l.d(dVar);
        this.f45028f = i13;
        this.f45035m.schedule(new e(dVar, aVar2), (long) i13);
        long j10 = (long) i11;
        this.f45035m.scheduleAtFixedRate(new f(aVar2), j10, j10);
        w(str2, i14);
    }

    public void y(BigDecimal bigDecimal) {
        this.f45031i = this.f45031i.add(bigDecimal);
    }

    public void z(int i10) {
        this.f45025c += (long) i10;
    }
}
