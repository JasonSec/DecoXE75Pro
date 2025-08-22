package vo;

public abstract class k {
    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        g.A(iArr, iArr2, iArr3);
        g.z(iArr, 6, iArr2, 6, iArr3, 12);
        int e10 = g.e(iArr3, 6, iArr3, 12);
        int c10 = e10 + g.c(iArr3, 18, iArr3, 12, g.c(iArr3, 0, iArr3, 6, 0) + e10);
        int[] j10 = g.j();
        int[] j11 = g.j();
        boolean z10 = g.n(iArr, 6, iArr, 0, j10, 0) != g.n(iArr2, 6, iArr2, 0, j11, 0);
        int[] l10 = g.l();
        g.A(j10, j11, l10);
        o.p(24, c10 + (z10 ? o.l(12, l10, 0, iArr3, 6) : o.a1(12, l10, 0, iArr3, 6)), iArr3, 18);
    }

    public static void b(int[] iArr, int[] iArr2) {
        g.K(iArr, iArr2);
        g.J(iArr, 6, iArr2, 12);
        int e10 = g.e(iArr2, 6, iArr2, 12);
        int c10 = e10 + g.c(iArr2, 18, iArr2, 12, g.c(iArr2, 0, iArr2, 6, 0) + e10);
        int[] j10 = g.j();
        g.n(iArr, 6, iArr, 0, j10, 0);
        int[] l10 = g.l();
        g.K(j10, l10);
        o.p(24, c10 + o.a1(12, l10, 0, iArr2, 6), iArr2, 18);
    }
}
