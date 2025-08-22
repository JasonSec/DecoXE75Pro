package androidx.navigation.ui;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.Toolbar;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.transition.k0;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u001a\u001a\u00020\u0013\u0012\u0006\u0010\u001b\u001a\u00020\u0017\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u001c\u0010\u0011\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010\u0010\u001a\u00020\u000fH\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015¨\u0006 "}, d2 = {"Landroidx/navigation/ui/g;", "Landroidx/navigation/ui/a;", "Landroidx/navigation/NavController;", "controller", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "Lkotlin/d1;", "a", "", "title", "d", "Landroid/graphics/drawable/Drawable;", "icon", "", "contentDescription", "c", "Ljava/lang/ref/WeakReference;", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "f", "Ljava/lang/ref/WeakReference;", "mCollapsingToolbarLayoutWeakReference", "Landroidx/appcompat/widget/Toolbar;", "g", "mToolbarWeakReference", "collapsingToolbarLayout", "toolbar", "Landroidx/navigation/ui/d;", "configuration", "<init>", "(Lcom/google/android/material/appbar/CollapsingToolbarLayout;Landroidx/appcompat/widget/Toolbar;Landroidx/navigation/ui/d;)V", "navigation-ui_release"}, k = 1, mv = {1, 6, 0})
public final class g extends a {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final WeakReference<CollapsingToolbarLayout> f12759f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final WeakReference<Toolbar> f12760g;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public g(@org.jetbrains.annotations.NotNull com.google.android.material.appbar.CollapsingToolbarLayout r3, @org.jetbrains.annotations.NotNull androidx.appcompat.widget.Toolbar r4, @org.jetbrains.annotations.NotNull androidx.navigation.ui.d r5) {
        /*
            r2 = this;
            java.lang.String r0 = "collapsingToolbarLayout"
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "toolbar"
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "configuration"
            kotlin.jvm.internal.f0.p(r5, r0)
            android.content.Context r0 = r3.getContext()
            java.lang.String r1 = "collapsingToolbarLayout.context"
            kotlin.jvm.internal.f0.o(r0, r1)
            r2.<init>(r0, r5)
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
            r5.<init>(r3)
            r2.f12759f = r5
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r4)
            r2.f12760g = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.ui.g.<init>(com.google.android.material.appbar.CollapsingToolbarLayout, androidx.appcompat.widget.Toolbar, androidx.navigation.ui.d):void");
    }

    public void a(@NotNull NavController navController, @NotNull NavDestination navDestination, @Nullable Bundle bundle) {
        f0.p(navController, "controller");
        f0.p(navDestination, RtspHeaders.Values.DESTINATION);
        CollapsingToolbarLayout collapsingToolbarLayout = this.f12759f.get();
        Toolbar toolbar = this.f12760g.get();
        if (collapsingToolbarLayout == null || toolbar == null) {
            navController.G0(this);
        } else {
            super.a(navController, navDestination, bundle);
        }
    }

    /* access modifiers changed from: protected */
    public void c(@Nullable Drawable drawable, @StringRes int i10) {
        Toolbar toolbar = this.f12760g.get();
        if (toolbar != null) {
            boolean z10 = drawable == null && toolbar.getNavigationIcon() != null;
            toolbar.setNavigationIcon(drawable);
            toolbar.setNavigationContentDescription(i10);
            if (z10) {
                k0.a(toolbar);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void d(@Nullable CharSequence charSequence) {
        CollapsingToolbarLayout collapsingToolbarLayout = this.f12759f.get();
        if (collapsingToolbarLayout != null) {
            collapsingToolbarLayout.setTitle(charSequence);
        }
    }
}
