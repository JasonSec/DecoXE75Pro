package com.tplink.apps.feature.account.accessibility.utils.colorcontrast;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.architecture.lifecycle.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.c;
import yb.g;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u001e\u0010\f\u001a\u00020\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0014\u0010\r\u001a\u00020\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/feature/account/accessibility/utils/colorcontrast/a;", "Lcom/tplink/apps/architecture/lifecycle/a$a;", "Landroid/app/Application;", "application", "", "isCustomizedColorContrastFromCache", "Lkotlin/d1;", "c", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "h", "g", "<init>", "()V", "accessibility_release"}, k = 1, mv = {1, 7, 1})
public final class a implements a.C0285a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f29835a = new a();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/account/accessibility/utils/colorcontrast/a$a", "Lyb/g$a;", "", "isHighContrastAvailable", "Lkotlin/d1;", "a", "accessibility_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.apps.feature.account.accessibility.utils.colorcontrast.a$a  reason: collision with other inner class name */
    public static final class C0290a implements g.a {
        C0290a() {
        }

        public void a(boolean z10) {
            for (Activity next : com.tplink.apps.architecture.lifecycle.a.c()) {
                if (!(next instanceof c) || ((c) next).a()) {
                    next.recreate();
                }
            }
        }
    }

    private a() {
    }

    public final void c(@NotNull Application application, boolean z10) {
        f0.p(application, "application");
        g.f53357a.l(z10);
        com.tplink.apps.architecture.lifecycle.a.p(this);
    }

    public void g(@NotNull BaseMvvmActivity<?> baseMvvmActivity) {
        f0.p(baseMvvmActivity, "activity");
        super.g(baseMvvmActivity);
        g gVar = g.f53357a;
        if (gVar.c() != null && com.tplink.apps.architecture.lifecycle.a.c().isEmpty()) {
            gVar.j();
        }
    }

    public void h(@NotNull BaseMvvmActivity<?> baseMvvmActivity, @Nullable Bundle bundle) {
        f0.p(baseMvvmActivity, "activity");
        super.h(baseMvvmActivity, bundle);
        if (com.tplink.apps.architecture.lifecycle.a.c().isEmpty()) {
            g gVar = g.f53357a;
            if (gVar.c() == null) {
                gVar.i(new C0290a());
            }
        }
        g.f53357a.b(baseMvvmActivity);
    }
}
