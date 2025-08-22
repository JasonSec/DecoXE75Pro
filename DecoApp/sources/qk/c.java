package qk;

import com.tplink.cloud.bean.ota.result.AppResourceInfo;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f87319a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppResourceInfo f87320b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f87321c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f87322d;

    public /* synthetic */ c(d dVar, AppResourceInfo appResourceInfo, String str, Ref.LongRef longRef) {
        this.f87319a = dVar;
        this.f87320b = appResourceInfo;
        this.f87321c = str;
        this.f87322d = longRef;
    }

    public final void run() {
        d.d(this.f87319a, this.f87320b, this.f87321c, this.f87322d);
    }
}
