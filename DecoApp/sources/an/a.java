package an;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.Date;
import org.apache.commons.net.g;

public final class a extends g {

    /* renamed from: u  reason: collision with root package name */
    public static final int f87557u = 37;

    /* renamed from: v  reason: collision with root package name */
    public static final long f87558v = 2208988800L;

    public a() {
        N(37);
    }

    public Date Z() throws IOException {
        return new Date((a0() - 2208988800L) * 1000);
    }

    public long a0() throws IOException {
        return ((long) new DataInputStream(this.f95003h).readInt()) & 4294967295L;
    }
}
