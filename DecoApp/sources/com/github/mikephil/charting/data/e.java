package com.github.mikephil.charting.data;

import android.content.Context;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Typeface;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.l;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.k;
import java.util.ArrayList;
import java.util.List;
import o2.a;

public abstract class e<T extends Entry> implements m2.e<T> {

    /* renamed from: a  reason: collision with root package name */
    protected List<Integer> f20576a;

    /* renamed from: b  reason: collision with root package name */
    protected a f20577b;

    /* renamed from: c  reason: collision with root package name */
    protected List<a> f20578c;

    /* renamed from: d  reason: collision with root package name */
    protected List<Integer> f20579d;

    /* renamed from: e  reason: collision with root package name */
    private String f20580e;

    /* renamed from: f  reason: collision with root package name */
    protected YAxis.AxisDependency f20581f;

    /* renamed from: g  reason: collision with root package name */
    protected boolean f20582g;

    /* renamed from: h  reason: collision with root package name */
    protected transient l f20583h;

    /* renamed from: i  reason: collision with root package name */
    protected Typeface f20584i;

    /* renamed from: j  reason: collision with root package name */
    private Legend.LegendForm f20585j;

    /* renamed from: k  reason: collision with root package name */
    private float f20586k;

    /* renamed from: l  reason: collision with root package name */
    private float f20587l;

    /* renamed from: m  reason: collision with root package name */
    private DashPathEffect f20588m;

    /* renamed from: n  reason: collision with root package name */
    protected boolean f20589n;

    /* renamed from: o  reason: collision with root package name */
    protected boolean f20590o;

    /* renamed from: p  reason: collision with root package name */
    protected g f20591p;

    /* renamed from: q  reason: collision with root package name */
    protected float f20592q;

    /* renamed from: r  reason: collision with root package name */
    protected boolean f20593r;

    public e() {
        this.f20576a = null;
        this.f20577b = null;
        this.f20578c = null;
        this.f20579d = null;
        this.f20580e = "DataSet";
        this.f20581f = YAxis.AxisDependency.LEFT;
        this.f20582g = true;
        this.f20585j = Legend.LegendForm.DEFAULT;
        this.f20586k = Float.NaN;
        this.f20587l = Float.NaN;
        this.f20588m = null;
        this.f20589n = true;
        this.f20590o = true;
        this.f20591p = new g();
        this.f20592q = 17.0f;
        this.f20593r = true;
        this.f20576a = new ArrayList();
        this.f20579d = new ArrayList();
        this.f20576a.add(Integer.valueOf(Color.rgb(140, 234, 255)));
        this.f20579d.add(-16777216);
    }

    public e(String str) {
        this();
        this.f20580e = str;
    }

    public void A(boolean z10) {
        this.f20590o = z10;
    }

    public float A0() {
        return this.f20587l;
    }

    public void A1(int[] iArr, int i10) {
        v1();
        for (int i11 : iArr) {
            r1(Color.argb(i10, Color.red(i11), Color.green(i11), Color.blue(i11)));
        }
    }

    public Typeface B() {
        return this.f20584i;
    }

    public void B1(int[] iArr, Context context) {
        if (this.f20576a == null) {
            this.f20576a = new ArrayList();
        }
        this.f20576a.clear();
        for (int color : iArr) {
            this.f20576a.add(Integer.valueOf(context.getResources().getColor(color)));
        }
    }

    public void C1(Legend.LegendForm legendForm) {
        this.f20585j = legendForm;
    }

    public void D1(DashPathEffect dashPathEffect) {
        this.f20588m = dashPathEffect;
    }

    public int E(int i10) {
        List<Integer> list = this.f20579d;
        return list.get(i10 % list.size()).intValue();
    }

    public int E0(int i10) {
        List<Integer> list = this.f20576a;
        return list.get(i10 % list.size()).intValue();
    }

    public void E1(float f10) {
        this.f20587l = f10;
    }

    public boolean F(T t10) {
        for (int i10 = 0; i10 < f1(); i10++) {
            if (w(i10).equals(t10)) {
                return true;
            }
        }
        return false;
    }

    public void F1(float f10) {
        this.f20586k = f10;
    }

    public void G1(int i10, int i11) {
        this.f20577b = new a(i10, i11);
    }

    public void H(float f10) {
        this.f20592q = k.e(f10);
    }

    public void H1(List<a> list) {
        this.f20578c = list;
    }

    public List<Integer> I() {
        return this.f20576a;
    }

    public boolean J0() {
        return this.f20583h == null;
    }

    public void N0(l lVar) {
        if (lVar != null) {
            this.f20583h = lVar;
        }
    }

    public List<a> P() {
        return this.f20578c;
    }

    public boolean S() {
        return this.f20589n;
    }

    public void T0(List<Integer> list) {
        this.f20579d = list;
    }

    public YAxis.AxisDependency U() {
        return this.f20581f;
    }

    public void U0(g gVar) {
        g gVar2 = this.f20591p;
        gVar2.f20847c = gVar.f20847c;
        gVar2.f20848d = gVar.f20848d;
    }

    public boolean V(int i10) {
        return K0(w(i10));
    }

    public void W(boolean z10) {
        this.f20589n = z10;
    }

    public void b(boolean z10) {
        this.f20582g = z10;
    }

    public void d(YAxis.AxisDependency axisDependency) {
        this.f20581f = axisDependency;
    }

    public g g1() {
        return this.f20591p;
    }

    public int getColor() {
        return this.f20576a.get(0).intValue();
    }

    public boolean i1() {
        return this.f20582g;
    }

    public boolean isVisible() {
        return this.f20593r;
    }

    public boolean k0(float f10) {
        return K0(n0(f10, Float.NaN));
    }

    public a l1(int i10) {
        List<a> list = this.f20578c;
        return list.get(i10 % list.size());
    }

    public Legend.LegendForm m() {
        return this.f20585j;
    }

    public DashPathEffect m0() {
        return this.f20588m;
    }

    public void n1(String str) {
        this.f20580e = str;
    }

    public String o() {
        return this.f20580e;
    }

    public boolean p0() {
        return this.f20590o;
    }

    public void q0(Typeface typeface) {
        this.f20584i = typeface;
    }

    public void r1(int i10) {
        if (this.f20576a == null) {
            this.f20576a = new ArrayList();
        }
        this.f20576a.add(Integer.valueOf(i10));
    }

    public boolean removeFirst() {
        if (f1() > 0) {
            return K0(w(0));
        }
        return false;
    }

    public boolean removeLast() {
        if (f1() > 0) {
            return K0(w(f1() - 1));
        }
        return false;
    }

    public int s(int i10) {
        for (int i11 = 0; i11 < f1(); i11++) {
            if (((float) i10) == w(i11).o()) {
                return i11;
            }
        }
        return -1;
    }

    public int s0() {
        return this.f20579d.get(0).intValue();
    }

    /* access modifiers changed from: protected */
    public void s1(e eVar) {
        eVar.f20581f = this.f20581f;
        eVar.f20576a = this.f20576a;
        eVar.f20590o = this.f20590o;
        eVar.f20589n = this.f20589n;
        eVar.f20585j = this.f20585j;
        eVar.f20588m = this.f20588m;
        eVar.f20587l = this.f20587l;
        eVar.f20586k = this.f20586k;
        eVar.f20577b = this.f20577b;
        eVar.f20578c = this.f20578c;
        eVar.f20582g = this.f20582g;
        eVar.f20591p = this.f20591p;
        eVar.f20579d = this.f20579d;
        eVar.f20583h = this.f20583h;
        eVar.f20579d = this.f20579d;
        eVar.f20592q = this.f20592q;
        eVar.f20593r = this.f20593r;
    }

    public void setVisible(boolean z10) {
        this.f20593r = z10;
    }

    public List<Integer> t1() {
        return this.f20579d;
    }

    public l u() {
        return J0() ? k.s() : this.f20583h;
    }

    public a u0() {
        return this.f20577b;
    }

    public void u1() {
        O();
    }

    public void v1() {
        if (this.f20576a == null) {
            this.f20576a = new ArrayList();
        }
        this.f20576a.clear();
    }

    public void w0(int i10) {
        this.f20579d.clear();
        this.f20579d.add(Integer.valueOf(i10));
    }

    public void w1(int i10) {
        v1();
        this.f20576a.add(Integer.valueOf(i10));
    }

    public float x() {
        return this.f20586k;
    }

    public void x1(int i10, int i11) {
        w1(Color.argb(i11, Color.red(i10), Color.green(i10), Color.blue(i10)));
    }

    public float y0() {
        return this.f20592q;
    }

    public void y1(List<Integer> list) {
        this.f20576a = list;
    }

    public void z1(int... iArr) {
        this.f20576a = com.github.mikephil.charting.utils.a.c(iArr);
    }
}
