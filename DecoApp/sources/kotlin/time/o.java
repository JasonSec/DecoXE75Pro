package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0015\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002H\u0002ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002H\u0002ø\u0001\u0001¢\u0006\u0004\b\b\u0010\u0007J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016\u0002\b\n\u0002\b!\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lkotlin/time/o;", "", "Lkotlin/time/d;", "a", "()J", "duration", "b", "(J)Lkotlin/time/o;", "d", "", "c", "e", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@ExperimentalTime
public interface o {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        public static boolean a(@NotNull o oVar) {
            return d.g0(oVar.a());
        }

        public static boolean b(@NotNull o oVar) {
            return !d.g0(oVar.a());
        }

        @NotNull
        public static o c(@NotNull o oVar, long j10) {
            return oVar.b(d.z0(j10));
        }

        @NotNull
        public static o d(@NotNull o oVar, long j10) {
            return new c(oVar, j10, (u) null);
        }
    }

    long a();

    @NotNull
    o b(long j10);

    boolean c();

    @NotNull
    o d(long j10);

    boolean e();
}
