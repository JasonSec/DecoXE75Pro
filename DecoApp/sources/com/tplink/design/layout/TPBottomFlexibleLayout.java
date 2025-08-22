package com.tplink.design.layout;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.widget.LinearLayout;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 \u001f2\u00020\u0001:\u0002\u0011 B'\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\tR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0016\u0010\u000f\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R*\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t8F@FX\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006!"}, d2 = {"Lcom/tplink/design/layout/TPBottomFlexibleLayout;", "Landroid/widget/LinearLayout;", "Landroid/util/AttributeSet;", "attrs", "Lkotlin/d1;", "d", "e", "Landroid/content/Context;", "context", "", "b", "c", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "heightMode", "setHeightMode", "a", "Landroid/content/Context;", "I", "contentViewId", "bottomViewId", "value", "getTargetHeight", "()I", "setTargetHeight", "(I)V", "targetHeight", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "f", "HeightMode", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TPBottomFlexibleLayout extends LinearLayout {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f46366f = new a((u) null);

    /* renamed from: g  reason: collision with root package name */
    private static final int f46367g = 4;

    /* renamed from: h  reason: collision with root package name */
    public static final int f46368h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static final int f46369i = 1;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final String f46370j = "status_bar_height";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final String f46371k = "dimen";
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final String f46372l = "android";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Context f46373a;

    /* renamed from: b  reason: collision with root package name */
    private int f46374b;

    /* renamed from: c  reason: collision with root package name */
    private int f46375c;

    /* renamed from: d  reason: collision with root package name */
    private int f46376d;

    /* renamed from: e  reason: collision with root package name */
    private int f46377e;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/tplink/design/layout/TPBottomFlexibleLayout$HeightMode;", "", "libtpdesign_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @Retention(AnnotationRetention.SOURCE)
    @java.lang.annotation.Retention(RetentionPolicy.SOURCE)
    public @interface HeightMode {
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/tplink/design/layout/TPBottomFlexibleLayout$a;", "", "", "DEF_PACKAGE_ANDROID", "Ljava/lang/String;", "DEF_TYPE_DIMEN", "", "HEIGHT_MODE_LAYOUT", "I", "HEIGHT_MODE_SCREEN", "PROPORTION_OF_BOTTOM_VIEW_HEIGHT", "STATUS_BAR_HEIGHT", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPBottomFlexibleLayout(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPBottomFlexibleLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPBottomFlexibleLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f46373a = context;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.f46373a = context2;
        d(attributeSet);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPBottomFlexibleLayout(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final int b(Context context) {
        if (Build.VERSION.SDK_INT > 30) {
            Object systemService = context.getSystemService("window");
            f0.n(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            return ((WindowManager) systemService).getCurrentWindowMetrics().getBounds().height();
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        f0.o(displayMetrics, "context.resources.displayMetrics");
        return displayMetrics.heightPixels;
    }

    private final int c(Context context) {
        int identifier = context.getResources().getIdentifier(f46370j, f46371k, "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private final void d(AttributeSet attributeSet) {
        setOrientation(1);
        LayoutInflater.from(this.f46373a).inflate(b.k.tpds_layout_bottom_flexible, this, true);
        TypedArray obtainStyledAttributes = this.f46373a.getTheme().obtainStyledAttributes(attributeSet, b.q.TPBottomFlexibleLayout, 0, 0);
        this.f46374b = obtainStyledAttributes.getResourceId(b.q.TPBottomFlexibleLayout_contentViewId, 0);
        this.f46375c = obtainStyledAttributes.getResourceId(b.q.TPBottomFlexibleLayout_bottomViewId, 0);
        obtainStyledAttributes.recycle();
        if (this.f46374b == 0 || this.f46375c == 0) {
            throw new IllegalArgumentException("No contentViewId or bottomViewId in TPBottomFlexibleLayout!");
        }
        e();
    }

    private final void e() {
        post(new a(this));
    }

    /* JADX WARNING: type inference failed for: r4v3, types: [android.view.ViewParent] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void f(com.tplink.design.layout.TPBottomFlexibleLayout r7) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r7, r0)
            int r0 = pb.b.h.layout_scroll
            android.view.View r0 = r7.findViewById(r0)
            java.lang.String r1 = "findViewById(R.id.layout_scroll)"
            kotlin.jvm.internal.f0.o(r0, r1)
            androidx.core.widget.NestedScrollView r0 = (androidx.core.widget.NestedScrollView) r0
            int r1 = pb.b.h.layout_content
            android.view.View r1 = r7.findViewById(r1)
            java.lang.String r2 = "findViewById(R.id.layout_content)"
            kotlin.jvm.internal.f0.o(r1, r2)
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            int r2 = r7.f46374b
            android.view.View r2 = r7.findViewById(r2)
            if (r2 != 0) goto L_0x0028
            return
        L_0x0028:
            int r3 = r7.f46375c
            android.view.View r3 = r7.findViewById(r3)
            if (r3 != 0) goto L_0x0031
            return
        L_0x0031:
            r4 = 8
            r3.setVisibility(r4)
            r1.removeAllViews()
            android.view.ViewParent r4 = r2.getParent()
            boolean r5 = r4 instanceof android.view.ViewGroup
            r6 = 0
            if (r5 == 0) goto L_0x0045
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            goto L_0x0046
        L_0x0045:
            r4 = r6
        L_0x0046:
            if (r4 == 0) goto L_0x004b
            r4.removeView(r2)
        L_0x004b:
            android.view.ViewParent r4 = r3.getParent()
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x0056
            r6 = r4
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
        L_0x0056:
            if (r6 == 0) goto L_0x005b
            r6.removeView(r3)
        L_0x005b:
            r1.addView(r2)
            int r2 = r3.getMeasuredHeight()
            int r4 = r7.getTargetHeight()
            r5 = 0
            r6 = -1
            if (r2 < r4) goto L_0x0073
            r1.addView(r3)
            android.widget.LinearLayout$LayoutParams r7 = new android.widget.LinearLayout$LayoutParams
            r7.<init>(r6, r6)
            goto L_0x007f
        L_0x0073:
            r7.addView(r3)
            android.widget.LinearLayout$LayoutParams r7 = new android.widget.LinearLayout$LayoutParams
            r7.<init>(r6, r5)
            r1 = 1065353216(0x3f800000, float:1.0)
            r7.weight = r1
        L_0x007f:
            r0.setLayoutParams(r7)
            r3.setVisibility(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.layout.TPBottomFlexibleLayout.f(com.tplink.design.layout.TPBottomFlexibleLayout):void");
    }

    public final int getTargetHeight() {
        int i10;
        int i11 = this.f46376d;
        if (i11 == 0) {
            i10 = getMeasuredHeight();
        } else if (i11 != 1) {
            return this.f46377e;
        } else {
            i10 = b(this.f46373a) - c(this.f46373a);
        }
        return i10 / 4;
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(@Nullable Configuration configuration) {
        super.onConfigurationChanged(configuration);
        e();
    }

    public final void setHeightMode(int i10) {
        this.f46376d = i10;
    }

    public final void setTargetHeight(int i10) {
        this.f46377e = i10;
    }
}
