package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final String f27154a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f27155b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27156c;

    /* renamed from: d  reason: collision with root package name */
    private l[] f27157d;

    /* renamed from: e  reason: collision with root package name */
    private final BarcodeFormat f27158e;

    /* renamed from: f  reason: collision with root package name */
    private Map<ResultMetadataType, Object> f27159f;

    /* renamed from: g  reason: collision with root package name */
    private final long f27160g;

    public k(String str, byte[] bArr, int i10, l[] lVarArr, BarcodeFormat barcodeFormat, long j10) {
        this.f27154a = str;
        this.f27155b = bArr;
        this.f27156c = i10;
        this.f27157d = lVarArr;
        this.f27158e = barcodeFormat;
        this.f27159f = null;
        this.f27160g = j10;
    }

    public k(String str, byte[] bArr, l[] lVarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, lVarArr, barcodeFormat, System.currentTimeMillis());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public k(String str, byte[] bArr, l[] lVarArr, BarcodeFormat barcodeFormat, long j10) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, lVarArr, barcodeFormat, j10);
    }

    public void a(l[] lVarArr) {
        l[] lVarArr2 = this.f27157d;
        if (lVarArr2 == null) {
            this.f27157d = lVarArr;
        } else if (lVarArr != null && lVarArr.length > 0) {
            l[] lVarArr3 = new l[(lVarArr2.length + lVarArr.length)];
            System.arraycopy(lVarArr2, 0, lVarArr3, 0, lVarArr2.length);
            System.arraycopy(lVarArr, 0, lVarArr3, lVarArr2.length, lVarArr.length);
            this.f27157d = lVarArr3;
        }
    }

    public BarcodeFormat b() {
        return this.f27158e;
    }

    public int c() {
        return this.f27156c;
    }

    public byte[] d() {
        return this.f27155b;
    }

    public Map<ResultMetadataType, Object> e() {
        return this.f27159f;
    }

    public l[] f() {
        return this.f27157d;
    }

    public String g() {
        return this.f27154a;
    }

    public long h() {
        return this.f27160g;
    }

    public void i(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map<ResultMetadataType, Object> map2 = this.f27159f;
            if (map2 == null) {
                this.f27159f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void j(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f27159f == null) {
            this.f27159f = new EnumMap(ResultMetadataType.class);
        }
        this.f27159f.put(resultMetadataType, obj);
    }

    public String toString() {
        return this.f27154a;
    }
}
