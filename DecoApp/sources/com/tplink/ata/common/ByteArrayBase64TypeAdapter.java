package com.tplink.ata.common;

import android.util.Base64;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;

public class ByteArrayBase64TypeAdapter extends TypeAdapter<byte[]> {
    /* renamed from: a */
    public byte[] read(a aVar) throws IOException {
        String N = aVar.N();
        return (N == null || N.isEmpty()) ? new byte[0] : Base64.decode(N, 2);
    }

    /* renamed from: b */
    public void write(c cVar, byte[] bArr) throws IOException {
        cVar.l0((bArr == null || bArr.length <= 0) ? "" : Base64.encodeToString(bArr, 2));
    }
}
