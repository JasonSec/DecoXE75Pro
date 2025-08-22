package sg;

import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import java.util.List;
import ol.g;

public final /* synthetic */ class w implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f68034a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConfigBackupBean f68035b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f68036c;

    public /* synthetic */ w(x xVar, ConfigBackupBean configBackupBean, int i10) {
        this.f68034a = xVar;
        this.f68035b = configBackupBean;
        this.f68036c = i10;
    }

    public final void accept(Object obj) {
        this.f68034a.q0(this.f68035b, this.f68036c, (List) obj);
    }
}
