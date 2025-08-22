package androidx.camera.core.impl.utils;

import android.util.Rational;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.internal.utils.c;
import androidx.core.util.r;
import java.util.Comparator;

@RequiresApi(21)
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Rational f4385a = new Rational(4, 3);

    /* renamed from: b  reason: collision with root package name */
    public static final Rational f4386b = new Rational(3, 4);

    /* renamed from: c  reason: collision with root package name */
    public static final Rational f4387c = new Rational(16, 9);

    /* renamed from: d  reason: collision with root package name */
    public static final Rational f4388d = new Rational(9, 16);

    /* renamed from: e  reason: collision with root package name */
    private static final int f4389e = 16;

    @RequiresApi(21)
    /* renamed from: androidx.camera.core.impl.utils.a$a  reason: collision with other inner class name */
    public static final class C0034a implements Comparator<Rational> {

        /* renamed from: a  reason: collision with root package name */
        private Rational f4390a;

        public C0034a(@NonNull Rational rational) {
            this.f4390a = rational;
        }

        /* renamed from: a */
        public int compare(Rational rational, Rational rational2) {
            if (rational.equals(rational2)) {
                return 0;
            }
            return (int) Math.signum(Float.valueOf(Math.abs(rational.floatValue() - this.f4390a.floatValue())).floatValue() - Float.valueOf(Math.abs(rational2.floatValue() - this.f4390a.floatValue())).floatValue());
        }
    }

    private a() {
    }

    public static boolean a(@NonNull Size size, @Nullable Rational rational) {
        if (rational == null) {
            return false;
        }
        if (rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return true;
        }
        if (c.a(size) >= c.a(c.f4599b)) {
            return b(size, rational);
        }
        return false;
    }

    private static boolean b(@NonNull Size size, @NonNull Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
        int i10 = width % 16;
        if (i10 == 0 && height % 16 == 0) {
            return c(Math.max(0, height + -16), width, rational) || c(Math.max(0, width + -16), height, rational2);
        }
        if (i10 == 0) {
            return c(height, width, rational);
        }
        if (height % 16 == 0) {
            return c(width, height, rational2);
        }
        return false;
    }

    private static boolean c(int i10, int i11, Rational rational) {
        r.a(i11 % 16 == 0);
        double numerator = ((double) (i10 * rational.getNumerator())) / ((double) rational.getDenominator());
        return numerator > ((double) Math.max(0, i11 + -16)) && numerator < ((double) (i11 + 16));
    }
}
