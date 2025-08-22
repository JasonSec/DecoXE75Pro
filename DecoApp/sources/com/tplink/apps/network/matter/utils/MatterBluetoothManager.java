package com.tplink.apps.network.matter.utils;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Build;
import android.os.ParcelUuid;
import androidx.core.content.ContextCompat;
import chip.platform.AndroidChipPlatform;
import chip.platform.BleCallback;
import gm.l;
import io.reactivex.g0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.apache.commons.net.telnet.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 #2\u00020\u0001:\u0003\u0015\u0018\u001cB\u0007¢\u0006\u0004\b!\u0010\"J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\tJ\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010 \u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e8\u0006@BX\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lcom/tplink/apps/network/matter/utils/MatterBluetoothManager;", "Lchip/platform/BleCallback;", "Landroid/content/Context;", "context", "", "discriminator", "", "isShortDiscriminator", "Lio/reactivex/z;", "Landroid/bluetooth/BluetoothDevice;", "g", "device", "Landroid/bluetooth/BluetoothGatt;", "e", "", "connId", "Lkotlin/d1;", "onCloseBleComplete", "onNotifyChipConnectionClosed", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "a", "Landroid/bluetooth/BluetoothAdapter;", "mBluetoothAdapter", "b", "Landroid/bluetooth/BluetoothGatt;", "mBleGatt", "<set-?>", "c", "I", "h", "()I", "mConnectionId", "<init>", "()V", "d", "matter_release"}, k = 1, mv = {1, 7, 1})
@ExperimentalCoroutinesApi
public final class MatterBluetoothManager implements BleCallback {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final c f44605d = new c((u) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f44606e = "chip.BluetoothManager";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final String f44607f = "0000FFF6-0000-1000-8000-00805F9B34FB";

    /* renamed from: a  reason: collision with root package name */
    private final BluetoothAdapter f44608a = BluetoothAdapter.getDefaultAdapter();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public BluetoothGatt f44609b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f44610c;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0013\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\u001a\u0010\u000e\u001a\u00020\u00032\u0010\u0010\r\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\fH\u0014R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u001a\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001f\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/tplink/apps/network/matter/utils/MatterBluetoothManager$a;", "Lio/reactivex/z;", "Landroid/bluetooth/BluetoothDevice;", "Lkotlin/d1;", "i", "", "discriminator", "", "g", "", "isShortDiscriminator", "h", "Lio/reactivex/g0;", "observer", "subscribeActual", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "", "b", "J", "c", "Z", "d", "Lio/reactivex/g0;", "mObserver", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "e", "Landroid/bluetooth/BluetoothAdapter;", "mBluetoothAdapter", "<init>", "(Landroid/content/Context;JZ)V", "matter_release"}, k = 1, mv = {1, 7, 1})
    private static final class a extends z<BluetoothDevice> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f44611a;

        /* renamed from: b  reason: collision with root package name */
        private final long f44612b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f44613c;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public g0<? super BluetoothDevice> f44614d;

        /* renamed from: e  reason: collision with root package name */
        private final BluetoothAdapter f44615e = BluetoothAdapter.getDefaultAdapter();

        @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/network/matter/utils/MatterBluetoothManager$a$a", "Landroid/bluetooth/le/ScanCallback;", "", "callbackType", "Landroid/bluetooth/le/ScanResult;", "result", "Lkotlin/d1;", "onScanResult", "errorCode", "onScanFailed", "matter_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.tplink.apps.network.matter.utils.MatterBluetoothManager$a$a  reason: collision with other inner class name */
        public static final class C0379a extends ScanCallback {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f44616a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ BluetoothLeScanner f44617b;

            C0379a(a aVar, BluetoothLeScanner bluetoothLeScanner) {
                this.f44616a = aVar;
                this.f44617b = bluetoothLeScanner;
            }

            public void onScanFailed(int i10) {
                td.a.g(MatterBluetoothManager.f44606e, "Scan failed " + i10);
                g0 f10 = this.f44616a.f44614d;
                if (f10 != null) {
                    f10.onError(new Throwable("Scan failed " + i10));
                }
                g0 f11 = this.f44616a.f44614d;
                if (f11 != null) {
                    f11.onComplete();
                }
                this.f44617b.stopScan(this);
            }

            public void onScanResult(int i10, @NotNull ScanResult scanResult) {
                f0.p(scanResult, "result");
                BluetoothDevice device = scanResult.getDevice();
                g0 f10 = this.f44616a.f44614d;
                if (f10 != null) {
                    f0.o(device, com.tplink.tpm5.component.quicksetup.view.common.c.N);
                    f10.onNext(device);
                }
                g0 f11 = this.f44616a.f44614d;
                if (f11 != null) {
                    f11.onComplete();
                }
                this.f44617b.stopScan(this);
            }
        }

        public a(@NotNull Context context, long j10, boolean z10) {
            f0.p(context, "context");
            this.f44611a = context;
            this.f44612b = j10;
            this.f44613c = z10;
        }

        private final byte[] g(int i10) {
            int i11 = (i10 & fr.bmartel.protocol.http.utils.c.f80366b) | 0;
            int[] iArr = {0, i11, i11 >> 8};
            ArrayList arrayList = new ArrayList(3);
            for (int i12 = 0; i12 < 3; i12++) {
                arrayList.add(Byte.valueOf((byte) iArr[i12]));
            }
            return CollectionsKt___CollectionsKt.J5(arrayList);
        }

        private final byte[] h(boolean z10) {
            int i10;
            if (z10) {
                i10 = 0;
            } else if (!z10) {
                i10 = 255;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            int[] iArr = {255, i10, 255};
            ArrayList arrayList = new ArrayList(3);
            for (int i11 = 0; i11 < 3; i11++) {
                arrayList.add(Byte.valueOf((byte) iArr[i11]));
            }
            return CollectionsKt___CollectionsKt.J5(arrayList);
        }

        private final void i() {
            BluetoothLeScanner bluetoothLeScanner = this.f44615e.getBluetoothLeScanner();
            if (bluetoothLeScanner == null) {
                td.a.g(MatterBluetoothManager.f44606e, "No bluetooth scanner found");
                g0<? super BluetoothDevice> g0Var = this.f44614d;
                if (g0Var != null) {
                    g0Var.onError(new Exception("No bluetooth scanner found"));
                    return;
                }
                return;
            }
            C0379a aVar = new C0379a(this, bluetoothLeScanner);
            ScanFilter build = new ScanFilter.Builder().setServiceData(new ParcelUuid(UUID.fromString(MatterBluetoothManager.f44607f)), g((int) this.f44612b), h(this.f44613c)).build();
            ScanSettings build2 = new ScanSettings.Builder().setScanMode(2).build();
            td.a.l(MatterBluetoothManager.f44606e, "Starting Bluetooth scan");
            bluetoothLeScanner.startScan(u.l(build), build2, aVar);
        }

        /* access modifiers changed from: protected */
        public void subscribeActual(@Nullable g0<? super BluetoothDevice> g0Var) {
            this.f44614d = g0Var;
            i();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0002J \u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u0007H\u0002J\u001a\u0010\f\u001a\u00020\u00032\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\u0007H\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\b\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/network/matter/utils/MatterBluetoothManager$b;", "Lio/reactivex/z;", "Landroid/bluetooth/BluetoothGatt;", "Lkotlin/d1;", "g", "Landroid/content/Context;", "mContext", "Lio/reactivex/g0;", "mObserver", "Landroid/bluetooth/BluetoothGattCallback;", "f", "observer", "subscribeActual", "a", "Landroid/content/Context;", "Landroid/bluetooth/BluetoothDevice;", "b", "Landroid/bluetooth/BluetoothDevice;", "mDevice", "c", "Lio/reactivex/g0;", "<init>", "(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;)V", "matter_release"}, k = 1, mv = {1, 7, 1})
    private static final class b extends z<BluetoothGatt> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f44618a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final BluetoothDevice f44619b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private g0<? super BluetoothGatt> f44620c;

        @Metadata(d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u001a\u0010\t\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\"\u0010\u000b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016J \u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J \u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J \u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J \u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J \u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018R\u001c\u0010\u001e\u001a\n \u001c*\u0004\u0018\u00010\u00010\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001d¨\u0006\u001f"}, d2 = {"com/tplink/apps/network/matter/utils/MatterBluetoothManager$b$a", "Landroid/bluetooth/BluetoothGattCallback;", "Landroid/bluetooth/BluetoothGatt;", "gatt", "", "status", "newState", "Lkotlin/d1;", "onConnectionStateChange", "onServicesDiscovered", "mtu", "onMtuChanged", "Landroid/bluetooth/BluetoothGattCharacteristic;", "characteristic", "onCharacteristicChanged", "onCharacteristicRead", "onCharacteristicWrite", "Landroid/bluetooth/BluetoothGattDescriptor;", "descriptor", "onDescriptorRead", "onDescriptorWrite", "rssi", "onReadRemoteRssi", "onReliableWriteCompleted", "Landroid/content/Context;", "context", "", "a", "kotlin.jvm.PlatformType", "Landroid/bluetooth/BluetoothGattCallback;", "wrappedCallback", "matter_release"}, k = 1, mv = {1, 7, 1})
        public static final class a extends BluetoothGattCallback {

            /* renamed from: a  reason: collision with root package name */
            private final BluetoothGattCallback f44621a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Context f44622b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ g0<? super BluetoothGatt> f44623c;

            a(Context context, g0<? super BluetoothGatt> g0Var) {
                this.f44622b = context;
                this.f44623c = g0Var;
                AndroidChipPlatform j10 = com.tplink.matter.b.f57331a.j(context);
                f0.m(j10);
                this.f44621a = j10.getBLEManager().getCallback();
            }

            public final boolean a(@Nullable Context context) {
                if (context == null) {
                    return false;
                }
                return Build.VERSION.SDK_INT < 31 || (ContextCompat.checkSelfPermission(context, "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(context, "android.permission.BLUETOOTH_CONNECT") == 0);
            }

            public void onCharacteristicChanged(@NotNull BluetoothGatt bluetoothGatt, @NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic) {
                f0.p(bluetoothGatt, "gatt");
                f0.p(bluetoothGattCharacteristic, "characteristic");
                this.f44621a.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
            }

            public void onCharacteristicRead(@NotNull BluetoothGatt bluetoothGatt, @NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
                f0.p(bluetoothGatt, "gatt");
                f0.p(bluetoothGattCharacteristic, "characteristic");
                this.f44621a.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i10);
            }

            public void onCharacteristicWrite(@NotNull BluetoothGatt bluetoothGatt, @NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
                f0.p(bluetoothGatt, "gatt");
                f0.p(bluetoothGattCharacteristic, "characteristic");
                this.f44621a.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i10);
            }

            public void onConnectionStateChange(@Nullable BluetoothGatt bluetoothGatt, int i10, int i11) {
                super.onConnectionStateChange(bluetoothGatt, i10, i11);
                this.f44621a.onConnectionStateChange(bluetoothGatt, i10, i11);
                if (i11 == 2 && i10 == 0 && a(this.f44622b)) {
                    td.a.l("chip.BluetoothManager|onConnectionStateChange", "Discovering Services...");
                    if (bluetoothGatt != null) {
                        bluetoothGatt.discoverServices();
                    }
                }
            }

            public void onDescriptorRead(@NotNull BluetoothGatt bluetoothGatt, @NotNull BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
                f0.p(bluetoothGatt, "gatt");
                f0.p(bluetoothGattDescriptor, "descriptor");
                this.f44621a.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i10);
            }

            public void onDescriptorWrite(@NotNull BluetoothGatt bluetoothGatt, @NotNull BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
                f0.p(bluetoothGatt, "gatt");
                f0.p(bluetoothGattDescriptor, "descriptor");
                this.f44621a.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i10);
            }

            public void onMtuChanged(@Nullable BluetoothGatt bluetoothGatt, int i10, int i11) {
                super.onMtuChanged(bluetoothGatt, i10, i11);
                this.f44621a.onMtuChanged(bluetoothGatt, i10, i11);
                if (bluetoothGatt != null) {
                    g0<? super BluetoothGatt> g0Var = this.f44623c;
                    g0Var.onNext(bluetoothGatt);
                    g0Var.onComplete();
                }
            }

            public void onReadRemoteRssi(@NotNull BluetoothGatt bluetoothGatt, int i10, int i11) {
                f0.p(bluetoothGatt, "gatt");
                this.f44621a.onReadRemoteRssi(bluetoothGatt, i10, i11);
            }

            public void onReliableWriteCompleted(@NotNull BluetoothGatt bluetoothGatt, int i10) {
                f0.p(bluetoothGatt, "gatt");
                this.f44621a.onReliableWriteCompleted(bluetoothGatt, i10);
            }

            public void onServicesDiscovered(@Nullable BluetoothGatt bluetoothGatt, int i10) {
                if (a(this.f44622b)) {
                    this.f44621a.onServicesDiscovered(bluetoothGatt, i10);
                    td.a.l("chip.BluetoothManager|onServicesDiscovered", "Services Discovered");
                    if (bluetoothGatt != null) {
                        bluetoothGatt.requestMtu(f.f95293j);
                    }
                }
            }
        }

        public b(@NotNull Context context, @NotNull BluetoothDevice bluetoothDevice) {
            f0.p(context, "mContext");
            f0.p(bluetoothDevice, "mDevice");
            this.f44618a = context;
            this.f44619b = bluetoothDevice;
        }

        private final BluetoothGattCallback f(Context context, g0<? super BluetoothGatt> g0Var) {
            return new a(context, g0Var);
        }

        private final void g() {
            BluetoothDevice bluetoothDevice = this.f44619b;
            Context context = this.f44618a;
            g0<? super BluetoothGatt> g0Var = this.f44620c;
            f0.m(g0Var);
            bluetoothDevice.connectGatt(context, false, f(context, g0Var));
        }

        /* access modifiers changed from: protected */
        public void subscribeActual(@Nullable g0<? super BluetoothGatt> g0Var) {
            this.f44620c = g0Var;
            g();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/network/matter/utils/MatterBluetoothManager$c;", "", "", "CHIP_UUID", "Ljava/lang/String;", "TAG", "<init>", "()V", "matter_release"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(u uVar) {
            this();
        }
    }

    /* access modifiers changed from: private */
    public static final BluetoothGatt f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (BluetoothGatt) lVar.invoke(obj);
    }

    @NotNull
    public final z<BluetoothGatt> e(@NotNull Context context, @NotNull BluetoothDevice bluetoothDevice) {
        f0.p(context, "context");
        f0.p(bluetoothDevice, com.tplink.tpm5.component.quicksetup.view.common.c.N);
        z<BluetoothGatt> map = new b(context, bluetoothDevice).timeout(10, TimeUnit.SECONDS).switchIfEmpty(z.error((Throwable) new Exception("can not find gatt"))).map(new a(new MatterBluetoothManager$connectDevice$1(this, context)));
        f0.o(map, "fun connectDevice(\n     … gatt\n            }\n    }");
        return map;
    }

    @NotNull
    public final z<BluetoothDevice> g(@NotNull Context context, long j10, boolean z10) {
        f0.p(context, "context");
        if (!this.f44608a.isEnabled()) {
            this.f44608a.enable();
        }
        z<BluetoothDevice> switchIfEmpty = new a(context, j10, z10).timeout(10, TimeUnit.SECONDS).switchIfEmpty(z.error((Throwable) new Exception("can not find device")));
        f0.o(switchIfEmpty, "BleDeviceObservable(cont…(\"can not find device\")))");
        return switchIfEmpty;
    }

    public final int h() {
        return this.f44610c;
    }

    public void onCloseBleComplete(int i10) {
        this.f44610c = 0;
        td.a.e(f44606e, "onCloseBleComplete");
    }

    public void onNotifyChipConnectionClosed(int i10) {
        BluetoothGatt bluetoothGatt = this.f44609b;
        if (bluetoothGatt != null) {
            bluetoothGatt.close();
        }
        this.f44610c = 0;
        td.a.e(f44606e, "onNotifyChipConnectionClosed");
    }
}
