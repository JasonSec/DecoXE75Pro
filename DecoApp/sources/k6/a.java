package k6;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.data.qos.dpi.model.b;
import com.tplink.apps.data.qos.dpi.model.d;
import com.tplink.apps.data.qos.dpi.model.f;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0016\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0003H&J\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u000fH&J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0014\u0010\u0013J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0011H&J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u0011H&J\u0016\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\t0\u000fH&J\b\u0010\u001b\u001a\u00020\nH&J\b\u0010\u001c\u001a\u00020\u0011H&J\b\u0010\u001d\u001a\u00020\u0011H\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\b\u0010!\u001a\u00020 H&J\b\u0010\"\u001a\u00020 H&J\b\u0010#\u001a\u00020 H\u0016J\b\u0010$\u001a\u00020 H\u0016J\b\u0010%\u001a\u00020 H\u0016J\u0010\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u000fH&¨\u0006(À\u0006\u0003"}, d2 = {"Lk6/a;", "", "Lio/reactivex/z;", "Lcom/tplink/apps/data/qos/dpi/model/b;", "x", "Lcom/tplink/apps/data/qos/dpi/model/d;", "params", "Lcom/tplink/apps/data/qos/dpi/model/a;", "b", "", "", "ids", "Lio/reactivex/a;", "u", "g", "Landroidx/lifecycle/LiveData;", "a", "", "s", "()Ljava/lang/Integer;", "n", "h", "m", "D", "z", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "e", "d", "t", "c", "A", "r", "", "p", "i", "E", "y", "o", "Lcom/tplink/apps/data/qos/dpi/model/f;", "j", "dpi_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: k6.a$a  reason: collision with other inner class name */
    public static final class C0308a {
        @Deprecated
        public static int a(@NotNull a aVar) {
            return a.super.h();
        }

        @Deprecated
        public static int b(@NotNull a aVar) {
            return a.super.c();
        }

        @Deprecated
        public static int c(@NotNull a aVar) {
            return a.super.A();
        }

        @Deprecated
        public static int d(@NotNull a aVar) {
            return a.super.r();
        }

        @Deprecated
        public static int e(@NotNull a aVar) {
            return a.super.D();
        }

        @Deprecated
        public static boolean f(@NotNull a aVar) {
            return a.super.y();
        }

        @Deprecated
        public static boolean g(@NotNull a aVar) {
            return a.super.o();
        }

        @Deprecated
        public static boolean h(@NotNull a aVar) {
            return a.super.E();
        }
    }

    int A() {
        return 64;
    }

    int D() {
        return 1;
    }

    boolean E() {
        return false;
    }

    @NotNull
    LiveData<List<String>> a();

    @NotNull
    z<com.tplink.apps.data.qos.dpi.model.a> b(@NotNull d dVar);

    int c() {
        return 4;
    }

    @NotNull
    String d();

    @NotNull
    LiveData<List<SceneAppMetadata>> e();

    @Nullable
    b g();

    int h() {
        return 1;
    }

    boolean i();

    @NotNull
    LiveData<f> j();

    int m();

    @Nullable
    Integer n();

    boolean o() {
        return false;
    }

    boolean p();

    int r() {
        return 3;
    }

    @Nullable
    Integer s();

    int t();

    @NotNull
    io.reactivex.a u(@NotNull List<String> list);

    @NotNull
    z<b> x();

    boolean y() {
        return false;
    }

    int z();
}
