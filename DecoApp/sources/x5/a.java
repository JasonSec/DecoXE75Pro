package x5;

import androidx.lifecycle.LiveData;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import w5.b;
import w5.c;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H&J\b\u0010\f\u001a\u00020\u000bH\u0016J\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0004H&J\u0014\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0010H&J\b\u0010\u0012\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004H&J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H&J\b\u0010\u0018\u001a\u00020\u000bH\u0016¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lx5/a;", "", "Lw5/b;", "e", "Lio/reactivex/z;", "h", "info", "Lio/reactivex/a;", "i", "Lw5/c;", "l", "", "d", "", "Lw5/a;", "a", "Landroidx/lifecycle/LiveData;", "m", "f", "j", "p", "r", "b", "c", "k", "nat_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: x5.a$a  reason: collision with other inner class name */
    public static final class C0324a {
        @Deprecated
        public static boolean a(@NotNull a aVar) {
            return a.super.k();
        }

        @Deprecated
        public static boolean b(@NotNull a aVar) {
            return a.super.f();
        }

        @Deprecated
        public static boolean c(@NotNull a aVar) {
            return a.super.j();
        }

        @Deprecated
        public static boolean d(@NotNull a aVar) {
            return a.super.r();
        }

        @Deprecated
        public static boolean e(@NotNull a aVar) {
            return a.super.d();
        }

        @Deprecated
        public static boolean f(@NotNull a aVar) {
            return a.super.p();
        }
    }

    @NotNull
    z<List<w5.a>> a();

    @NotNull
    z<Boolean> b();

    @NotNull
    LiveData<Boolean> c();

    boolean d() {
        return false;
    }

    @NotNull
    b e();

    boolean f() {
        return false;
    }

    @NotNull
    z<b> h();

    @NotNull
    io.reactivex.a i(@NotNull b bVar);

    boolean j() {
        return false;
    }

    boolean k() {
        return false;
    }

    @NotNull
    z<c> l();

    @NotNull
    LiveData<List<w5.a>> m();

    boolean p() {
        return true;
    }

    boolean r() {
        return false;
    }
}
