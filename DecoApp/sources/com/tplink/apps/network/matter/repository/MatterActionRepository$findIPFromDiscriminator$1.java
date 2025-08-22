package com.tplink.apps.network.matter.repository;

import android.text.TextUtils;
import chip.devicecontroller.ChipDeviceController;
import chip.devicecontroller.DiscoveredDevice;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import td.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Long;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class MatterActionRepository$findIPFromDiscriminator$1 extends Lambda implements l<Long, String> {
    final /* synthetic */ ChipDeviceController $chipDeviceController;
    final /* synthetic */ long $expectedDiscriminator;
    final /* synthetic */ boolean $hasShortDiscriminator;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MatterActionRepository$findIPFromDiscriminator$1(ChipDeviceController chipDeviceController, boolean z10, long j10) {
        super(1);
        this.$chipDeviceController = chipDeviceController;
        this.$hasShortDiscriminator = z10;
        this.$expectedDiscriminator = j10;
    }

    /* renamed from: a */
    public final String invoke(@NotNull Long l10) {
        f0.p(l10, "it");
        String str = "";
        for (int i10 = 0; i10 < 10; i10++) {
            String j10 = MatterActionRepository.f44556d;
            a.e(j10, "findIPFromDiscriminator loop " + i10);
            DiscoveredDevice discoveredDevice = this.$chipDeviceController.getDiscoveredDevice(i10);
            if (discoveredDevice == null) {
                String j11 = MatterActionRepository.f44556d;
                a.e(j11, "findIPFromDiscriminator loop skip null device: " + i10);
            } else {
                if (this.$expectedDiscriminator == (this.$hasShortDiscriminator ? discoveredDevice.discriminator & 3840 : discoveredDevice.discriminator)) {
                    String j12 = MatterActionRepository.f44556d;
                    a.e(j12, "findIPFromDiscriminator match!: " + discoveredDevice.ipAddress);
                    return discoveredDevice.ipAddress;
                } else if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(discoveredDevice.ipAddress)) {
                    str = discoveredDevice.ipAddress;
                    f0.o(str, "device.ipAddress");
                }
            }
        }
        return "";
    }
}
