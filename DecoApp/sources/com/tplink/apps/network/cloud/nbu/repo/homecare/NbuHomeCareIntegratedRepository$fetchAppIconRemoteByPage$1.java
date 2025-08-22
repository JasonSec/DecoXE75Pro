package com.tplink.apps.network.cloud.nbu.repo.homecare;

import com.tplink.nbu.bean.homecare.AppInfoBean;
import com.tplink.nbu.bean.homecare.AppInfoListResult;
import com.tplink.nbu.bean.homecare.ReportCommonResult;
import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00010\u0001 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/ReportCommonResult;", "Lcom/tplink/nbu/bean/homecare/AppInfoListResult;", "result", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/ReportCommonResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuHomeCareIntegratedRepository$fetchAppIconRemoteByPage$1 extends Lambda implements l<ReportCommonResult<AppInfoListResult>, e0<? extends AppInfoListResult>> {
    final /* synthetic */ int $pageSize;
    final /* synthetic */ int $version;
    final /* synthetic */ NbuHomeCareIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuHomeCareIntegratedRepository$fetchAppIconRemoteByPage$1(NbuHomeCareIntegratedRepository nbuHomeCareIntegratedRepository, int i10, int i11) {
        super(1);
        this.this$0 = nbuHomeCareIntegratedRepository;
        this.$version = i10;
        this.$pageSize = i11;
    }

    /* renamed from: a */
    public final e0<? extends AppInfoListResult> invoke(@NotNull ReportCommonResult<AppInfoListResult> reportCommonResult) {
        f0.p(reportCommonResult, "result");
        AppInfoListResult data = reportCommonResult.getData();
        if (reportCommonResult.getCode() != 0 || data == null) {
            return z.error((Throwable) new NbuCloudException(reportCommonResult.getCode(), reportCommonResult.getMessage()));
        }
        for (AppInfoBean next : data.getAppIconList()) {
            HashMap b32 = this.this$0.f43970h;
            Integer valueOf = Integer.valueOf(next.getAppId());
            f0.o(next, "bean");
            b32.put(valueOf, next);
        }
        if (data.getVersion() != null) {
            Integer version = data.getVersion();
            f0.o(version, "appIconListResult.version");
            if (version.intValue() > this.$version && data.getPaginator().isHasNext()) {
                return this.this$0.k3(this.$version, Integer.valueOf(data.getPaginator().getTo()), data.getPaginator().getPage() + 1, this.$pageSize);
            }
        }
        data.setAppIconList(new ArrayList(this.this$0.f43970h.values()));
        return z.just(data);
    }
}
