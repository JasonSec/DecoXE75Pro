package ad;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import io.reactivex.z;
import ol.o;

public final /* synthetic */ class e0 implements o {
    public final Object apply(Object obj) {
        return z.fromIterable(((HitTask) obj).getTaskList());
    }
}
