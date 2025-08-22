package dp;

import java.io.IOException;
import java.io.OutputStream;

public class e extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private OutputStream f98737a;

    /* renamed from: b  reason: collision with root package name */
    private OutputStream f98738b;

    public e(OutputStream outputStream, OutputStream outputStream2) {
        this.f98737a = outputStream;
        this.f98738b = outputStream2;
    }

    public void close() throws IOException {
        this.f98737a.close();
        this.f98738b.close();
    }

    public void flush() throws IOException {
        this.f98737a.flush();
        this.f98738b.flush();
    }

    public void write(int i10) throws IOException {
        this.f98737a.write(i10);
        this.f98738b.write(i10);
    }

    public void write(byte[] bArr) throws IOException {
        this.f98737a.write(bArr);
        this.f98738b.write(bArr);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f98737a.write(bArr, i10, i11);
        this.f98738b.write(bArr, i10, i11);
    }
}
