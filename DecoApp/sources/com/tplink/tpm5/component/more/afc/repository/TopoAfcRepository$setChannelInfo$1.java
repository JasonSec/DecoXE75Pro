package com.tplink.tpm5.component.more.afc.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthSwitchSettingResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/wireless/repository/bo/result/BandwidthSwitchSettingResult;", "it", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/wireless/repository/bo/result/BandwidthSwitchSettingResult;)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
final class TopoAfcRepository$setChannelInfo$1 extends Lambda implements l<BandwidthSwitchSettingResult, Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoAfcRepository$setChannelInfo$1 f61084a = new TopoAfcRepository$setChannelInfo$1();

    TopoAfcRepository$setChannelInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final Integer invoke(@NotNull BandwidthSwitchSettingResult bandwidthSwitchSettingResult) {
        f0.p(bandwidthSwitchSettingResult, "it");
        return Integer.valueOf(bandwidthSwitchSettingResult.getCountdown());
    }
}
