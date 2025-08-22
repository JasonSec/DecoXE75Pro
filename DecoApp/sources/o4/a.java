package o4;

import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0016¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lo4/a;", "", "Lio/reactivex/z;", "Ln4/a;", "c", "rebootScheduleBean", "Lio/reactivex/a;", "d", "", "b", "more_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: o4.a$a  reason: collision with other inner class name */
    public static final class C0309a {
        @NotNull
        @Deprecated
        public static z<Boolean> a(@NotNull a aVar) {
            return a.super.b();
        }
    }

    @NotNull
    z<Boolean> b() {
        z<Boolean> just = z.just(Boolean.TRUE);
        f0.o(just, "just(true)");
        return just;
    }

    @NotNull
    z<n4.a> c();

    @NotNull
    io.reactivex.a d(@NotNull n4.a aVar);
}
