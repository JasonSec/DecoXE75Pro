package chip.platform;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AndroidBleManager implements BleManager {
    private static String CLIENT_CHARACTERISTIC_CONFIG = "00002902-0000-1000-8000-00805f9b34fb";
    public static final int INITIAL_CONNECTIONS = 4;
    /* access modifiers changed from: private */
    public static final String TAG = "AndroidBleManager";
    private BleCallback mBleCallback;
    private final List<BluetoothGatt> mConnections = new ArrayList(4);
    private BluetoothGattCallback mGattCallback = new BluetoothGattCallback() {
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            byte[] access$300 = AndroidBleManager.convertUUIDToBytes(bluetoothGattCharacteristic.getService().getUuid());
            byte[] access$3002 = AndroidBleManager.convertUUIDToBytes(bluetoothGattCharacteristic.getUuid());
            int access$000 = AndroidBleManager.this.getConnId(bluetoothGatt);
            if (access$000 > 0) {
                AndroidBleManager.this.mPlatform.handleIndicationReceived(access$000, access$300, access$3002, bluetoothGattCharacteristic.getValue());
            } else {
                Log.e(AndroidBleManager.TAG, "onCharacteristicChanged no active connection");
            }
        }

        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
        }

        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            String access$100;
            String str;
            byte[] access$300 = AndroidBleManager.convertUUIDToBytes(bluetoothGattCharacteristic.getService().getUuid());
            byte[] access$3002 = AndroidBleManager.convertUUIDToBytes(bluetoothGattCharacteristic.getUuid());
            if (i10 != 0) {
                access$100 = AndroidBleManager.TAG;
                str = "onCharacteristicWrite for " + bluetoothGattCharacteristic.getUuid().toString() + " failed with status: " + i10;
            } else {
                int access$000 = AndroidBleManager.this.getConnId(bluetoothGatt);
                if (access$000 > 0) {
                    AndroidBleManager.this.mPlatform.handleWriteConfirmation(access$000, access$300, access$3002, i10 == 0);
                    return;
                } else {
                    access$100 = AndroidBleManager.TAG;
                    str = "onCharacteristicWrite no active connection";
                }
            }
            Log.e(access$100, str);
        }

        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
            if (i11 == 0) {
                int access$000 = AndroidBleManager.this.getConnId(bluetoothGatt);
                if (access$000 > 0) {
                    Log.d(AndroidBleManager.TAG, "onConnectionStateChange Disconnected");
                    AndroidBleManager.this.mPlatform.handleConnectionError(access$000);
                    return;
                }
                Log.e(AndroidBleManager.TAG, "onConnectionStateChange disconnected: no active connection");
            }
        }

        public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
        }

        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
            BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
            byte[] access$300 = AndroidBleManager.convertUUIDToBytes(characteristic.getService().getUuid());
            byte[] access$3002 = AndroidBleManager.convertUUIDToBytes(characteristic.getUuid());
            if (i10 != 0) {
                Log.e(AndroidBleManager.TAG, "onDescriptorWrite for " + bluetoothGattDescriptor.getUuid().toString() + " failed with status: " + i10);
            }
            int access$000 = AndroidBleManager.this.getConnId(bluetoothGatt);
            if (access$000 == 0) {
                Log.e(AndroidBleManager.TAG, "onDescriptorWrite no active connection");
                return;
            }
            boolean z10 = true;
            if (bluetoothGattDescriptor.getValue() == BluetoothGattDescriptor.ENABLE_INDICATION_VALUE) {
                AndroidChipPlatform access$200 = AndroidBleManager.this.mPlatform;
                if (i10 != 0) {
                    z10 = false;
                }
                access$200.handleSubscribeComplete(access$000, access$300, access$3002, z10);
            } else if (bluetoothGattDescriptor.getValue() == BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE) {
                AndroidChipPlatform access$2002 = AndroidBleManager.this.mPlatform;
                if (i10 != 0) {
                    z10 = false;
                }
                access$2002.handleUnsubscribeComplete(access$000, access$300, access$3002, z10);
            } else {
                Log.d(AndroidBleManager.TAG, "Unexpected onDescriptorWrite().");
            }
        }

        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i10) {
        }
    };
    /* access modifiers changed from: private */
    public AndroidChipPlatform mPlatform;

    private static class BleMtuDenylist {
        static final boolean BLE_MTU_DENYLISTED;
        static final int BLE_MTU_FALLBACK = 23;

        static {
            String str = Build.MANUFACTURER;
            if ("OnePlus".equals(str)) {
                BLE_MTU_DENYLISTED = "ONE A2005".equals(Build.MODEL);
                return;
            }
            boolean z10 = false;
            if ("motorola".equals(str)) {
                String str2 = Build.MODEL;
                if ("XT1575".equals(str2) || "XT1585".equals(str2)) {
                    z10 = true;
                }
            }
            BLE_MTU_DENYLISTED = z10;
        }

        private BleMtuDenylist() {
        }
    }

    private static UUID convertBytesToUUID(byte[] bArr) {
        long j10;
        long j11 = 0;
        if (bArr.length == 16) {
            long j12 = 0;
            for (int i10 = 0; i10 < 8; i10++) {
                j12 = (j12 << 8) | ((long) (bArr[i10] & 255));
            }
            for (int i11 = 0; i11 < 8; i11++) {
                j11 = (j11 << 8) | ((long) (bArr[i11 + 8] & 255));
            }
            j10 = j11;
            j11 = j12;
        } else {
            j10 = 0;
        }
        return new UUID(j11, j10);
    }

    /* access modifiers changed from: private */
    public static byte[] convertUUIDToBytes(UUID uuid) {
        byte[] bArr = new byte[16];
        long leastSignificantBits = uuid.getLeastSignificantBits();
        for (int i10 = 0; i10 < 8; i10++) {
            bArr[15 - i10] = (byte) ((int) (255 & leastSignificantBits));
            leastSignificantBits >>= 8;
        }
        long mostSignificantBits = uuid.getMostSignificantBits();
        for (int i11 = 0; i11 < 8; i11++) {
            bArr[7 - i11] = (byte) ((int) (mostSignificantBits & 255));
            mostSignificantBits >>= 8;
        }
        return bArr;
    }

    /* access modifiers changed from: private */
    public synchronized int getConnId(BluetoothGatt bluetoothGatt) {
        int i10 = 0;
        while (i10 < this.mConnections.size()) {
            if (this.mConnections.get(i10) != bluetoothGatt || bluetoothGatt == null) {
                i10++;
            } else {
                return i10 + 1;
            }
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r2.mConnections.add(r0, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized int addConnection(android.bluetooth.BluetoothGatt r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            r0 = 0
        L_0x0002:
            java.util.List<android.bluetooth.BluetoothGatt> r1 = r2.mConnections     // Catch:{ all -> 0x0024 }
            int r1 = r1.size()     // Catch:{ all -> 0x0024 }
            if (r0 >= r1) goto L_0x001e
            java.util.List<android.bluetooth.BluetoothGatt> r1 = r2.mConnections     // Catch:{ all -> 0x0024 }
            java.lang.Object r1 = r1.get(r0)     // Catch:{ all -> 0x0024 }
            if (r1 != 0) goto L_0x001b
            java.util.List<android.bluetooth.BluetoothGatt> r1 = r2.mConnections     // Catch:{ all -> 0x0024 }
            r1.set(r0, r3)     // Catch:{ all -> 0x0024 }
        L_0x0017:
            int r0 = r0 + 1
            monitor-exit(r2)
            return r0
        L_0x001b:
            int r0 = r0 + 1
            goto L_0x0002
        L_0x001e:
            java.util.List<android.bluetooth.BluetoothGatt> r1 = r2.mConnections     // Catch:{ all -> 0x0024 }
            r1.add(r0, r3)     // Catch:{ all -> 0x0024 }
            goto L_0x0017
        L_0x0024:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: chip.platform.AndroidBleManager.addConnection(android.bluetooth.BluetoothGatt):int");
    }

    public BluetoothGattCallback getCallback() {
        return this.mGattCallback;
    }

    public synchronized BluetoothGatt getConnection(int i10) {
        int i11 = i10 - 1;
        if (i11 >= 0) {
            if (i11 < this.mConnections.size()) {
                return this.mConnections.get(i11);
            }
        }
        Log.e(TAG, "Unknown connId " + i10);
        return null;
    }

    public boolean hasFlag(long j10) {
        return false;
    }

    public int init() {
        return 0;
    }

    public boolean onCloseConnection(int i10) {
        BluetoothGatt connection = getConnection(i10);
        if (connection != null) {
            connection.close();
            removeConnection(i10);
            BleCallback bleCallback = this.mBleCallback;
            if (bleCallback == null) {
                return true;
            }
            bleCallback.onCloseBleComplete(i10);
            return true;
        }
        Log.i(TAG, "Tried to close BLE connection, but connection was not found.");
        return true;
    }

    public int onGetMTU(int i10) {
        String str = TAG;
        Log.d(str, "Android Manufacturer: (" + Build.MANUFACTURER + ")");
        Log.d(str, "Android Model: (" + Build.MODEL + ")");
        if (!BleMtuDenylist.BLE_MTU_DENYLISTED) {
            return 0;
        }
        Log.e(str, "Detected Manufacturer/Model with MTU incompatibiility. Reporting MTU: " + 23);
        return 23;
    }

    public void onNewConnection(int i10) {
    }

    public void onNotifyChipConnectionClosed(int i10) {
        if (getConnection(i10) != null) {
            removeConnection(i10);
            BleCallback bleCallback = this.mBleCallback;
            if (bleCallback != null) {
                bleCallback.onNotifyChipConnectionClosed(i10);
                return;
            }
            return;
        }
        Log.i(TAG, "Tried to notify connection closed, but BLE connection was not found.");
    }

    public boolean onSendWriteRequest(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        BluetoothGatt connection = getConnection(i10);
        if (connection == null) {
            Log.i(TAG, "Tried to send characteristic, but BLE connection was not found.");
            return false;
        }
        BluetoothGattService service = connection.getService(convertBytesToUUID(bArr));
        if (service == null) {
            Log.e(TAG, "Bad service");
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(convertBytesToUUID(bArr2));
        if (!characteristic.setValue(bArr3)) {
            Log.e(TAG, "Failed to set characteristic");
            return false;
        }
        characteristic.setWriteType(2);
        if (connection.writeCharacteristic(characteristic)) {
            return true;
        }
        Log.e(TAG, "Failed writing char");
        return false;
    }

    public boolean onSubscribeCharacteristic(int i10, byte[] bArr, byte[] bArr2) {
        BluetoothGatt connection = getConnection(i10);
        if (connection == null) {
            Log.i(TAG, "Tried to send characteristic, but BLE connection was not found.");
            return false;
        }
        BluetoothGattService service = connection.getService(convertBytesToUUID(bArr));
        if (service == null) {
            Log.e(TAG, "Bad service");
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(convertBytesToUUID(bArr2));
        if (characteristic == null) {
            Log.e(TAG, "Bad characteristic");
            return false;
        } else if (!connection.setCharacteristicNotification(characteristic, true)) {
            Log.e(TAG, "Failed to subscribe to characteristic.");
            return false;
        } else {
            BluetoothGattDescriptor descriptor = characteristic.getDescriptor(UUID.fromString(CLIENT_CHARACTERISTIC_CONFIG));
            descriptor.setValue(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE);
            if (connection.writeDescriptor(descriptor)) {
                return true;
            }
            Log.e(TAG, "writeDescriptor failed");
            return false;
        }
    }

    public boolean onUnsubscribeCharacteristic(int i10, byte[] bArr, byte[] bArr2) {
        BluetoothGatt connection = getConnection(i10);
        if (connection == null) {
            Log.i(TAG, "Tried to unsubscribe characteristic, but BLE connection was not found.");
            return false;
        }
        BluetoothGattService service = connection.getService(convertBytesToUUID(bArr));
        if (service == null) {
            Log.e(TAG, "Bad service");
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(convertBytesToUUID(bArr2));
        if (characteristic == null) {
            Log.e(TAG, "Bad characteristic");
            return false;
        } else if (!connection.setCharacteristicNotification(characteristic, false)) {
            Log.e(TAG, "Failed to unsubscribe to characteristic.");
            return false;
        } else {
            BluetoothGattDescriptor descriptor = characteristic.getDescriptor(UUID.fromString(CLIENT_CHARACTERISTIC_CONFIG));
            descriptor.setValue(BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
            if (connection.writeDescriptor(descriptor)) {
                return true;
            }
            Log.e(TAG, "writeDescriptor failed");
            return false;
        }
    }

    public synchronized BluetoothGatt removeConnection(int i10) {
        int i11 = i10 - 1;
        if (i11 >= 0) {
            if (i11 < this.mConnections.size()) {
                return this.mConnections.set(i11, (Object) null);
            }
        }
        Log.e(TAG, "Trying to remove unknown connId " + i10);
        return null;
    }

    public void setAndroidChipPlatform(AndroidChipPlatform androidChipPlatform) {
        this.mPlatform = androidChipPlatform;
    }

    public void setBleCallback(BleCallback bleCallback) {
        this.mBleCallback = bleCallback;
    }

    public long setFlag(long j10, boolean z10) {
        return 0;
    }
}
