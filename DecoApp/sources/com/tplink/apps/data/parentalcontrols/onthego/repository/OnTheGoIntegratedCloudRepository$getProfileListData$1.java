package com.tplink.apps.data.parentalcontrols.onthego.repository;

import androidx.core.util.n;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.nbu.bean.kidshield.ServiceVersionInfo;
import gm.l;
import io.reactivex.schedulers.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0005*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/core/util/n;", "Lcom/tplink/nbu/bean/kidshield/ServiceVersionInfo;", "", "Lcom/tplink/apps/data/parentalcontrols/onthego/model/ProfileSummaryBean;", "it", "kotlin.jvm.PlatformType", "b", "(Landroidx/core/util/n;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$getProfileListData$1 extends Lambda implements l<n<ServiceVersionInfo, List<? extends ProfileSummaryBean>>, List<? extends ProfileSummaryBean>> {
    final /* synthetic */ OnTheGoIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnTheGoIntegratedCloudRepository$getProfileListData$1(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository) {
        super(1);
        this.this$0 = onTheGoIntegratedCloudRepository;
    }

    /* access modifiers changed from: private */
    public static final void c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* renamed from: b */
    public final List<ProfileSummaryBean> invoke(@NotNull n<ServiceVersionInfo, List<ProfileSummaryBean>> nVar) {
        f0.p(nVar, "it");
        this.this$0.f28851o = (ServiceVersionInfo) nVar.f9452a;
        this.this$0.s1().n(this.this$0.f28851o);
        S s10 = nVar.f9453b;
        f0.o(s10, "it.second");
        ArrayList<ProfileSummaryBean> arrayList = new ArrayList<>();
        for (Object next : (Iterable) s10) {
            if (!((ProfileSummaryBean) next).isDeleted()) {
                arrayList.add(next);
            }
        }
        OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository = this.this$0;
        for (ProfileSummaryBean profileSummaryBean : arrayList) {
            HashMap<String, ProfileSummaryBean> l12 = onTheGoIntegratedCloudRepository.l1();
            String profileId = profileSummaryBean.getProfileId();
            f0.o(profileId, "summaryBean.profileId");
            l12.put(profileId, profileSummaryBean);
        }
        this.this$0.k1().n(arrayList);
        OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository2 = this.this$0;
        for (ProfileSummaryBean terminalId : arrayList) {
            String terminalId2 = terminalId.getTerminalId();
            onTheGoIntegratedCloudRepository2.K1(onTheGoIntegratedCloudRepository2.f1() + '_' + onTheGoIntegratedCloudRepository2.g1() + '_' + terminalId2).t1(b.d()).p1(new r0(new OnTheGoIntegratedCloudRepository$getProfileListData$1$1$1(onTheGoIntegratedCloudRepository2, terminalId2)));
        }
        return arrayList;
    }
}
