package com.github.mikephil.charting.data;

import android.util.Log;
import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.highlight.d;
import java.util.ArrayList;
import java.util.List;
import m2.b;

public class l extends c<b<? extends Entry>> {

    /* renamed from: j  reason: collision with root package name */
    private m f20615j;

    /* renamed from: k  reason: collision with root package name */
    private a f20616k;

    /* renamed from: l  reason: collision with root package name */
    private s f20617l;

    /* renamed from: m  reason: collision with root package name */
    private i f20618m;

    /* renamed from: n  reason: collision with root package name */
    private g f20619n;

    public void E() {
        m mVar = this.f20615j;
        if (mVar != null) {
            mVar.E();
        }
        a aVar = this.f20616k;
        if (aVar != null) {
            aVar.E();
        }
        i iVar = this.f20618m;
        if (iVar != null) {
            iVar.E();
        }
        s sVar = this.f20617l;
        if (sVar != null) {
            sVar.E();
        }
        g gVar = this.f20619n;
        if (gVar != null) {
            gVar.E();
        }
        d();
    }

    @Deprecated
    public boolean F(int i10) {
        Log.e(Chart.G, "removeDataSet(int index) not supported for CombinedData");
        return false;
    }

    @Deprecated
    public boolean H(float f10, int i10) {
        Log.e(Chart.G, "removeEntry(...) not supported for CombinedData");
        return false;
    }

    @Deprecated
    public boolean I(Entry entry, int i10) {
        Log.e(Chart.G, "removeEntry(...) not supported for CombinedData");
        return false;
    }

    public List<c> Q() {
        ArrayList arrayList = new ArrayList();
        m mVar = this.f20615j;
        if (mVar != null) {
            arrayList.add(mVar);
        }
        a aVar = this.f20616k;
        if (aVar != null) {
            arrayList.add(aVar);
        }
        s sVar = this.f20617l;
        if (sVar != null) {
            arrayList.add(sVar);
        }
        i iVar = this.f20618m;
        if (iVar != null) {
            arrayList.add(iVar);
        }
        g gVar = this.f20619n;
        if (gVar != null) {
            arrayList.add(gVar);
        }
        return arrayList;
    }

    public a R() {
        return this.f20616k;
    }

    public g S() {
        return this.f20619n;
    }

    public i T() {
        return this.f20618m;
    }

    public c U(int i10) {
        return Q().get(i10);
    }

    public int V(k kVar) {
        return Q().indexOf(kVar);
    }

    public b<? extends Entry> W(d dVar) {
        if (dVar.c() >= Q().size()) {
            return null;
        }
        c U = U(dVar.c());
        if (dVar.d() >= U.m()) {
            return null;
        }
        return (b) U.q().get(dVar.d());
    }

    public m X() {
        return this.f20615j;
    }

    public s Y() {
        return this.f20617l;
    }

    /* JADX WARNING: Removed duplicated region for block: B:1:0x0009 A[LOOP:0: B:1:0x0009->B:4:0x0019, LOOP_START, PHI: r1 
      PHI: (r1v1 boolean) = (r1v0 boolean), (r1v5 boolean) binds: [B:0:0x0000, B:4:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: Z */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean G(m2.b<? extends com.github.mikephil.charting.data.Entry> r4) {
        /*
            r3 = this;
            java.util.List r0 = r3.Q()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L_0x0009:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x001b
            java.lang.Object r1 = r0.next()
            com.github.mikephil.charting.data.k r1 = (com.github.mikephil.charting.data.k) r1
            boolean r1 = r1.G(r4)
            if (r1 == 0) goto L_0x0009
        L_0x001b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.data.l.G(m2.b):boolean");
    }

    public void a0(a aVar) {
        this.f20616k = aVar;
        E();
    }

    public void b0(g gVar) {
        this.f20619n = gVar;
        E();
    }

    public void c0(i iVar) {
        this.f20618m = iVar;
        E();
    }

    public void d() {
        if (this.f20614i == null) {
            this.f20614i = new ArrayList();
        }
        this.f20614i.clear();
        this.f20606a = -3.4028235E38f;
        this.f20607b = Float.MAX_VALUE;
        this.f20608c = -3.4028235E38f;
        this.f20609d = Float.MAX_VALUE;
        this.f20610e = -3.4028235E38f;
        this.f20611f = Float.MAX_VALUE;
        this.f20612g = -3.4028235E38f;
        this.f20613h = Float.MAX_VALUE;
        for (k next : Q()) {
            next.d();
            this.f20614i.addAll(next.q());
            if (next.z() > this.f20606a) {
                this.f20606a = next.z();
            }
            if (next.B() < this.f20607b) {
                this.f20607b = next.B();
            }
            if (next.x() > this.f20608c) {
                this.f20608c = next.x();
            }
            if (next.y() < this.f20609d) {
                this.f20609d = next.y();
            }
            float f10 = next.f20610e;
            if (f10 > this.f20610e) {
                this.f20610e = f10;
            }
            float f11 = next.f20611f;
            if (f11 < this.f20611f) {
                this.f20611f = f11;
            }
            float f12 = next.f20612g;
            if (f12 > this.f20612g) {
                this.f20612g = f12;
            }
            float f13 = next.f20613h;
            if (f13 < this.f20613h) {
                this.f20613h = f13;
            }
        }
    }

    public void d0(m mVar) {
        this.f20615j = mVar;
        E();
    }

    public void e0(s sVar) {
        this.f20617l = sVar;
        E();
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x003d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.github.mikephil.charting.data.Entry s(com.github.mikephil.charting.highlight.d r6) {
        /*
            r5 = this;
            int r0 = r6.c()
            java.util.List r1 = r5.Q()
            int r1 = r1.size()
            r2 = 0
            if (r0 < r1) goto L_0x0010
            return r2
        L_0x0010:
            int r0 = r6.c()
            com.github.mikephil.charting.data.c r0 = r5.U(r0)
            int r1 = r6.d()
            int r3 = r0.m()
            if (r1 < r3) goto L_0x0023
            return r2
        L_0x0023:
            int r1 = r6.d()
            m2.e r0 = r0.k(r1)
            float r1 = r6.h()
            java.util.List r0 = r0.N(r1)
            java.util.Iterator r0 = r0.iterator()
        L_0x0037:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x005a
            java.lang.Object r1 = r0.next()
            com.github.mikephil.charting.data.Entry r1 = (com.github.mikephil.charting.data.Entry) r1
            float r3 = r1.d()
            float r4 = r6.j()
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x0059
            float r3 = r6.j()
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 == 0) goto L_0x0037
        L_0x0059:
            return r1
        L_0x005a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.data.l.s(com.github.mikephil.charting.highlight.d):com.github.mikephil.charting.data.Entry");
    }
}
