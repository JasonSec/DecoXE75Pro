package va;

import android.bluetooth.BluetoothGatt;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001f\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lva/a;", "", "Landroid/bluetooth/BluetoothGatt;", "a", "", "b", "gatt", "connectionId", "c", "", "toString", "hashCode", "other", "", "equals", "Landroid/bluetooth/BluetoothGatt;", "f", "()Landroid/bluetooth/BluetoothGatt;", "I", "e", "()I", "<init>", "(Landroid/bluetooth/BluetoothGatt;I)V", "matter_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final BluetoothGatt f52626a;

    /* renamed from: b  reason: collision with root package name */
    private final int f52627b;

    public a(@Nullable BluetoothGatt bluetoothGatt, int i10) {
        this.f52626a = bluetoothGatt;
        this.f52627b = i10;
    }

    public static /* synthetic */ a d(a aVar, BluetoothGatt bluetoothGatt, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bluetoothGatt = aVar.f52626a;
        }
        if ((i11 & 2) != 0) {
            i10 = aVar.f52627b;
        }
        return aVar.c(bluetoothGatt, i10);
    }

    @Nullable
    public final BluetoothGatt a() {
        return this.f52626a;
    }

    public final int b() {
        return this.f52627b;
    }

    @NotNull
    public final a c(@Nullable BluetoothGatt bluetoothGatt, int i10) {
        return new a(bluetoothGatt, i10);
    }

    public final int e() {
        return this.f52627b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f52626a, aVar.f52626a) && this.f52627b == aVar.f52627b;
    }

    @Nullable
    public final BluetoothGatt f() {
        return this.f52626a;
    }

    public int hashCode() {
        BluetoothGatt bluetoothGatt = this.f52626a;
        return ((bluetoothGatt == null ? 0 : bluetoothGatt.hashCode()) * 31) + Integer.hashCode(this.f52627b);
    }

    @NotNull
    public String toString() {
        return "MatterBleConnectInfo(gatt=" + this.f52626a + ", connectionId=" + this.f52627b + ')';
    }
}
