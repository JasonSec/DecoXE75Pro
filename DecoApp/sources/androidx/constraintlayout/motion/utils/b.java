package androidx.constraintlayout.motion.utils;

import androidx.constraintlayout.core.motion.utils.p;
import androidx.constraintlayout.core.motion.utils.r;
import androidx.constraintlayout.core.motion.utils.s;
import androidx.constraintlayout.motion.widget.q;

public class b extends q {

    /* renamed from: a  reason: collision with root package name */
    private s f6858a;

    /* renamed from: b  reason: collision with root package name */
    private p f6859b;

    /* renamed from: c  reason: collision with root package name */
    private r f6860c;

    public b() {
        s sVar = new s();
        this.f6858a = sVar;
        this.f6860c = sVar;
    }

    public float a() {
        return this.f6860c.a();
    }

    public void b(float f10, float f11, float f12, float f13, float f14, float f15) {
        s sVar = this.f6858a;
        this.f6860c = sVar;
        sVar.f(f10, f11, f12, f13, f14, f15);
    }

    public String c(String str, float f10) {
        return this.f6860c.c(str, f10);
    }

    public float d(float f10) {
        return this.f6860c.b(f10);
    }

    public boolean e() {
        return this.f6860c.d();
    }

    public void f(float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i10) {
        if (this.f6859b == null) {
            this.f6859b = new p();
        }
        p pVar = this.f6859b;
        this.f6860c = pVar;
        pVar.h(f10, f11, f12, f13, f14, f15, f16, i10);
    }

    public float getInterpolation(float f10) {
        return this.f6860c.getInterpolation(f10);
    }
}
