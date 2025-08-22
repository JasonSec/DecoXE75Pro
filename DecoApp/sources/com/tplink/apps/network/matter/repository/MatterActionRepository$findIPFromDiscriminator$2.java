package com.tplink.apps.network.matter.repository;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import td.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class MatterActionRepository$findIPFromDiscriminator$2 extends Lambda implements l<Throwable, String> {

    /* renamed from: a  reason: collision with root package name */
    public static final MatterActionRepository$findIPFromDiscriminator$2 f44594a = new MatterActionRepository$findIPFromDiscriminator$2();

    MatterActionRepository$findIPFromDiscriminator$2() {
        super(1);
    }

    /* renamed from: a */
    public final String invoke(@NotNull Throwable th2) {
        f0.p(th2, "it");
        String j10 = MatterActionRepository.f44556d;
        a.g(j10, "find device's ip exception:" + th2 + " , start to find with ble");
        return "";
    }
}
