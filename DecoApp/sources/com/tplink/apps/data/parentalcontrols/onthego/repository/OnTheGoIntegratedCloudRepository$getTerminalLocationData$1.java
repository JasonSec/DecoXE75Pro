package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.nbu.bean.kidshield.KidShieldResult;
import com.tplink.nbu.bean.kidshield.ProfileParams;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0014\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/kidshield/KidShieldResult;", "Lcom/tplink/nbu/bean/kidshield/TerminalLocationBean;", "kotlin.jvm.PlatformType", "it", "Lio/reactivex/e0;", "b", "(Lcom/tplink/nbu/bean/kidshield/KidShieldResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$getTerminalLocationData$1 extends Lambda implements l<KidShieldResult<TerminalLocationBean>, e0<? extends TerminalLocationBean>> {
    final /* synthetic */ ProfileParams $params;
    final /* synthetic */ OnTheGoIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnTheGoIntegratedCloudRepository$getTerminalLocationData$1(ProfileParams profileParams, OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository) {
        super(1);
        this.$params = profileParams;
        this.this$0 = onTheGoIntegratedCloudRepository;
    }

    /* access modifiers changed from: private */
    public static final e0 c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* renamed from: b */
    public final e0<? extends TerminalLocationBean> invoke(@NotNull KidShieldResult<TerminalLocationBean> kidShieldResult) {
        f0.p(kidShieldResult, "it");
        z<Long> timer = z.timer(OnTheGoIntegratedCloudRepository.f28828r.f(), TimeUnit.SECONDS);
        final ProfileParams profileParams = this.$params;
        final OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository = this.this$0;
        return timer.flatMap(new s0(new l<Long, e0<? extends TerminalLocationBean>>() {
            /* access modifiers changed from: private */
            public static final TerminalLocationBean c(l lVar, Object obj) {
                f0.p(lVar, "$tmp0");
                return (TerminalLocationBean) lVar.invoke(obj);
            }

            /* renamed from: b */
            public final e0<? extends TerminalLocationBean> invoke(@NotNull Long l10) {
                f0.p(l10, "it");
                profileParams.setSilentPush(Boolean.TRUE);
                return onTheGoIntegratedCloudRepository.f28837a.d(onTheGoIntegratedCloudRepository.S0(), profileParams).map(new t0(AnonymousClass1.f28862a));
            }
        }));
    }
}
