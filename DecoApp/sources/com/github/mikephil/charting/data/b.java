package com.github.mikephil.charting.data;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;
import m2.a;
import org.apache.commons.net.ftp.l;

public class b extends d<BarEntry> implements a {
    private float A = 0.0f;
    private int B = -16777216;
    private int C = 120;
    private int D = 0;
    private String[] E = {"Stack"};

    /* renamed from: y  reason: collision with root package name */
    private int f20573y = 1;

    /* renamed from: z  reason: collision with root package name */
    private int f20574z = Color.rgb(l.f94883k, l.f94883k, l.f94883k);

    public b(List<BarEntry> list, String str) {
        super(list, str);
        this.f20575x = Color.rgb(0, 0, 0);
        U1(list);
        S1(list);
    }

    private void S1(List<BarEntry> list) {
        this.D = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            float[] K = list.get(i10).K();
            if (K == null) {
                this.D++;
            } else {
                this.D += K.length;
            }
        }
    }

    private void U1(List<BarEntry> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            float[] K = list.get(i10).K();
            if (K != null && K.length > this.f20573y) {
                this.f20573y = K.length;
            }
        }
    }

    public int I0() {
        return this.f20574z;
    }

    public int J() {
        return this.f20573y;
    }

    public DataSet<BarEntry> L1() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f20562s.size(); i10++) {
            arrayList.add(((BarEntry) this.f20562s.get(i10)).m());
        }
        b bVar = new b(arrayList, o());
        V1(bVar);
        return bVar;
    }

    /* access modifiers changed from: protected */
    /* renamed from: T1 */
    public void I1(BarEntry barEntry) {
        float f10;
        if (barEntry != null && !Float.isNaN(barEntry.d())) {
            if (barEntry.K() == null) {
                if (barEntry.d() < this.f20564u) {
                    this.f20564u = barEntry.d();
                }
                if (barEntry.d() > this.f20563t) {
                    f10 = barEntry.d();
                }
                J1(barEntry);
            }
            if ((-barEntry.E()) < this.f20564u) {
                this.f20564u = -barEntry.E();
            }
            if (barEntry.G() > this.f20563t) {
                f10 = barEntry.G();
            }
            J1(barEntry);
            this.f20563t = f10;
            J1(barEntry);
        }
    }

    /* access modifiers changed from: protected */
    public void V1(b bVar) {
        super.Q1(bVar);
        bVar.f20573y = this.f20573y;
        bVar.f20574z = this.f20574z;
        bVar.A = this.A;
        bVar.E = this.E;
        bVar.C = this.C;
    }

    public int W0() {
        return this.C;
    }

    public int W1() {
        return this.D;
    }

    public void X1(int i10) {
        this.B = i10;
    }

    public void Y1(float f10) {
        this.A = f10;
    }

    public void Z1(int i10) {
        this.f20574z = i10;
    }

    public void a2(int i10) {
        this.C = i10;
    }

    public boolean b1() {
        return this.f20573y > 1;
    }

    public void b2(String[] strArr) {
        this.E = strArr;
    }

    public String[] c1() {
        return this.E;
    }

    public int j() {
        return this.B;
    }

    public float r0() {
        return this.A;
    }
}
