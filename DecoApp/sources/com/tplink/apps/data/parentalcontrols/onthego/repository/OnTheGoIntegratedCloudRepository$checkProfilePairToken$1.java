package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.nbu.bean.kidshield.KidShieldResult;
import com.tplink.nbu.bean.kidshield.PairTokenCheckResult;
import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/kidshield/KidShieldResult;", "Lcom/tplink/nbu/bean/kidshield/PairTokenCheckResult;", "kotlin.jvm.PlatformType", "it", "a", "(Lcom/tplink/nbu/bean/kidshield/KidShieldResult;)Lcom/tplink/nbu/bean/kidshield/PairTokenCheckResult;"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$checkProfilePairToken$1 extends Lambda implements l<KidShieldResult<PairTokenCheckResult>, PairTokenCheckResult> {

    /* renamed from: a  reason: collision with root package name */
    public static final OnTheGoIntegratedCloudRepository$checkProfilePairToken$1 f28854a = new OnTheGoIntegratedCloudRepository$checkProfilePairToken$1();

    OnTheGoIntegratedCloudRepository$checkProfilePairToken$1() {
        super(1);
    }

    /* renamed from: a */
    public final PairTokenCheckResult invoke(@NotNull KidShieldResult<PairTokenCheckResult> kidShieldResult) {
        f0.p(kidShieldResult, "it");
        if (kidShieldResult.getCode() == 0) {
            return kidShieldResult.getResult();
        }
        throw new NbuCloudException(kidShieldResult.getCode(), kidShieldResult.getMessage());
    }
}
