package sb;

import android.os.SystemClock;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private Map<String, Long> f51912a = new HashMap();

    private static String c(String str, String str2, View view) {
        return str + com.amazon.identity.auth.device.datastore.a.f17691i + str2 + com.amazon.identity.auth.device.datastore.a.f17691i + view.getId();
    }

    public boolean a(String str, long j10) {
        boolean z10 = false;
        if (!this.f51912a.containsKey(str)) {
            this.f51912a.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            return false;
        }
        if (SystemClock.elapsedRealtime() - this.f51912a.get(str).longValue() < j10) {
            z10 = true;
        }
        if (!z10) {
            this.f51912a.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        }
        return z10;
    }

    public boolean b(String str, String str2, View view, long j10) {
        return a(c(str, str2, view), j10);
    }
}
