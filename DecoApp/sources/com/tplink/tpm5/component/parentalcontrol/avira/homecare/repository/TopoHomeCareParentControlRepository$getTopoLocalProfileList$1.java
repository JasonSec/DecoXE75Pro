package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareOwnerListResult;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/result/HomeCareOwnerListResult;", "it", "", "Lcom/tplink/apps/data/parentalcontrols/athome/model/a;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/result/HomeCareOwnerListResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TopoHomeCareParentControlRepository$getTopoLocalProfileList$1 extends Lambda implements l<HomeCareOwnerListResult, List<? extends a>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoHomeCareParentControlRepository$getTopoLocalProfileList$1 f75537a = new TopoHomeCareParentControlRepository$getTopoLocalProfileList$1();

    TopoHomeCareParentControlRepository$getTopoLocalProfileList$1() {
        super(1);
    }

    /* renamed from: a */
    public final List<a> invoke(@NotNull HomeCareOwnerListResult homeCareOwnerListResult) {
        f0.p(homeCareOwnerListResult, "it");
        List<HomeCareOwnerBean> ownerList = homeCareOwnerListResult.getOwnerList();
        f0.o(ownerList, "it.ownerList");
        Iterable<HomeCareOwnerBean> iterable = ownerList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (HomeCareOwnerBean l10 : iterable) {
            a l11 = c1.l(l10);
            f0.m(l11);
            arrayList.add(l11);
        }
        return arrayList;
    }
}
