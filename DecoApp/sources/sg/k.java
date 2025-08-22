package sg;

import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import java.util.List;
import ol.o;

public final /* synthetic */ class k implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigBackupBean f68017a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f68018b;

    public /* synthetic */ k(ConfigBackupBean configBackupBean, String str) {
        this.f68017a = configBackupBean;
        this.f68018b = str;
    }

    public final Object apply(Object obj) {
        return x.g0(this.f68017a, this.f68018b, (List) obj);
    }
}
