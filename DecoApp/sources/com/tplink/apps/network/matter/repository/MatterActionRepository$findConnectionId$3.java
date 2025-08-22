package com.tplink.apps.network.matter.repository;

import android.bluetooth.BluetoothGatt;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import va.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "Lva/a;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lva/a;"}, k = 3, mv = {1, 7, 1})
final class MatterActionRepository$findConnectionId$3 extends Lambda implements l<Throwable, a> {

    /* renamed from: a  reason: collision with root package name */
    public static final MatterActionRepository$findConnectionId$3 f44592a = new MatterActionRepository$findConnectionId$3();

    MatterActionRepository$findConnectionId$3() {
        super(1);
    }

    /* renamed from: a */
    public final a invoke(@NotNull Throwable th2) {
        f0.p(th2, "it");
        String j10 = MatterActionRepository.f44556d;
        td.a.g(j10, "findConnectionId: error: " + th2);
        return new a((BluetoothGatt) null, -1);
    }
}
