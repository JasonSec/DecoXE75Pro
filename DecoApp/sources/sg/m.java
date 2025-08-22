package sg;

import android.util.Pair;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import ol.g;

public final /* synthetic */ class m implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f68020a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConfigBackupBean f68021b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f68022c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f68023d;

    public /* synthetic */ m(x xVar, ConfigBackupBean configBackupBean, String str, boolean z10) {
        this.f68020a = xVar;
        this.f68021b = configBackupBean;
        this.f68022c = str;
        this.f68023d = z10;
    }

    public final void accept(Object obj) {
        this.f68020a.h0(this.f68021b, this.f68022c, this.f68023d, (Pair) obj);
    }
}
