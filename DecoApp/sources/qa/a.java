package qa;

import androidx.annotation.NonNull;
import java.util.List;
import okhttp3.m;
import okhttp3.n;
import okhttp3.v;

public class a implements n {

    /* renamed from: b  reason: collision with root package name */
    private b f51826b;

    public a(b bVar) {
        if (bVar != null) {
            this.f51826b = bVar;
            return;
        }
        throw new IllegalArgumentException("cookieStore can not be null.");
    }

    public b a() {
        return this.f51826b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0029, code lost:
        return r2;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.util.List<okhttp3.m> loadForRequest(@androidx.annotation.NonNull okhttp3.v r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            qa.b r0 = r1.f51826b     // Catch:{ all -> 0x002a }
            boolean r0 = r0.shouldAddCookie()     // Catch:{ all -> 0x002a }
            if (r0 != 0) goto L_0x0010
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x002a }
            r2.<init>()     // Catch:{ all -> 0x002a }
            monitor-exit(r1)
            return r2
        L_0x0010:
            qa.b r0 = r1.f51826b     // Catch:{ all -> 0x002a }
            java.util.List r2 = r0.get(r2)     // Catch:{ all -> 0x002a }
            if (r2 != 0) goto L_0x001d
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x002a }
            r2.<init>()     // Catch:{ all -> 0x002a }
        L_0x001d:
            boolean r0 = r2.isEmpty()     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x0028
            qa.b r0 = r1.f51826b     // Catch:{ all -> 0x002a }
            r0.removeCache()     // Catch:{ all -> 0x002a }
        L_0x0028:
            monitor-exit(r1)
            return r2
        L_0x002a:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: qa.a.loadForRequest(okhttp3.v):java.util.List");
    }

    public synchronized void saveFromResponse(@NonNull v vVar, @NonNull List<m> list) {
        this.f51826b.add(vVar, list);
    }
}
