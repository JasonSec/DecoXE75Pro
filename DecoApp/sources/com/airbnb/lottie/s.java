package com.airbnb.lottie;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

public class s {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, String> f17199a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final LottieAnimationView f17200b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final LottieDrawable f17201c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f17202d;

    @VisibleForTesting
    s() {
        this.f17199a = new HashMap();
        this.f17202d = true;
        this.f17200b = null;
        this.f17201c = null;
    }

    public s(LottieAnimationView lottieAnimationView) {
        this.f17199a = new HashMap();
        this.f17202d = true;
        this.f17200b = lottieAnimationView;
        this.f17201c = null;
    }

    public s(LottieDrawable lottieDrawable) {
        this.f17199a = new HashMap();
        this.f17202d = true;
        this.f17201c = lottieDrawable;
        this.f17200b = null;
    }

    private String a(String str) {
        return str;
    }

    private void c() {
        LottieAnimationView lottieAnimationView = this.f17200b;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
        LottieDrawable lottieDrawable = this.f17201c;
        if (lottieDrawable != null) {
            lottieDrawable.invalidateSelf();
        }
    }

    public final String b(String str) {
        if (this.f17202d && this.f17199a.containsKey(str)) {
            return this.f17199a.get(str);
        }
        String a10 = a(str);
        if (this.f17202d) {
            this.f17199a.put(str, a10);
        }
        return a10;
    }

    public void d() {
        this.f17199a.clear();
        c();
    }

    public void e(String str) {
        this.f17199a.remove(str);
        c();
    }

    public void f(boolean z10) {
        this.f17202d = z10;
    }

    public void g(String str, String str2) {
        this.f17199a.put(str, str2);
        c();
    }
}
