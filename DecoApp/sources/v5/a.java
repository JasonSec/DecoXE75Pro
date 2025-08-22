package v5;

import androidx.lifecycle.LiveData;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import u5.b;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\bH\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002H\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lv5/a;", "", "Lio/reactivex/z;", "Lu5/a;", "e", "algInfo", "Lio/reactivex/a;", "n", "", "m", "Lu5/b;", "i", "p", "d", "b", "Landroidx/lifecycle/LiveData;", "c", "k", "nat_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: v5.a$a  reason: collision with other inner class name */
    public static final class C0321a {
        @NotNull
        @Deprecated
        public static z<b> a(@NotNull a aVar) {
            return a.super.i();
        }

        @NotNull
        @Deprecated
        public static z<Boolean> b(@NotNull a aVar) {
            return a.super.b();
        }

        @NotNull
        @Deprecated
        public static LiveData<Boolean> c(@NotNull a aVar) {
            return a.super.c();
        }

        @Deprecated
        public static boolean d(@NotNull a aVar) {
            return a.super.p();
        }

        @Deprecated
        public static boolean e(@NotNull a aVar) {
            return a.super.k();
        }

        @Deprecated
        public static boolean f(@NotNull a aVar) {
            return a.super.m();
        }

        @Deprecated
        public static boolean g(@NotNull a aVar) {
            return a.super.d();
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
    z<u5.a> e();

    @NotNull
    z<b> i() {
        z<b> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    boolean k() {
        return false;
    }

    boolean m() {
        return false;
    }

    @NotNull
    io.reactivex.a n(@NotNull u5.a aVar);

    boolean p() {
        return false;
    }
}
