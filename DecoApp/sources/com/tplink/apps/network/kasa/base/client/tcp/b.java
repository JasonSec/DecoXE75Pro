package com.tplink.apps.network.kasa.base.client.tcp;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class b implements a {

    /* renamed from: c  reason: collision with root package name */
    public static final int f44153c = 65535;

    /* renamed from: a  reason: collision with root package name */
    private DataInputStream f44154a;

    /* renamed from: b  reason: collision with root package name */
    private String f44155b;

    public b(String str, InputStream inputStream) {
        this.f44154a = new DataInputStream(inputStream);
        this.f44155b = str;
    }

    public byte[] a() throws IOException {
        try {
            int readInt = this.f44154a.readInt();
            if (readInt <= 0 || readInt >= 65535) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.f44154a.readFully(bArr);
            return bArr;
        } catch (EOFException unused) {
            return null;
        }
    }

    public void b(byte[] bArr, OutputStream outputStream) throws IOException {
        if (bArr.length <= 65535) {
            int length = bArr.length;
            int i10 = length + 4;
            byte[] bArr2 = new byte[i10];
            bArr2[0] = (byte) ((length >> 24) & 255);
            bArr2[1] = (byte) ((length >> 16) & 255);
            bArr2[2] = (byte) ((length >> 8) & 255);
            bArr2[3] = (byte) (length & 255);
            for (int i11 = 4; i11 < i10; i11++) {
                bArr2[i11] = bArr[i11 - 4];
            }
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
            dataOutputStream.write(bArr2);
            dataOutputStream.flush();
            return;
        }
        throw new IOException("Message length cannot be greater than 65535");
    }
}
