package ad;

import com.tplink.libtpinappmessaging.model.IAMException;
import com.tplink.libtpinappmessaging.utils.m;
import ol.g;

public final /* synthetic */ class c0 implements g {
    public final void accept(Object obj) {
        m.o(new IAMException(-1, ((Throwable) obj).getMessage()));
    }
}
