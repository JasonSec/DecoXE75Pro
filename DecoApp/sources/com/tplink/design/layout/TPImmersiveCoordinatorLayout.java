package com.tplink.design.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.o1;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006!"}, d2 = {"Lcom/tplink/design/layout/TPImmersiveCoordinatorLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "Lkotlin/d1;", "e0", "Landroidx/core/view/WindowInsetsCompat;", "insets", "d0", "setToolBarMargin", "setContentLayoutPadding", "", "contentLayoutId", "c0", "b0", "Landroid/content/Context;", "F", "Landroid/content/Context;", "context", "", "G", "Z", "isNeedFitsSystemWindows", "H", "I", "toolBarId", "Landroidx/core/view/o1;", "J", "Landroidx/core/view/o1;", "applyWindowInsetsListener", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPImmersiveCoordinatorLayout extends CoordinatorLayout {
    @NotNull
    private Context F;
    private boolean G;
    private int H;
    private int I;
    @Nullable
    private o1 J;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPImmersiveCoordinatorLayout(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPImmersiveCoordinatorLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPImmersiveCoordinatorLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.F = context;
        this.H = -1;
        this.I = -1;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.F = context2;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, b.q.TPImmersiveCoordinatorLayout);
            f0.o(obtainStyledAttributes, "context.obtainStyledAttr…mersiveCoordinatorLayout)");
            this.G = obtainStyledAttributes.getBoolean(b.q.TPImmersiveCoordinatorLayout_isNeedFitsSystemWindows, false);
            this.H = obtainStyledAttributes.getResourceId(b.q.TPImmersiveCoordinatorLayout_toolbarId, -1);
            this.I = obtainStyledAttributes.getResourceId(b.q.TPImmersiveCoordinatorLayout_contentLayoutId, -1);
            obtainStyledAttributes.recycle();
        }
        e0();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPImmersiveCoordinatorLayout(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.coordinatorLayoutStyle : i10);
    }

    private final WindowInsetsCompat d0(WindowInsetsCompat windowInsetsCompat) {
        if (this.I > 0 || this.H > 0) {
            setToolBarMargin(windowInsetsCompat);
            setContentLayoutPadding(windowInsetsCompat);
        } else {
            setPadding(0, windowInsetsCompat.r(), 0, 0);
        }
        WindowInsetsCompat windowInsetsCompat2 = WindowInsetsCompat.f9600c;
        f0.o(windowInsetsCompat2, "CONSUMED");
        return windowInsetsCompat2;
    }

    private final void e0() {
        if (this.G) {
            if (this.J == null) {
                this.J = new b(this);
            }
            ViewCompat.a2(this, this.J);
            setSystemUiVisibility(1280);
            return;
        }
        ViewCompat.a2(this, (o1) null);
    }

    /* access modifiers changed from: private */
    public static final WindowInsetsCompat f0(TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout, View view, WindowInsetsCompat windowInsetsCompat) {
        f0.p(tPImmersiveCoordinatorLayout, "this$0");
        f0.p(windowInsetsCompat, "insets");
        return tPImmersiveCoordinatorLayout.d0(windowInsetsCompat);
    }

    private final void setContentLayoutPadding(WindowInsetsCompat windowInsetsCompat) {
        View findViewById;
        int i10 = this.I;
        if (i10 > 0 && (findViewById = findViewById(i10)) != null) {
            findViewById.setPadding(0, windowInsetsCompat.r(), 0, 0);
        }
    }

    private final void setToolBarMargin(WindowInsetsCompat windowInsetsCompat) {
        View findViewById;
        int i10 = this.H;
        if (i10 > 0 && (findViewById = findViewById(i10)) != null) {
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsetsCompat.r();
            }
        }
    }

    public void b0() {
        this.I = -1;
    }

    public void c0(int i10) {
        this.I = i10;
        setPadding(0, 0, 0, 0);
        requestLayout();
    }
}
