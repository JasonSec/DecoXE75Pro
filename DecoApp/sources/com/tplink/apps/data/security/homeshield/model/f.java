package com.tplink.apps.data.security.homeshield.model;

import com.tplink.nbu.bean.homecare.MaliciousContentBean;
import com.tplink.nbu.bean.homecare.MaliciousContentResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003¨\u0006\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/MaliciousContentResult;", "Lcom/tplink/apps/data/security/homeshield/model/e;", "b", "Lcom/tplink/nbu/bean/homecare/MaliciousContentBean;", "Lcom/tplink/apps/data/security/homeshield/model/d;", "a", "homeshield_release"}, k = 2, mv = {1, 7, 1})
public final class f {
    @NotNull
    public static final d a(@NotNull MaliciousContentBean maliciousContentBean) {
        f0.p(maliciousContentBean, "<this>");
        return new d(maliciousContentBean.getCreateDate(), maliciousContentBean.getSourceMac(), maliciousContentBean.getSourceName(), maliciousContentBean.getDestUrl(), maliciousContentBean.getDestUrlType());
    }

    @NotNull
    public static final e b(@NotNull MaliciousContentResult maliciousContentResult) {
        ArrayList arrayList;
        f0.p(maliciousContentResult, "<this>");
        List<MaliciousContentBean> maliciousContentList = maliciousContentResult.getMaliciousContentList();
        if (maliciousContentList != null) {
            Iterable<MaliciousContentBean> iterable = maliciousContentList;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (MaliciousContentBean maliciousContentBean : iterable) {
                f0.o(maliciousContentBean, "it");
                arrayList.add(a(maliciousContentBean));
            }
        } else {
            arrayList = null;
        }
        return new e(arrayList, maliciousContentResult.getPaginator().isHasNext());
    }
}
