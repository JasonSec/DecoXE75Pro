package hb;

import com.tplink.base.ndt7.NDTTest;
import gb.d;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\bH\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bH\u0007J\u0006\u0010\u000e\u001a\u00020\u0002¨\u0006\u0011"}, d2 = {"Lhb/a;", "", "", "startTime", "", "numBytes", "Lcom/tplink/base/ndt7/NDTTest$TestType;", "testType", "Lgb/d;", "d", "clientResponse", "", "a", "b", "c", "<init>", "()V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f47960a = new a();

    private a() {
    }

    @JvmStatic
    @NotNull
    public static final String a(@NotNull d dVar) {
        f0.p(dVar, "clientResponse");
        double f10 = dVar.f().f();
        s0 s0Var = s0.f92571a;
        String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(((f10 / (((double) dVar.f().e()) / 1000000.0d)) * ((double) 8)) / 1000000.0d)}, 1));
        f0.o(format, "format(format, *args)");
        return format;
    }

    @JvmStatic
    public static final double b(@NotNull d dVar) {
        f0.p(dVar, "clientResponse");
        return ((dVar.f().f() / (((double) dVar.f().e()) / 1000000.0d)) * ((double) 8)) / 1000000.0d;
    }

    @JvmStatic
    @NotNull
    public static final d d(long j10, double d10, @NotNull NDTTest.TestType testType) {
        f0.p(testType, "testType");
        return new d(new gb.a(f47960a.c() - j10, d10), (String) null, testType.getValue(), 2, (u) null);
    }

    public final long c() {
        return System.nanoTime() / ((long) 1000);
    }
}
