package o5;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.iptv.model.b;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0002H&J\b\u0010\n\u001a\u00020\tH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH&J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\fH&J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lo5/a;", "", "", "c", "d", "b", "isReadOnly", "a", "o", "", "e", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/iptv/model/b;", "h", "Lio/reactivex/z;", "n", "portInfo", "Lio/reactivex/a;", "j", "", "Lcom/tplink/apps/data/iptv/model/a;", "g", "iptv_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: o5.a$a  reason: collision with other inner class name */
    public static final class C0310a {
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
            return a.super.a();
        }

        @Deprecated
        public static boolean d(@NotNull a aVar) {
            return a.super.isReadOnly();
        }

        @Deprecated
        public static boolean e(@NotNull a aVar) {
            return a.super.c();
        }
    }

    boolean a() {
        return true;
    }

    boolean b() {
        return false;
    }

    boolean c() {
        return false;
    }

    boolean d() {
        return false;
    }

    int e();

    @NotNull
    List<com.tplink.apps.data.iptv.model.a> g();

    @NotNull
    LiveData<b> h();

    boolean isReadOnly() {
        return false;
    }

    @NotNull
    io.reactivex.a j(@NotNull b bVar);

    @NotNull
    z<b> n();

    boolean o();
}
