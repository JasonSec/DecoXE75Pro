package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.nbu.bean.kidshield.KidShieldResult;
import com.tplink.nbu.bean.kidshield.ProfileListParams;
import com.tplink.nbu.bean.kidshield.ProfileListResult;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003 \u0005*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/nbu/bean/kidshield/ProfileListParams;", "it", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/kidshield/KidShieldResult;", "Lcom/tplink/nbu/bean/kidshield/ProfileListResult;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/kidshield/ProfileListParams;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$getRemoteProfileListData$2 extends Lambda implements l<ProfileListParams, e0<? extends KidShieldResult<ProfileListResult>>> {
    final /* synthetic */ OnTheGoIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnTheGoIntegratedCloudRepository$getRemoteProfileListData$2(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository) {
        super(1);
        this.this$0 = onTheGoIntegratedCloudRepository;
    }

    /* renamed from: a */
    public final e0<? extends KidShieldResult<ProfileListResult>> invoke(@NotNull ProfileListParams profileListParams) {
        f0.p(profileListParams, "it");
        return this.this$0.f28837a.l(this.this$0.S0(), profileListParams);
    }
}
