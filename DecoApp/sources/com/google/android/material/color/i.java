package com.google.android.material.color;

import android.app.Activity;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import com.google.android.material.color.h;
import com.google.android.material.color.utilities.f6;
import com.google.android.material.color.utilities.r6;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

public class i {
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final h.f f23369e = new a();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static final h.e f23370f = new b();
    @StyleRes

    /* renamed from: a  reason: collision with root package name */
    private final int f23371a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final h.f f23372b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final h.e f23373c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Integer f23374d;

    class a implements h.f {
        a() {
        }

        public boolean a(@NonNull Activity activity, int i10) {
            return true;
        }
    }

    class b implements h.e {
        b() {
        }

        public void a(@NonNull Activity activity) {
        }
    }

    public static class c {
        /* access modifiers changed from: private */
        @StyleRes

        /* renamed from: a  reason: collision with root package name */
        public int f23375a;
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        public h.f f23376b = i.f23369e;
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        public h.e f23377c = i.f23370f;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public Bitmap f23378d;

        @NonNull
        public i e() {
            return new i(this, (a) null);
        }

        @NonNull
        @CanIgnoreReturnValue
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public c f(@NonNull Bitmap bitmap) {
            this.f23378d = bitmap;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public c g(@NonNull h.e eVar) {
            this.f23377c = eVar;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public c h(@NonNull h.f fVar) {
            this.f23376b = fVar;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public c i(@StyleRes int i10) {
            this.f23375a = i10;
            return this;
        }
    }

    private i(c cVar) {
        this.f23371a = cVar.f23375a;
        this.f23372b = cVar.f23376b;
        this.f23373c = cVar.f23377c;
        if (cVar.f23378d != null) {
            this.f23374d = Integer.valueOf(c(cVar.f23378d));
        }
    }

    /* synthetic */ i(c cVar, a aVar) {
        this(cVar);
    }

    private static int c(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[(width * height)];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return r6.b(f6.a(iArr, 128)).get(0).intValue();
    }

    @Nullable
    public Integer d() {
        return this.f23374d;
    }

    @NonNull
    public h.e e() {
        return this.f23373c;
    }

    @NonNull
    public h.f f() {
        return this.f23372b;
    }

    @StyleRes
    public int g() {
        return this.f23371a;
    }
}
