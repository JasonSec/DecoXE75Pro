package r4;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.data.ecomode.advanced.model.b;
import com.tplink.apps.data.ecomode.advanced.model.c;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\r\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH&J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H&J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014H&J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H&J\b\u0010\u0018\u001a\u00020\u0017H&J\b\u0010\u0019\u001a\u00020\u0017H\u0016J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0002H\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014H\u0016J\u001e\u0010\u001e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001d0\u0014H\u0016J\b\u0010\u001f\u001a\u00020\u0017H\u0016J\u0010\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0017H\u0016J\b\u0010#\u001a\u00020\u0017H\u0016J\b\u0010$\u001a\u00020\u0017H\u0016¨\u0006%À\u0006\u0003"}, d2 = {"Lr4/a;", "", "Lio/reactivex/z;", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "r", "modeSettingsInfo", "Lio/reactivex/a;", "j", "Lcom/tplink/apps/data/ecomode/advanced/model/c;", "x", "", "deviceId", "A", "f", "Lcom/tplink/apps/data/ecomode/advanced/model/a;", "ecoModeChangeMode", "y", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "ecoModeSetSchedule", "h", "Landroidx/lifecycle/LiveData;", "p", "q", "", "k", "t", "Lcom/tplink/apps/data/ecomode/advanced/model/b;", "w", "o", "Lkotlin/Pair;", "i", "b", "isExpanded", "Lkotlin/d1;", "c", "g", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: r4.a$a  reason: collision with other inner class name */
    public static final class C0315a {
        @NotNull
        @Deprecated
        public static z<c> a(@NotNull a aVar, @Nullable String str) {
            return a.super.A(str);
        }

        @NotNull
        @Deprecated
        public static LiveData<Pair<String, c>> b(@NotNull a aVar) {
            return a.super.i();
        }

        @Deprecated
        public static boolean c(@NotNull a aVar) {
            return a.super.b();
        }

        @NotNull
        @Deprecated
        public static LiveData<b> d(@NotNull a aVar) {
            return a.super.o();
        }

        @NotNull
        @Deprecated
        public static z<b> e(@NotNull a aVar) {
            return a.super.w();
        }

        @Deprecated
        public static boolean f(@NotNull a aVar) {
            return a.super.t();
        }

        @Deprecated
        public static boolean g(@NotNull a aVar) {
            return a.super.a();
        }

        @Deprecated
        public static boolean h(@NotNull a aVar) {
            return a.super.g();
        }

        @Deprecated
        public static void i(@NotNull a aVar, boolean z10) {
            a.super.c(z10);
        }
    }

    @NotNull
    z<c> A(@Nullable String str) {
        z<c> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    boolean a() {
        return false;
    }

    boolean b() {
        return false;
    }

    void c(boolean z10) {
    }

    @NotNull
    io.reactivex.a f(@Nullable String str);

    boolean g() {
        return true;
    }

    @NotNull
    io.reactivex.a h(@NotNull PowerModeBean powerModeBean);

    @NotNull
    LiveData<Pair<String, c>> i() {
        return new androidx.lifecycle.f0();
    }

    @NotNull
    io.reactivex.a j(@NotNull EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo);

    boolean k();

    @NotNull
    LiveData<b> o() {
        return new androidx.lifecycle.f0();
    }

    @NotNull
    LiveData<EcoModeAdvancedSettingsInfo> p();

    @NotNull
    LiveData<c> q();

    @NotNull
    z<EcoModeAdvancedSettingsInfo> r();

    boolean t() {
        return false;
    }

    @NotNull
    z<b> w() {
        z<b> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    @NotNull
    z<c> x();

    @NotNull
    io.reactivex.a y(@NotNull com.tplink.apps.data.ecomode.advanced.model.a aVar);
}
