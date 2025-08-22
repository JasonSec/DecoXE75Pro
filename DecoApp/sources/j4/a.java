package j4;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.advanced.more.led.model.LEDStatusTipType;
import com.tplink.apps.data.advanced.more.led.model.b;
import com.tplink.apps.data.advanced.more.led.model.c;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\bH\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002H\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00022\u0006\u0010\r\u001a\u00020\fH\u0016J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lj4/a;", "", "Lio/reactivex/z;", "Lcom/tplink/apps/data/advanced/more/led/model/c;", "l", "ledControlBean", "Lio/reactivex/a;", "o", "", "g", "Lcom/tplink/apps/data/advanced/more/led/model/b;", "h", "", "functionName", "Lcom/tplink/apps/data/advanced/more/led/model/a;", "n", "Landroidx/lifecycle/LiveData;", "j", "i", "Lcom/tplink/apps/data/advanced/more/led/model/LEDStatusTipType;", "k", "isReadOnly", "more_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: j4.a$a  reason: collision with other inner class name */
    public static final class C0307a {
        @NotNull
        @Deprecated
        public static z<com.tplink.apps.data.advanced.more.led.model.a> a(@NotNull a aVar, @NotNull String str) {
            f0.p(str, "functionName");
            return a.super.n(str);
        }

        @NotNull
        @Deprecated
        public static z<b> b(@NotNull a aVar) {
            return a.super.h();
        }

        @NotNull
        @Deprecated
        public static LiveData<b> c(@NotNull a aVar) {
            return a.super.j();
        }

        @NotNull
        @Deprecated
        public static LEDStatusTipType d(@NotNull a aVar) {
            return a.super.k();
        }

        @Deprecated
        public static boolean e(@NotNull a aVar) {
            return a.super.g();
        }

        @Deprecated
        public static boolean f(@NotNull a aVar) {
            return a.super.i();
        }

        @Deprecated
        public static boolean g(@NotNull a aVar) {
            return a.super.isReadOnly();
        }
    }

    boolean g() {
        return false;
    }

    @NotNull
    z<b> h() {
        z<b> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    boolean i() {
        return false;
    }

    boolean isReadOnly() {
        return false;
    }

    @NotNull
    LiveData<b> j() {
        return new androidx.lifecycle.f0();
    }

    @NotNull
    LEDStatusTipType k() {
        return LEDStatusTipType.NONE;
    }

    @NotNull
    z<c> l();

    @NotNull
    z<com.tplink.apps.data.advanced.more.led.model.a> n(@NotNull String str) {
        f0.p(str, "functionName");
        z<com.tplink.apps.data.advanced.more.led.model.a> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    @NotNull
    io.reactivex.a o(@NotNull c cVar);
}
