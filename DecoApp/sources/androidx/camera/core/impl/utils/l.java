package androidx.camera.core.impl.utils;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
public final class l {

    @RequiresApi(30)
    private static class a {
        private a() {
        }

        @DoNotInline
        @NonNull
        static Context a(@NonNull Context context, @Nullable String str) {
            return context.createAttributionContext(str);
        }

        @DoNotInline
        @Nullable
        static String b(@NonNull Context context) {
            return context.getAttributionTag();
        }
    }

    private l() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r3 = androidx.camera.core.impl.utils.l.a.b(r3);
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.Context a(@androidx.annotation.NonNull android.content.Context r3) {
        /*
            android.content.Context r0 = r3.getApplicationContext()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 < r2) goto L_0x0015
            java.lang.String r3 = androidx.camera.core.impl.utils.l.a.b(r3)
            if (r3 == 0) goto L_0x0015
            android.content.Context r3 = androidx.camera.core.impl.utils.l.a.a(r0, r3)
            return r3
        L_0x0015:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.l.a(android.content.Context):android.content.Context");
    }

    @Nullable
    public static Application b(@NonNull Context context) {
        for (Context a10 = a(context); a10 instanceof ContextWrapper; a10 = c((ContextWrapper) a10)) {
            if (a10 instanceof Application) {
                return (Application) a10;
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r3 = androidx.camera.core.impl.utils.l.a.b(r3);
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.Context c(@androidx.annotation.NonNull android.content.ContextWrapper r3) {
        /*
            android.content.Context r0 = r3.getBaseContext()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 < r2) goto L_0x0015
            java.lang.String r3 = androidx.camera.core.impl.utils.l.a.b(r3)
            if (r3 == 0) goto L_0x0015
            android.content.Context r3 = androidx.camera.core.impl.utils.l.a.a(r0, r3)
            return r3
        L_0x0015:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.l.c(android.content.ContextWrapper):android.content.Context");
    }
}
