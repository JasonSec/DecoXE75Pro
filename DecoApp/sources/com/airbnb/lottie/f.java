package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.collection.h;
import androidx.collection.m;
import com.airbnb.lottie.model.c;
import com.airbnb.lottie.model.g;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private final p f16789a = new p();

    /* renamed from: b  reason: collision with root package name */
    private final HashSet<String> f16790b = new HashSet<>();

    /* renamed from: c  reason: collision with root package name */
    private Map<String, List<Layer>> f16791c;

    /* renamed from: d  reason: collision with root package name */
    private Map<String, h> f16792d;

    /* renamed from: e  reason: collision with root package name */
    private Map<String, com.airbnb.lottie.model.b> f16793e;

    /* renamed from: f  reason: collision with root package name */
    private List<g> f16794f;

    /* renamed from: g  reason: collision with root package name */
    private m<c> f16795g;

    /* renamed from: h  reason: collision with root package name */
    private h<Layer> f16796h;

    /* renamed from: i  reason: collision with root package name */
    private List<Layer> f16797i;

    /* renamed from: j  reason: collision with root package name */
    private Rect f16798j;

    /* renamed from: k  reason: collision with root package name */
    private float f16799k;

    /* renamed from: l  reason: collision with root package name */
    private float f16800l;

    /* renamed from: m  reason: collision with root package name */
    private float f16801m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f16802n;

    /* renamed from: o  reason: collision with root package name */
    private int f16803o = 0;

    @Deprecated
    public static class b {

        private static final class a implements i<f>, b {

            /* renamed from: a  reason: collision with root package name */
            private final o f16804a;

            /* renamed from: b  reason: collision with root package name */
            private boolean f16805b;

            private a(o oVar) {
                this.f16805b = false;
                this.f16804a = oVar;
            }

            /* renamed from: a */
            public void onResult(f fVar) {
                if (!this.f16805b) {
                    this.f16804a.a(fVar);
                }
            }

            public void cancel() {
                this.f16805b = true;
            }
        }

        private b() {
        }

        @Deprecated
        public static b a(Context context, String str, o oVar) {
            a aVar = new a(oVar);
            g.e(context, str).f(aVar);
            return aVar;
        }

        @WorkerThread
        @Deprecated
        @Nullable
        public static f b(Context context, String str) {
            return g.g(context, str).b();
        }

        @Deprecated
        public static b c(InputStream inputStream, o oVar) {
            a aVar = new a(oVar);
            g.j(inputStream, (String) null).f(aVar);
            return aVar;
        }

        @WorkerThread
        @Deprecated
        @Nullable
        public static f d(InputStream inputStream) {
            return g.k(inputStream, (String) null).b();
        }

        @WorkerThread
        @Deprecated
        @Nullable
        public static f e(InputStream inputStream, boolean z10) {
            if (z10) {
                com.airbnb.lottie.utils.f.e("Lottie now auto-closes input stream!");
            }
            return g.k(inputStream, (String) null).b();
        }

        @Deprecated
        public static b f(JsonReader jsonReader, o oVar) {
            a aVar = new a(oVar);
            g.m(jsonReader, (String) null).f(aVar);
            return aVar;
        }

        @Deprecated
        public static b g(String str, o oVar) {
            a aVar = new a(oVar);
            g.p(str, (String) null).f(aVar);
            return aVar;
        }

        @WorkerThread
        @Deprecated
        @Nullable
        public static f h(Resources resources, JSONObject jSONObject) {
            return g.r(jSONObject, (String) null).b();
        }

        @WorkerThread
        @Nullable
        @Deprecated
        public static f i(JsonReader jsonReader) throws IOException {
            return g.n(jsonReader, (String) null).b();
        }

        @WorkerThread
        @Deprecated
        @Nullable
        public static f j(String str) {
            return g.q(str, (String) null).b();
        }

        @Deprecated
        public static b k(Context context, @RawRes int i10, o oVar) {
            a aVar = new a(oVar);
            g.s(context, i10).f(aVar);
            return aVar;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void a(String str) {
        com.airbnb.lottie.utils.f.e(str);
        this.f16790b.add(str);
    }

    public Rect b() {
        return this.f16798j;
    }

    public m<c> c() {
        return this.f16795g;
    }

    public float d() {
        return (float) ((long) ((e() / this.f16801m) * 1000.0f));
    }

    public float e() {
        return this.f16800l - this.f16799k;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float f() {
        return this.f16800l;
    }

    public Map<String, com.airbnb.lottie.model.b> g() {
        return this.f16793e;
    }

    public float h() {
        return this.f16801m;
    }

    public Map<String, h> i() {
        return this.f16792d;
    }

    public List<Layer> j() {
        return this.f16797i;
    }

    @Nullable
    public g k(String str) {
        this.f16794f.size();
        for (int i10 = 0; i10 < this.f16794f.size(); i10++) {
            g gVar = this.f16794f.get(i10);
            if (gVar.a(str)) {
                return gVar;
            }
        }
        return null;
    }

    public List<g> l() {
        return this.f16794f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int m() {
        return this.f16803o;
    }

    public p n() {
        return this.f16789a;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public List<Layer> o(String str) {
        return this.f16791c.get(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float p() {
        return this.f16799k;
    }

    public ArrayList<String> q() {
        HashSet<String> hashSet = this.f16790b;
        return new ArrayList<>(Arrays.asList(hashSet.toArray(new String[hashSet.size()])));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean r() {
        return this.f16802n;
    }

    public boolean s() {
        return !this.f16792d.isEmpty();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void t(int i10) {
        this.f16803o += i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        for (Layer w10 : this.f16797i) {
            sb2.append(w10.w("\t"));
        }
        return sb2.toString();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void u(Rect rect, float f10, float f11, float f12, List<Layer> list, h<Layer> hVar, Map<String, List<Layer>> map, Map<String, h> map2, m<c> mVar, Map<String, com.airbnb.lottie.model.b> map3, List<g> list2) {
        this.f16798j = rect;
        this.f16799k = f10;
        this.f16800l = f11;
        this.f16801m = f12;
        this.f16797i = list;
        this.f16796h = hVar;
        this.f16791c = map;
        this.f16792d = map2;
        this.f16795g = mVar;
        this.f16793e = map3;
        this.f16794f = list2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Layer v(long j10) {
        return this.f16796h.i(j10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void w(boolean z10) {
        this.f16802n = z10;
    }

    public void x(boolean z10) {
        this.f16789a.g(z10);
    }
}
