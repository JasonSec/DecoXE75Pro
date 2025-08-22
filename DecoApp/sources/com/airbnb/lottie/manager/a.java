package com.airbnb.lottie.manager;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import com.airbnb.lottie.c;
import com.airbnb.lottie.model.h;
import com.airbnb.lottie.utils.f;
import java.util.HashMap;
import java.util.Map;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final h<String> f16863a = new h<>();

    /* renamed from: b  reason: collision with root package name */
    private final Map<h<String>, Typeface> f16864b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Typeface> f16865c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final AssetManager f16866d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private c f16867e;

    /* renamed from: f  reason: collision with root package name */
    private String f16868f = ".ttf";

    public a(Drawable.Callback callback, @Nullable c cVar) {
        AssetManager assets;
        this.f16867e = cVar;
        if (!(callback instanceof View)) {
            f.e("LottieDrawable must be inside of a view for images to work.");
            assets = null;
        } else {
            assets = ((View) callback).getContext().getAssets();
        }
        this.f16866d = assets;
    }

    private Typeface a(String str) {
        String b10;
        Typeface typeface = this.f16865c.get(str);
        if (typeface != null) {
            return typeface;
        }
        c cVar = this.f16867e;
        Typeface a10 = cVar != null ? cVar.a(str) : null;
        c cVar2 = this.f16867e;
        if (!(cVar2 == null || a10 != null || (b10 = cVar2.b(str)) == null)) {
            a10 = Typeface.createFromAsset(this.f16866d, b10);
        }
        if (a10 == null) {
            a10 = Typeface.createFromAsset(this.f16866d, "fonts/" + str + this.f16868f);
        }
        this.f16865c.put(str, a10);
        return a10;
    }

    private Typeface e(Typeface typeface, String str) {
        boolean contains = str.contains("Italic");
        boolean contains2 = str.contains("Bold");
        int i10 = (!contains || !contains2) ? contains ? 2 : contains2 ? 1 : 0 : 3;
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }

    public Typeface b(String str, String str2) {
        this.f16863a.b(str, str2);
        Typeface typeface = this.f16864b.get(this.f16863a);
        if (typeface != null) {
            return typeface;
        }
        Typeface e10 = e(a(str), str2);
        this.f16864b.put(this.f16863a, e10);
        return e10;
    }

    public void c(String str) {
        this.f16868f = str;
    }

    public void d(@Nullable c cVar) {
        this.f16867e = cVar;
    }
}
