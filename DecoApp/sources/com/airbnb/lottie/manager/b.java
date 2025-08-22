package com.airbnb.lottie.manager;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.annotation.Nullable;
import com.airbnb.lottie.d;
import com.airbnb.lottie.h;
import com.airbnb.lottie.utils.f;
import com.airbnb.lottie.utils.j;
import i.c;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class b {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f16869e = new Object();

    /* renamed from: a  reason: collision with root package name */
    private final Context f16870a;

    /* renamed from: b  reason: collision with root package name */
    private String f16871b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private d f16872c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, h> f16873d;

    public b(Drawable.Callback callback, String str, d dVar, Map<String, h> map) {
        this.f16871b = str;
        if (!TextUtils.isEmpty(str)) {
            String str2 = this.f16871b;
            if (str2.charAt(str2.length() - 1) != '/') {
                this.f16871b += c.f16177b;
            }
        }
        if (!(callback instanceof View)) {
            f.e("LottieDrawable must be inside of a view for images to work.");
            this.f16873d = new HashMap();
            this.f16870a = null;
            return;
        }
        this.f16870a = ((View) callback).getContext();
        this.f16873d = map;
        d(dVar);
    }

    private Bitmap c(String str, @Nullable Bitmap bitmap) {
        synchronized (f16869e) {
            this.f16873d.get(str).g(bitmap);
        }
        return bitmap;
    }

    @Nullable
    public Bitmap a(String str) {
        String str2;
        Bitmap m10;
        h hVar = this.f16873d.get(str);
        if (hVar == null) {
            return null;
        }
        Bitmap a10 = hVar.a();
        if (a10 != null) {
            return a10;
        }
        d dVar = this.f16872c;
        if (dVar != null) {
            Bitmap a11 = dVar.a(hVar);
            if (a11 != null) {
                c(str, a11);
            }
            return a11;
        }
        String c10 = hVar.c();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (!c10.startsWith("data:") || c10.indexOf("base64,") <= 0) {
            try {
                if (!TextUtils.isEmpty(this.f16871b)) {
                    AssetManager assets = this.f16870a.getAssets();
                    m10 = j.m(BitmapFactory.decodeStream(assets.open(this.f16871b + c10), (Rect) null, options), hVar.f(), hVar.d());
                } else {
                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                }
            } catch (IOException e10) {
                e = e10;
                str2 = "Unable to open asset.";
                f.f(str2, e);
                return null;
            }
        } else {
            try {
                byte[] decode = Base64.decode(c10.substring(c10.indexOf(44) + 1), 0);
                m10 = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
            } catch (IllegalArgumentException e11) {
                e = e11;
                str2 = "data URL did not have correct base64 format.";
                f.f(str2, e);
                return null;
            }
        }
        return c(str, m10);
    }

    public boolean b(Context context) {
        return (context == null && this.f16870a == null) || this.f16870a.equals(context);
    }

    public void d(@Nullable d dVar) {
        this.f16872c = dVar;
    }

    @Nullable
    public Bitmap e(String str, @Nullable Bitmap bitmap) {
        if (bitmap == null) {
            h hVar = this.f16873d.get(str);
            Bitmap a10 = hVar.a();
            hVar.g((Bitmap) null);
            return a10;
        }
        Bitmap a11 = this.f16873d.get(str).a();
        c(str, bitmap);
        return a11;
    }
}
