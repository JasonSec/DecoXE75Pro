package org.extra.relinker;

import android.content.Context;
import java.io.File;

public abstract class c {

    public interface a {
        void a(Context context, String[] strArr, String str, File file, d dVar);
    }

    public interface b {
        String[] a();

        void b(String str);

        String c(String str);

        void d(String str);

        String e(String str);
    }

    /* renamed from: org.extra.relinker.c$c  reason: collision with other inner class name */
    public interface C0697c {
        void a(Throwable th2);
    }

    public static void a(Context context, String str) {
        b(context, str, (String) null, (C0697c) null);
    }

    public static void b(Context context, String str, String str2, C0697c cVar) {
        new d().d(context, str, str2, cVar);
    }
}
