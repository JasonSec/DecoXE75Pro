package com.tplink.apps.feature.ecomode.advanced.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\t\b\u0016¢\u0006\u0004\b\u000e\u0010\u000fB\u001d\b\u0016\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J \u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/AppBarCardOffsetBehavior;", "Lcom/google/android/material/appbar/AppBarLayout$ScrollingViewBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "Landroid/view/View;", "child", "dependency", "", "i", "l", "", "m", "F", "deltaY", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "n", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class AppBarCardOffsetBehavior extends AppBarLayout.ScrollingViewBehavior {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final a f30948n = new a((u) null);

    /* renamed from: o  reason: collision with root package name */
    public static final float f30949o = 42.0f;

    /* renamed from: p  reason: collision with root package name */
    public static final float f30950p = 120.0f;

    /* renamed from: m  reason: collision with root package name */
    private float f30951m;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/AppBarCardOffsetBehavior$a;", "", "", "DELTA_Y_DEFAULT", "F", "OFFSET", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public AppBarCardOffsetBehavior() {
    }

    public AppBarCardOffsetBehavior(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean i(@NotNull CoordinatorLayout coordinatorLayout, @NotNull View view, @NotNull View view2) {
        f0.p(coordinatorLayout, "parent");
        f0.p(view, "child");
        f0.p(view2, "dependency");
        return view2 instanceof AppBarLayout;
    }

    public boolean l(@NotNull CoordinatorLayout coordinatorLayout, @NotNull View view, @NotNull View view2) {
        f0.p(coordinatorLayout, "parent");
        f0.p(view, "child");
        f0.p(view2, "dependency");
        if (this.f30951m == 0.0f) {
            this.f30951m = (float) com.tplink.libtputility.platform.a.b(coordinatorLayout.getContext(), 42.0f);
        }
        float y10 = view2.getY() / ((float) (view2.getHeight() - com.tplink.libtputility.platform.a.b(coordinatorLayout.getContext(), 120.0f)));
        float b10 = (((float) 1) + y10) * ((float) com.tplink.libtputility.platform.a.b(coordinatorLayout.getContext(), 42.0f));
        this.f30951m = b10;
        view.setTranslationY(y10 * b10);
        if (!view.isNestedScrollingEnabled()) {
            view.setTranslationY(-this.f30951m);
        }
        return super.l(coordinatorLayout, view, view2);
    }
}
