package fr.bmartel.protocol.http.utils;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

public class c implements b {

    /* renamed from: b  reason: collision with root package name */
    public static final int f80366b = 4095;

    /* renamed from: a  reason: collision with root package name */
    private List<byte[]> f80367a;

    public c() {
        this.f80367a = new ArrayList();
        this.f80367a = new ArrayList();
    }

    public c(String str) {
        this.f80367a = new ArrayList();
        this.f80367a = new ArrayList();
        try {
            byte[] bytes = str.getBytes("UTF-8");
            int length = bytes.length;
            if (length > 0) {
                int i10 = length % f80366b == 0 ? length / f80366b : (length / f80366b) + 1;
                for (int i11 = 0; i11 < i10; i11++) {
                    if (i11 == i10 - 1) {
                        int i12 = i11 * f80366b;
                        int i13 = length - i12;
                        byte[] bArr = new byte[i13];
                        System.arraycopy(bytes, i12, bArr, 0, i13);
                        this.f80367a.add(bArr);
                    } else {
                        byte[] bArr2 = new byte[f80366b];
                        System.arraycopy(bytes, i11 * f80366b, bArr2, 0, f80366b);
                        this.f80367a.add(bArr2);
                    }
                }
            }
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
    }

    public int a() {
        return this.f80367a.size();
    }

    public int add(byte[] bArr) {
        this.f80367a.add(bArr);
        return this.f80367a.size() - 1;
    }

    public byte[] b() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f80367a.size(); i11++) {
            i10 += this.f80367a.get(i11).length;
        }
        byte[] bArr = new byte[i10];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f80367a.size(); i13++) {
            System.arraycopy(this.f80367a.get(i13), 0, bArr, i12, this.f80367a.get(i13).length);
            i12 += this.f80367a.get(i13).length;
        }
        return bArr;
    }

    public List<byte[]> c() {
        return this.f80367a;
    }

    public byte[] get(int i10) {
        if (i10 <= 0 || i10 > this.f80367a.size() - 1) {
            return null;
        }
        return this.f80367a.get(i10);
    }
}
