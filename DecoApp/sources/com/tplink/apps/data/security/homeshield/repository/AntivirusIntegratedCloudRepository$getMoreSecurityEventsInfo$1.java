package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.apps.data.security.homeshield.model.m;
import com.tplink.nbu.bean.homecare.SecurityEventBean;
import com.tplink.nbu.bean.homecare.SecurityEventsResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;", "result", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getMoreSecurityEventsInfo$1 extends Lambda implements l<SecurityEventsResult, e0<? extends SecurityEventsResult>> {
    final /* synthetic */ boolean $isIntrusion;
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$getMoreSecurityEventsInfo$1(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository, boolean z10) {
        super(1);
        this.this$0 = antivirusIntegratedCloudRepository;
        this.$isIntrusion = z10;
    }

    /* renamed from: a */
    public final e0<? extends SecurityEventsResult> invoke(@NotNull SecurityEventsResult securityEventsResult) {
        f0.p(securityEventsResult, "result");
        if (this.this$0.f29114p - 1 >= 0) {
            List<SecurityEventBean> securityEventList = securityEventsResult.getSecurityEventList();
            f0.o(securityEventList, "result.securityEventList");
            if (!(!securityEventList.isEmpty())) {
                AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository = this.this$0;
                boolean z10 = this.$isIntrusion;
                m o12 = antivirusIntegratedCloudRepository.f29113o;
                f0.m(o12);
                long g10 = o12.g();
                m o13 = this.this$0.f29113o;
                f0.m(o13);
                return antivirusIntegratedCloudRepository.j2(z10, g10, o13.h(), this.this$0.f29114p - 1);
            }
        }
        z just = z.just(securityEventsResult);
        f0.o(just, "{\n                    Ob…result)\n                }");
        return just;
    }
}
