package com.tplink.apps.architecture;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.lib.networktoolsbox.common.utils.h;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0015R\u001a\u0010\r\u001a\u00020\b8\u0004X\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u000e8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/architecture/BaseSavedStateAndroidViewModel;", "Landroidx/lifecycle/b;", "", "category", "action", "label", "Lkotlin/d1;", "e", "Landroidx/lifecycle/m0;", "a", "Landroidx/lifecycle/m0;", "c", "()Landroidx/lifecycle/m0;", "stateHandle", "Lcom/tplink/apps/architecture/lifecycle/a$d;", "b", "Lkotlin/p;", "()Lcom/tplink/apps/architecture/lifecycle/a$d;", "defaultPageListener", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "architecture_release"}, k = 1, mv = {1, 7, 1})
public abstract class BaseSavedStateAndroidViewModel extends b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m0 f28083a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f28084b = r.a(BaseSavedStateAndroidViewModel$defaultPageListener$2.f28085a);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BaseSavedStateAndroidViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application);
        f0.p(application, "application");
        f0.p(m0Var, "stateHandle");
        this.f28083a = m0Var;
    }

    private final a.d b() {
        return (a.d) this.f28084b.getValue();
    }

    public static /* synthetic */ void f(BaseSavedStateAndroidViewModel baseSavedStateAndroidViewModel, String str, String str2, String str3, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            baseSavedStateAndroidViewModel.e(str, str2, str3);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDataTrackEvent");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final m0 c() {
        return this.f28083a;
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public final void d(@NotNull String str, @NotNull String str2) {
        f0.p(str, "category");
        f0.p(str2, h.f54092e);
        f(this, str, str2, (String) null, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public void e(@NotNull String str, @NotNull String str2, @Nullable String str3) {
        a.c c10;
        f0.p(str, "category");
        f0.p(str2, h.f54092e);
        a.d b10 = b();
        if (b10 != null && (c10 = b10.c()) != null) {
            c10.c(str, str2, str3);
        }
    }
}
