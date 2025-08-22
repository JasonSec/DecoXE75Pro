package zm;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.apache.commons.net.g;
import org.apache.commons.net.util.b;

public class a extends g {

    /* renamed from: v  reason: collision with root package name */
    public static final int f98619v = 79;

    /* renamed from: w  reason: collision with root package name */
    private static final String f98620w = "/W ";

    /* renamed from: u  reason: collision with root package name */
    private transient char[] f98621u = new char[1024];

    public a() {
        N(79);
    }

    public InputStream Z(boolean z10) throws IOException {
        return a0(z10, "");
    }

    public InputStream a0(boolean z10, String str) throws IOException {
        return b0(z10, str, (String) null);
    }

    public InputStream b0(boolean z10, String str, String str2) throws IOException {
        StringBuilder sb2 = new StringBuilder(64);
        if (z10) {
            sb2.append(f98620w);
        }
        sb2.append(str);
        sb2.append("\r\n");
        byte[] bytes = sb2.toString().getBytes(b.a(str2).name());
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(this.f95004i, 1024));
        dataOutputStream.write(bytes, 0, bytes.length);
        dataOutputStream.flush();
        return this.f95003h;
    }

    public String c0(boolean z10) throws IOException {
        return d0(z10, "");
    }

    /* JADX INFO: finally extract failed */
    public String d0(boolean z10, String str) throws IOException {
        StringBuilder sb2 = new StringBuilder(this.f98621u.length);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a0(z10, str), q()));
        while (true) {
            try {
                char[] cArr = this.f98621u;
                int read = bufferedReader.read(cArr, 0, cArr.length);
                if (read <= 0) {
                    bufferedReader.close();
                    return sb2.toString();
                }
                sb2.append(this.f98621u, 0, read);
            } catch (Throwable th2) {
                bufferedReader.close();
                throw th2;
            }
        }
    }
}
