package com.tplink.libtpanalytics.core.exceptionmodule;

import androidx.annotation.NonNull;
import java.lang.Thread;

public class a implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    private C0438a f55164a;

    /* renamed from: com.tplink.libtpanalytics.core.exceptionmodule.a$a  reason: collision with other inner class name */
    public interface C0438a {
        void a(String str);
    }

    public a(C0438a aVar) {
        this.f55164a = aVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String a(java.lang.Throwable r4) {
        /*
            r3 = this;
            java.io.StringWriter r0 = new java.io.StringWriter
            r0.<init>()
            r1 = 0
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch:{ Exception -> 0x001d }
            r2.<init>(r0)     // Catch:{ Exception -> 0x001d }
            r4.printStackTrace(r2)     // Catch:{ Exception -> 0x0019, all -> 0x0016 }
            r2.close()
            java.lang.String r4 = r0.toString()
            return r4
        L_0x0016:
            r4 = move-exception
            r1 = r2
            goto L_0x0025
        L_0x0019:
            r1 = r2
            goto L_0x001d
        L_0x001b:
            r4 = move-exception
            goto L_0x0025
        L_0x001d:
            java.lang.String r4 = ""
            if (r1 == 0) goto L_0x0024
            r1.close()
        L_0x0024:
            return r4
        L_0x0025:
            if (r1 == 0) goto L_0x002a
            r1.close()
        L_0x002a:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpanalytics.core.exceptionmodule.a.a(java.lang.Throwable):java.lang.String");
    }

    public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th2) {
        this.f55164a.a(a(th2));
    }
}
