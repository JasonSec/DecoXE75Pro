package com.lzf.easyfloat.widget.appfloat;

import android.content.Context;
import android.view.View;
import com.lzf.easyfloat.interfaces.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w3.d;
import x3.a;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J-\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0015\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000bR\u0014\u0010\u0018\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R#\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\u00198\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/lzf/easyfloat/widget/appfloat/b;", "", "Lx3/a;", "config", "", "a", "Landroid/content/Context;", "context", "Lkotlin/d1;", "b", "isShow", "", "tag", "needShow", "i", "(ZLjava/lang/String;Z)Lkotlin/d1;", "c", "(Ljava/lang/String;)Lkotlin/d1;", "floatTag", "Lcom/lzf/easyfloat/widget/appfloat/a;", "h", "g", "e", "Ljava/lang/String;", "DEFAULT_TAG", "", "Ljava/util/Map;", "f", "()Ljava/util/Map;", "floatMap", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f27731a = "default";
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<String, a> f27732b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    public static final b f27733c = new b();

    private b() {
    }

    private final boolean a(a aVar) {
        aVar.h0(g(aVar.I()));
        Map<String, a> map = f27732b;
        String I = aVar.I();
        if (I == null) {
            f0.L();
        }
        return !map.containsKey(I);
    }

    public static /* synthetic */ d1 d(b bVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return bVar.c(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0013, code lost:
        r3 = r3.k();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ kotlin.d1 j(com.lzf.easyfloat.widget.appfloat.b r0, boolean r1, java.lang.String r2, boolean r3, int r4, java.lang.Object r5) {
        /*
            r5 = r4 & 2
            if (r5 == 0) goto L_0x0005
            r2 = 0
        L_0x0005:
            r4 = r4 & 4
            if (r4 == 0) goto L_0x001f
            java.util.Map<java.lang.String, com.lzf.easyfloat.widget.appfloat.a> r3 = f27732b
            java.lang.Object r3 = r3.get(r2)
            com.lzf.easyfloat.widget.appfloat.a r3 = (com.lzf.easyfloat.widget.appfloat.a) r3
            if (r3 == 0) goto L_0x001e
            x3.a r3 = r3.k()
            if (r3 == 0) goto L_0x001e
            boolean r3 = r3.Q()
            goto L_0x001f
        L_0x001e:
            r3 = 1
        L_0x001f:
            kotlin.d1 r0 = r0.i(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzf.easyfloat.widget.appfloat.b.j(com.lzf.easyfloat.widget.appfloat.b, boolean, java.lang.String, boolean, int, java.lang.Object):kotlin.d1");
    }

    public final void b(@NotNull Context context, @NotNull a aVar) {
        f0.q(context, "context");
        f0.q(aVar, "config");
        if (a(aVar)) {
            Map<String, a> map = f27732b;
            String I = aVar.I();
            if (I == null) {
                f0.L();
            }
            Context applicationContext = context.getApplicationContext();
            f0.h(applicationContext, "context.applicationContext");
            a aVar2 = new a(applicationContext, aVar);
            aVar2.g();
            map.put(I, aVar2);
            return;
        }
        e B = aVar.B();
        if (B != null) {
            B.d(false, d.f35185d, (View) null);
        }
        com.lzf.easyfloat.utils.e.f27686c.i(d.f35185d);
    }

    @Nullable
    public final d1 c(@Nullable String str) {
        a aVar = f27732b.get(g(str));
        if (aVar == null) {
            return null;
        }
        aVar.i();
        return d1.f92397a;
    }

    @Nullable
    public final a e(@Nullable String str) {
        return f27732b.get(g(str));
    }

    @NotNull
    public final Map<String, a> f() {
        return f27732b;
    }

    @NotNull
    public final String g(@Nullable String str) {
        return str != null ? str : "default";
    }

    @Nullable
    public final a h(@Nullable String str) {
        Map<String, a> map = f27732b;
        if (map != null) {
            return (a) t0.k(map).remove(str);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
    }

    @Nullable
    public final d1 i(boolean z10, @Nullable String str, boolean z11) {
        a aVar = f27732b.get(g(str));
        if (aVar == null) {
            return null;
        }
        aVar.u(z10 ? 0 : 8, z11);
        return d1.f92397a;
    }
}
