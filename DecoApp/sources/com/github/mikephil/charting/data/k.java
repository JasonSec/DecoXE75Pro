package com.github.mikephil.charting.data;

import android.graphics.Typeface;
import android.util.Log;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.formatter.l;
import com.github.mikephil.charting.highlight.d;
import java.util.ArrayList;
import java.util.List;
import m2.e;

public abstract class k<T extends e<? extends Entry>> {

    /* renamed from: a  reason: collision with root package name */
    protected float f20606a;

    /* renamed from: b  reason: collision with root package name */
    protected float f20607b;

    /* renamed from: c  reason: collision with root package name */
    protected float f20608c;

    /* renamed from: d  reason: collision with root package name */
    protected float f20609d;

    /* renamed from: e  reason: collision with root package name */
    protected float f20610e;

    /* renamed from: f  reason: collision with root package name */
    protected float f20611f;

    /* renamed from: g  reason: collision with root package name */
    protected float f20612g;

    /* renamed from: h  reason: collision with root package name */
    protected float f20613h;

    /* renamed from: i  reason: collision with root package name */
    protected List<T> f20614i;

    public k() {
        this.f20606a = -3.4028235E38f;
        this.f20607b = Float.MAX_VALUE;
        this.f20608c = -3.4028235E38f;
        this.f20609d = Float.MAX_VALUE;
        this.f20610e = -3.4028235E38f;
        this.f20611f = Float.MAX_VALUE;
        this.f20612g = -3.4028235E38f;
        this.f20613h = Float.MAX_VALUE;
        this.f20614i = new ArrayList();
    }

    public k(List<T> list) {
        this.f20606a = -3.4028235E38f;
        this.f20607b = Float.MAX_VALUE;
        this.f20608c = -3.4028235E38f;
        this.f20609d = Float.MAX_VALUE;
        this.f20610e = -3.4028235E38f;
        this.f20611f = Float.MAX_VALUE;
        this.f20612g = -3.4028235E38f;
        this.f20613h = Float.MAX_VALUE;
        this.f20614i = list;
        E();
    }

    public k(T... tArr) {
        this.f20606a = -3.4028235E38f;
        this.f20607b = Float.MAX_VALUE;
        this.f20608c = -3.4028235E38f;
        this.f20609d = Float.MAX_VALUE;
        this.f20610e = -3.4028235E38f;
        this.f20611f = Float.MAX_VALUE;
        this.f20612g = -3.4028235E38f;
        this.f20613h = Float.MAX_VALUE;
        this.f20614i = c(tArr);
        E();
    }

    private List<T> c(T[] tArr) {
        ArrayList arrayList = new ArrayList();
        for (T add : tArr) {
            arrayList.add(add);
        }
        return arrayList;
    }

    public float A(YAxis.AxisDependency axisDependency) {
        if (axisDependency == YAxis.AxisDependency.LEFT) {
            float f10 = this.f20610e;
            return f10 == -3.4028235E38f ? this.f20612g : f10;
        }
        float f11 = this.f20612g;
        return f11 == -3.4028235E38f ? this.f20610e : f11;
    }

    public float B() {
        return this.f20607b;
    }

    public float C(YAxis.AxisDependency axisDependency) {
        if (axisDependency == YAxis.AxisDependency.LEFT) {
            float f10 = this.f20611f;
            return f10 == Float.MAX_VALUE ? this.f20613h : f10;
        }
        float f11 = this.f20613h;
        return f11 == Float.MAX_VALUE ? this.f20611f : f11;
    }

    public boolean D() {
        for (T i12 : this.f20614i) {
            if (!i12.i1()) {
                return false;
            }
        }
        return true;
    }

    public void E() {
        d();
    }

    public boolean F(int i10) {
        if (i10 >= this.f20614i.size() || i10 < 0) {
            return false;
        }
        return G((e) this.f20614i.get(i10));
    }

    public boolean G(T t10) {
        if (t10 == null) {
            return false;
        }
        boolean remove = this.f20614i.remove(t10);
        if (remove) {
            d();
        }
        return remove;
    }

    public boolean H(float f10, int i10) {
        Entry n02;
        if (i10 < this.f20614i.size() && (n02 = ((e) this.f20614i.get(i10)).n0(f10, Float.NaN)) != null) {
            return I(n02, i10);
        }
        return false;
    }

    public boolean I(Entry entry, int i10) {
        e eVar;
        if (entry == null || i10 >= this.f20614i.size() || (eVar = (e) this.f20614i.get(i10)) == null) {
            return false;
        }
        boolean K0 = eVar.K0(entry);
        if (K0) {
            d();
        }
        return K0;
    }

    public void J(boolean z10) {
        for (T W : this.f20614i) {
            W.W(z10);
        }
    }

    public void K(boolean z10) {
        for (T b10 : this.f20614i) {
            b10.b(z10);
        }
    }

    public void L(l lVar) {
        if (lVar != null) {
            for (T N0 : this.f20614i) {
                N0.N0(lVar);
            }
        }
    }

    public void M(int i10) {
        for (T w02 : this.f20614i) {
            w02.w0(i10);
        }
    }

    public void N(List<Integer> list) {
        for (T T0 : this.f20614i) {
            T0.T0(list);
        }
    }

    public void O(float f10) {
        for (T H : this.f20614i) {
            H.H(f10);
        }
    }

    public void P(Typeface typeface) {
        for (T q02 : this.f20614i) {
            q02.q0(typeface);
        }
    }

    public void a(T t10) {
        if (t10 != null) {
            f(t10);
            this.f20614i.add(t10);
        }
    }

    public void b(Entry entry, int i10) {
        if (this.f20614i.size() <= i10 || i10 < 0) {
            Log.e("addEntry", "Cannot add Entry because dataSetIndex too high or too low.");
            return;
        }
        e eVar = (e) this.f20614i.get(i10);
        if (eVar.D(entry)) {
            e(entry, eVar.U());
        }
    }

    /* access modifiers changed from: protected */
    public void d() {
        List<T> list = this.f20614i;
        if (list != null) {
            this.f20606a = -3.4028235E38f;
            this.f20607b = Float.MAX_VALUE;
            this.f20608c = -3.4028235E38f;
            this.f20609d = Float.MAX_VALUE;
            for (T f10 : list) {
                f(f10);
            }
            this.f20610e = -3.4028235E38f;
            this.f20611f = Float.MAX_VALUE;
            this.f20612g = -3.4028235E38f;
            this.f20613h = Float.MAX_VALUE;
            e t10 = t(this.f20614i);
            if (t10 != null) {
                this.f20610e = t10.f();
                this.f20611f = t10.p();
                for (T t11 : this.f20614i) {
                    if (t11.U() == YAxis.AxisDependency.LEFT) {
                        if (t11.p() < this.f20611f) {
                            this.f20611f = t11.p();
                        }
                        if (t11.f() > this.f20610e) {
                            this.f20610e = t11.f();
                        }
                    }
                }
            }
            e u10 = u(this.f20614i);
            if (u10 != null) {
                this.f20612g = u10.f();
                this.f20613h = u10.p();
                for (T t12 : this.f20614i) {
                    if (t12.U() == YAxis.AxisDependency.RIGHT) {
                        if (t12.p() < this.f20613h) {
                            this.f20613h = t12.p();
                        }
                        if (t12.f() > this.f20612g) {
                            this.f20612g = t12.f();
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e(Entry entry, YAxis.AxisDependency axisDependency) {
        if (this.f20606a < entry.d()) {
            this.f20606a = entry.d();
        }
        if (this.f20607b > entry.d()) {
            this.f20607b = entry.d();
        }
        if (this.f20608c < entry.o()) {
            this.f20608c = entry.o();
        }
        if (this.f20609d > entry.o()) {
            this.f20609d = entry.o();
        }
        if (axisDependency == YAxis.AxisDependency.LEFT) {
            if (this.f20610e < entry.d()) {
                this.f20610e = entry.d();
            }
            if (this.f20611f > entry.d()) {
                this.f20611f = entry.d();
                return;
            }
            return;
        }
        if (this.f20612g < entry.d()) {
            this.f20612g = entry.d();
        }
        if (this.f20613h > entry.d()) {
            this.f20613h = entry.d();
        }
    }

    /* access modifiers changed from: protected */
    public void f(T t10) {
        if (this.f20606a < t10.f()) {
            this.f20606a = t10.f();
        }
        if (this.f20607b > t10.p()) {
            this.f20607b = t10.p();
        }
        if (this.f20608c < t10.Z0()) {
            this.f20608c = t10.Z0();
        }
        if (this.f20609d > t10.i0()) {
            this.f20609d = t10.i0();
        }
        if (t10.U() == YAxis.AxisDependency.LEFT) {
            if (this.f20610e < t10.f()) {
                this.f20610e = t10.f();
            }
            if (this.f20611f > t10.p()) {
                this.f20611f = t10.p();
                return;
            }
            return;
        }
        if (this.f20612g < t10.f()) {
            this.f20612g = t10.f();
        }
        if (this.f20613h > t10.p()) {
            this.f20613h = t10.p();
        }
    }

    public void g(float f10, float f11) {
        for (T L : this.f20614i) {
            L.L(f10, f11);
        }
        d();
    }

    public void h() {
        List<T> list = this.f20614i;
        if (list != null) {
            list.clear();
        }
        E();
    }

    public boolean i(T t10) {
        for (T equals : this.f20614i) {
            if (equals.equals(t10)) {
                return true;
            }
        }
        return false;
    }

    public int[] j() {
        if (this.f20614i == null) {
            return null;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f20614i.size(); i11++) {
            i10 += ((e) this.f20614i.get(i11)).I().size();
        }
        int[] iArr = new int[i10];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f20614i.size(); i13++) {
            for (Integer intValue : ((e) this.f20614i.get(i13)).I()) {
                iArr[i12] = intValue.intValue();
                i12++;
            }
        }
        return iArr;
    }

    public T k(int i10) {
        List<T> list = this.f20614i;
        if (list == null || i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return (e) this.f20614i.get(i10);
    }

    public T l(String str, boolean z10) {
        int o10 = o(this.f20614i, str, z10);
        if (o10 < 0 || o10 >= this.f20614i.size()) {
            return null;
        }
        return (e) this.f20614i.get(o10);
    }

    public int m() {
        List<T> list = this.f20614i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public T n(Entry entry) {
        if (entry == null) {
            return null;
        }
        for (int i10 = 0; i10 < this.f20614i.size(); i10++) {
            T t10 = (e) this.f20614i.get(i10);
            for (int i11 = 0; i11 < t10.f1(); i11++) {
                if (entry.n(t10.n0(entry.o(), entry.d()))) {
                    return t10;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public int o(List<T> list, String str, boolean z10) {
        int i10 = 0;
        if (z10) {
            while (i10 < list.size()) {
                if (str.equalsIgnoreCase(((e) list.get(i10)).o())) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        while (i10 < list.size()) {
            if (str.equals(((e) list.get(i10)).o())) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public String[] p() {
        String[] strArr = new String[this.f20614i.size()];
        for (int i10 = 0; i10 < this.f20614i.size(); i10++) {
            strArr[i10] = ((e) this.f20614i.get(i10)).o();
        }
        return strArr;
    }

    public List<T> q() {
        return this.f20614i;
    }

    public int r() {
        int i10 = 0;
        for (T f12 : this.f20614i) {
            i10 += f12.f1();
        }
        return i10;
    }

    public Entry s(d dVar) {
        if (dVar.d() >= this.f20614i.size()) {
            return null;
        }
        return ((e) this.f20614i.get(dVar.d())).n0(dVar.h(), dVar.j());
    }

    /* access modifiers changed from: protected */
    public T t(List<T> list) {
        for (T t10 : list) {
            if (t10.U() == YAxis.AxisDependency.LEFT) {
                return t10;
            }
        }
        return null;
    }

    public T u(List<T> list) {
        for (T t10 : list) {
            if (t10.U() == YAxis.AxisDependency.RIGHT) {
                return t10;
            }
        }
        return null;
    }

    public int v(T t10) {
        return this.f20614i.indexOf(t10);
    }

    public T w() {
        List<T> list = this.f20614i;
        if (list == null || list.isEmpty()) {
            return null;
        }
        T t10 = (e) this.f20614i.get(0);
        for (T t11 : this.f20614i) {
            if (t11.f1() > t10.f1()) {
                t10 = t11;
            }
        }
        return t10;
    }

    public float x() {
        return this.f20608c;
    }

    public float y() {
        return this.f20609d;
    }

    public float z() {
        return this.f20606a;
    }
}
