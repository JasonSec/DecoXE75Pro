package u4;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.data.internet.wan.model.e;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u0014\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH&J\u0014\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nH&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH&J\u001a\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H&J\u0014\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000fH&J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u0006\u0010\u0017\u001a\u00020\rH&J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\rH&J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0006H&J\u0014\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\f0\u000fH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\b\u0010\u001f\u001a\u00020\u0004H&J\b\u0010 \u001a\u00020\u0011H&J\b\u0010!\u001a\u00020\u0011H&J\b\u0010\"\u001a\u00020\u0011H&J\b\u0010#\u001a\u00020\u0011H&J\b\u0010$\u001a\u00020\u0011H&J\b\u0010%\u001a\u00020\u0011H&J\b\u0010&\u001a\u00020\u0011H&J\b\u0010'\u001a\u00020\u0011H&J\b\u0010(\u001a\u00020\u0011H&¨\u0006)À\u0006\u0003"}, d2 = {"Lu4/a;", "Lv4/a;", "", "throwable", "", "k", "", "profileType", "Lcom/tplink/apps/data/internet/wan/model/e;", "H", "Landroidx/lifecycle/LiveData;", "m", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "O", "Lio/reactivex/z;", "C", "", "enable", "profileId", "Lio/reactivex/a;", "n", "g", "profile", "Lcom/tplink/apps/data/internet/wan/model/ProfileInfo;", "x", "t", "M", "Lcom/tplink/apps/data/internet/wan/model/a;", "a", "y", "j", "N", "I", "h", "A", "f", "s", "w", "G", "v", "internet_release"}, k = 1, mv = {1, 7, 1})
public interface a extends v4.a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: u4.a$a  reason: collision with other inner class name */
    public static final class C0318a {
        @NotNull
        @Deprecated
        public static z<List<com.tplink.apps.data.internet.wan.model.a>> a(@NotNull a aVar) {
            return a.super.a();
        }

        @NotNull
        @Deprecated
        public static List<InternetMultiWanProfile> b(@NotNull a aVar) {
            return a.super.y();
        }

        @Deprecated
        public static boolean c(@NotNull a aVar) {
            return a.super.d();
        }

        @Deprecated
        public static boolean d(@NotNull a aVar) {
            return a.super.b();
        }

        @Deprecated
        public static boolean e(@NotNull a aVar) {
            return a.super.c();
        }
    }

    boolean A();

    @NotNull
    z<e> C();

    boolean G();

    @Nullable
    e H(@Nullable String str);

    boolean I();

    @NotNull
    io.reactivex.a M(@NotNull String str);

    boolean N();

    @NotNull
    LiveData<List<InternetMultiWanProfile>> O();

    @NotNull
    z<List<com.tplink.apps.data.internet.wan.model.a>> a() {
        z<List<com.tplink.apps.data.internet.wan.model.a>> just = z.just(new ArrayList());
        f0.o(just, "just(ArrayList())");
        return just;
    }

    boolean f();

    @NotNull
    z<List<InternetMultiWanProfile>> g();

    boolean h();

    int j();

    int k(@Nullable Throwable th2);

    @NotNull
    LiveData<e> m();

    @NotNull
    io.reactivex.a n(boolean z10, @Nullable String str);

    boolean s();

    @NotNull
    io.reactivex.a t(@NotNull InternetMultiWanProfile internetMultiWanProfile);

    boolean v();

    boolean w();

    @NotNull
    z<ProfileInfo> x(@NotNull InternetMultiWanProfile internetMultiWanProfile);

    @NotNull
    List<InternetMultiWanProfile> y() {
        return CollectionsKt__CollectionsKt.F();
    }
}
