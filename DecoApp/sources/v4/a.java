package v4;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.internet.wan.model.IPv4Lan;
import com.tplink.apps.data.internet.wan.model.d;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&J\b\u0010\r\u001a\u00020\fH&J\b\u0010\u000e\u001a\u00020\fH&J\b\u0010\u000f\u001a\u00020\u0007H&J\b\u0010\u0010\u001a\u00020\u0007H&J\b\u0010\u0011\u001a\u00020\u0007H&J\b\u0010\u0012\u001a\u00020\u0007H&J\b\u0010\u0013\u001a\u00020\u0007H&J\b\u0010\u0014\u001a\u00020\u0007H&J\b\u0010\u0015\u001a\u00020\u0007H&J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0007H\u0016¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lv4/a;", "", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/internet/wan/model/d;", "p", "Lcom/tplink/apps/data/internet/wan/model/IPv4Lan;", "K", "", "enable", "Lio/reactivex/a;", "i", "r", "Lkotlin/d1;", "L", "T", "E", "l", "u", "z", "P", "S", "q", "c", "d", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: v4.a$a  reason: collision with other inner class name */
    public static final class C0320a {
        @Deprecated
        public static boolean a(@NotNull a aVar) {
            return a.super.d();
        }

        @Deprecated
        public static boolean b(@NotNull a aVar) {
            return a.super.b();
        }

        @Deprecated
        public static boolean c(@NotNull a aVar) {
            return a.super.c();
        }
    }

    boolean E();

    @Nullable
    IPv4Lan K();

    void L();

    boolean P();

    boolean S();

    void T();

    boolean b() {
        return false;
    }

    boolean c() {
        return false;
    }

    boolean d() {
        return false;
    }

    @NotNull
    io.reactivex.a i(boolean z10);

    boolean l();

    @NotNull
    LiveData<d> p();

    boolean q();

    @NotNull
    io.reactivex.a r(boolean z10);

    boolean u();

    boolean z();
}
