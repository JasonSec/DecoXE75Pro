package com.tplink.apps.feature.account.accessibility.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import d4.a;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import yb.g;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0002J\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u000eR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/feature/account/accessibility/viewmodel/AccessibilitySettingsViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "l", "isOn", "Lkotlin/d1;", "g", "k", "", "h", "dynamicFontSize", "m", "isDynamicFontSizeOn", "n", "", "i", "j", "Ld4/a;", "c", "Ld4/a;", "accessibilitySettingsRepository", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Ld4/a;)V", "accessibility_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class AccessibilitySettingsViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f29854c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public AccessibilitySettingsViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "accessibilitySettingsRepository");
        this.f29854c = aVar;
    }

    public final void g(boolean z10) {
        this.f29854c.b(z10);
        g.f53357a.l(z10);
    }

    public final float h() {
        return i7.a.f33205a.k();
    }

    @NotNull
    public final String i() {
        return this.f29854c.d();
    }

    @NotNull
    public final String j() {
        return this.f29854c.a();
    }

    public final boolean k() {
        return i7.a.f33205a.m();
    }

    public final boolean l() {
        return g.f53357a.f();
    }

    public final void m(float f10) {
        this.f29854c.e(f10);
        i7.a aVar = i7.a.f33205a;
        aVar.s(f10);
        aVar.r();
        aVar.q();
    }

    public final void n(boolean z10) {
        this.f29854c.g(z10);
        i7.a.f33205a.t(z10);
    }
}
