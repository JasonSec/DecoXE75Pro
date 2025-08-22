package com.tplink.apps.network.cloud.nbu.repo.homecare;

import com.tplink.nbu.bean.homecare.AppInfoListResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "lastTime", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/homecare/AppInfoListResult;", "kotlin.jvm.PlatformType", "a", "(J)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuHomeCareIntegratedRepository$fetchAppIconRemote$1 extends Lambda implements l<Long, e0<? extends AppInfoListResult>> {
    final /* synthetic */ int $version;
    final /* synthetic */ NbuHomeCareIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuHomeCareIntegratedRepository$fetchAppIconRemote$1(NbuHomeCareIntegratedRepository nbuHomeCareIntegratedRepository, int i10) {
        super(1);
        this.this$0 = nbuHomeCareIntegratedRepository;
        this.$version = i10;
    }

    public final e0<? extends AppInfoListResult> a(long j10) {
        return ((System.currentTimeMillis() - j10) > 0 ? 1 : ((System.currentTimeMillis() - j10) == 0 ? 0 : -1)) <= 0 || ((System.currentTimeMillis() - j10) > 86400000 ? 1 : ((System.currentTimeMillis() - j10) == 86400000 ? 0 : -1)) > 0 ? this.this$0.k3(this.$version, (Integer) null, 0, 1000) : z.empty();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return a(((Number) obj).longValue());
    }
}
