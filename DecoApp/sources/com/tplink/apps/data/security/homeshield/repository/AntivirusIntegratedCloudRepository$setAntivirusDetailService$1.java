package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.nbu.bean.homecare.AntivirusCommonResult;
import com.tplink.nbu.bean.homecare.AntivirusStateModifyResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/AntivirusCommonResult;", "Lcom/tplink/nbu/bean/homecare/AntivirusStateModifyResult;", "kotlin.jvm.PlatformType", "result", "", "a", "(Lcom/tplink/nbu/bean/homecare/AntivirusCommonResult;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$setAntivirusDetailService$1 extends Lambda implements l<AntivirusCommonResult<AntivirusStateModifyResult>, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final AntivirusIntegratedCloudRepository$setAntivirusDetailService$1 f29122a = new AntivirusIntegratedCloudRepository$setAntivirusDetailService$1();

    AntivirusIntegratedCloudRepository$setAntivirusDetailService$1() {
        super(1);
    }

    /* renamed from: a */
    public final Boolean invoke(@NotNull AntivirusCommonResult<AntivirusStateModifyResult> antivirusCommonResult) {
        f0.p(antivirusCommonResult, "result");
        return Boolean.valueOf(antivirusCommonResult.getErrorCode() == 0);
    }
}
