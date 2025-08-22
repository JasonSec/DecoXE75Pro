package com.tplink.apps.data.parentalcontrols.athome.repository;

import ae.g;
import com.tplink.nbu.bean.homecare.ProfileAvatarInfoBean;
import com.tplink.nbu.bean.homecare.ProfileAvatarListParams;
import com.tplink.nbu.bean.homecare.ProfileAvatarListResult;
import com.tplink.nbu.bean.homecare.ProfileAvatarResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003 \u0005*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "it", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/homecare/ProfileAvatarResult;", "Lcom/tplink/nbu/bean/homecare/ProfileAvatarListResult;", "kotlin.jvm.PlatformType", "b", "(Ljava/lang/Boolean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$getProfileAvatarUpdateList$3 extends Lambda implements l<Boolean, e0<? extends ProfileAvatarResult<ProfileAvatarListResult>>> {
    final /* synthetic */ AtHomeInsightsIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AtHomeInsightsIntegratedCloudRepository$getProfileAvatarUpdateList$3(AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository) {
        super(1);
        this.this$0 = atHomeInsightsIntegratedCloudRepository;
    }

    /* access modifiers changed from: private */
    public static final void c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* renamed from: b */
    public final e0<? extends ProfileAvatarResult<ProfileAvatarListResult>> invoke(@NotNull Boolean bool) {
        f0.p(bool, "it");
        Map<String, Long> Y2 = this.this$0.Y2();
        g h22 = this.this$0.f28780c;
        String O2 = this.this$0.O2();
        String P2 = this.this$0.P2();
        ArrayList arrayList = new ArrayList(Y2.size());
        for (Map.Entry next : Y2.entrySet()) {
            arrayList.add(new ProfileAvatarListParams.ProfileAvatarParams((String) next.getKey(), ((Number) next.getValue()).longValue()));
        }
        z<ProfileAvatarResult<ProfileAvatarListResult>> s10 = h22.s(O2, new ProfileAvatarListParams(P2, arrayList));
        final AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository = this.this$0;
        return s10.doOnNext(new b0(new l<ProfileAvatarResult<ProfileAvatarListResult>, d1>() {
            public final void a(ProfileAvatarResult<ProfileAvatarListResult> profileAvatarResult) {
                atHomeInsightsIntegratedCloudRepository.f28783f = profileAvatarResult.getData().getAvatarSizeLimit().intValue() * 1024;
                AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository = atHomeInsightsIntegratedCloudRepository;
                List<ProfileAvatarInfoBean> profileAvatarList = profileAvatarResult.getData().getProfileAvatarList();
                f0.o(profileAvatarList, "response.data.profileAvatarList");
                atHomeInsightsIntegratedCloudRepository.A3(profileAvatarList);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ProfileAvatarResult) obj);
                return d1.f92397a;
            }
        }));
    }
}
