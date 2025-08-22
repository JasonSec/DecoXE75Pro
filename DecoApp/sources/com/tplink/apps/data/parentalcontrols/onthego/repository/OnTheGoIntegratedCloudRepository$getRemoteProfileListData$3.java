package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.nbu.bean.kidshield.KidShieldResult;
import com.tplink.nbu.bean.kidshield.Paginator;
import com.tplink.nbu.bean.kidshield.ProfileBean;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ProfileListParams;
import com.tplink.nbu.bean.kidshield.ProfileListResult;
import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005 \u0002*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/nbu/bean/kidshield/KidShieldResult;", "Lcom/tplink/nbu/bean/kidshield/ProfileListResult;", "kotlin.jvm.PlatformType", "it", "", "Lcom/tplink/apps/data/parentalcontrols/onthego/model/ProfileSummaryBean;", "a", "(Lcom/tplink/nbu/bean/kidshield/KidShieldResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$getRemoteProfileListData$3 extends Lambda implements l<KidShieldResult<ProfileListResult>, List<? extends ProfileSummaryBean>> {
    final /* synthetic */ ProfileListParams $params;
    final /* synthetic */ HashMap<String, ProfileSummaryBean> $tempProfileMap;
    final /* synthetic */ OnTheGoIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnTheGoIntegratedCloudRepository$getRemoteProfileListData$3(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository, HashMap<String, ProfileSummaryBean> hashMap, ProfileListParams profileListParams) {
        super(1);
        this.this$0 = onTheGoIntegratedCloudRepository;
        this.$tempProfileMap = hashMap;
        this.$params = profileListParams;
    }

    /* renamed from: a */
    public final List<ProfileSummaryBean> invoke(@NotNull KidShieldResult<ProfileListResult> kidShieldResult) {
        f0.p(kidShieldResult, "it");
        if (kidShieldResult.getCode() != 0 || kidShieldResult.getResult() == null || kidShieldResult.getResult().getProfileList() == null) {
            return new ArrayList(this.this$0.l1().values());
        }
        for (ProfileBean next : kidShieldResult.getResult().getProfileList()) {
            String profileId = next.getProfileInfo().getProfileId();
            ProfileSummaryBean profileSummaryBean = new ProfileSummaryBean(next, (ProfileDetailBean) null);
            if (!profileSummaryBean.isDeleted()) {
                HashMap<String, ProfileSummaryBean> hashMap = this.$tempProfileMap;
                f0.o(profileId, "profileId");
                hashMap.put(profileId, profileSummaryBean);
            }
        }
        Boolean hasNext = kidShieldResult.getResult().getPaginator().getHasNext();
        f0.o(hasNext, "it.result.paginator.hasNext");
        if (!hasNext.booleanValue()) {
            this.this$0.l1().clear();
            this.this$0.l1().putAll(this.$tempProfileMap);
            OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository = this.this$0;
            ProfileListResult result = kidShieldResult.getResult();
            f0.m(result);
            onTheGoIntegratedCloudRepository.f28851o = result.getVersionInfo();
            this.this$0.s1().n(this.this$0.f28851o);
            ArrayList arrayList = new ArrayList(this.this$0.l1().values());
            OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository2 = this.this$0;
            onTheGoIntegratedCloudRepository2.V1(this.$params.getDeviceId() + '_' + this.$params.getGroupId(), this.this$0.f28851o, arrayList);
            this.this$0.k1().n(arrayList);
            return arrayList;
        }
        this.$params.setPaginator(new Paginator(Integer.valueOf(kidShieldResult.getResult().getPaginator().getPage().intValue() + 1), 20));
        throw new NbuCloudException(0, "get_next_page");
    }
}
