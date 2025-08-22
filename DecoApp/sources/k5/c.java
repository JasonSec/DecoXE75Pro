package k5;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.iot.client.model.space.IoTClientSpaceBean;
import com.tplink.apps.data.iot.client.model.space.IotInfoBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.extensions.resource.k;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u001a\u0010\n\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t\u0018\u00010\bH&J@\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00022\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00022\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u0002H&J\b\u0010\u0013\u001a\u00020\u0012H&J\b\u0010\u0015\u001a\u00020\u0014H&J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0003H&J\u0012\u0010\u001a\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lk5/c;", "", "", "Lcom/tplink/apps/data/iot/client/model/space/SpaceBean;", "d", "Lio/reactivex/z;", "Lj5/a;", "h", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "b", "Lcom/tplink/apps/data/iot/client/model/space/IotInfoBean;", "iotList", "skipList", "Lcom/tplink/apps/data/iot/client/model/space/IoTClientSpaceBean;", "clientList", "Lio/reactivex/a;", "g", "", "f", "", "c", "spaceBean", "a", "", "spaceId", "e", "iot-client_release"}, k = 1, mv = {1, 7, 1})
public interface c {
    @NotNull
    a a(@NotNull SpaceBean spaceBean);

    @Nullable
    LiveData<k<j5.a>> b();

    int c();

    @NotNull
    List<SpaceBean> d();

    @NotNull
    a e(@Nullable String str);

    boolean f();

    @Nullable
    a g(@Nullable List<? extends IotInfoBean> list, @Nullable List<? extends IotInfoBean> list2, @Nullable List<? extends IoTClientSpaceBean> list3);

    @NotNull
    z<j5.a> h();
}
