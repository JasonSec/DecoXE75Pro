package cg;

import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import java.util.List;
import ol.g;

public final /* synthetic */ class q implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent f53750a;

    public /* synthetic */ q(SingleLiveEvent singleLiveEvent) {
        this.f53750a = singleLiveEvent;
    }

    public final void accept(Object obj) {
        this.f53750a.n((List) obj);
    }
}
