package com.tplink.apps.data.parentalcontrols.athome.repository;

import androidx.constraintlayout.core.motion.utils.v;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Throwable;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class AtHomeInsightsIntegratedCloudRepository$generateRequest$1 extends Lambda implements l<Throwable, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final AtHomeInsightsIntegratedCloudRepository$generateRequest$1 f28785a = new AtHomeInsightsIntegratedCloudRepository$generateRequest$1();

    AtHomeInsightsIntegratedCloudRepository$generateRequest$1() {
        super(1);
    }

    @NotNull
    public final Boolean invoke(@NotNull Throwable th2) {
        f0.p(th2, "it");
        boolean z10 = false;
        if (th2 instanceof HttpException) {
            z10 = CollectionsKt__CollectionsKt.M(500, 501, 502, 503, 504, Integer.valueOf(v.g.f6258m)).contains(Integer.valueOf(((HttpException) th2).code()));
        }
        return Boolean.valueOf(z10);
    }
}
