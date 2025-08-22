package cp;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.util.a;

public class h implements AlgorithmParameterSpec {

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f98667b = {6, 12, 17, 22, 33};

    /* renamed from: a  reason: collision with root package name */
    private int[] f98668a;

    public h() {
        this.f98668a = f98667b;
    }

    public h(int[] iArr) {
        this.f98668a = iArr;
        a();
    }

    private void a() {
        int[] iArr;
        int i10;
        int[] iArr2 = this.f98668a;
        if (iArr2 == null) {
            throw new IllegalArgumentException("no layers defined.");
        } else if (iArr2.length > 1) {
            int i11 = 0;
            do {
                iArr = this.f98668a;
                if (i11 < iArr.length - 1) {
                    i10 = iArr[i11];
                    i11++;
                } else {
                    return;
                }
            } while (i10 < iArr[i11]);
            throw new IllegalArgumentException("v[i] has to be smaller than v[i+1]");
        } else {
            throw new IllegalArgumentException("Rainbow needs at least 1 layer, such that v1 < v2.");
        }
    }

    public int b() {
        int[] iArr = this.f98668a;
        return iArr[iArr.length - 1] - iArr[0];
    }

    public int c() {
        return this.f98668a.length - 1;
    }

    public int[] d() {
        return a.s(this.f98668a);
    }
}
