package com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import com.google.android.material.shape.s;
import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.d;
import gk.xk;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\"\u001a\u00020\u0014\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010%\u001a\u00020\b\u0012\b\b\u0002\u0010&\u001a\u00020\b¢\u0006\u0004\b'\u0010(J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006)"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OcrScanLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/res/Configuration;", "newConfig", "Lkotlin/d1;", "H", "Lcom/google/android/material/shape/MaterialShapeDrawable;", "F", "", "resId", "setTorchViewImage", "Landroid/view/View$OnClickListener;", "onClickListener", "setTorchClickListener", "Landroid/graphics/Rect;", "getScanRect", "onConfigurationChanged", "", "tips", "G", "Landroid/content/Context;", "I", "Landroid/content/Context;", "mContext", "Lgk/xk;", "J", "Lgk/xk;", "mBinding", "Landroid/widget/PopupWindow;", "K", "Landroid/widget/PopupWindow;", "popupWindow", "L", "Ljava/lang/String;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class OcrScanLayout extends ConstraintLayout {
    @NotNull
    private final Context I;
    @NotNull
    private final xk J;
    @Nullable
    private PopupWindow K;
    @Nullable
    private String L;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OcrScanLayout(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OcrScanLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OcrScanLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OcrScanLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        this.I = context;
        xk a10 = xk.a(LayoutInflater.from(context).inflate(R.layout.layout_ocr_scan, this));
        f0.o(a10, "bind(\n        LayoutInfl…out_ocr_scan, this)\n    )");
        this.J = a10;
        a10.f86460d.e(attributeSet);
        a10.f86460d.setViewFinderHint(R.string.ocr_scan_tip);
        ShapeableImageView shapeableImageView = a10.f86461e;
        String string = context.getString(R.string.talkback_flashlight);
        f0.o(string, "context.getString(R.string.talkback_flashlight)");
        String string2 = context.getString(R.string.common_off);
        f0.o(string2, "context.getString(R.string.common_off)");
        shapeableImageView.setContentDescription(g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null));
        Configuration configuration = getResources().getConfiguration();
        f0.o(configuration, "resources.configuration");
        H(configuration);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OcrScanLayout(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    private final MaterialShapeDrawable F() {
        n m10 = n.a().o(getResources().getDimension(R.dimen.tpds_all_dp_10)).t(new s(getResources().getDimension(R.dimen.tpds_all_dp_10), false)).m();
        f0.o(m10, "builder()\n              …\n                .build()");
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(m10);
        materialShapeDrawable.r0(Paint.Style.FILL);
        materialShapeDrawable.setTint(ContextCompat.getColor(this.I, R.color.smart_guide_popup_view_background_color));
        return materialShapeDrawable;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void H(android.content.res.Configuration r5) {
        /*
            r4 = this;
            android.content.Context r0 = r4.I
            boolean r0 = com.tplink.tpm5.util.extensions.ExtensionsKt.O(r0)
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            int r5 = r5.orientation
            r0 = 1
            java.lang.String r1 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            r2 = 3
            r3 = 2
            if (r5 != r0) goto L_0x0075
            android.content.Context r5 = r4.I
            int r5 = com.tplink.libtputility.platform.a.g(r5)
            int r5 = r5 * r3
            int r5 = r5 / r2
            float r5 = (float) r5
            float r0 = (float) r3
            float r0 = r0 * r5
            float r2 = (float) r2
            float r0 = r0 / r2
            gk.xk r2 = r4.J
            com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrScanView r2 = r2.f86460d
            r2.setInnerSize(r0, r5)
            gk.xk r5 = r4.J
            com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrScanView r5 = r5.f86460d
            android.content.Context r2 = r4.I
            r3 = 1128005632(0x433c0000, float:188.0)
            int r2 = com.tplink.libtputility.platform.a.b(r2, r3)
            float r2 = (float) r2
            r5.setInnerMarginTop(r2)
            gk.xk r5 = r4.J
            android.widget.TextView r5 = r5.f86459c
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            kotlin.jvm.internal.f0.n(r5, r1)
            androidx.constraintlayout.widget.ConstraintLayout$b r5 = (androidx.constraintlayout.widget.ConstraintLayout.b) r5
            android.content.Context r2 = r4.I
            r3 = 1129316352(0x43500000, float:208.0)
            int r2 = com.tplink.libtputility.platform.a.b(r2, r3)
            int r0 = (int) r0
            int r2 = r2 + r0
            r5.topMargin = r2
            gk.xk r0 = r4.J
            android.widget.TextView r0 = r0.f86459c
            r0.setLayoutParams(r5)
            gk.xk r5 = r4.J
            android.widget.Space r5 = r5.f86458b
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            kotlin.jvm.internal.f0.n(r5, r1)
            androidx.constraintlayout.widget.ConstraintLayout$b r5 = (androidx.constraintlayout.widget.ConstraintLayout.b) r5
            android.content.Context r0 = r4.I
            r1 = 1127350272(0x43320000, float:178.0)
        L_0x0067:
            int r0 = com.tplink.libtputility.platform.a.b(r0, r1)
            r5.topMargin = r0
            gk.xk r0 = r4.J
            android.widget.Space r0 = r0.f86458b
            r0.setLayoutParams(r5)
            goto L_0x00cd
        L_0x0075:
            if (r5 != r3) goto L_0x00cd
            android.content.Context r5 = r4.I
            int r5 = com.tplink.libtputility.platform.a.f(r5)
            int r5 = r5 * r3
            int r5 = r5 / r2
            float r5 = (float) r5
            float r0 = (float) r3
            float r0 = r0 * r5
            float r2 = (float) r2
            float r0 = r0 / r2
            gk.xk r2 = r4.J
            com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrScanView r2 = r2.f86460d
            r2.setInnerSize(r0, r5)
            gk.xk r5 = r4.J
            com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrScanView r5 = r5.f86460d
            android.content.Context r2 = r4.I
            r3 = 1124728832(0x430a0000, float:138.0)
            int r2 = com.tplink.libtputility.platform.a.b(r2, r3)
            float r2 = (float) r2
            r5.setInnerMarginTop(r2)
            gk.xk r5 = r4.J
            android.widget.TextView r5 = r5.f86459c
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            kotlin.jvm.internal.f0.n(r5, r1)
            androidx.constraintlayout.widget.ConstraintLayout$b r5 = (androidx.constraintlayout.widget.ConstraintLayout.b) r5
            android.content.Context r2 = r4.I
            r3 = 1126039552(0x431e0000, float:158.0)
            int r2 = com.tplink.libtputility.platform.a.b(r2, r3)
            int r0 = (int) r0
            int r2 = r2 + r0
            r5.topMargin = r2
            gk.xk r0 = r4.J
            android.widget.TextView r0 = r0.f86459c
            r0.setLayoutParams(r5)
            gk.xk r5 = r4.J
            android.widget.Space r5 = r5.f86458b
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            kotlin.jvm.internal.f0.n(r5, r1)
            androidx.constraintlayout.widget.ConstraintLayout$b r5 = (androidx.constraintlayout.widget.ConstraintLayout.b) r5
            android.content.Context r0 = r4.I
            r1 = 1124073472(0x43000000, float:128.0)
            goto L_0x0067
        L_0x00cd:
            android.widget.PopupWindow r5 = r4.K
            if (r5 == 0) goto L_0x00de
            r5.dismiss()
            r5 = 0
            r4.K = r5
            java.lang.String r5 = r4.L
            if (r5 == 0) goto L_0x00de
            r4.G(r5)
        L_0x00de:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrScanLayout.H(android.content.res.Configuration):void");
    }

    public final void G(@NotNull String str) {
        f0.p(str, AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_TIPS);
        this.L = str;
        Space space = this.J.f86458b;
        f0.o(space, "mBinding.anchorView");
        View inflate = LayoutInflater.from(this.I).inflate(R.layout.layout_onboarding_ocr_tips, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.description_tv);
        textView.setBackground(F());
        textView.setText(str);
        if (this.K == null) {
            inflate.measure(0, 0);
            this.K = new PopupWindow(inflate, inflate.getMeasuredWidth(), inflate.getMeasuredHeight(), true);
        }
        PopupWindow popupWindow = this.K;
        if (popupWindow != null) {
            popupWindow.setFocusable(false);
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
            popupWindow.setOutsideTouchable(false);
            popupWindow.setTouchable(false);
            popupWindow.setAnimationStyle(d.s.Widget_Mesh_PopupAnimate);
            popupWindow.showAsDropDown(space, a.o(this.I) ? (-(space.getWidth() / 2)) + (popupWindow.getWidth() / 2) : (space.getWidth() / 2) - (popupWindow.getWidth() / 2), (-popupWindow.getHeight()) - space.getHeight());
        }
    }

    @NotNull
    public final Rect getScanRect() {
        return this.J.f86460d.getScanRect();
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(@NotNull Configuration configuration) {
        f0.p(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        H(configuration);
    }

    public final void setTorchClickListener(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, "onClickListener");
        this.J.f86461e.setOnClickListener(onClickListener);
    }

    public final void setTorchViewImage(@DrawableRes int i10) {
        ShapeableImageView shapeableImageView;
        String str;
        this.J.f86461e.setImageResource(i10);
        Context context = this.J.f86461e.getContext();
        if (i10 == R.drawable.mp_iot_svg_torch_on) {
            shapeableImageView = this.J.f86461e;
            String string = context.getString(R.string.talkback_flashlight);
            f0.o(string, "context.getString(R.string.talkback_flashlight)");
            String string2 = context.getString(R.string.common_on);
            f0.o(string2, "context.getString(R.string.common_on)");
            str = g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
        } else {
            shapeableImageView = this.J.f86461e;
            String string3 = context.getString(R.string.talkback_flashlight);
            f0.o(string3, "context.getString(R.string.talkback_flashlight)");
            String string4 = context.getString(R.string.common_off);
            f0.o(string4, "context.getString(R.string.common_off)");
            str = g.u(new String[]{string3, string4}, (Boolean) null, 2, (Object) null);
        }
        shapeableImageView.setContentDescription(str);
    }
}
