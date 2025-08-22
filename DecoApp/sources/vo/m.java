package vo;

public abstract class m {
    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        i.C(iArr, iArr2, iArr3);
        i.B(iArr, 8, iArr2, 8, iArr3, 16);
        int g10 = i.g(iArr3, 8, iArr3, 16);
        int e10 = g10 + i.e(iArr3, 24, iArr3, 16, i.e(iArr3, 0, iArr3, 8, 0) + g10);
        int[] l10 = i.l();
        int[] l11 = i.l();
        boolean z10 = i.p(iArr, 8, iArr, 0, l10, 0) != i.p(iArr2, 8, iArr2, 0, l11, 0);
        int[] n10 = i.n();
        i.C(l10, l11, n10);
        o.p(32, e10 + (z10 ? o.l(16, n10, 0, iArr3, 8) : o.a1(16, n10, 0, iArr3, 8)), iArr3, 24);
    }

    public static void b(int[] iArr, int[] iArr2) {
        i.O(iArr, iArr2);
        i.N(iArr, 8, iArr2, 16);
        int g10 = i.g(iArr2, 8, iArr2, 16);
        int e10 = g10 + i.e(iArr2, 24, iArr2, 16, i.e(iArr2, 0, iArr2, 8, 0) + g10);
        int[] l10 = i.l();
        i.p(iArr, 8, iArr, 0, l10, 0);
        int[] n10 = i.n();
        i.O(l10, n10);
        o.p(32, e10 + o.a1(16, n10, 0, iArr2, 8), iArr2, 24);
    }
}
