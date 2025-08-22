package dp;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class d extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f98735a;

    /* renamed from: b  reason: collision with root package name */
    private final OutputStream f98736b;

    public d(InputStream inputStream, OutputStream outputStream) {
        this.f98735a = inputStream;
        this.f98736b = outputStream;
    }

    public OutputStream a() {
        return this.f98736b;
    }

    public int available() throws IOException {
        return this.f98735a.available();
    }

    public void close() throws IOException {
        this.f98735a.close();
        this.f98736b.close();
    }

    public int read() throws IOException {
        int read = this.f98735a.read();
        if (read >= 0) {
            this.f98736b.write(read);
        }
        return read;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int read = this.f98735a.read(bArr, i10, i11);
        if (read > 0) {
            this.f98736b.write(bArr, i10, read);
        }
        return read;
    }
}
