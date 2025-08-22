package e6;

import androidx.lifecycle.LiveData;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0002H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016¨\u0006\u0011À\u0006\u0003"}, d2 = {"Le6/a;", "", "Lio/reactivex/z;", "", "h", "enable", "Lio/reactivex/a;", "j", "m", "", "Ld6/a;", "g", "d", "b", "Landroidx/lifecycle/LiveData;", "c", "n", "nat_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: e6.a$a  reason: collision with other inner class name */
    public static final class C0305a {
        @NotNull
        @Deprecated
        public static z<Boolean> a(@NotNull a aVar) {
            return a.super.b();
        }

        @NotNull
        @Deprecated
        public static LiveData<Boolean> b(@NotNull a aVar) {
            return a.super.c();
        }

        @NotNull
        @Deprecated
        public static z<List<d6.a>> c(@NotNull a aVar) {
            return a.super.g();
        }

        @Deprecated
        public static boolean d(@NotNull a aVar) {
            return a.super.d();
        }

        @Deprecated
        public static boolean e(@NotNull a aVar) {
            return a.super.m();
        }

        @Deprecated
        public static boolean f(@NotNull a aVar) {
            return a.super.n();
        }
    }

    @NotNull
    z<Boolean> b() {
        z<Boolean> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    @NotNull
    LiveData<Boolean> c() {
        return new androidx.lifecycle.f0();
    }

    boolean d() {
        return false;
    }

    @NotNull
    z<List<d6.a>> g() {
        z<List<d6.a>> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    @NotNull
    z<Boolean> h();

    @NotNull
    io.reactivex.a j(boolean z10);

    boolean m() {
        return false;
    }

    boolean n() {
        return false;
    }
}
