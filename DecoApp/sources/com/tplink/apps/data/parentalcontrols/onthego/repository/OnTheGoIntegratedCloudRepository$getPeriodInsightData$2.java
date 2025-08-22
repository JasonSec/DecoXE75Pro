package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.nbu.bean.kidshield.KidProfileInsightParams;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import pd.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "cacheKey", "Lio/reactivex/e0;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "kotlin.jvm.PlatformType", "c", "(Ljava/lang/String;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$getPeriodInsightData$2 extends Lambda implements l<String, e0<? extends ProfileInsights>> {
    final /* synthetic */ Date $endDate;
    final /* synthetic */ String $endDateStr;
    final /* synthetic */ String $profileId;
    final /* synthetic */ long $profileToday;
    final /* synthetic */ String $startDateStr;
    final /* synthetic */ String $terminalId;
    final /* synthetic */ OnTheGoIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnTheGoIntegratedCloudRepository$getPeriodInsightData$2(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository, String str, String str2, String str3, String str4, long j10, Date date) {
        super(1);
        this.this$0 = onTheGoIntegratedCloudRepository;
        this.$profileId = str;
        this.$startDateStr = str2;
        this.$endDateStr = str3;
        this.$terminalId = str4;
        this.$profileToday = j10;
        this.$endDate = date;
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights d(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* renamed from: c */
    public final e0<? extends ProfileInsights> invoke(@NotNull String str) {
        f0.p(str, "cacheKey");
        ProfileInsights profileInsights = (ProfileInsights) this.this$0.f28849m.get(str);
        if (profileInsights != null) {
            return z.just(profileInsights);
        }
        KidProfileInsightParams kidProfileInsightParams = new KidProfileInsightParams(this.this$0.f1(), this.$profileId, this.$startDateStr, this.$endDateStr);
        kidProfileInsightParams.setTerminalId(this.$terminalId);
        z<R> map = this.this$0.f28837a.a(this.this$0.S0(), kidProfileInsightParams).map(new p0(AnonymousClass1.f28859a));
        final long j10 = this.$profileToday;
        final Date date = this.$endDate;
        final OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository = this.this$0;
        final String str2 = str;
        return map.doOnNext(new q0(new l<ProfileInsights, d1>() {
            public final void a(ProfileInsights profileInsights) {
                if (!a.w(new Date(j10), date) && date.getTime() < j10) {
                    Map E0 = onTheGoIntegratedCloudRepository.f28849m;
                    String str = str2;
                    f0.o(str, "cacheKey");
                    f0.o(profileInsights, "it");
                    E0.put(str, profileInsights);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ProfileInsights) obj);
                return d1.f92397a;
            }
        }));
    }
}
