package xm;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.commons.net.g;

public final class a extends g {

    /* renamed from: v  reason: collision with root package name */
    public static final int f98502v = 13;

    /* renamed from: u  reason: collision with root package name */
    private final char[] f98503u = new char[64];

    public a() {
        N(13);
    }

    public String Z() throws IOException {
        StringBuilder sb2 = new StringBuilder(this.f98503u.length);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f95003h, q()));
        while (true) {
            char[] cArr = this.f98503u;
            int read = bufferedReader.read(cArr, 0, cArr.length);
            if (read <= 0) {
                return sb2.toString();
            }
            sb2.append(this.f98503u, 0, read);
        }
    }
}
