package ad;

import com.tplink.libtpinappmessaging.model.IAMException;
import com.tplink.libtpinappmessaging.utils.m;
import ol.g;

public final /* synthetic */ class v implements g {
    public final void accept(Object obj) {
        m.g(new IAMException(-1, ((Throwable) obj).getMessage()));
    }
}
