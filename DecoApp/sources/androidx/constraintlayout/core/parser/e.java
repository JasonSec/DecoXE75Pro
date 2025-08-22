package androidx.constraintlayout.core.parser;

public class e extends c {

    /* renamed from: h  reason: collision with root package name */
    float f6342h;

    public e(float f10) {
        super((char[]) null);
        this.f6342h = f10;
    }

    public e(char[] cArr) {
        super(cArr);
        this.f6342h = Float.NaN;
    }

    public static c K(char[] cArr) {
        return new e(cArr);
    }

    /* access modifiers changed from: protected */
    public String H(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        b(sb2, i10);
        float k10 = k();
        int i12 = (int) k10;
        if (((float) i12) == k10) {
            sb2.append(i12);
        } else {
            sb2.append(k10);
        }
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public String J() {
        float k10 = k();
        int i10 = (int) k10;
        if (((float) i10) == k10) {
            return "" + i10;
        }
        return "" + k10;
    }

    public boolean L() {
        float k10 = k();
        return ((float) ((int) k10)) == k10;
    }

    public void Q(float f10) {
        this.f6342h = f10;
    }

    public float k() {
        if (Float.isNaN(this.f6342h)) {
            this.f6342h = Float.parseFloat(c());
        }
        return this.f6342h;
    }

    public int m() {
        if (Float.isNaN(this.f6342h)) {
            this.f6342h = (float) Integer.parseInt(c());
        }
        return (int) this.f6342h;
    }
}
