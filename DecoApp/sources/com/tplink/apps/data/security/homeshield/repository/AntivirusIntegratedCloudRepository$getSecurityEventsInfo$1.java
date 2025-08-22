package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.nbu.bean.homecare.AntivirusCommonResult;
import com.tplink.nbu.bean.homecare.SecurityEventsResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/homecare/AntivirusCommonResult;", "Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;", "obj", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/AntivirusCommonResult;)Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getSecurityEventsInfo$1 extends Lambda implements l<AntivirusCommonResult<SecurityEventsResult>, SecurityEventsResult> {

    /* renamed from: a  reason: collision with root package name */
    public static final AntivirusIntegratedCloudRepository$getSecurityEventsInfo$1 f29121a = new AntivirusIntegratedCloudRepository$getSecurityEventsInfo$1();

    AntivirusIntegratedCloudRepository$getSecurityEventsInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final SecurityEventsResult invoke(@NotNull AntivirusCommonResult<SecurityEventsResult> antivirusCommonResult) {
        f0.p(antivirusCommonResult, "obj");
        return antivirusCommonResult.getData();
    }
}
