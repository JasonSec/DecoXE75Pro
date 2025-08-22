package org.apache.commons.net.io;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

public class i extends FilterOutputStream {

    /* renamed from: a  reason: collision with root package name */
    private final Socket f95054a;

    public i(Socket socket, OutputStream outputStream) {
        super(outputStream);
        this.f95054a = socket;
    }

    public void close() throws IOException {
        super.close();
        this.f95054a.close();
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.out.write(bArr, i10, i11);
    }
}
