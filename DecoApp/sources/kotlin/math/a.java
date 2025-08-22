package kotlin.math;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0000X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0000X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0000X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0000X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0000X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0000X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u0012"}, d2 = {"Lkotlin/math/a;", "", "", "b", "D", "LN2", "c", "epsilon", "d", "taylor_2_bound", "e", "taylor_n_bound", "f", "upper_taylor_2_bound", "g", "upper_taylor_n_bound", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f92616a = new a();
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    public static final double f92617b = Math.log(2.0d);
    @JvmField

    /* renamed from: c  reason: collision with root package name */
    public static final double f92618c;
    @JvmField

    /* renamed from: d  reason: collision with root package name */
    public static final double f92619d;
    @JvmField

    /* renamed from: e  reason: collision with root package name */
    public static final double f92620e;
    @JvmField

    /* renamed from: f  reason: collision with root package name */
    public static final double f92621f;
    @JvmField

    /* renamed from: g  reason: collision with root package name */
    public static final double f92622g;

    static {
        double ulp = Math.ulp(1.0d);
        f92618c = ulp;
        double sqrt = Math.sqrt(ulp);
        f92619d = sqrt;
        double sqrt2 = Math.sqrt(sqrt);
        f92620e = sqrt2;
        double d10 = (double) 1;
        f92621f = d10 / sqrt;
        f92622g = d10 / sqrt2;
    }

    private a() {
    }
}
