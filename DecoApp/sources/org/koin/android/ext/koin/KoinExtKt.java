package org.koin.android.ext.koin;

import android.app.Application;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import op.b;
import org.jetbrains.annotations.NotNull;
import org.koin.core.KoinApplication;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.c;
import org.koin.core.logger.Level;
import vp.a;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0014\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001\u001a\u0012\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004\u001a\u0014\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lorg/koin/core/KoinApplication;", "Lorg/koin/core/logger/Level;", "level", "d", "Landroid/content/Context;", "androidContext", "a", "", "koinPropertyFile", "b", "koin-android_release"}, k = 2, mv = {1, 4, 0})
public final class KoinExtKt {
    @NotNull
    public static final KoinApplication a(@NotNull KoinApplication koinApplication, @NotNull Context context) {
        f0.q(koinApplication, "$this$androidContext");
        f0.q(context, "androidContext");
        KoinApplication.a aVar = KoinApplication.f103498c;
        if (aVar.b().e(Level.INFO)) {
            aVar.b().d("[init] declare Android Context");
        }
        a A = koinApplication.j().y().A();
        c cVar = c.f103513a;
        KoinExtKt$androidContext$1 koinExtKt$androidContext$1 = new KoinExtKt$androidContext$1(context);
        Kind kind = Kind.Single;
        BeanDefinition beanDefinition = new BeanDefinition((up.a) null, (up.a) null, n0.d(Context.class));
        beanDefinition.p(koinExtKt$androidContext$1);
        beanDefinition.r(kind);
        A.t(beanDefinition);
        if (context instanceof Application) {
            a A2 = koinApplication.j().y().A();
            KoinExtKt$androidContext$2 koinExtKt$androidContext$2 = new KoinExtKt$androidContext$2(context);
            BeanDefinition beanDefinition2 = new BeanDefinition((up.a) null, (up.a) null, n0.d(Application.class));
            beanDefinition2.p(koinExtKt$androidContext$2);
            beanDefinition2.r(kind);
            A2.t(beanDefinition2);
        }
        return koinApplication;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0083, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        kotlin.io.b.a(r6, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0087, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x002a, code lost:
        r2 = r2.list("");
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final org.koin.core.KoinApplication b(@org.jetbrains.annotations.NotNull org.koin.core.KoinApplication r5, @org.jetbrains.annotations.NotNull java.lang.String r6) {
        /*
            java.lang.String r0 = "$this$androidFileProperties"
            kotlin.jvm.internal.f0.q(r5, r0)
            java.lang.String r0 = "koinPropertyFile"
            kotlin.jvm.internal.f0.q(r6, r0)
            java.util.Properties r0 = new java.util.Properties
            r0.<init>()
            org.koin.core.Koin r1 = r5.j()
            org.koin.core.scope.Scope r1 = r1.y()
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            kotlin.reflect.d r2 = kotlin.jvm.internal.n0.d(r2)
            r3 = 0
            java.lang.Object r1 = r1.t(r2, r3, r3)
            android.content.Context r1 = (android.content.Context) r1
            android.content.res.AssetManager r2 = r1.getAssets()     // Catch:{ Exception -> 0x00bc }
            if (r2 == 0) goto L_0x0037
            java.lang.String r4 = ""
            java.lang.String[] r2 = r2.list(r4)     // Catch:{ Exception -> 0x00bc }
            if (r2 == 0) goto L_0x0037
            boolean r2 = kotlin.collections.ArraysKt___ArraysKt.T8(r2, r6)     // Catch:{ Exception -> 0x00bc }
            goto L_0x0038
        L_0x0037:
            r2 = 0
        L_0x0038:
            if (r2 == 0) goto L_0x00a4
            android.content.res.AssetManager r1 = r1.getAssets()     // Catch:{ Exception -> 0x0088 }
            java.io.InputStream r6 = r1.open(r6)     // Catch:{ Exception -> 0x0088 }
            r0.load(r6)     // Catch:{ all -> 0x0081 }
            kotlin.d1 r1 = kotlin.d1.f92397a     // Catch:{ all -> 0x0081 }
            kotlin.io.b.a(r6, r3)     // Catch:{ Exception -> 0x0088 }
            org.koin.core.Koin r6 = r5.j()     // Catch:{ Exception -> 0x0088 }
            vp.b r6 = r6.x()     // Catch:{ Exception -> 0x0088 }
            r6.g(r0)     // Catch:{ Exception -> 0x0088 }
            org.koin.core.KoinApplication$a r6 = org.koin.core.KoinApplication.f103498c     // Catch:{ Exception -> 0x0088 }
            sp.b r0 = r6.b()     // Catch:{ Exception -> 0x0088 }
            org.koin.core.logger.Level r2 = org.koin.core.logger.Level.INFO     // Catch:{ Exception -> 0x0088 }
            boolean r0 = r0.e(r2)     // Catch:{ Exception -> 0x0088 }
            if (r0 == 0) goto L_0x00d7
            sp.b r6 = r6.b()     // Catch:{ Exception -> 0x0088 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0088 }
            r0.<init>()     // Catch:{ Exception -> 0x0088 }
            java.lang.String r2 = "[Android-Properties] loaded "
            r0.append(r2)     // Catch:{ Exception -> 0x0088 }
            r0.append(r1)     // Catch:{ Exception -> 0x0088 }
            java.lang.String r1 = " properties from assets/koin.properties"
            r0.append(r1)     // Catch:{ Exception -> 0x0088 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0088 }
            r6.d(r0)     // Catch:{ Exception -> 0x0088 }
            goto L_0x00d7
        L_0x0081:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0083 }
        L_0x0083:
            r1 = move-exception
            kotlin.io.b.a(r6, r0)     // Catch:{ Exception -> 0x0088 }
            throw r1     // Catch:{ Exception -> 0x0088 }
        L_0x0088:
            r6 = move-exception
            org.koin.core.KoinApplication$a r0 = org.koin.core.KoinApplication.f103498c     // Catch:{ Exception -> 0x00bc }
            sp.b r0 = r0.b()     // Catch:{ Exception -> 0x00bc }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00bc }
            r1.<init>()     // Catch:{ Exception -> 0x00bc }
            java.lang.String r2 = "[Android-Properties] error for binding properties : "
            r1.append(r2)     // Catch:{ Exception -> 0x00bc }
            r1.append(r6)     // Catch:{ Exception -> 0x00bc }
            java.lang.String r6 = r1.toString()     // Catch:{ Exception -> 0x00bc }
            r0.b(r6)     // Catch:{ Exception -> 0x00bc }
            goto L_0x00d7
        L_0x00a4:
            org.koin.core.KoinApplication$a r6 = org.koin.core.KoinApplication.f103498c     // Catch:{ Exception -> 0x00bc }
            sp.b r0 = r6.b()     // Catch:{ Exception -> 0x00bc }
            org.koin.core.logger.Level r1 = org.koin.core.logger.Level.INFO     // Catch:{ Exception -> 0x00bc }
            boolean r0 = r0.e(r1)     // Catch:{ Exception -> 0x00bc }
            if (r0 == 0) goto L_0x00d7
            sp.b r6 = r6.b()     // Catch:{ Exception -> 0x00bc }
            java.lang.String r0 = "[Android-Properties] no assets/koin.properties file to load"
            r6.d(r0)     // Catch:{ Exception -> 0x00bc }
            goto L_0x00d7
        L_0x00bc:
            r6 = move-exception
            org.koin.core.KoinApplication$a r0 = org.koin.core.KoinApplication.f103498c
            sp.b r0 = r0.b()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "[Android-Properties] error while loading properties from assets/koin.properties : "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r0.b(r6)
        L_0x00d7:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.koin.android.ext.koin.KoinExtKt.b(org.koin.core.KoinApplication, java.lang.String):org.koin.core.KoinApplication");
    }

    @NotNull
    public static /* synthetic */ KoinApplication c(KoinApplication koinApplication, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "koin.properties";
        }
        return b(koinApplication, str);
    }

    @NotNull
    public static final KoinApplication d(@NotNull KoinApplication koinApplication, @NotNull Level level) {
        f0.q(koinApplication, "$this$androidLogger");
        f0.q(level, "level");
        KoinApplication.f103498c.c(new b(level));
        return koinApplication;
    }

    @NotNull
    public static /* synthetic */ KoinApplication e(KoinApplication koinApplication, Level level, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            level = Level.INFO;
        }
        return d(koinApplication, level);
    }
}
