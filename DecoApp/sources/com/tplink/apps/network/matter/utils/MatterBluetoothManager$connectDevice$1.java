package com.tplink.apps.network.matter.utils;

import android.bluetooth.BluetoothGatt;
import android.content.Context;
import chip.platform.AndroidChipPlatform;
import com.tplink.matter.b;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import td.a;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00000\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/bluetooth/BluetoothGatt;", "gatt", "kotlin.jvm.PlatformType", "a", "(Landroid/bluetooth/BluetoothGatt;)Landroid/bluetooth/BluetoothGatt;"}, k = 3, mv = {1, 7, 1})
final class MatterBluetoothManager$connectDevice$1 extends Lambda implements l<BluetoothGatt, BluetoothGatt> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MatterBluetoothManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MatterBluetoothManager$connectDevice$1(MatterBluetoothManager matterBluetoothManager, Context context) {
        super(1);
        this.this$0 = matterBluetoothManager;
        this.$context = context;
    }

    /* renamed from: a */
    public final BluetoothGatt invoke(@NotNull BluetoothGatt bluetoothGatt) {
        f0.p(bluetoothGatt, "gatt");
        this.this$0.f44609b = bluetoothGatt;
        MatterBluetoothManager matterBluetoothManager = this.this$0;
        b bVar = b.f57331a;
        AndroidChipPlatform j10 = bVar.j(this.$context);
        f0.m(j10);
        matterBluetoothManager.f44610c = j10.getBLEManager().addConnection(this.this$0.f44609b);
        AndroidChipPlatform j11 = bVar.j(this.$context);
        f0.m(j11);
        j11.getBLEManager().setBleCallback(this.this$0);
        a.l("chip.BluetoothManager", "Connecting " + this.this$0.f44609b + "  " + this.this$0.h());
        return bluetoothGatt;
    }
}
