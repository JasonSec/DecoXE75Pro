package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$removeProfile$3 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ String $profileId;
    final /* synthetic */ ProfileSummaryBean $summaryBean;
    final /* synthetic */ OnTheGoIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnTheGoIntegratedCloudRepository$removeProfile$3(ProfileSummaryBean profileSummaryBean, OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository, String str) {
        super(1);
        this.$summaryBean = profileSummaryBean;
        this.this$0 = onTheGoIntegratedCloudRepository;
        this.$profileId = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        ProfileSummaryBean profileSummaryBean = this.$summaryBean;
        if (profileSummaryBean != null) {
            OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository = this.this$0;
            onTheGoIntegratedCloudRepository.l1().put(this.$profileId, profileSummaryBean);
            onTheGoIntegratedCloudRepository.k1().n(new ArrayList(onTheGoIntegratedCloudRepository.l1().values()));
        }
    }
}
