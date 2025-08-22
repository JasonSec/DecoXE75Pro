package com.tplink.apps.data.parentalcontrols.athome.repository;

import gm.l;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import pd.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Long;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$isProfileListNeedSync$2 extends Lambda implements l<Long, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final AtHomeInsightsIntegratedCloudRepository$isProfileListNeedSync$2 f28788a = new AtHomeInsightsIntegratedCloudRepository$isProfileListNeedSync$2();

    AtHomeInsightsIntegratedCloudRepository$isProfileListNeedSync$2() {
        super(1);
    }

    /* renamed from: a */
    public final Boolean invoke(@NotNull Long l10) {
        f0.p(l10, "it");
        return Boolean.valueOf(a.b(new Date(l10.longValue()), new Date(System.currentTimeMillis())) >= 7);
    }
}
