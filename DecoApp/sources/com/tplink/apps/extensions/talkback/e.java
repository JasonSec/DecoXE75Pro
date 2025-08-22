package com.tplink.apps.extensions.talkback;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.tplink.nbu.bean.kidshield.AgeGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u001e\u0010\f\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\tH\u0007¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/extensions/talkback/e;", "", "Landroid/content/Context;", "context", "", "c", "Lkotlin/d1;", "a", "", "Lcom/tplink/apps/extensions/talkback/f;", "children", "viewTemp", "b", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f29815a = new e();

    private e() {
    }

    @JvmStatic
    public static final void a(@NotNull Context context) {
        f0.p(context, "context");
        Object systemService = context.getSystemService("accessibility");
        f0.n(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        ((AccessibilityManager) systemService).interrupt();
    }

    @JvmStatic
    public static final boolean b(@NotNull List<f> list, @NotNull f fVar) {
        f0.p(list, AgeGroup.CHILDREN);
        f0.p(fVar, "viewTemp");
        for (f next : list) {
            if ((f0.g(next.d(), fVar.d()) || next.d().contains(fVar.d())) && f0.g(next.k(), fVar.k())) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean c(@NotNull Context context) {
        f0.p(context, "context");
        Object systemService = context.getSystemService("accessibility");
        f0.n(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }
}
