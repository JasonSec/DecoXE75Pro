package com.tplink.tpm5.component.dashboard.view.tip;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.common.utils.h;
import com.tplink.tpm5.R;
import gk.sj;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\u001bB-\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0014\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/tplink/tpm5/component/dashboard/view/tip/SecurityGuideTipView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "", "I", "Lkotlin/d1;", "J", "Lkotlin/Function0;", "", "action", "L", "Landroid/view/View;", "Landroid/view/View;", "tabView", "Landroid/view/LayoutInflater;", "Landroid/view/LayoutInflater;", "layoutInflater", "Lgk/sj;", "K", "Lgk/sj;", "viewBinding", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/view/View;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class SecurityGuideTipView extends ConstraintLayout {
    @NotNull
    public static final a L = new a((u) null);
    public static final float M = 16.0f;
    private static c P;
    @NotNull
    private final View I;
    @NotNull
    private final LayoutInflater J;
    /* access modifiers changed from: private */
    @NotNull
    public final sj K;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/dashboard/view/tip/SecurityGuideTipView$a;", "", "", "TIP_MARGIN_START", "F", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SecurityGuideTipView(@NotNull View view, @NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(view, "tabView");
        f0.p(context, "context");
        this.I = view;
        LayoutInflater from = LayoutInflater.from(context);
        f0.o(from, "from(context)");
        this.J = from;
        sj d10 = sj.d(from, this, true);
        f0.o(d10, "inflate(layoutInflater, this, true)");
        this.K = d10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SecurityGuideTipView(View view, Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(view, context, (i11 & 4) != 0 ? null : attributeSet, (i11 & 8) != 0 ? 0 : i10);
    }

    private final int I(Context context) {
        Point point = new Point();
        Object systemService = context.getSystemService("window");
        f0.n(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
        return point.x;
    }

    /* access modifiers changed from: private */
    public static final void K(SecurityGuideTipView securityGuideTipView, View view) {
        if (P == null) {
            P = new c();
        }
        if (!P.b(d.b("com/tplink/tpm5/component/dashboard/view/tip/SecurityGuideTipView", "init$lambda$1", new Object[]{view}))) {
            f0.p(securityGuideTipView, "this$0");
            ViewParent parent = securityGuideTipView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                securityGuideTipView.setVisibility(8);
                viewGroup.removeView(securityGuideTipView);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void M(gm.a aVar, View view) {
        if (P == null) {
            P = new c();
        }
        if (!P.b(d.b("com/tplink/tpm5/component/dashboard/view/tip/SecurityGuideTipView", "initAccessibility$lambda$2", new Object[]{view}))) {
            f0.p(aVar, "$action");
            aVar.invoke();
        }
    }

    public final void J() {
        int[] iArr = new int[2];
        this.I.getLocationOnScreen(iArr);
        int i10 = iArr[1];
        ViewGroup.LayoutParams layoutParams = this.K.f85305e.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        bVar.height = i10;
        this.K.f85305e.setLayoutParams(bVar);
        int width = iArr[0] + (this.I.getWidth() / 2);
        this.K.f85302b.measure(0, 0);
        int measuredWidth = this.K.f85302b.getMeasuredWidth();
        int i11 = width - (measuredWidth / 2);
        int b10 = com.tplink.libtputility.platform.a.b(getContext(), 16.0f);
        Context context = getContext();
        f0.o(context, "context");
        int I2 = (I(context) - b10) - measuredWidth;
        if (i11 < b10) {
            i11 = b10;
        }
        if (i11 <= I2) {
            I2 = i11;
        }
        ViewGroup.LayoutParams layoutParams2 = this.K.f85302b.getLayoutParams();
        f0.n(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
        bVar2.setMarginStart(I2);
        this.K.f85302b.setLayoutParams(bVar2);
        ViewGroup.LayoutParams layoutParams3 = this.K.f85303c.getLayoutParams();
        f0.n(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams3;
        bVar3.setMarginStart((int) (((float) width) - (getContext().getResources().getDimension(R.dimen.tpds_all_dp_16) / ((float) 2))));
        this.K.f85303c.setLayoutParams(bVar3);
        this.K.f85305e.setOnClickListener(new a(this));
    }

    public final void L(@NotNull gm.a<Boolean> aVar) {
        f0.p(aVar, h.f54092e);
        LinearLayout linearLayout = this.K.f85302b;
        f0.o(linearLayout, "viewBinding.clPopupTips");
        g.g(linearLayout).g().r(new SecurityGuideTipView$initAccessibility$1(this));
        this.K.f85302b.setOnClickListener(new b(aVar));
    }
}
