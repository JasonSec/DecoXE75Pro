package xl;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class f extends c {

    /* renamed from: i  reason: collision with root package name */
    private static final Charset f98501i = StandardCharsets.UTF_16LE;

    public f(String str) {
        this(c(str));
    }

    public f(byte[] bArr) {
        super(9, bArr);
    }

    private static byte[] c(String str) {
        return str.getBytes(f98501i);
    }

    public String d() {
        return new String(a(), f98501i);
    }
}
