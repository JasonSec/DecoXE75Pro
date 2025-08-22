package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.j;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.h;
import androidx.core.provider.FontsContractCompat;
import androidx.core.util.r;
import org.apache.commons.codec.language.l;

public class k2 {

    /* renamed from: a  reason: collision with root package name */
    private static final i3 f8927a;

    /* renamed from: b  reason: collision with root package name */
    private static final j<String, Typeface> f8928b = new j<>(16);

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class a extends FontsContractCompat.FontRequestCallback {
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        private h.g f8929j;

        public a(@Nullable h.g gVar) {
            this.f8929j = gVar;
        }

        public void a(int i10) {
            h.g gVar = this.f8929j;
            if (gVar != null) {
                gVar.f(i10);
            }
        }

        public void b(@NonNull Typeface typeface) {
            h.g gVar = this.f8929j;
            if (gVar != null) {
                gVar.g(typeface);
            }
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f8927a = i10 >= 29 ? new h3() : i10 >= 28 ? new s2() : i10 >= 26 ? new r2() : m2.q() ? new m2() : new l2();
    }

    private k2() {
    }

    @VisibleForTesting
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static void a() {
        f8928b.evictAll();
    }

    @NonNull
    public static Typeface b(@NonNull Context context, @Nullable Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    @NonNull
    public static Typeface c(@NonNull Context context, @Nullable Typeface typeface, @IntRange(from = 1, to = 1000) int i10, boolean z10) {
        if (context != null) {
            r.g(i10, 1, 1000, "weight");
            if (typeface == null) {
                typeface = Typeface.DEFAULT;
            }
            return f8927a.g(context, typeface, i10, z10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface d(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.c[] cVarArr, int i10) {
        return f8927a.d(context, cancellationSignal, cVarArr, i10);
    }

    @Deprecated
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface e(@NonNull Context context, @NonNull FontResourcesParserCompat.b bVar, @NonNull Resources resources, int i10, int i11, @Nullable h.g gVar, @Nullable Handler handler, boolean z10) {
        return f(context, bVar, resources, i10, (String) null, 0, i11, gVar, handler, z10);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Typeface f(@NonNull Context context, @NonNull FontResourcesParserCompat.b bVar, @NonNull Resources resources, int i10, @Nullable String str, int i11, int i12, @Nullable h.g gVar, @Nullable Handler handler, boolean z10) {
        Typeface typeface;
        FontResourcesParserCompat.b bVar2 = bVar;
        h.g gVar2 = gVar;
        Handler handler2 = handler;
        if (bVar2 instanceof FontResourcesParserCompat.e) {
            FontResourcesParserCompat.e eVar = (FontResourcesParserCompat.e) bVar2;
            Typeface m10 = m(eVar.c());
            if (m10 != null) {
                if (gVar2 != null) {
                    gVar2.d(m10, handler2);
                }
                return m10;
            }
            typeface = FontsContractCompat.f(context, eVar.b(), i12, !z10 ? gVar2 == null : eVar.a() == 0, z10 ? eVar.d() : -1, h.g.e(handler), new a(gVar2));
            Resources resources2 = resources;
            int i13 = i12;
        } else {
            Context context2 = context;
            Resources resources3 = resources;
            typeface = f8927a.b(context, (FontResourcesParserCompat.c) bVar2, resources, i12);
            if (gVar2 != null) {
                if (typeface != null) {
                    gVar2.d(typeface, handler2);
                } else {
                    gVar2.c(-3, handler2);
                }
            }
        }
        if (typeface != null) {
            f8928b.put(i(resources, i10, str, i11, i12), typeface);
        }
        return typeface;
    }

    @Deprecated
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface g(@NonNull Context context, @NonNull Resources resources, int i10, String str, int i11) {
        return h(context, resources, i10, str, 0, i11);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Typeface h(@NonNull Context context, @NonNull Resources resources, int i10, String str, int i11, int i12) {
        Typeface f10 = f8927a.f(context, resources, i10, str, i12);
        if (f10 != null) {
            f8928b.put(i(resources, i10, str, i11, i12), f10);
        }
        return f10;
    }

    private static String i(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + l.f94698d + str + l.f94698d + i11 + l.f94698d + i10 + l.f94698d + i12;
    }

    @Deprecated
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface j(@NonNull Resources resources, int i10, int i11) {
        return k(resources, i10, (String) null, 0, i11);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Typeface k(@NonNull Resources resources, int i10, @Nullable String str, int i11, int i12) {
        return f8928b.get(i(resources, i10, str, i11, i12));
    }

    @Nullable
    private static Typeface l(Context context, Typeface typeface, int i10) {
        i3 i3Var = f8927a;
        FontResourcesParserCompat.c m10 = i3Var.m(typeface);
        if (m10 == null) {
            return null;
        }
        return i3Var.b(context, m10, context.getResources(), i10);
    }

    private static Typeface m(@Nullable String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface create = Typeface.create(str, 0);
        Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
        if (create == null || create.equals(create2)) {
            return null;
        }
        return create;
    }
}
