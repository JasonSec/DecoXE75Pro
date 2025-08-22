package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerListResult;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/result/OwnerListResult;", "it", "", "Lcom/tplink/apps/data/parentalcontrols/athome/model/a;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/result/OwnerListResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TopoAtHomeRepository$getTopoLocalProfileList$1 extends Lambda implements l<OwnerListResult, List<? extends a>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoAtHomeRepository$getTopoLocalProfileList$1 f75345a = new TopoAtHomeRepository$getTopoLocalProfileList$1();

    TopoAtHomeRepository$getTopoLocalProfileList$1() {
        super(1);
    }

    /* renamed from: a */
    public final List<a> invoke(@NotNull OwnerListResult ownerListResult) {
        f0.p(ownerListResult, "it");
        List<OwnerBean> ownerList = ownerListResult.getOwnerList();
        f0.o(ownerList, "it.ownerList");
        Iterable<OwnerBean> iterable = ownerList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (OwnerBean j10 : iterable) {
            a j11 = v1.j(j10);
            f0.m(j11);
            arrayList.add(j11);
        }
        return arrayList;
    }
}
