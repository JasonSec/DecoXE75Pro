package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ServiceVersionInfo;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/kidshield/ProfileDetailBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/nbu/bean/kidshield/ProfileDetailBean;)V"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$getProfileDetailData$2 extends Lambda implements l<ProfileDetailBean, d1> {
    final /* synthetic */ String $profileId;
    final /* synthetic */ String $terminalId;
    final /* synthetic */ OnTheGoIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnTheGoIntegratedCloudRepository$getProfileDetailData$2(String str, String str2, OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository) {
        super(1);
        this.$profileId = str;
        this.$terminalId = str2;
        this.this$0 = onTheGoIntegratedCloudRepository;
    }

    public final void a(ProfileDetailBean profileDetailBean) {
        profileDetailBean.getProfileInfo().setProfileId(this.$profileId);
        profileDetailBean.getTerminalInfo().setTerminalId(this.$terminalId);
        this.this$0.e1().n(profileDetailBean);
        ProfileSummaryBean profileSummaryBean = this.this$0.l1().get(this.$profileId);
        if (profileSummaryBean == null) {
            profileSummaryBean = new ProfileSummaryBean();
            this.this$0.l1().put(this.$profileId, profileSummaryBean);
        }
        profileSummaryBean.setProfileDetailBean(profileDetailBean);
        ArrayList arrayList = new ArrayList(this.this$0.l1().values());
        OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository = this.this$0;
        onTheGoIntegratedCloudRepository.V1(this.this$0.f1() + '_' + this.this$0.g1(), (ServiceVersionInfo) null, arrayList);
        this.this$0.k1().n(arrayList);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ProfileDetailBean) obj);
        return d1.f92397a;
    }
}
