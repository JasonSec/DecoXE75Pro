package ik;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import e.a;
import hq.c;
import java.io.IOException;
import skin.support.content.res.e;
import skin.support.content.res.k;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f87005a = false;

    private b() {
    }

    public static void a(boolean z10) {
        if (f87005a) {
            String c10 = c.b().c();
            if (z10) {
                if (!xd.b.a(c10, "rise.skin")) {
                    skin.support.c.l().q("rise.skin", 0);
                }
            } else if (!xd.b.i(c10)) {
                skin.support.c.l().u();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r2 = f(r1, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.res.AssetManager b(android.content.Context r1, java.lang.String r2) {
        /*
            boolean r0 = i(r1)
            if (r0 == 0) goto L_0x000d
            android.content.res.AssetManager r2 = f(r1, r2)
            if (r2 == 0) goto L_0x000d
            return r2
        L_0x000d:
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.AssetManager r1 = r1.getAssets()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ik.b.b(android.content.Context, java.lang.String):android.content.res.AssetManager");
    }

    public static int c(Context context, int i10) {
        return i(context) ? e.e(context, i10) : ContextCompat.getColor(context, i10);
    }

    public static ColorStateList d(Context context, int i10) {
        return i(context) ? e.f(context, i10) : a.a(context, i10);
    }

    public static Drawable e(Context context, int i10) {
        return i(context) ? k.a(context, i10) : a.b(context, i10);
    }

    public static AssetManager f(Context context, String str) {
        if (i(context) && !e.h().y()) {
            Resources n10 = e.h().n();
            try {
                n10.getAssets().open(str);
                return n10.getAssets();
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static String g(Context context, int i10) {
        return i(context) ? e.u(context, i10) : context.getString(i10);
    }

    public static void h(Application application) {
        skin.support.c.x(application).g(new fq.c()).g(new dq.a()).g(new skin.support.app.c()).g(new aq.a()).g(new skin.support.app.b()).g(new a()).h("com.tplink.tpm5.component.account.cooperation", "com.tplink.tpm5.component.account.feedback", "com.tplink.tpm5.component.account.login", "com.tplink.tpm5.component.account.welcome", "com.tplink.tpm5.component.account.feedback", "com.tplink.tpm5.component.account.guide", "com.tplink.tpm5.component.account.security", "com.tplink.tpm5.component.quicksetup", com.tplink.lib.networktoolsbox.b.f53816b).p();
        f87005a = true;
    }

    public static boolean i(Context context) {
        if (!f87005a) {
            return false;
        }
        return skin.support.c.l().o(context);
    }
}
