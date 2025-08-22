package com.tplink.tpm5.component.account.accessibility;

import android.app.Application;
import com.tplink.lib.networktoolsbox.common.utils.h;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import gm.l;
import io.reactivex.g;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001if.a;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rJ\u001a\u0010\u0013\u001a\u00020\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/tplink/tpm5/component/account/accessibility/AccessibilityManager;", "", "Lio/reactivex/z;", "Lif/a;", "m", "Ld4/a;", "o", "", "l", "", "g", "k", "h", "Landroid/app/Application;", "application", "Lkotlin/d1;", "i", "Lkotlin/Function1;", "action", "p", "b", "Lif/a;", "accessibilityConfig", "c", "Lkotlin/p;", "f", "()Ld4/a;", "accessibilityRepository", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class AccessibilityManager {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final AccessibilityManager f58274a = new AccessibilityManager();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public static a f58275b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final p f58276c = r.a(AccessibilityManager$accessibilityRepository$2.f58277a);

    private AccessibilityManager() {
    }

    private final d4.a f() {
        return (d4.a) f58276c.getValue();
    }

    /* access modifiers changed from: private */
    public static final void j(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final z<a> m() {
        String str;
        z<R> zVar;
        a aVar = f58275b;
        if (aVar == null) {
            zVar = AppDataStoreDAO.A().g().map(new b(AccessibilityManager$loadLocalAccessibilityInfo$1.f58278a));
            str = "{\n            AppDataSto…g\n            }\n        }";
        } else {
            zVar = z.just(aVar);
            str = "{\n            Observable…sibilityConfig)\n        }";
        }
        f0.o(zVar, str);
        return zVar;
    }

    /* access modifiers changed from: private */
    public static final a n(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (a) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final g q(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    public final float g() {
        return i7.a.f33205a.d();
    }

    public final float h() {
        return i7.a.f33205a.k();
    }

    public final void i(@NotNull Application application) {
        f0.p(application, "application");
        m().doOnNext(new c(new AccessibilityManager$initAccessibilityFeature$1(application))).subscribeOn(b.d()).subscribe();
    }

    public final boolean k() {
        return i7.a.f33205a.m();
    }

    public final boolean l() {
        return yb.g.f53357a.f();
    }

    @NotNull
    public final d4.a o() {
        return f();
    }

    public final void p(@NotNull l<? super a, d1> lVar) {
        f0.p(lVar, h.f54092e);
        m().flatMapCompletable(new a(new AccessibilityManager$saveLocalAccessibilityInfo$1(lVar))).N0(b.d()).J0();
    }
}
