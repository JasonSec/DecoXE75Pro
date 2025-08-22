package com.bumptech.glide;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.cache.j;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.engine.prefill.d;
import com.bumptech.glide.load.resource.bitmap.a0;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.manager.d;
import com.bumptech.glide.manager.r;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.h;
import com.bumptech.glide.request.target.k;
import com.bumptech.glide.request.target.p;
import com.bumptech.glide.util.m;
import com.bumptech.glide.util.n;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class c implements ComponentCallbacks2 {

    /* renamed from: l  reason: collision with root package name */
    private static final String f18389l = "image_manager_disk_cache";

    /* renamed from: m  reason: collision with root package name */
    private static final String f18390m = "Glide";
    @GuardedBy("Glide.class")

    /* renamed from: n  reason: collision with root package name */
    private static volatile c f18391n;

    /* renamed from: o  reason: collision with root package name */
    private static volatile boolean f18392o;

    /* renamed from: a  reason: collision with root package name */
    private final i f18393a;

    /* renamed from: b  reason: collision with root package name */
    private final e f18394b;

    /* renamed from: c  reason: collision with root package name */
    private final j f18395c;

    /* renamed from: d  reason: collision with root package name */
    private final e f18396d;

    /* renamed from: e  reason: collision with root package name */
    private final b f18397e;

    /* renamed from: f  reason: collision with root package name */
    private final r f18398f;

    /* renamed from: g  reason: collision with root package name */
    private final d f18399g;
    @GuardedBy("managers")

    /* renamed from: h  reason: collision with root package name */
    private final List<l> f18400h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private final a f18401i;

    /* renamed from: j  reason: collision with root package name */
    private MemoryCategory f18402j = MemoryCategory.NORMAL;
    @GuardedBy("this")
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private com.bumptech.glide.load.engine.prefill.b f18403k;

    public interface a {
        @NonNull
        h c();
    }

    c(@NonNull Context context, @NonNull i iVar, @NonNull j jVar, @NonNull e eVar, @NonNull b bVar, @NonNull r rVar, @NonNull d dVar, int i10, @NonNull a aVar, @NonNull Map<Class<?>, m<?, ?>> map, @NonNull List<g<Object>> list, @NonNull List<com.bumptech.glide.module.c> list2, @Nullable com.bumptech.glide.module.a aVar2, @NonNull f fVar) {
        this.f18393a = iVar;
        this.f18394b = eVar;
        b bVar2 = bVar;
        this.f18397e = bVar2;
        this.f18395c = jVar;
        this.f18398f = rVar;
        this.f18399g = dVar;
        a aVar3 = aVar;
        this.f18401i = aVar3;
        this.f18396d = new e(context, bVar2, j.d(this, list2, aVar2), new k(), aVar3, map, list, iVar, fVar, i10);
    }

    @NonNull
    @Deprecated
    public static l C(@NonNull Activity activity) {
        return p(activity).j(activity);
    }

    @NonNull
    @Deprecated
    public static l D(@NonNull Fragment fragment) {
        return p(fragment.getActivity()).k(fragment);
    }

    @NonNull
    public static l E(@NonNull Context context) {
        return p(context).l(context);
    }

    @NonNull
    public static l F(@NonNull View view) {
        return p(view.getContext()).m(view);
    }

    @NonNull
    public static l G(@NonNull androidx.fragment.app.Fragment fragment) {
        return p(fragment.getContext()).n(fragment);
    }

    @NonNull
    public static l H(@NonNull FragmentActivity fragmentActivity) {
        return p(fragmentActivity).o(fragmentActivity);
    }

    @VisibleForTesting
    @GuardedBy("Glide.class")
    static void a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (!f18392o) {
            f18392o = true;
            try {
                s(context, generatedAppGlideModule);
            } finally {
                f18392o = false;
            }
        } else {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
    }

    @VisibleForTesting
    public static void d() {
        a0.d().l();
    }

    @NonNull
    public static c e(@NonNull Context context) {
        if (f18391n == null) {
            GeneratedAppGlideModule f10 = f(context.getApplicationContext());
            synchronized (c.class) {
                if (f18391n == null) {
                    a(context, f10);
                }
            }
        }
        return f18391n;
    }

    @Nullable
    private static GeneratedAppGlideModule f(Context context) {
        try {
            return GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(new Class[]{Context.class}).newInstance(new Object[]{context.getApplicationContext()});
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable(f18390m, 5)) {
                Log.w(f18390m, "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            z(e10);
        }
        return null;
    }

    @Nullable
    public static File l(@NonNull Context context) {
        return m(context, "image_manager_disk_cache");
    }

    @Nullable
    public static File m(@NonNull Context context, @NonNull String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            File file = new File(cacheDir, str);
            if (file.isDirectory() || file.mkdirs()) {
                return file;
            }
            return null;
        }
        if (Log.isLoggable(f18390m, 6)) {
            Log.e(f18390m, "default disk cache dir is null");
        }
        return null;
    }

    @NonNull
    private static r p(@Nullable Context context) {
        m.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return e(context).o();
    }

    @VisibleForTesting
    public static void q(@NonNull Context context, @NonNull d dVar) {
        GeneratedAppGlideModule f10 = f(context);
        synchronized (c.class) {
            if (f18391n != null) {
                y();
            }
            t(context, dVar, f10);
        }
    }

    @VisibleForTesting
    @Deprecated
    public static synchronized void r(c cVar) {
        synchronized (c.class) {
            if (f18391n != null) {
                y();
            }
            f18391n = cVar;
        }
    }

    @GuardedBy("Glide.class")
    private static void s(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        t(context, new d(), generatedAppGlideModule);
    }

    @GuardedBy("Glide.class")
    private static void t(@NonNull Context context, @NonNull d dVar, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<com.bumptech.glide.module.c> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            emptyList = new com.bumptech.glide.module.e(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> d10 = generatedAppGlideModule.d();
            Iterator<com.bumptech.glide.module.c> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                com.bumptech.glide.module.c next = it2.next();
                if (d10.contains(next.getClass())) {
                    if (Log.isLoggable(f18390m, 3)) {
                        Log.d(f18390m, "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it2.remove();
                }
            }
        }
        if (Log.isLoggable(f18390m, 3)) {
            for (com.bumptech.glide.module.c cVar : emptyList) {
                Log.d(f18390m, "Discovered GlideModule from manifest: " + cVar.getClass());
            }
        }
        dVar.t(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        for (com.bumptech.glide.module.c a10 : emptyList) {
            a10.a(applicationContext, dVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.a(applicationContext, dVar);
        }
        c b10 = dVar.b(applicationContext, emptyList, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(b10);
        f18391n = b10;
    }

    @VisibleForTesting
    public static void y() {
        synchronized (c.class) {
            if (f18391n != null) {
                f18391n.j().getApplicationContext().unregisterComponentCallbacks(f18391n);
                f18391n.f18393a.m();
            }
            f18391n = null;
        }
    }

    private static void z(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public void A(int i10) {
        n.b();
        synchronized (this.f18400h) {
            for (l onTrimMemory : this.f18400h) {
                onTrimMemory.onTrimMemory(i10);
            }
        }
        this.f18395c.a(i10);
        this.f18394b.a(i10);
        this.f18397e.a(i10);
    }

    /* access modifiers changed from: package-private */
    public void B(l lVar) {
        synchronized (this.f18400h) {
            if (this.f18400h.contains(lVar)) {
                this.f18400h.remove(lVar);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    public void b() {
        n.a();
        this.f18393a.e();
    }

    public void c() {
        n.b();
        this.f18395c.b();
        this.f18394b.b();
        this.f18397e.b();
    }

    @NonNull
    public b g() {
        return this.f18397e;
    }

    @NonNull
    public e h() {
        return this.f18394b;
    }

    /* access modifiers changed from: package-private */
    public d i() {
        return this.f18399g;
    }

    @NonNull
    public Context j() {
        return this.f18396d.getBaseContext();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public e k() {
        return this.f18396d;
    }

    @NonNull
    public Registry n() {
        return this.f18396d.i();
    }

    @NonNull
    public r o() {
        return this.f18398f;
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onLowMemory() {
        c();
    }

    public void onTrimMemory(int i10) {
        A(i10);
    }

    public synchronized void u(@NonNull d.a... aVarArr) {
        if (this.f18403k == null) {
            this.f18403k = new com.bumptech.glide.load.engine.prefill.b(this.f18395c, this.f18394b, (DecodeFormat) this.f18401i.c().M().c(u.f19398g));
        }
        this.f18403k.c(aVarArr);
    }

    /* access modifiers changed from: package-private */
    public void v(l lVar) {
        synchronized (this.f18400h) {
            if (!this.f18400h.contains(lVar)) {
                this.f18400h.add(lVar);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean w(@NonNull p<?> pVar) {
        synchronized (this.f18400h) {
            for (l Z : this.f18400h) {
                if (Z.Z(pVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    @NonNull
    public MemoryCategory x(@NonNull MemoryCategory memoryCategory) {
        n.b();
        this.f18395c.c(memoryCategory.getMultiplier());
        this.f18394b.c(memoryCategory.getMultiplier());
        MemoryCategory memoryCategory2 = this.f18402j;
        this.f18402j = memoryCategory;
        return memoryCategory2;
    }
}
