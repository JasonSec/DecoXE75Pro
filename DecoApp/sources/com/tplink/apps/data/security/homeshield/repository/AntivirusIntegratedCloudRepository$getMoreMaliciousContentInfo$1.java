package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.apps.data.security.homeshield.model.e;
import com.tplink.apps.data.security.homeshield.model.f;
import com.tplink.nbu.bean.homecare.MaliciousContentBean;
import com.tplink.nbu.bean.homecare.MaliciousContentResult;
import com.tplink.nbu.bean.homecare.PaginatorBean;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/homecare/MaliciousContentResult;", "result", "Lcom/tplink/apps/data/security/homeshield/model/e;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/MaliciousContentResult;)Lcom/tplink/apps/data/security/homeshield/model/e;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getMoreMaliciousContentInfo$1 extends Lambda implements l<MaliciousContentResult, e> {
    final /* synthetic */ long $ge;
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$getMoreMaliciousContentInfo$1(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository, long j10) {
        super(1);
        this.this$0 = antivirusIntegratedCloudRepository;
        this.$ge = j10;
    }

    /* renamed from: a */
    public final e invoke(@NotNull MaliciousContentResult maliciousContentResult) {
        f0.p(maliciousContentResult, "result");
        this.this$0.f29110l = maliciousContentResult;
        if (this.this$0.f29109k != null) {
            MaliciousContentResult k12 = this.this$0.f29109k;
            f0.m(k12);
            PaginatorBean paginator = k12.getPaginator();
            f0.o(paginator, "cacheAllMaliciousContent!!.paginator");
            paginator.setHasNext(maliciousContentResult.getPaginator().isHasNext());
            paginator.setPage(maliciousContentResult.getPaginator().getPage());
            paginator.setTotal(maliciousContentResult.getPaginator().getTotal());
            MaliciousContentResult k13 = this.this$0.f29109k;
            f0.m(k13);
            k13.setPaginator(paginator);
            MaliciousContentResult k14 = this.this$0.f29109k;
            f0.m(k14);
            List<MaliciousContentBean> maliciousContentList = k14.getMaliciousContentList();
            List<MaliciousContentBean> maliciousContentList2 = maliciousContentResult.getMaliciousContentList();
            f0.o(maliciousContentList2, "result.maliciousContentList");
            maliciousContentList.addAll(maliciousContentList2);
            MaliciousContentResult k15 = this.this$0.f29109k;
            f0.m(k15);
            k15.getDateFilter().setLe(maliciousContentResult.getDateFilter().getGe());
            MaliciousContentResult k16 = this.this$0.f29109k;
            f0.m(k16);
            k16.getDateFilter().setGe(this.$ge);
            androidx.lifecycle.f0<e> a22 = this.this$0.a2();
            MaliciousContentResult k17 = this.this$0.f29109k;
            f0.m(k17);
            a22.n(f.b(k17));
        }
        return f.b(maliciousContentResult);
    }
}
