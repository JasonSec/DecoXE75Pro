package com.tplink.apps.network.kasa.base.client.tcp;

import java.io.IOException;
import java.io.OutputStream;

public interface a {
    byte[] a() throws IOException;

    void b(byte[] bArr, OutputStream outputStream) throws IOException;
}
