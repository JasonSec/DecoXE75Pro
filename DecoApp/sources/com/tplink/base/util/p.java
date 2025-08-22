package com.tplink.base.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bumptech.glide.c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.h;

public class p {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final String f45407a = "p";

    /* renamed from: b  reason: collision with root package name */
    private static final g<Drawable> f45408b = new a();

    class a implements g<Drawable> {
        a() {
        }

        /* renamed from: a */
        public boolean c(Drawable drawable, Object obj, com.bumptech.glide.request.target.p<Drawable> pVar, DataSource dataSource, boolean z10) {
            String a10 = p.f45407a;
            td.a.g(a10, "model:" + obj + " isFirstResource: " + z10);
            return false;
        }

        public boolean b(@Nullable GlideException glideException, Object obj, com.bumptech.glide.request.target.p<Drawable> pVar, boolean z10) {
            if (glideException == null) {
                return false;
            }
            String a10 = p.f45407a;
            td.a.g(a10, "onException: " + glideException.getCauses() + "  model:" + obj + " isFirstResource: " + z10);
            return false;
        }
    }

    public static void b(Context context, int i10, ImageView imageView) {
        c.E(context).p(Integer.valueOf(i10)).x1(f45408b).a((h) ((h) new h().j()).t(com.bumptech.glide.load.engine.h.f18948b)).u1(imageView);
    }

    public static void c(Context context, String str, ImageView imageView) {
        c.E(context).r(str).x1(f45408b).u1(imageView);
    }

    public static void d(Context context, byte[] bArr, ImageView imageView) {
        c.E(context).e(bArr).x1(f45408b).a(h.d1(com.bumptech.glide.load.engine.h.f18948b)).u1(imageView);
    }

    public static void e(Context context, String str, ImageView imageView) {
        c.E(context).r(str).x1(f45408b).a((h) ((h) new h().M0(true)).t(com.bumptech.glide.load.engine.h.f18948b)).u1(imageView);
    }
}
