package com.tplink.tpm5.skin.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.f;
import com.airbnb.lottie.h;
import com.airbnb.lottie.m;
import com.airbnb.lottie.n;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.parser.t;
import com.airbnb.lottie.utils.j;
import com.tplink.tpm5.component.more.wan.b;
import com.tplink.tpm5.d;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.o;

public class SkinLottieAnimationView extends LottieAnimationView {

    /* renamed from: x  reason: collision with root package name */
    private boolean f79424x;

    @SuppressLint({"RestrictedApi"})
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final Map<String, n<f>> f79425a = new HashMap();

        private a() {
        }

        private static n<f> e(@Nullable String str, Callable<m<f>> callable) {
            f b10 = str == null ? null : com.airbnb.lottie.model.f.c().b(str);
            if (b10 != null) {
                return new n<>(new b(b10));
            }
            if (str != null) {
                Map<String, n<f>> map = f79425a;
                if (map.containsKey(str)) {
                    return map.get(str);
                }
            }
            n<f> nVar = new n<>(callable);
            if (str != null) {
                nVar.f(new c(str));
                nVar.e(new d(str));
                f79425a.put(str, nVar);
            }
            return nVar;
        }

        @Nullable
        private static h f(f fVar, String str) {
            for (h next : fVar.i().values()) {
                if (next.c().equals(str)) {
                    return next;
                }
            }
            return null;
        }

        public static n<f> g(AssetManager assetManager, String str) {
            return h(assetManager, str, "asset_" + str);
        }

        public static n<f> h(AssetManager assetManager, String str, @Nullable String str2) {
            return e(str2, new a(assetManager, str, str2));
        }

        @WorkerThread
        public static m<f> i(AssetManager assetManager, String str, @Nullable String str2) {
            try {
                return str.endsWith(".zip") ? n(new ZipInputStream(assetManager.open(str)), str2) : j(assetManager.open(str), str2);
            } catch (IOException e10) {
                return new m<>((Throwable) e10);
            }
        }

        @WorkerThread
        public static m<f> j(InputStream inputStream, @Nullable String str) {
            return k(inputStream, str, true);
        }

        @WorkerThread
        private static m<f> k(InputStream inputStream, @Nullable String str, boolean z10) {
            try {
                return l(JsonReader.y(o.d(o.l(inputStream))), str);
            } finally {
                if (z10) {
                    j.c(inputStream);
                }
            }
        }

        @WorkerThread
        public static m<f> l(JsonReader jsonReader, @Nullable String str) {
            return m(jsonReader, str, true);
        }

        private static m<f> m(JsonReader jsonReader, @Nullable String str, boolean z10) {
            try {
                f a10 = t.a(jsonReader);
                if (str != null) {
                    com.airbnb.lottie.model.f.c().d(str, a10);
                }
                m<f> mVar = new m<>(a10);
                if (z10) {
                    j.c(jsonReader);
                }
                return mVar;
            } catch (Exception e10) {
                m<f> mVar2 = new m<>((Throwable) e10);
                if (z10) {
                    j.c(jsonReader);
                }
                return mVar2;
            } catch (Throwable th2) {
                if (z10) {
                    j.c(jsonReader);
                }
                throw th2;
            }
        }

        @WorkerThread
        public static m<f> n(ZipInputStream zipInputStream, @Nullable String str) {
            try {
                return o(zipInputStream, str);
            } finally {
                j.c(zipInputStream);
            }
        }

        @WorkerThread
        private static m<f> o(ZipInputStream zipInputStream, @Nullable String str) {
            HashMap hashMap = new HashMap();
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                f fVar = null;
                while (nextEntry != null) {
                    String name = nextEntry.getName();
                    if (!name.contains("__MACOSX")) {
                        if (nextEntry.getName().contains(".json")) {
                            fVar = m(JsonReader.y(o.d(o.l(zipInputStream))), (String) null, false).b();
                        } else if (name.contains(".png") || name.contains(".webp")) {
                            String[] split = name.split(b.K);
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
                    h f10 = f(fVar, (String) entry.getKey());
                    if (f10 != null) {
                        f10.g(j.m((Bitmap) entry.getValue(), f10.f(), f10.d()));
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

        /* access modifiers changed from: private */
        public static /* synthetic */ m p(f fVar) throws Exception {
            return new m(fVar);
        }
    }

    public SkinLottieAnimationView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinLottieAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinLottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f79424x = true;
        skin.support.widget.m E = skin.support.widget.m.E(getContext(), attributeSet, d.t.LottieAnimationView, i10, 0);
        if (!isInEditMode()) {
            this.f79424x = E.a(1, true);
        }
        E.G();
    }

    private void setCompositionTaskProxy(n<f> nVar) {
        try {
            Method declaredMethod = LottieAnimationView.class.getDeclaredMethod("setCompositionTask", new Class[]{n.class});
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this, new Object[]{nVar});
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            e10.printStackTrace();
        }
    }

    public void setAnimation(String str) {
        super.setAnimation(str);
        AssetManager f10 = ik.b.f(getContext(), str);
        if (f10 != null) {
            setCompositionTaskProxy(this.f79424x ? a.g(f10, str) : a.h(f10, str, (String) null));
        }
    }

    public void setCacheComposition(boolean z10) {
        super.setCacheComposition(z10);
        this.f79424x = z10;
    }
}
