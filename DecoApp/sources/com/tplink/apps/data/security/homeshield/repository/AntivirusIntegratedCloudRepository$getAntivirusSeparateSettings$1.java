package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.apps.data.security.homeshield.model.AntivirusDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusSeparateSettings;
import gm.l;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/AntivirusSeparateSettings;", "antivirusSeparateSettings", "Lkotlin/d1;", "b", "(Lcom/tplink/apps/data/security/homeshield/model/AntivirusSeparateSettings;)V"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getAntivirusSeparateSettings$1 extends Lambda implements l<AntivirusSeparateSettings, d1> {
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$getAntivirusSeparateSettings$1(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository) {
        super(1);
        this.this$0 = antivirusIntegratedCloudRepository;
    }

    /* access modifiers changed from: private */
    public static final void c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void b(@NotNull final AntivirusSeparateSettings antivirusSeparateSettings) {
        f0.p(antivirusSeparateSettings, "antivirusSeparateSettings");
        this.this$0.H1(antivirusSeparateSettings);
        this.this$0.J1().n(this.this$0.O1());
        AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository = this.this$0;
        z j12 = antivirusIntegratedCloudRepository.K1(antivirusIntegratedCloudRepository.o2());
        final AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository2 = this.this$0;
        j12.doOnNext(new i0(new l<AntivirusDetail, d1>() {
            public final void a(@NotNull AntivirusDetail antivirusDetail) {
                f0.p(antivirusDetail, "antivirusDetailResult");
                antivirusIntegratedCloudRepository2.D1(antivirusSeparateSettings.getWebProtection(), antivirusSeparateSettings.getIntrusionPrevention(), antivirusSeparateSettings.getIotPrevention(), antivirusDetail);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((AntivirusDetail) obj);
                return d1.f92397a;
            }
        })).subscribe();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((AntivirusSeparateSettings) obj);
        return d1.f92397a;
    }
}
