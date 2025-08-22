package com.github.mikephil.charting.data;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.List;

public abstract class DataSet<T extends Entry> extends e<T> {

    /* renamed from: s  reason: collision with root package name */
    protected List<T> f20562s;

    /* renamed from: t  reason: collision with root package name */
    protected float f20563t = -3.4028235E38f;

    /* renamed from: u  reason: collision with root package name */
    protected float f20564u = Float.MAX_VALUE;

    /* renamed from: v  reason: collision with root package name */
    protected float f20565v = -3.4028235E38f;

    /* renamed from: w  reason: collision with root package name */
    protected float f20566w = Float.MAX_VALUE;

    public enum Rounding {
        UP,
        DOWN,
        CLOSEST
    }

    public DataSet(List<T> list, String str) {
        super(str);
        this.f20562s = list;
        if (list == null) {
            this.f20562s = new ArrayList();
        }
        O();
    }

    public boolean D(T t10) {
        if (t10 == null) {
            return false;
        }
        List N1 = N1();
        if (N1 == null) {
            N1 = new ArrayList();
        }
        I1(t10);
        return N1.add(t10);
    }

    /* access modifiers changed from: protected */
    public void I1(T t10) {
        if (t10 != null) {
            J1(t10);
            K1(t10);
        }
    }

    /* access modifiers changed from: protected */
    public void J1(T t10) {
        if (t10.o() < this.f20566w) {
            this.f20566w = t10.o();
        }
        if (t10.o() > this.f20565v) {
            this.f20565v = t10.o();
        }
    }

    public boolean K0(T t10) {
        List<T> list;
        if (t10 == null || (list = this.f20562s) == null) {
            return false;
        }
        boolean remove = list.remove(t10);
        if (remove) {
            O();
        }
        return remove;
    }

    /* access modifiers changed from: protected */
    public void K1(T t10) {
        if (t10.d() < this.f20564u) {
            this.f20564u = t10.d();
        }
        if (t10.d() > this.f20563t) {
            this.f20563t = t10.d();
        }
    }

    public void L(float f10, float f11) {
        List<T> list = this.f20562s;
        if (list != null && !list.isEmpty()) {
            this.f20563t = -3.4028235E38f;
            this.f20564u = Float.MAX_VALUE;
            int L0 = L0(f11, Float.NaN, Rounding.UP);
            for (int L02 = L0(f10, Float.NaN, Rounding.DOWN); L02 <= L0; L02++) {
                K1((Entry) this.f20562s.get(L02));
            }
        }
    }

    public int L0(float f10, float f11, Rounding rounding) {
        int i10;
        Entry entry;
        List<T> list = this.f20562s;
        if (list == null || list.isEmpty()) {
            return -1;
        }
        int size = this.f20562s.size() - 1;
        int i11 = 0;
        while (i11 < size) {
            int i12 = (i11 + size) / 2;
            float o10 = ((Entry) this.f20562s.get(i12)).o() - f10;
            int i13 = i12 + 1;
            float abs = Math.abs(o10);
            float abs2 = Math.abs(((Entry) this.f20562s.get(i13)).o() - f10);
            if (abs2 >= abs) {
                if (abs >= abs2) {
                    double d10 = (double) o10;
                    if (d10 < 0.0d) {
                        if (d10 >= 0.0d) {
                        }
                    }
                }
                size = i12;
            }
            i11 = i13;
        }
        if (size == -1) {
            return size;
        }
        float o11 = ((Entry) this.f20562s.get(size)).o();
        if (rounding == Rounding.UP) {
            if (o11 < f10 && size < this.f20562s.size() - 1) {
                size++;
            }
        } else if (rounding == Rounding.DOWN && o11 > f10 && size > 0) {
            size--;
        }
        if (Float.isNaN(f11)) {
            return size;
        }
        while (size > 0 && ((Entry) this.f20562s.get(size - 1)).o() == o11) {
            size--;
        }
        float d11 = ((Entry) this.f20562s.get(size)).d();
        loop2:
        while (true) {
            i10 = size;
            do {
                size++;
                if (size >= this.f20562s.size()) {
                    break loop2;
                }
                entry = (Entry) this.f20562s.get(size);
                if (entry.o() != o11) {
                    break loop2;
                }
            } while (Math.abs(entry.d() - f11) >= Math.abs(d11 - f11));
            d11 = f11;
        }
        return i10;
    }

    public abstract DataSet<T> L1();

    /* access modifiers changed from: protected */
    public void M1(DataSet dataSet) {
        super.s1(dataSet);
    }

    public List<T> N(float f10) {
        ArrayList arrayList = new ArrayList();
        int size = this.f20562s.size() - 1;
        int i10 = 0;
        while (true) {
            if (i10 > size) {
                break;
            }
            int i11 = (size + i10) / 2;
            Entry entry = (Entry) this.f20562s.get(i11);
            if (f10 == entry.o()) {
                while (i11 > 0 && ((Entry) this.f20562s.get(i11 - 1)).o() == f10) {
                    i11--;
                }
                int size2 = this.f20562s.size();
                while (i11 < size2) {
                    Entry entry2 = (Entry) this.f20562s.get(i11);
                    if (entry2.o() != f10) {
                        break;
                    }
                    arrayList.add(entry2);
                    i11++;
                }
            } else if (f10 > entry.o()) {
                i10 = i11 + 1;
            } else {
                size = i11 - 1;
            }
        }
        return arrayList;
    }

    public List<T> N1() {
        return this.f20562s;
    }

    public void O() {
        List<T> list = this.f20562s;
        if (list != null && !list.isEmpty()) {
            this.f20563t = -3.4028235E38f;
            this.f20564u = Float.MAX_VALUE;
            this.f20565v = -3.4028235E38f;
            this.f20566w = Float.MAX_VALUE;
            for (T I1 : this.f20562s) {
                I1(I1);
            }
        }
    }

    public T O0(float f10, float f11, Rounding rounding) {
        int L0 = L0(f10, f11, rounding);
        if (L0 > -1) {
            return (Entry) this.f20562s.get(L0);
        }
        return null;
    }

    public void O1(List<T> list) {
        this.f20562s = list;
        u1();
    }

    public String P1() {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DataSet, label: ");
        sb2.append(o() == null ? "" : o());
        sb2.append(", entries: ");
        sb2.append(this.f20562s.size());
        sb2.append("\n");
        stringBuffer.append(sb2.toString());
        return stringBuffer.toString();
    }

    public float Z0() {
        return this.f20565v;
    }

    public void clear() {
        this.f20562s.clear();
        u1();
    }

    public float f() {
        return this.f20563t;
    }

    public int f1() {
        return this.f20562s.size();
    }

    public int g(Entry entry) {
        return this.f20562s.indexOf(entry);
    }

    public float i0() {
        return this.f20566w;
    }

    public void k1(T t10) {
        if (t10 != null) {
            if (this.f20562s == null) {
                this.f20562s = new ArrayList();
            }
            I1(t10);
            if (this.f20562s.size() > 0) {
                List<T> list = this.f20562s;
                if (((Entry) list.get(list.size() - 1)).o() > t10.o()) {
                    this.f20562s.add(L0(t10.o(), t10.d(), Rounding.UP), t10);
                    return;
                }
            }
            this.f20562s.add(t10);
        }
    }

    public T n0(float f10, float f11) {
        return O0(f10, f11, Rounding.CLOSEST);
    }

    public float p() {
        return this.f20564u;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(P1());
        for (int i10 = 0; i10 < this.f20562s.size(); i10++) {
            stringBuffer.append(((Entry) this.f20562s.get(i10)).toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        return stringBuffer.toString();
    }

    public T w(int i10) {
        return (Entry) this.f20562s.get(i10);
    }
}
