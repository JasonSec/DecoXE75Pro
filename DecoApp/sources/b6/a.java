package b6;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo;
import com.tplink.apps.data.nat.porttriggering.model.b;
import com.tplink.apps.data.nat.porttriggering.model.c;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lb6/a;", "", "Lio/reactivex/z;", "Lcom/tplink/apps/data/nat/porttriggering/model/b;", "b", "Lcom/tplink/apps/data/nat/porttriggering/model/c;", "a", "Landroidx/lifecycle/LiveData;", "f", "Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfo;", "portTriggeringInfo", "Lio/reactivex/a;", "e", "c", "", "portTriggeringId", "d", "nat_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    @NotNull
    z<c> a();

    @NotNull
    z<b> b();

    @NotNull
    io.reactivex.a c(@NotNull PortTriggeringInfo portTriggeringInfo);

    @NotNull
    io.reactivex.a d(@NotNull String str);

    @NotNull
    io.reactivex.a e(@NotNull PortTriggeringInfo portTriggeringInfo);

    @NotNull
    LiveData<c> f();
}
