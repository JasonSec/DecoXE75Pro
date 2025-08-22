package jd;

import com.tplink.apps.network.tdp.bean.TDPIoTDevice;
import ol.r;

public final /* synthetic */ class c implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f67060a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f67061b;

    public /* synthetic */ c(String str, String str2) {
        this.f67060a = str;
        this.f67061b = str2;
    }

    public final boolean test(Object obj) {
        return f.e(this.f67060a, this.f67061b, (TDPIoTDevice) obj);
    }
}
