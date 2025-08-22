package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.nbu.bean.kidshield.KidShieldResult;
import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/kidshield/KidShieldResult;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "it", "Lio/reactivex/g;", "a", "(Lcom/tplink/nbu/bean/kidshield/KidShieldResult;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$modifyProfileAdjustTimeManage$1 extends Lambda implements l<KidShieldResult<Void>, g> {

    /* renamed from: a  reason: collision with root package name */
    public static final OnTheGoIntegratedCloudRepository$modifyProfileAdjustTimeManage$1 f28865a = new OnTheGoIntegratedCloudRepository$modifyProfileAdjustTimeManage$1();

    OnTheGoIntegratedCloudRepository$modifyProfileAdjustTimeManage$1() {
        super(1);
    }

    /* renamed from: a */
    public final g invoke(@NotNull KidShieldResult<Void> kidShieldResult) {
        f0.p(kidShieldResult, "it");
        return kidShieldResult.getCode() == 0 ? a.w() : a.T(new NbuCloudException(kidShieldResult.getCode(), kidShieldResult.getMessage()));
    }
}
