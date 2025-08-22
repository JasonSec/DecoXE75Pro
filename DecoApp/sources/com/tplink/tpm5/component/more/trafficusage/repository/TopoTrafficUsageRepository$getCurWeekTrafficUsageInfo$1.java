package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageInfoResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import mi.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;", "weekResult", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "c", "(Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getCurWeekTrafficUsageInfo$1 extends Lambda implements l<TrafficUsageInfoResult, e0<? extends TrafficUsageInfoResult>> {
    final /* synthetic */ TopoTrafficUsageRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTrafficUsageRepository$getCurWeekTrafficUsageInfo$1(TopoTrafficUsageRepository topoTrafficUsageRepository) {
        super(1);
        this.this$0 = topoTrafficUsageRepository;
    }

    /* access modifiers changed from: private */
    public static final e0 d(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final TrafficUsageInfoResult f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (TrafficUsageInfoResult) lVar.invoke(obj);
    }

    /* renamed from: c */
    public final e0<? extends TrafficUsageInfoResult> invoke(@NotNull final TrafficUsageInfoResult trafficUsageInfoResult) {
        Long l10;
        Long l11;
        f0.p(trafficUsageInfoResult, "weekResult");
        final int c10 = a.c();
        boolean z10 = true;
        if (c10 > 1) {
            Collection totalTrafficUsedListDownload = trafficUsageInfoResult.getTotalTrafficUsedListDownload();
            if ((totalTrafficUsedListDownload == null || totalTrafficUsedListDownload.isEmpty()) || ((l11 = trafficUsageInfoResult.getTotalTrafficUsedListDownload().get(c10 - 1)) != null && l11.longValue() == 0)) {
                Collection totalTrafficUsedListUpload = trafficUsageInfoResult.getTotalTrafficUsedListUpload();
                if (totalTrafficUsedListUpload != null && !totalTrafficUsedListUpload.isEmpty()) {
                    z10 = false;
                }
                if (z10 || ((l10 = trafficUsageInfoResult.getTotalTrafficUsedListUpload().get(c10 - 1)) != null && l10.longValue() == 0)) {
                    TopoTrafficUsageRepository topoTrafficUsageRepository = this.this$0;
                    Long e10 = a.e();
                    f0.o(e10, "getLastDate()");
                    z H0 = topoTrafficUsageRepository.H1("day", e10.longValue(), (Long) null, false);
                    final TopoTrafficUsageRepository topoTrafficUsageRepository2 = this.this$0;
                    return H0.flatMap(new i1(new l<TrafficUsageInfoResult, e0<? extends TrafficUsageInfoResult>>() {
                        /* access modifiers changed from: private */
                        public static final TrafficUsageInfoResult c(l lVar, Object obj) {
                            f0.p(lVar, "$tmp0");
                            return (TrafficUsageInfoResult) lVar.invoke(obj);
                        }

                        /* renamed from: b */
                        public final e0<? extends TrafficUsageInfoResult> invoke(@NotNull TrafficUsageInfoResult trafficUsageInfoResult) {
                            f0.p(trafficUsageInfoResult, "lastDayResult");
                            final TrafficUsageInfoResult mergeDay = trafficUsageInfoResult.mergeDay(trafficUsageInfoResult, c10 - 1);
                            TopoTrafficUsageRepository topoTrafficUsageRepository = topoTrafficUsageRepository2;
                            Long a10 = a.a();
                            f0.o(a10, "getCurrentDate()");
                            z H0 = topoTrafficUsageRepository.H1("day", a10.longValue(), (Long) null, false);
                            final int i10 = c10;
                            return H0.map(new k1(new l<TrafficUsageInfoResult, TrafficUsageInfoResult>() {
                                /* renamed from: a */
                                public final TrafficUsageInfoResult invoke(@NotNull TrafficUsageInfoResult trafficUsageInfoResult) {
                                    f0.p(trafficUsageInfoResult, "it");
                                    return mergeDay.mergeDay(trafficUsageInfoResult, i10);
                                }
                            }));
                        }
                    }));
                }
            }
        }
        TopoTrafficUsageRepository topoTrafficUsageRepository3 = this.this$0;
        Long a10 = a.a();
        f0.o(a10, "getCurrentDate()");
        return topoTrafficUsageRepository3.H1("day", a10.longValue(), (Long) null, false).map(new j1(new l<TrafficUsageInfoResult, TrafficUsageInfoResult>() {
            /* renamed from: a */
            public final TrafficUsageInfoResult invoke(@NotNull TrafficUsageInfoResult trafficUsageInfoResult) {
                f0.p(trafficUsageInfoResult, "it");
                return trafficUsageInfoResult.mergeDay(trafficUsageInfoResult, c10);
            }
        }));
    }
}
