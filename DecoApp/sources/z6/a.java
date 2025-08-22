package z6;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H&J\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\bH&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\bH&J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&J\u0012\u0010\u0013\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&J\b\u0010\u0014\u001a\u00020\u0011H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lz6/a;", "", "Lcom/tplink/apps/data/voip/model/a;", "a", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "b", "Lio/reactivex/z;", "h", "e", "c", "profileBean", "Lio/reactivex/a;", "i", "", "throwable", "", "g", "f", "d", "voip_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    @NotNull
    com.tplink.apps.data.voip.model.a a();

    @NotNull
    LiveData<List<InternetMultiWanProfile>> b();

    @NotNull
    z<com.tplink.apps.data.voip.model.a> c();

    boolean d();

    @NotNull
    LiveData<com.tplink.apps.data.voip.model.a> e();

    boolean f(@Nullable Throwable th2);

    boolean g(@Nullable Throwable th2);

    @NotNull
    z<List<InternetMultiWanProfile>> h();

    @NotNull
    io.reactivex.a i(@NotNull com.tplink.apps.data.voip.model.a aVar);
}
