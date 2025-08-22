package skin.support.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.h;
import hq.d;
import java.util.WeakHashMap;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    private static final String f104007a = "SkinResourcesCompat";

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f104008b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    private static final WeakHashMap<b, SparseArray<a>> f104009c = new WeakHashMap<>(0);

    /* renamed from: d  reason: collision with root package name */
    private static final Object f104010d = new Object();

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        final ColorStateList f104011a;

        /* renamed from: b  reason: collision with root package name */
        final Configuration f104012b;

        a(@NonNull ColorStateList colorStateList, @NonNull Configuration configuration) {
            this.f104011a = colorStateList;
            this.f104012b = configuration;
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        final Resources f104013a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        final Resources.Theme f104014b;

        b(@NonNull Resources resources, @Nullable Resources.Theme theme) {
            this.f104013a = resources;
            this.f104014b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f104013a.equals(bVar.f104013a) && androidx.core.util.m.a(this.f104014b, bVar.f104014b);
        }

        public int hashCode() {
            return androidx.core.util.m.b(this.f104013a, this.f104014b);
        }
    }

    private m() {
    }

    private static void a(@NonNull b bVar, @ColorRes int i10, @NonNull ColorStateList colorStateList) {
        synchronized (f104010d) {
            WeakHashMap<b, SparseArray<a>> weakHashMap = f104009c;
            SparseArray sparseArray = weakHashMap.get(bVar);
            if (sparseArray == null) {
                sparseArray = new SparseArray();
                weakHashMap.put(bVar, sparseArray);
            }
            sparseArray.append(i10, new a(colorStateList, bVar.f104013a.getConfiguration()));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0031, code lost:
        return null;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.content.res.ColorStateList b(@androidx.annotation.NonNull skin.support.content.res.m.b r4, @androidx.annotation.ColorRes int r5) {
        /*
            java.lang.Object r0 = f104010d
            monitor-enter(r0)
            java.util.WeakHashMap<skin.support.content.res.m$b, android.util.SparseArray<skin.support.content.res.m$a>> r1 = f104009c     // Catch:{ all -> 0x0033 }
            java.lang.Object r1 = r1.get(r4)     // Catch:{ all -> 0x0033 }
            android.util.SparseArray r1 = (android.util.SparseArray) r1     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x0030
            int r2 = r1.size()     // Catch:{ all -> 0x0033 }
            if (r2 <= 0) goto L_0x0030
            java.lang.Object r2 = r1.get(r5)     // Catch:{ all -> 0x0033 }
            skin.support.content.res.m$a r2 = (skin.support.content.res.m.a) r2     // Catch:{ all -> 0x0033 }
            if (r2 == 0) goto L_0x0030
            android.content.res.Configuration r3 = r2.f104012b     // Catch:{ all -> 0x0033 }
            android.content.res.Resources r4 = r4.f104013a     // Catch:{ all -> 0x0033 }
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch:{ all -> 0x0033 }
            boolean r4 = r3.equals(r4)     // Catch:{ all -> 0x0033 }
            if (r4 == 0) goto L_0x002d
            android.content.res.ColorStateList r4 = r2.f104011a     // Catch:{ all -> 0x0033 }
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            return r4
        L_0x002d:
            r1.remove(r5)     // Catch:{ all -> 0x0033 }
        L_0x0030:
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            r4 = 0
            return r4
        L_0x0033:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.content.res.m.b(skin.support.content.res.m$b, int):android.content.res.ColorStateList");
    }

    public static ColorStateList c(@NonNull Context context, @NonNull Resources resources, @ColorRes int i10, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        b bVar = new b(resources, theme);
        ColorStateList b10 = b(bVar, i10);
        if (b10 != null) {
            return b10;
        }
        ColorStateList e10 = e(context, resources, i10, theme);
        if (e10 == null) {
            return h.f(resources, i10, theme);
        }
        a(bVar, i10, e10);
        return e10;
    }

    @NonNull
    private static TypedValue d() {
        ThreadLocal<TypedValue> threadLocal = f104008b;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    @Nullable
    private static ColorStateList e(@NonNull Context context, Resources resources, int i10, @Nullable Resources.Theme theme) {
        if (f(resources, i10)) {
            return null;
        }
        try {
            return androidx.core.content.res.m.a(context, resources, resources.getXml(i10), theme);
        } catch (Exception e10) {
            d.a("SkinResourcesCompat Failed to inflate ColorStateList", e10);
            return null;
        }
    }

    private static boolean f(@NonNull Resources resources, @ColorRes int i10) {
        TypedValue d10 = d();
        resources.getValue(i10, d10, true);
        int i11 = d10.type;
        return i11 >= 28 && i11 <= 31;
    }
}
