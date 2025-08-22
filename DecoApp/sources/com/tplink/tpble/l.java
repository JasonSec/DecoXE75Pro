package com.tplink.tpble;

import android.bluetooth.BluetoothDevice;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private int f58179a;

    /* renamed from: b  reason: collision with root package name */
    private BluetoothDevice f58180b;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, byte[]> f58181c;

    /* renamed from: d  reason: collision with root package name */
    private String f58182d;

    /* renamed from: e  reason: collision with root package name */
    private List<UUID> f58183e;

    public l(int i10, BluetoothDevice bluetoothDevice) {
        this.f58179a = i10;
        this.f58180b = bluetoothDevice;
    }

    public l(int i10, BluetoothDevice bluetoothDevice, Map<String, byte[]> map, String str, List<UUID> list) {
        this.f58179a = i10;
        this.f58180b = bluetoothDevice;
        this.f58181c = map;
        this.f58182d = str;
        this.f58183e = list;
    }

    public BluetoothDevice a() {
        return this.f58180b;
    }

    public String b() {
        return this.f58182d;
    }

    public int c() {
        return this.f58179a;
    }

    public Map<String, byte[]> d() {
        return this.f58181c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r0 = r1.f58181c;
     */
    @io.reactivex.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] e(java.lang.String r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L_0x000e
            java.util.Map<java.lang.String, byte[]> r0 = r1.f58181c
            if (r0 != 0) goto L_0x0007
            goto L_0x000e
        L_0x0007:
            java.lang.Object r2 = r0.get(r2)
            byte[] r2 = (byte[]) r2
            return r2
        L_0x000e:
            r2 = 0
            byte[] r2 = new byte[r2]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpble.l.e(java.lang.String):byte[]");
    }

    public List<UUID> f() {
        return this.f58183e;
    }

    public void g(BluetoothDevice bluetoothDevice) {
        this.f58180b = bluetoothDevice;
    }

    public void h(String str) {
        this.f58182d = str;
    }

    public void i(int i10) {
        this.f58179a = i10;
    }

    public void j(Map<String, byte[]> map) {
        this.f58181c = map;
    }

    public void k(List<UUID> list) {
        this.f58183e = list;
    }
}
