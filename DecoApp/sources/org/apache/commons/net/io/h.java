package org.apache.commons.net.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;

public class h extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    private final Socket f95053a;

    public h(Socket socket, InputStream inputStream) {
        super(inputStream);
        this.f95053a = socket;
    }

    public void close() throws IOException {
        super.close();
        this.f95053a.close();
    }
}
