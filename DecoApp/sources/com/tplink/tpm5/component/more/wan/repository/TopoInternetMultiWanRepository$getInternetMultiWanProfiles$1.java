package com.tplink.tpm5.component.more.wan.repository;

import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.tpm5.component.more.wan.repository.bo.MultiWanProfileBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.MultiWanProfilesListResult;
import gj.a;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/tpm5/component/more/wan/repository/bo/result/MultiWanProfilesListResult;", "it", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/wan/repository/bo/result/MultiWanProfilesListResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TopoInternetMultiWanRepository$getInternetMultiWanProfiles$1 extends Lambda implements l<MultiWanProfilesListResult, List<? extends InternetMultiWanProfile>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoInternetMultiWanRepository$getInternetMultiWanProfiles$1 f70413a = new TopoInternetMultiWanRepository$getInternetMultiWanProfiles$1();

    TopoInternetMultiWanRepository$getInternetMultiWanProfiles$1() {
        super(1);
    }

    /* renamed from: a */
    public final List<InternetMultiWanProfile> invoke(@NotNull MultiWanProfilesListResult multiWanProfilesListResult) {
        f0.p(multiWanProfilesListResult, "it");
        List<MultiWanProfileBean> profileList = multiWanProfilesListResult.getProfileList();
        f0.o(profileList, "it.profileList");
        Iterable<MultiWanProfileBean> iterable = profileList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (MultiWanProfileBean multiWanProfileBean : iterable) {
            f0.o(multiWanProfileBean, "item");
            InternetMultiWanProfile q10 = a.q(multiWanProfileBean);
            ProfileInfo profileInfo = q10.getProfileInfo();
            if (profileInfo != null) {
                profileInfo.setProfileType("internet");
            }
            arrayList.add(q10);
        }
        return arrayList;
    }
}
