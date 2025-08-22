package com.tplink.apps.data.parentalcontrols.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import pd.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "t", "Lio/reactivex/e0;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$getCloudDailyInsightData$2 extends Lambda implements l<Throwable, e0<? extends ProfileInsights>> {
    final /* synthetic */ Date $date;
    final /* synthetic */ boolean $isToday;
    final /* synthetic */ String $ownerId;
    final /* synthetic */ AtHomeInsightsIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AtHomeInsightsIntegratedCloudRepository$getCloudDailyInsightData$2(boolean z10, AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository, String str, Date date) {
        super(1);
        this.$isToday = z10;
        this.this$0 = atHomeInsightsIntegratedCloudRepository;
        this.$ownerId = str;
        this.$date = date;
    }

    /* renamed from: a */
    public final e0<? extends ProfileInsights> invoke(@NotNull Throwable th2) {
        f0.p(th2, "t");
        return this.$isToday ? this.this$0.b1(this.$ownerId) : (!this.this$0.N0() || a.b(this.$date, new Date()) >= 6) ? z.error(th2) : this.this$0.t(this.$ownerId, this.$date);
    }
}
