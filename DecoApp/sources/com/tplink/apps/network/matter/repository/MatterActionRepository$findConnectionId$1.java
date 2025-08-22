package com.tplink.apps.network.matter.repository;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import com.tplink.apps.network.matter.utils.MatterBluetoothManager;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/bluetooth/BluetoothDevice;", "bleDevice", "Lio/reactivex/e0;", "Landroid/bluetooth/BluetoothGatt;", "kotlin.jvm.PlatformType", "a", "(Landroid/bluetooth/BluetoothDevice;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class MatterActionRepository$findConnectionId$1 extends Lambda implements l<BluetoothDevice, e0<? extends BluetoothGatt>> {
    final /* synthetic */ Context $mContext;
    final /* synthetic */ MatterActionRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MatterActionRepository$findConnectionId$1(MatterActionRepository matterActionRepository, Context context) {
        super(1);
        this.this$0 = matterActionRepository;
        this.$mContext = context;
    }

    /* renamed from: a */
    public final e0<? extends BluetoothGatt> invoke(@NotNull BluetoothDevice bluetoothDevice) {
        f0.p(bluetoothDevice, "bleDevice");
        MatterBluetoothManager i10 = this.this$0.f44568b;
        f0.m(i10);
        return i10.e(this.$mContext, bluetoothDevice);
    }
}
