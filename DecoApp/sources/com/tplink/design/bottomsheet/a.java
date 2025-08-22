package com.tplink.design.bottomsheet;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.MenuRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.q0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.h;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.design.bottomsheet.adapter.b;
import com.tplink.design.bottomsheet.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 -2\u00020\u0001:\u0001\u0014B%\b\u0016\u0012\u0006\u0010N\u001a\u00020I\u0012\b\u0010O\u001a\u0004\u0018\u00010D\u0012\b\b\u0003\u0010P\u001a\u00020\u0006¢\u0006\u0004\bQ\u0010RJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0010\u0010\r\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u0006J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u0011\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0006J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u0014\u001a\u00020\u0000J\"\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u00062\b\b\u0001\u0010\u0016\u001a\u00020\u0006J\"\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0018J\"\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00122\b\b\u0001\u0010\u0016\u001a\u00020\u0006J\"\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0018J\u0010\u0010\u001d\u001a\u00020\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u0006J\u0010\u0010\u001e\u001a\u00020\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u0006J\u0010\u0010\u001f\u001a\u00020\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u0006J\u0010\u0010 \u001a\u00020\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u0006J\u0010\u0010!\u001a\u00020\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u0006J\u0010\u0010#\u001a\u00020\u00002\b\b\u0001\u0010\"\u001a\u00020\u0006J\u0010\u0010$\u001a\u00020\u00002\b\b\u0001\u0010\"\u001a\u00020\u0006J\u0010\u0010%\u001a\u00020\u00002\b\b\u0001\u0010\"\u001a\u00020\u0006J\u0010\u0010&\u001a\u00020\u00002\b\b\u0001\u0010\"\u001a\u00020\u0006J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'J\u0010\u0010,\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010*J\u0010\u0010-\u001a\u00020\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u0006J\u000e\u0010.\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0006J\u0006\u00100\u001a\u00020/J\u0006\u00102\u001a\u000201R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u00103R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u00103R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u00103R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u00103R\u0016\u00108\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u00103R\u0016\u00109\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u00103R\u0016\u0010:\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u00103R\u0016\u0010<\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010;R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00103R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u00103R\u0018\u0010@\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010?R\u0016\u0010C\u001a\u00020A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010GR\u0016\u0010K\u001a\u00020I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010L¨\u0006S"}, d2 = {"Lcom/tplink/design/bottomsheet/a;", "", "Landroid/content/res/TypedArray;", "typedArray", "Lkotlin/d1;", "A", "", "mode", "x", "Lcom/tplink/design/bottomsheet/adapter/g;", "listener", "s", "menu", "v", "Landroid/view/Menu;", "w", "title", "f", "", "g", "a", "id", "icon", "b", "Landroid/graphics/drawable/Drawable;", "c", "d", "e", "color", "t", "y", "m", "u", "z", "background", "l", "n", "o", "r", "", "expand", "j", "Lcom/google/android/material/appbar/AppBarLayout;", "appbar", "k", "q", "p", "Landroid/view/View;", "i", "Lcom/tplink/design/bottomsheet/c;", "h", "I", "mBackgroundDrawable", "mDividerBackground", "mItemBackground", "mTheme", "mBackgroundColor", "mItemTextColor", "mTitleTextColor", "Z", "mExpandOnStart", "mIconTintColor", "mMode", "Landroid/view/Menu;", "mMenu", "Lcom/tplink/design/bottomsheet/adapter/b;", "Lcom/tplink/design/bottomsheet/adapter/b;", "mAdapterBuilder", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "mCoordinatorLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "mAppBarLayout", "Landroid/content/Context;", "Landroid/content/Context;", "mContext", "Lcom/tplink/design/bottomsheet/adapter/g;", "mItemClickListener", "context", "coordinatorLayout", "theme", "<init>", "(Landroid/content/Context;Landroidx/coordinatorlayout/widget/CoordinatorLayout;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final C0407a f46026q = new C0407a((u) null);

    /* renamed from: r  reason: collision with root package name */
    public static final int f46027r = 0;

    /* renamed from: s  reason: collision with root package name */
    public static final int f46028s = 1;
    @DrawableRes

    /* renamed from: a  reason: collision with root package name */
    private int f46029a;
    @DrawableRes

    /* renamed from: b  reason: collision with root package name */
    private int f46030b;
    @DrawableRes

    /* renamed from: c  reason: collision with root package name */
    private int f46031c;
    @StyleRes

    /* renamed from: d  reason: collision with root package name */
    private int f46032d;

    /* renamed from: e  reason: collision with root package name */
    private int f46033e;

    /* renamed from: f  reason: collision with root package name */
    private int f46034f;

    /* renamed from: g  reason: collision with root package name */
    private int f46035g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f46036h;

    /* renamed from: i  reason: collision with root package name */
    private int f46037i;

    /* renamed from: j  reason: collision with root package name */
    private int f46038j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private Menu f46039k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private b f46040l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private CoordinatorLayout f46041m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private AppBarLayout f46042n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private Context f46043o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private g f46044p;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/design/bottomsheet/a$a;", "", "", "MODE_GRID", "I", "MODE_LIST", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.design.bottomsheet.a$a  reason: collision with other inner class name */
    public static final class C0407a {
        private C0407a() {
        }

        public /* synthetic */ C0407a(u uVar) {
            this();
        }
    }

    public a(@NotNull Context context, @Nullable CoordinatorLayout coordinatorLayout, @StyleRes int i10) {
        f0.p(context, "context");
        this.f46037i = -1;
        this.f46043o = context;
        this.f46041m = coordinatorLayout;
        this.f46032d = i10;
        this.f46040l = new b(context);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Context context, CoordinatorLayout coordinatorLayout, int i10, int i11, u uVar) {
        this(context, coordinatorLayout, (i11 & 4) != 0 ? 0 : i10);
    }

    @SuppressLint({"ResourceType"})
    private final void A(TypedArray typedArray) {
        int resourceId = typedArray.getResourceId(0, this.f46033e);
        int resourceId2 = typedArray.getResourceId(1, this.f46034f);
        int resourceId3 = typedArray.getResourceId(2, this.f46035g);
        if (resourceId != this.f46033e) {
            this.f46033e = ContextCompat.getColor(this.f46043o, resourceId);
        }
        if (resourceId3 != this.f46035g) {
            this.f46035g = ContextCompat.getColor(this.f46043o, resourceId3);
        }
        if (resourceId2 != this.f46034f) {
            this.f46034f = ContextCompat.getColor(this.f46043o, resourceId2);
        }
        typedArray.recycle();
    }

    @NotNull
    public final a a() {
        boolean z10 = true;
        if (this.f46038j == 1) {
            z10 = false;
        }
        if (z10) {
            this.f46040l.b(this.f46030b);
            return this;
        }
        throw new IllegalStateException("You can't add a divider with MODE_GRID. Use MODE_LIST instead".toString());
    }

    @NotNull
    public final a b(int i10, @StringRes int i11, @DrawableRes int i12) {
        return e(i10, this.f46043o.getString(i11), ContextCompat.getDrawable(this.f46043o, i12));
    }

    @NotNull
    public final a c(int i10, @StringRes int i11, @Nullable Drawable drawable) {
        return e(i10, this.f46043o.getString(i11), drawable);
    }

    @NotNull
    public final a d(int i10, @Nullable String str, @DrawableRes int i11) {
        return e(i10, str, ContextCompat.getDrawable(this.f46043o, i11));
    }

    @NotNull
    public final a e(int i10, @Nullable String str, @Nullable Drawable drawable) {
        this.f46040l.c(i10, str, drawable, this.f46034f, this.f46031c, this.f46037i);
        return this;
    }

    @NotNull
    public final a f(@StringRes int i10) {
        return g(this.f46043o.getString(i10));
    }

    @NotNull
    public final a g(@Nullable String str) {
        boolean z10 = true;
        if (this.f46038j == 1) {
            z10 = false;
        }
        if (z10) {
            this.f46040l.d(str, this.f46035g);
            return this;
        }
        throw new IllegalStateException("You can't add a title with MODE_GRID. Use MODE_LIST instead".toString());
    }

    @NotNull
    public final c h() {
        String str;
        TypedArray typedArray;
        if (this.f46039k != null || !this.f46040l.h().isEmpty()) {
            c cVar = this.f46032d == 0 ? new c(this.f46043o, b.p.Widget_TPDesign_BottomSheetBuilder_DialogStyle) : new c(this.f46043o, this.f46032d);
            int i10 = this.f46032d;
            if (i10 != 0) {
                typedArray = this.f46043o.obtainStyledAttributes(i10, new int[]{b.c.bottomSheetBuilderBackgroundColor, b.c.bottomSheetBuilderItemTextColor, b.c.bottomSheetBuilderTitleTextColor});
                str = "mContext.obtainStyledAtt…etBuilderTitleTextColor))";
            } else {
                typedArray = this.f46043o.getTheme().obtainStyledAttributes(new int[]{b.c.bottomSheetBuilderBackgroundColor, b.c.bottomSheetBuilderItemTextColor, b.c.bottomSheetBuilderTitleTextColor});
                str = "mContext.theme.obtainSty…etBuilderTitleTextColor))";
            }
            f0.o(typedArray, str);
            A(typedArray);
            View f10 = this.f46040l.f(this.f46035g, this.f46029a, this.f46033e, this.f46030b, this.f46034f, this.f46031c, this.f46037i, cVar);
            f10.findViewById(b.h.fakeShadow).setVisibility(8);
            cVar.N(this.f46042n);
            cVar.E(this.f46036h);
            cVar.R(this.f46044p);
            if (this.f46043o.getResources().getBoolean(b.d.tpds_bottomsheet_tablet_landscape)) {
                cVar.setContentView(f10, new FrameLayout.LayoutParams(this.f46043o.getResources().getDimensionPixelSize(b.f.tpds_bottomsheet_width), -2));
            } else {
                cVar.setContentView(f10);
            }
            return cVar;
        }
        throw new IllegalStateException("You need to provide at least one Menu or an item with addItem".toString());
    }

    @NotNull
    public final View i() {
        if (!(this.f46039k != null || !this.f46040l.h().isEmpty())) {
            throw new IllegalStateException("You need to provide at least one Menu or an item with addItem".toString());
        } else if (this.f46041m != null) {
            View f10 = this.f46040l.f(this.f46035g, this.f46029a, this.f46033e, this.f46030b, this.f46034f, this.f46031c, this.f46037i, this.f46044p);
            ViewCompat.N1(f10, (float) this.f46043o.getResources().getDimensionPixelSize(b.f.tpds_bottomsheet_elevation));
            f10.findViewById(b.h.fakeShadow).setVisibility(8);
            CoordinatorLayout.e eVar = new CoordinatorLayout.e(-1, -2);
            eVar.f8051c = 1;
            eVar.q(new BottomSheetBehavior());
            if (this.f46043o.getResources().getBoolean(b.d.tpds_bottomsheet_tablet_landscape)) {
                eVar.width = this.f46043o.getResources().getDimensionPixelSize(b.f.tpds_bottomsheet_width);
            }
            CoordinatorLayout coordinatorLayout = this.f46041m;
            f0.m(coordinatorLayout);
            coordinatorLayout.addView(f10, eVar);
            CoordinatorLayout coordinatorLayout2 = this.f46041m;
            f0.m(coordinatorLayout2);
            coordinatorLayout2.postInvalidate();
            return f10;
        } else {
            throw new IllegalStateException("You need to provide a coordinatorLayoutso the view can be placed on it".toString());
        }
    }

    @NotNull
    public final a j(boolean z10) {
        this.f46036h = z10;
        return this;
    }

    @NotNull
    public final a k(@Nullable AppBarLayout appBarLayout) {
        this.f46042n = appBarLayout;
        return this;
    }

    @NotNull
    public final a l(@DrawableRes int i10) {
        this.f46029a = i10;
        return this;
    }

    @NotNull
    public final a m(@ColorInt int i10) {
        this.f46033e = i10;
        return this;
    }

    @NotNull
    public final a n(@ColorRes int i10) {
        this.f46033e = h.e(this.f46043o.getResources(), i10, this.f46043o.getTheme());
        return this;
    }

    @NotNull
    public final a o(@DrawableRes int i10) {
        this.f46030b = i10;
        return this;
    }

    @NotNull
    public final a p(int i10) {
        this.f46037i = i10;
        return this;
    }

    @NotNull
    public final a q(@ColorRes int i10) {
        this.f46037i = ContextCompat.getColor(this.f46043o, i10);
        return this;
    }

    @NotNull
    public final a r(@DrawableRes int i10) {
        this.f46031c = i10;
        return this;
    }

    @NotNull
    public final a s(@Nullable g gVar) {
        this.f46044p = gVar;
        return this;
    }

    @NotNull
    public final a t(@ColorInt int i10) {
        this.f46034f = i10;
        return this;
    }

    @NotNull
    public final a u(@ColorRes int i10) {
        this.f46034f = h.e(this.f46043o.getResources(), i10, this.f46043o.getTheme());
        return this;
    }

    @NotNull
    public final a v(@MenuRes int i10) {
        Context context = this.f46043o;
        CoordinatorLayout coordinatorLayout = this.f46041m;
        f0.m(coordinatorLayout);
        q0 q0Var = new q0(context, coordinatorLayout);
        this.f46039k = q0Var.d();
        q0Var.e().inflate(i10, this.f46039k);
        return w(this.f46039k);
    }

    @NotNull
    public final a w(@Nullable Menu menu) {
        this.f46039k = menu;
        this.f46040l.i(menu);
        return this;
    }

    @NotNull
    public final a x(int i10) {
        boolean z10 = true;
        if (!(i10 == 0 || i10 == 1)) {
            z10 = false;
        }
        if (z10) {
            this.f46038j = i10;
            this.f46040l.j(i10);
            return this;
        }
        throw new IllegalArgumentException("Mode must be one of BottomSheetBuilder.MODE_LISTor BottomSheetBuilder.MODE_GRID".toString());
    }

    @NotNull
    public final a y(@ColorInt int i10) {
        this.f46035g = i10;
        return this;
    }

    @NotNull
    public final a z(@ColorRes int i10) {
        this.f46035g = h.e(this.f46043o.getResources(), i10, this.f46043o.getTheme());
        return this;
    }
}
