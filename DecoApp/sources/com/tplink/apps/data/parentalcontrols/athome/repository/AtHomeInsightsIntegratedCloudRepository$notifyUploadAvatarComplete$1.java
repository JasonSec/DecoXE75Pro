package com.tplink.apps.data.parentalcontrols.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.c;
import com.tplink.nbu.bean.homecare.ProfileAvatarResult;
import com.tplink.nbu.bean.homecare.ProfileAvatarUrlBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042*\u0010\u0003\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/ProfileAvatarResult;", "Lcom/tplink/nbu/bean/homecare/ProfileAvatarUrlBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/nbu/bean/homecare/ProfileAvatarResult;)V"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$notifyUploadAvatarComplete$1 extends Lambda implements l<ProfileAvatarResult<ProfileAvatarUrlBean>, d1> {
    final /* synthetic */ String $avatarBase64;
    final /* synthetic */ String $profileId;
    final /* synthetic */ AtHomeInsightsIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AtHomeInsightsIntegratedCloudRepository$notifyUploadAvatarComplete$1(AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository, String str, String str2) {
        super(1);
        this.this$0 = atHomeInsightsIntegratedCloudRepository;
        this.$profileId = str;
        this.$avatarBase64 = str2;
    }

    public final void a(ProfileAvatarResult<ProfileAvatarUrlBean> profileAvatarResult) {
        this.this$0.n3(new c(this.$profileId, "custom", this.$avatarBase64, System.currentTimeMillis()));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ProfileAvatarResult) obj);
        return d1.f92397a;
    }
}
