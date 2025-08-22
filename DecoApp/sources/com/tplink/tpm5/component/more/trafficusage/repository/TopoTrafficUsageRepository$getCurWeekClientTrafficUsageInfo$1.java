package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.tpm5.component.more.trafficusage.repository.bo.ClientTrafficUsageBean;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import mi.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/ClientTrafficUsageBean;", "weekResult", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "c", "(Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/ClientTrafficUsageBean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getCurWeekClientTrafficUsageInfo$1 extends Lambda implements l<ClientTrafficUsageBean, e0<? extends ClientTrafficUsageBean>> {
    final /* synthetic */ String $clientMac;
    final /* synthetic */ TopoTrafficUsageRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTrafficUsageRepository$getCurWeekClientTrafficUsageInfo$1(TopoTrafficUsageRepository topoTrafficUsageRepository, String str) {
        super(1);
        this.this$0 = topoTrafficUsageRepository;
        this.$clientMac = str;
    }

    /* access modifiers changed from: private */
    public static final e0 d(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ClientTrafficUsageBean f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ClientTrafficUsageBean) lVar.invoke(obj);
    }

    /* renamed from: c */
    public final e0<? extends ClientTrafficUsageBean> invoke(@NotNull final ClientTrafficUsageBean clientTrafficUsageBean) {
        Long l10;
        Long l11;
        f0.p(clientTrafficUsageBean, "weekResult");
        final int c10 = a.c();
        boolean z10 = true;
        if (c10 > 1) {
            Collection trafficUsedListDownload = clientTrafficUsageBean.getTrafficUsedListDownload();
            if ((trafficUsedListDownload == null || trafficUsedListDownload.isEmpty()) || ((l11 = clientTrafficUsageBean.getTrafficUsedListDownload().get(c10 - 1)) != null && l11.longValue() == 0)) {
                Collection trafficUsedListUpload = clientTrafficUsageBean.getTrafficUsedListUpload();
                if (trafficUsedListUpload != null && !trafficUsedListUpload.isEmpty()) {
                    z10 = false;
                }
                if (z10 || ((l10 = clientTrafficUsageBean.getTrafficUsedListUpload().get(c10 - 1)) != null && l10.longValue() == 0)) {
                    TopoTrafficUsageRepository topoTrafficUsageRepository = this.this$0;
                    Long e10 = a.e();
                    f0.o(e10, "getLastDate()");
                    z z02 = topoTrafficUsageRepository.l1("day", e10.longValue(), (Long) null, this.$clientMac, false);
                    final TopoTrafficUsageRepository topoTrafficUsageRepository2 = this.this$0;
                    final String str = this.$clientMac;
                    return z02.flatMap(new f1(new l<ClientTrafficUsageBean, e0<? extends ClientTrafficUsageBean>>() {
                        /* access modifiers changed from: private */
                        public static final ClientTrafficUsageBean c(l lVar, Object obj) {
                            f0.p(lVar, "$tmp0");
                            return (ClientTrafficUsageBean) lVar.invoke(obj);
                        }

                        /* renamed from: b */
                        public final e0<? extends ClientTrafficUsageBean> invoke(@NotNull ClientTrafficUsageBean clientTrafficUsageBean) {
                            f0.p(clientTrafficUsageBean, "lastDayResult");
                            final ClientTrafficUsageBean mergeDay = clientTrafficUsageBean.mergeDay(clientTrafficUsageBean, c10 - 1);
                            TopoTrafficUsageRepository topoTrafficUsageRepository = topoTrafficUsageRepository2;
                            Long a10 = a.a();
                            f0.o(a10, "getCurrentDate()");
                            z z02 = topoTrafficUsageRepository.l1("day", a10.longValue(), (Long) null, str, false);
                            final int i10 = c10;
                            return z02.map(new h1(new l<ClientTrafficUsageBean, ClientTrafficUsageBean>() {
                                /* renamed from: a */
                                public final ClientTrafficUsageBean invoke(@NotNull ClientTrafficUsageBean clientTrafficUsageBean) {
                                    f0.p(clientTrafficUsageBean, "it");
                                    return mergeDay.mergeDay(clientTrafficUsageBean, i10);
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
        return topoTrafficUsageRepository3.l1("day", a10.longValue(), (Long) null, this.$clientMac, false).map(new g1(new l<ClientTrafficUsageBean, ClientTrafficUsageBean>() {
            /* renamed from: a */
            public final ClientTrafficUsageBean invoke(@NotNull ClientTrafficUsageBean clientTrafficUsageBean) {
                f0.p(clientTrafficUsageBean, "it");
                return clientTrafficUsageBean.mergeDay(clientTrafficUsageBean, c10);
            }
        }));
    }
}
