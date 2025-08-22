package com.tplink.tpm5.component.more.dmz.repository;

import com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import w5.c;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/lan/repository/bo/results/LanIPResult;", "it", "Lw5/c;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/lan/repository/bo/results/LanIPResult;)Lw5/c;"}, k = 3, mv = {1, 7, 1})
final class TopoDmzSettingRepository$getLanIpInfo$1 extends Lambda implements l<LanIPResult, c> {
    final /* synthetic */ TopoDmzSettingRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoDmzSettingRepository$getLanIpInfo$1(TopoDmzSettingRepository topoDmzSettingRepository) {
        super(1);
        this.this$0 = topoDmzSettingRepository;
    }

    /* renamed from: a */
    public final c invoke(@NotNull LanIPResult lanIPResult) {
        f0.p(lanIPResult, "it");
        return this.this$0.C(lanIPResult);
    }
}
