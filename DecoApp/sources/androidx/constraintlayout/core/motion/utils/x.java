package androidx.constraintlayout.core.motion.utils;

public class x {

    /* renamed from: g  reason: collision with root package name */
    private static String f6310g = "VelocityMatrix";

    /* renamed from: a  reason: collision with root package name */
    float f6311a;

    /* renamed from: b  reason: collision with root package name */
    float f6312b;

    /* renamed from: c  reason: collision with root package name */
    float f6313c;

    /* renamed from: d  reason: collision with root package name */
    float f6314d;

    /* renamed from: e  reason: collision with root package name */
    float f6315e;

    /* renamed from: f  reason: collision with root package name */
    float f6316f;

    public void a(float f10, float f11, int i10, int i11, float[] fArr) {
        int i12 = i10;
        float f12 = fArr[0];
        float f13 = fArr[1];
        float f14 = (f10 - 0.5f) * 2.0f;
        float f15 = (f11 - 0.5f) * 2.0f;
        float f16 = f12 + this.f6313c;
        float f17 = f13 + this.f6314d;
        float f18 = f16 + (this.f6311a * f14);
        float f19 = f17 + (this.f6312b * f15);
        float radians = (float) Math.toRadians((double) this.f6315e);
        double radians2 = (double) ((float) Math.toRadians((double) this.f6316f));
        double d10 = (double) (((float) i11) * f15);
        fArr[0] = f18 + (((float) ((((double) (((float) (-i12)) * f14)) * Math.sin(radians2)) - (Math.cos(radians2) * d10))) * radians);
        fArr[1] = f19 + (radians * ((float) ((((double) (((float) i12) * f14)) * Math.cos(radians2)) - (d10 * Math.sin(radians2)))));
    }

    public void b() {
        this.f6315e = 0.0f;
        this.f6314d = 0.0f;
        this.f6313c = 0.0f;
        this.f6312b = 0.0f;
        this.f6311a = 0.0f;
    }

    public void c(h hVar, float f10) {
        if (hVar != null) {
            this.f6315e = hVar.c(f10);
        }
    }

    public void d(o oVar, float f10) {
        if (oVar != null) {
            this.f6315e = oVar.c(f10);
            this.f6316f = oVar.a(f10);
        }
    }

    public void e(h hVar, h hVar2, float f10) {
        if (hVar != null) {
            this.f6311a = hVar.c(f10);
        }
        if (hVar2 != null) {
            this.f6312b = hVar2.c(f10);
        }
    }

    public void f(o oVar, o oVar2, float f10) {
        if (oVar != null) {
            this.f6311a = oVar.c(f10);
        }
        if (oVar2 != null) {
            this.f6312b = oVar2.c(f10);
        }
    }

    public void g(h hVar, h hVar2, float f10) {
        if (hVar != null) {
            this.f6313c = hVar.c(f10);
        }
        if (hVar2 != null) {
            this.f6314d = hVar2.c(f10);
        }
    }

    public void h(o oVar, o oVar2, float f10) {
        if (oVar != null) {
            this.f6313c = oVar.c(f10);
        }
        if (oVar2 != null) {
            this.f6314d = oVar2.c(f10);
        }
    }
}
