package com.tplink.tpm5.component.network.device.viewmodel;

import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "x", "y", "a", "(II)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
final class DeviceTopologyHelper$sortTopologyVirtualView$2 extends Lambda implements p<Integer, Integer, Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final DeviceTopologyHelper$sortTopologyVirtualView$2 f73761a = new DeviceTopologyHelper$sortTopologyVirtualView$2();

    DeviceTopologyHelper$sortTopologyVirtualView$2() {
        super(2);
    }

    @NotNull
    public final Integer a(int i10, int i11) {
        return Integer.valueOf(f0.t(i10, i11));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Number) obj).intValue(), ((Number) obj2).intValue());
    }
}
