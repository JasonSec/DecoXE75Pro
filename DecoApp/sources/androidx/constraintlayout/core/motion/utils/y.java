package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.e;

public class y {

    /* renamed from: a  reason: collision with root package name */
    public float f6317a;

    /* renamed from: b  reason: collision with root package name */
    public int f6318b;

    /* renamed from: c  reason: collision with root package name */
    public int f6319c;

    /* renamed from: d  reason: collision with root package name */
    public int f6320d;

    /* renamed from: e  reason: collision with root package name */
    public int f6321e;

    public void a(e eVar) {
        this.f6318b = eVar.k();
        this.f6319c = eVar.v();
        this.f6320d = eVar.p();
        this.f6321e = eVar.g();
        this.f6317a = (float) ((int) eVar.s());
    }

    public int b() {
        return this.f6321e - this.f6319c;
    }

    public int c() {
        return this.f6320d - this.f6318b;
    }
}
