package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.parser.t;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.o;
import org.json.JSONObject;

public class g {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, n<f>> f16806a = new HashMap();

    class a implements i<f> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f16807a;

        a(String str) {
            this.f16807a = str;
        }

        /* renamed from: a */
        public void onResult(f fVar) {
            g.f16806a.remove(this.f16807a);
        }
    }

    class b implements i<Throwable> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f16808a;

        b(String str) {
            this.f16808a = str;
        }

        /* renamed from: a */
        public void onResult(Throwable th2) {
            g.f16806a.remove(this.f16808a);
        }
    }

    class c implements Callable<m<f>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f16809a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f16810b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f16811c;

        c(Context context, String str, String str2) {
            this.f16809a = context;
            this.f16810b = str;
            this.f16811c = str2;
        }

        /* renamed from: a */
        public m<f> call() {
            return com.airbnb.lottie.network.b.e(this.f16809a, this.f16810b, this.f16811c);
        }
    }

    class d implements Callable<m<f>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f16812a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f16813b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f16814c;

        d(Context context, String str, String str2) {
            this.f16812a = context;
            this.f16813b = str;
            this.f16814c = str2;
        }

        /* renamed from: a */
        public m<f> call() {
            return g.h(this.f16812a, this.f16813b, this.f16814c);
        }
    }

    class e implements Callable<m<f>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WeakReference f16815a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f16816b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f16817c;

        e(WeakReference weakReference, Context context, int i10) {
            this.f16815a = weakReference;
            this.f16816b = context;
            this.f16817c = i10;
        }

        /* renamed from: a */
        public m<f> call() {
            Context context = (Context) this.f16815a.get();
            if (context == null) {
                context = this.f16816b;
            }
            return g.u(context, this.f16817c);
        }
    }

    class f implements Callable<m<f>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InputStream f16818a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f16819b;

        f(InputStream inputStream, String str) {
            this.f16818a = inputStream;
            this.f16819b = str;
        }

        /* renamed from: a */
        public m<f> call() {
            return g.k(this.f16818a, this.f16819b);
        }
    }

    /* renamed from: com.airbnb.lottie.g$g  reason: collision with other inner class name */
    class C0193g implements Callable<m<f>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JSONObject f16820a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f16821b;

        C0193g(JSONObject jSONObject, String str) {
            this.f16820a = jSONObject;
            this.f16821b = str;
        }

        /* renamed from: a */
        public m<f> call() {
            return g.r(this.f16820a, this.f16821b);
        }
    }

    class h implements Callable<m<f>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f16822a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f16823b;

        h(String str, String str2) {
            this.f16822a = str;
            this.f16823b = str2;
        }

        /* renamed from: a */
        public m<f> call() {
            return g.q(this.f16822a, this.f16823b);
        }
    }

    class i implements Callable<m<f>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JsonReader f16824a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f16825b;

        i(JsonReader jsonReader, String str) {
            this.f16824a = jsonReader;
            this.f16825b = str;
        }

        /* renamed from: a */
        public m<f> call() {
            return g.n(this.f16824a, this.f16825b);
        }
    }

    class j implements Callable<m<f>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ZipInputStream f16826a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f16827b;

        j(ZipInputStream zipInputStream, String str) {
            this.f16826a = zipInputStream;
            this.f16827b = str;
        }

        /* renamed from: a */
        public m<f> call() {
            return g.B(this.f16826a, this.f16827b);
        }
    }

    class k implements Callable<m<f>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f16828a;

        k(f fVar) {
            this.f16828a = fVar;
        }

        /* renamed from: a */
        public m<f> call() {
            return new m<>(this.f16828a);
        }
    }

    private g() {
    }

    public static n<f> A(ZipInputStream zipInputStream, @Nullable String str) {
        return b(str, new j(zipInputStream, str));
    }

    @WorkerThread
    public static m<f> B(ZipInputStream zipInputStream, @Nullable String str) {
        try {
            return C(zipInputStream, str);
        } finally {
            com.airbnb.lottie.utils.j.c(zipInputStream);
        }
    }

    @WorkerThread
    private static m<f> C(ZipInputStream zipInputStream, @Nullable String str) {
        HashMap hashMap = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            f fVar = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (!name.contains("__MACOSX")) {
                    if (nextEntry.getName().contains(".json")) {
                        fVar = o(JsonReader.y(o.d(o.l(zipInputStream))), (String) null, false).b();
                    } else if (name.contains(".png") || name.contains(".webp")) {
                        String[] split = name.split(com.tplink.tpm5.component.more.wan.b.K);
                        hashMap.put(split[split.length - 1], BitmapFactory.decodeStream(zipInputStream));
                    }
                    nextEntry = zipInputStream.getNextEntry();
                }
                zipInputStream.closeEntry();
                nextEntry = zipInputStream.getNextEntry();
            }
            if (fVar == null) {
                return new m<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                h d10 = d(fVar, (String) entry.getKey());
                if (d10 != null) {
                    d10.g(com.airbnb.lottie.utils.j.m((Bitmap) entry.getValue(), d10.f(), d10.d()));
                }
            }
            for (Map.Entry next : fVar.i().entrySet()) {
                if (((h) next.getValue()).a() == null) {
                    return new m<>((Throwable) new IllegalStateException("There is no image for " + ((h) next.getValue()).c()));
                }
            }
            if (str != null) {
                com.airbnb.lottie.model.f.c().d(str, fVar);
            }
            return new m<>(fVar);
        } catch (IOException e10) {
            return new m<>((Throwable) e10);
        }
    }

    private static boolean D(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static String E(Context context, @RawRes int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(D(context) ? "_night_" : "_day_");
        sb2.append(i10);
        return sb2.toString();
    }

    public static void F(int i10) {
        com.airbnb.lottie.model.f.c().e(i10);
    }

    private static n<f> b(@Nullable String str, Callable<m<f>> callable) {
        f b10 = str == null ? null : com.airbnb.lottie.model.f.c().b(str);
        if (b10 != null) {
            return new n<>(new k(b10));
        }
        if (str != null) {
            Map<String, n<f>> map = f16806a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        n<f> nVar = new n<>(callable);
        if (str != null) {
            nVar.f(new a(str));
            nVar.e(new b(str));
            f16806a.put(str, nVar);
        }
        return nVar;
    }

    public static void c(Context context) {
        f16806a.clear();
        com.airbnb.lottie.model.f.c().a();
        new com.airbnb.lottie.network.a(context).a();
    }

    @Nullable
    private static h d(f fVar, String str) {
        for (h next : fVar.i().values()) {
            if (next.c().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public static n<f> e(Context context, String str) {
        return f(context, str, "asset_" + str);
    }

    public static n<f> f(Context context, String str, @Nullable String str2) {
        return b(str2, new d(context.getApplicationContext(), str, str2));
    }

    @WorkerThread
    public static m<f> g(Context context, String str) {
        return h(context, str, "asset_" + str);
    }

    @WorkerThread
    public static m<f> h(Context context, String str, @Nullable String str2) {
        try {
            return str.endsWith(".zip") ? B(new ZipInputStream(context.getAssets().open(str)), str2) : k(context.getAssets().open(str), str2);
        } catch (IOException e10) {
            return new m<>((Throwable) e10);
        }
    }

    @Deprecated
    public static n<f> i(JSONObject jSONObject, @Nullable String str) {
        return b(str, new C0193g(jSONObject, str));
    }

    public static n<f> j(InputStream inputStream, @Nullable String str) {
        return b(str, new f(inputStream, str));
    }

    @WorkerThread
    public static m<f> k(InputStream inputStream, @Nullable String str) {
        return l(inputStream, str, true);
    }

    @WorkerThread
    private static m<f> l(InputStream inputStream, @Nullable String str, boolean z10) {
        try {
            return n(JsonReader.y(o.d(o.l(inputStream))), str);
        } finally {
            if (z10) {
                com.airbnb.lottie.utils.j.c(inputStream);
            }
        }
    }

    public static n<f> m(JsonReader jsonReader, @Nullable String str) {
        return b(str, new i(jsonReader, str));
    }

    @WorkerThread
    public static m<f> n(JsonReader jsonReader, @Nullable String str) {
        return o(jsonReader, str, true);
    }

    private static m<f> o(JsonReader jsonReader, @Nullable String str, boolean z10) {
        try {
            f a10 = t.a(jsonReader);
            if (str != null) {
                com.airbnb.lottie.model.f.c().d(str, a10);
            }
            m<f> mVar = new m<>(a10);
            if (z10) {
                com.airbnb.lottie.utils.j.c(jsonReader);
            }
            return mVar;
        } catch (Exception e10) {
            m<f> mVar2 = new m<>((Throwable) e10);
            if (z10) {
                com.airbnb.lottie.utils.j.c(jsonReader);
            }
            return mVar2;
        } catch (Throwable th2) {
            if (z10) {
                com.airbnb.lottie.utils.j.c(jsonReader);
            }
            throw th2;
        }
    }

    public static n<f> p(String str, @Nullable String str2) {
        return b(str2, new h(str, str2));
    }

    @WorkerThread
    public static m<f> q(String str, @Nullable String str2) {
        return n(JsonReader.y(o.d(o.l(new ByteArrayInputStream(str.getBytes())))), str2);
    }

    @WorkerThread
    @Deprecated
    public static m<f> r(JSONObject jSONObject, @Nullable String str) {
        return q(jSONObject.toString(), str);
    }

    public static n<f> s(Context context, @RawRes int i10) {
        return t(context, i10, E(context, i10));
    }

    public static n<f> t(Context context, @RawRes int i10, @Nullable String str) {
        return b(str, new e(new WeakReference(context), context.getApplicationContext(), i10));
    }

    @WorkerThread
    public static m<f> u(Context context, @RawRes int i10) {
        return v(context, i10, E(context, i10));
    }

    @WorkerThread
    public static m<f> v(Context context, @RawRes int i10, @Nullable String str) {
        try {
            return k(context.getResources().openRawResource(i10), str);
        } catch (Resources.NotFoundException e10) {
            return new m<>((Throwable) e10);
        }
    }

    public static n<f> w(Context context, String str) {
        return x(context, str, "url_" + str);
    }

    public static n<f> x(Context context, String str, @Nullable String str2) {
        return b(str2, new c(context, str, str2));
    }

    @WorkerThread
    public static m<f> y(Context context, String str) {
        return z(context, str, str);
    }

    @WorkerThread
    public static m<f> z(Context context, String str, @Nullable String str2) {
        return com.airbnb.lottie.network.b.e(context, str, str2);
    }
}
