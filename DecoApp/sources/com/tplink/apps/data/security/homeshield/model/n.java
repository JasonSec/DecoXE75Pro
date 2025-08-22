package com.tplink.apps.data.security.homeshield.model;

import com.tplink.nbu.bean.homecare.SecurityEventBean;
import com.tplink.nbu.bean.homecare.SecurityEventsResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;", "", "isLoadMore", "Lcom/tplink/apps/data/security/homeshield/model/l;", "b", "Lcom/tplink/nbu/bean/homecare/SecurityEventBean;", "Lcom/tplink/apps/data/security/homeshield/model/k;", "a", "homeshield_release"}, k = 2, mv = {1, 7, 1})
public final class n {
    @NotNull
    public static final k a(@NotNull SecurityEventBean securityEventBean) {
        f0.p(securityEventBean, "<this>");
        return new k(securityEventBean.getCreateTime(), securityEventBean.getAttackType(), securityEventBean.getSourceMac(), securityEventBean.getSourceIp(), securityEventBean.getTargetIp());
    }

    @NotNull
    public static final l b(@NotNull SecurityEventsResult securityEventsResult, boolean z10) {
        ArrayList arrayList;
        f0.p(securityEventsResult, "<this>");
        List<SecurityEventBean> securityEventList = securityEventsResult.getSecurityEventList();
        if (securityEventList != null) {
            Iterable<SecurityEventBean> iterable = securityEventList;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (SecurityEventBean securityEventBean : iterable) {
                f0.o(securityEventBean, "it");
                arrayList.add(a(securityEventBean));
            }
        } else {
            arrayList = null;
        }
        return new l(arrayList, z10);
    }
}
