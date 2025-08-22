package com.tplink.apps.network.matter.repository;

import android.bluetooth.BluetoothGatt;
import com.tplink.apps.network.matter.utils.MatterBluetoothManager;
import com.tplink.matter.b;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import va.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/bluetooth/BluetoothGatt;", "gatt", "Lva/a;", "kotlin.jvm.PlatformType", "a", "(Landroid/bluetooth/BluetoothGatt;)Lva/a;"}, k = 3, mv = {1, 7, 1})
final class MatterActionRepository$findConnectionId$2 extends Lambda implements l<BluetoothGatt, a> {
    final /* synthetic */ MatterActionRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MatterActionRepository$findConnectionId$2(MatterActionRepository matterActionRepository) {
        super(1);
        this.this$0 = matterActionRepository;
    }

    /* renamed from: a */
    public final a invoke(@NotNull BluetoothGatt bluetoothGatt) {
        f0.p(bluetoothGatt, "gatt");
        String j10 = MatterActionRepository.f44556d;
        td.a.l(j10, "connectMatterDevice: " + bluetoothGatt);
        b.f57331a.z(bluetoothGatt);
        MatterBluetoothManager i10 = this.this$0.f44568b;
        f0.m(i10);
        return new a(bluetoothGatt, i10.h());
    }
}
