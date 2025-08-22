package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.nbu.bean.homecare.AntivirusCommonResult;
import com.tplink.nbu.bean.homecare.MaliciousContentResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/homecare/AntivirusCommonResult;", "Lcom/tplink/nbu/bean/homecare/MaliciousContentResult;", "obj", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/AntivirusCommonResult;)Lcom/tplink/nbu/bean/homecare/MaliciousContentResult;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getMaliciousContentInfo$3 extends Lambda implements l<AntivirusCommonResult<MaliciousContentResult>, MaliciousContentResult> {

    /* renamed from: a  reason: collision with root package name */
    public static final AntivirusIntegratedCloudRepository$getMaliciousContentInfo$3 f29119a = new AntivirusIntegratedCloudRepository$getMaliciousContentInfo$3();

    AntivirusIntegratedCloudRepository$getMaliciousContentInfo$3() {
        super(1);
    }

    /* renamed from: a */
    public final MaliciousContentResult invoke(@NotNull AntivirusCommonResult<MaliciousContentResult> antivirusCommonResult) {
        f0.p(antivirusCommonResult, "obj");
        return antivirusCommonResult.getData();
    }
}
