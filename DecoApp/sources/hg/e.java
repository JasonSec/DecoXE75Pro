package hg;

import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.component.more.workingmode.repository.bo.result.WorkingModeResult;
import ol.g;

public final /* synthetic */ class e implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f66188a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f66189b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ EnumOperationMode f66190c;

    public /* synthetic */ e(g gVar, String str, EnumOperationMode enumOperationMode) {
        this.f66188a = gVar;
        this.f66189b = str;
        this.f66190c = enumOperationMode;
    }

    public final void accept(Object obj) {
        this.f66188a.o(this.f66189b, this.f66190c, (WorkingModeResult) obj);
    }
}
