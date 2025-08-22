package jd;

import com.tplink.apps.network.tdp.bean.TDPIoTDevice;
import ol.r;

public final /* synthetic */ class d implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f67062a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f67063b;

    public /* synthetic */ d(String str, String str2) {
        this.f67062a = str;
        this.f67063b = str2;
    }

    public final boolean test(Object obj) {
        return f.f(this.f67062a, this.f67063b, (TDPIoTDevice) obj);
    }
}
