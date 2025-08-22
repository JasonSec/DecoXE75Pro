package g4;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.advanced.more.afc.model.b;
import com.tplink.apps.data.advanced.more.afc.model.c;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&J\u0018\u0010\u000e\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH&J\b\u0010\u0010\u001a\u00020\u000fH&J'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\u0011\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0007H&J\b\u0010\u0017\u001a\u00020\u0012H&J\b\u0010\u0018\u001a\u00020\fH&J\b\u0010\u0019\u001a\u00020\u0012H&J\b\u0010\u001a\u001a\u00020\fH\u0016J\b\u0010\u001b\u001a\u00020\u0007H\u0016¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lg4/a;", "", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/advanced/more/afc/model/b;", "k", "Lio/reactivex/z;", "m", "", "enable", "Lio/reactivex/a;", "n", "", "", "list", "c", "Lcom/tplink/apps/data/advanced/more/afc/model/c;", "h", "auto", "", "channel", "j", "(ZLjava/lang/Integer;)Lio/reactivex/z;", "g", "b", "f", "e", "d", "a", "more_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: g4.a$a  reason: collision with other inner class name */
    public static final class C0306a {
        @NotNull
        @Deprecated
        public static String a(@NotNull a aVar) {
            return a.super.d();
        }

        @Deprecated
        public static boolean b(@NotNull a aVar) {
            return a.super.a();
        }
    }

    boolean a() {
        return false;
    }

    int b();

    @NotNull
    io.reactivex.a c(@Nullable List<String> list);

    @NotNull
    String d() {
        return "";
    }

    int e();

    @NotNull
    String f();

    boolean g();

    @NotNull
    c h();

    @NotNull
    z<Integer> j(boolean z10, @Nullable Integer num);

    @NotNull
    LiveData<b> k();

    @NotNull
    z<b> m();

    @NotNull
    io.reactivex.a n(boolean z10);
}
