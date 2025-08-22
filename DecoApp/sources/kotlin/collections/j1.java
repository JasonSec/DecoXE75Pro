package kotlin.collections;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.a1;
import kotlin.e1;
import kotlin.jvm.internal.f0;
import kotlin.m0;
import kotlin.q0;
import kotlin.u0;
import kotlin.z0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a*\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a*\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a*\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a*\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a*\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a*\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a*\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\t\u001a*\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u000e\u001a*\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0013\u001a*\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0018\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lkotlin/m0;", "array", "", "left", "right", "b", "([BII)I", "Lkotlin/d1;", "f", "([BII)V", "Lkotlin/a1;", "c", "([SII)I", "g", "([SII)V", "Lkotlin/q0;", "d", "([III)I", "h", "([III)V", "Lkotlin/u0;", "a", "([JII)I", "e", "([JII)V", "fromIndex", "toIndex", "j", "k", "l", "i", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class j1 {
    @ExperimentalUnsignedTypes
    private static final int a(long[] jArr, int i10, int i11) {
        long s10 = u0.s(jArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (e1.g(u0.s(jArr, i10), s10) < 0) {
                i10++;
            }
            while (e1.g(u0.s(jArr, i11), s10) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                long s11 = u0.s(jArr, i10);
                u0.H(jArr, i10, u0.s(jArr, i11));
                u0.H(jArr, i11, s11);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    @ExperimentalUnsignedTypes
    private static final int b(byte[] bArr, int i10, int i11) {
        byte b10;
        byte s10 = m0.s(bArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (true) {
                b10 = s10 & 255;
                if (f0.t(m0.s(bArr, i10) & 255, b10) >= 0) {
                    break;
                }
                i10++;
            }
            while (f0.t(m0.s(bArr, i11) & 255, b10) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                byte s11 = m0.s(bArr, i10);
                m0.H(bArr, i10, m0.s(bArr, i11));
                m0.H(bArr, i11, s11);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    @ExperimentalUnsignedTypes
    private static final int c(short[] sArr, int i10, int i11) {
        short s10;
        short s11 = a1.s(sArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (true) {
                short s12 = a1.s(sArr, i10) & z0.f92958d;
                s10 = s11 & z0.f92958d;
                if (f0.t(s12, s10) >= 0) {
                    break;
                }
                i10++;
            }
            while (f0.t(a1.s(sArr, i11) & z0.f92958d, s10) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                short s13 = a1.s(sArr, i10);
                a1.H(sArr, i10, a1.s(sArr, i11));
                a1.H(sArr, i11, s13);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    @ExperimentalUnsignedTypes
    private static final int d(int[] iArr, int i10, int i11) {
        int s10 = q0.s(iArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (e1.c(q0.s(iArr, i10), s10) < 0) {
                i10++;
            }
            while (e1.c(q0.s(iArr, i11), s10) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                int s11 = q0.s(iArr, i10);
                q0.H(iArr, i10, q0.s(iArr, i11));
                q0.H(iArr, i11, s11);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    @ExperimentalUnsignedTypes
    private static final void e(long[] jArr, int i10, int i11) {
        int a10 = a(jArr, i10, i11);
        int i12 = a10 - 1;
        if (i10 < i12) {
            e(jArr, i10, i12);
        }
        if (a10 < i11) {
            e(jArr, a10, i11);
        }
    }

    @ExperimentalUnsignedTypes
    private static final void f(byte[] bArr, int i10, int i11) {
        int b10 = b(bArr, i10, i11);
        int i12 = b10 - 1;
        if (i10 < i12) {
            f(bArr, i10, i12);
        }
        if (b10 < i11) {
            f(bArr, b10, i11);
        }
    }

    @ExperimentalUnsignedTypes
    private static final void g(short[] sArr, int i10, int i11) {
        int c10 = c(sArr, i10, i11);
        int i12 = c10 - 1;
        if (i10 < i12) {
            g(sArr, i10, i12);
        }
        if (c10 < i11) {
            g(sArr, c10, i11);
        }
    }

    @ExperimentalUnsignedTypes
    private static final void h(int[] iArr, int i10, int i11) {
        int d10 = d(iArr, i10, i11);
        int i12 = d10 - 1;
        if (i10 < i12) {
            h(iArr, i10, i12);
        }
        if (d10 < i11) {
            h(iArr, d10, i11);
        }
    }

    @ExperimentalUnsignedTypes
    public static final void i(@NotNull long[] jArr, int i10, int i11) {
        f0.p(jArr, "array");
        e(jArr, i10, i11 - 1);
    }

    @ExperimentalUnsignedTypes
    public static final void j(@NotNull byte[] bArr, int i10, int i11) {
        f0.p(bArr, "array");
        f(bArr, i10, i11 - 1);
    }

    @ExperimentalUnsignedTypes
    public static final void k(@NotNull short[] sArr, int i10, int i11) {
        f0.p(sArr, "array");
        g(sArr, i10, i11 - 1);
    }

    @ExperimentalUnsignedTypes
    public static final void l(@NotNull int[] iArr, int i10, int i11) {
        f0.p(iArr, "array");
        h(iArr, i10, i11 - 1);
    }
}
