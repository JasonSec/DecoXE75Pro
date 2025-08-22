package androidx.camera.extensions.internal;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.alibaba.android.arouter.utils.b;
import com.google.auto.value.AutoValue;
import java.math.BigInteger;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RequiresApi(21)
@AutoValue
public abstract class o implements Comparable<o> {

    /* renamed from: a  reason: collision with root package name */
    public static final o f5067a = g(1, 0, 0, "");

    /* renamed from: b  reason: collision with root package name */
    public static final o f5068b = g(1, 1, 0, "");

    /* renamed from: c  reason: collision with root package name */
    public static final o f5069c = g(1, 2, 0, "");

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f5070d = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:\\-(.+))?");

    o() {
    }

    @NonNull
    public static o g(int i10, int i11, int i12, @NonNull String str) {
        return new f(i10, i11, i12, str);
    }

    private static BigInteger h(o oVar) {
        return BigInteger.valueOf((long) oVar.k()).shiftLeft(32).or(BigInteger.valueOf((long) oVar.l())).shiftLeft(32).or(BigInteger.valueOf((long) oVar.m()));
    }

    @Nullable
    public static o p(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = f5070d.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        return g(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Integer.parseInt(matcher.group(3)), matcher.group(4) != null ? matcher.group(4) : "");
    }

    public int a(int i10) {
        return c(i10, 0);
    }

    public int c(int i10, int i11) {
        return k() == i10 ? Integer.compare(l(), i11) : Integer.compare(k(), i10);
    }

    /* renamed from: e */
    public int compareTo(@NonNull o oVar) {
        return h(this).compareTo(h(oVar));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Objects.equals(Integer.valueOf(k()), Integer.valueOf(oVar.k())) && Objects.equals(Integer.valueOf(l()), Integer.valueOf(oVar.l())) && Objects.equals(Integer.valueOf(m()), Integer.valueOf(oVar.m()));
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(k()), Integer.valueOf(l()), Integer.valueOf(m())});
    }

    /* access modifiers changed from: package-private */
    public abstract String j();

    public abstract int k();

    /* access modifiers changed from: package-private */
    public abstract int l();

    /* access modifiers changed from: package-private */
    public abstract int m();

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(k() + b.f17338h + l() + b.f17338h + m());
        if (!TextUtils.isEmpty(j())) {
            sb2.append("-" + j());
        }
        return sb2.toString();
    }
}
