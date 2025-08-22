package com.tplink.cloud.bean.device;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import com.tplink.cloud.bean.device.result.TSSDeviceCryptoResult;
import java.io.IOException;
import rd.b;

public class TSSDeviceCryptoAdapter extends TypeAdapter<TSSDeviceCryptoResult> {
    public TSSDeviceCryptoResult read(a aVar) throws IOException {
        if (aVar != null) {
            return (TSSDeviceCryptoResult) b.a().n(aVar.N(), TSSDeviceCryptoResult.class);
        }
        return null;
    }

    public void write(c cVar, TSSDeviceCryptoResult tSSDeviceCryptoResult) throws IOException {
        if (tSSDeviceCryptoResult != null) {
            cVar.l0(b.a().z(tSSDeviceCryptoResult));
        }
    }
}
