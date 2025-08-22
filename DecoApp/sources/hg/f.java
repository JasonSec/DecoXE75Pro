package hg;

import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import ol.g;

public final /* synthetic */ class f implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f66191a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EnumOperationMode f66192b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f66193c;

    public /* synthetic */ f(g gVar, EnumOperationMode enumOperationMode, String str) {
        this.f66191a = gVar;
        this.f66192b = enumOperationMode;
        this.f66193c = str;
    }

    public final void accept(Object obj) {
        this.f66191a.p(this.f66192b, this.f66193c, (Throwable) obj);
    }
}
