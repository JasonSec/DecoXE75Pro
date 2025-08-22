package com.tplink.tpm5.component.account.accessibility.repository;

import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import d4.a;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/tpm5/component/account/accessibility/repository/TopoAccessibilityRepository;", "Ld4/a;", "", "isOn", "Lkotlin/d1;", "b", "isDynamicFontSizeOn", "g", "", "dynamicFontSize", "e", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoAccessibilityRepository implements a {
    public void b(boolean z10) {
        AccessibilityManager.f58274a.p(new TopoAccessibilityRepository$enableHighContrast$1(z10));
    }

    public void e(float f10) {
        AccessibilityManager.f58274a.p(new TopoAccessibilityRepository$setDynamicFontSize$1(f10));
    }

    public void g(boolean z10) {
        AccessibilityManager.f58274a.p(new TopoAccessibilityRepository$enableDynamicFontSize$1(z10));
    }
}
