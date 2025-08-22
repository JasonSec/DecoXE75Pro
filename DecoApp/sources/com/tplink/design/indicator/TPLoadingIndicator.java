package com.tplink.design.indicator;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import e.a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;
import pb.b;
import yb.b;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010&\u001a\u00020$\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010B\u0012\b\b\u0002\u0010D\u001a\u00020\f\u0012\b\b\u0002\u0010E\u001a\u00020\f¢\u0006\u0004\bF\u0010GJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0014J\b\u0010\u000b\u001a\u00020\u0004H\u0014J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\u000f\u001a\u00020\fJ\u0010\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0011J\u0012\u0010\u0013\u001a\u00020\u00042\b\b\u0001\u0010\u0012\u001a\u00020\fH\u0016J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0018\u001a\u00020\u00042\b\b\u0001\u0010\u0017\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0019J\u0010\u0010\u001b\u001a\u00020\u00042\b\b\u0001\u0010\u001a\u001a\u00020\fJ\u0010\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\fJ\u0010\u0010!\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0014H\u0016J\u0010\u0010#\u001a\u00020\u00042\b\b\u0001\u0010\"\u001a\u00020\fR\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u001f\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u0010\tR\u0018\u00106\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R$\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u001c07j\b\u0012\u0004\u0012\u00020\u001c`88\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010A\u001a\u00020<8BX\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006H"}, d2 = {"Lcom/tplink/design/indicator/TPLoadingIndicator;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "visible", "Lkotlin/d1;", "setLoadingIconVisibility", "G", "F", "H", "I", "onAttachedToWindow", "onDetachedFromWindow", "", "visibility", "setVisibility", "icon", "setLoadingIcon", "Landroid/graphics/drawable/Drawable;", "color", "setLoadingIconTint", "Landroid/content/res/ColorStateList;", "colorStateList", "setLoadingLabelVisibility", "text", "setLoadingLabel", "", "description", "setLoadingDescription", "", "filePath", "setPagFilePath", "loadingMode", "setLoadingMode", "setLoadingLabelColor", "appearance", "setLoadingLabelAppearance", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Landroid/widget/ImageView;", "J", "Landroid/widget/ImageView;", "loadingIcon", "Landroid/widget/TextView;", "K", "Landroid/widget/TextView;", "loadingLabel", "Lorg/libpag/PAGView;", "L", "Lorg/libpag/PAGView;", "loadingPag", "M", "P", "Ljava/lang/String;", "pagFilePath", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Q", "Ljava/util/ArrayList;", "randomList", "Landroid/view/animation/Animation;", "S", "Lkotlin/p;", "getLoadingAnimation", "()Landroid/view/animation/Animation;", "loadingAnimation", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPLoadingIndicator extends ConstraintLayout {
    @NotNull
    private Context I;
    @NotNull
    private ImageView J;
    @NotNull
    private TextView K;
    @NotNull
    private PAGView L;
    private int M;
    @Nullable
    private String P;
    @NotNull
    private final ArrayList<String> Q;
    @NotNull
    private final p S;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPLoadingIndicator(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPLoadingIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPLoadingIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPLoadingIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(b.a(context, attributeSet, i10, i11), attributeSet, i10, i11);
        f0.p(context, "context");
        this.I = context;
        this.Q = new ArrayList<>();
        this.S = r.a(TPLoadingIndicator$loadingAnimation$2.f46303a);
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.I = context2;
        View inflate = View.inflate(context2, b.k.tpds_layout_loading_indicator, this);
        View findViewById = inflate.findViewById(b.h.icon);
        f0.o(findViewById, "rootView.findViewById(R.id.icon)");
        this.J = (ImageView) findViewById;
        View findViewById2 = inflate.findViewById(b.h.label);
        f0.o(findViewById2, "rootView.findViewById(R.id.label)");
        this.K = (TextView) findViewById2;
        View findViewById3 = inflate.findViewById(b.h.loading_pag);
        f0.o(findViewById3, "rootView.findViewById(R.id.loading_pag)");
        this.L = (PAGView) findViewById3;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPLoadingIndicator, i10, i11);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…    defStyleRes\n        )");
        boolean z10 = false;
        int resourceId = obtainStyledAttributes.getResourceId(b.q.TPLoadingIndicator_loadingIcon, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(b.q.TPLoadingIndicator_loadingIconTint, 0);
        int resourceId3 = obtainStyledAttributes.getResourceId(b.q.TPLoadingIndicator_android_textAppearance, 0);
        int resourceId4 = obtainStyledAttributes.getResourceId(b.q.TPLoadingIndicator_android_textColor, 0);
        int resourceId5 = obtainStyledAttributes.getResourceId(b.q.TPLoadingIndicator_android_text, 0);
        int i12 = obtainStyledAttributes.getInt(b.q.TPLoadingIndicator_loadingMode, 0);
        String string = obtainStyledAttributes.getString(b.q.TPLoadingIndicator_loadingPagFile);
        CharSequence text = obtainStyledAttributes.getText(b.q.TPLoadingIndicator_loadingDescription);
        obtainStyledAttributes.recycle();
        if (resourceId != 0) {
            setLoadingIcon(resourceId);
        }
        if (resourceId2 != 0) {
            setLoadingIconTint(resourceId2);
        }
        if (resourceId3 != 0) {
            setLoadingLabelAppearance(resourceId3);
        }
        if (resourceId4 != 0) {
            ColorStateList a10 = a.a(getContext(), resourceId4);
            f0.o(a10, "getColorStateList(getCon…xt(), loadingTextColorId)");
            setLoadingLabelColor(a10);
        }
        if (resourceId5 != 0) {
            setLoadingLabel(resourceId5);
        }
        if (text != null) {
            setLoadingDescription(text);
        }
        CharSequence text2 = this.K.getText();
        f0.o(text2, "loadingLabel.text");
        setLoadingLabelVisibility(text2.length() > 0 ? true : z10);
        this.M = i12;
        this.P = string;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPLoadingIndicator(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.loadingIndicatorStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_LoadingIndicator : i11);
    }

    private final void F() {
        boolean z10 = true;
        setLoadingIconVisibility(true);
        CharSequence text = this.K.getText();
        f0.o(text, "loadingLabel.text");
        if (text.length() <= 0) {
            z10 = false;
        }
        setLoadingLabelVisibility(z10);
        this.J.startAnimation(getLoadingAnimation());
    }

    private final void G() {
        setLoadingIconVisibility(false);
        setLoadingLabelVisibility(false);
        ArrayList<String> arrayList = this.Q;
        String str = this.P;
        if (str != null) {
            arrayList.clear();
            this.Q.addAll(StringsKt__StringsKt.T4(str, new String[]{AppInfo.f17638o}, false, 0, 6, (Object) null));
        }
        if (!this.Q.isEmpty()) {
            String str2 = this.Q.get((int) (Math.random() * ((double) this.Q.size())));
            f0.o(str2, "randomList[randomPosition]");
            String str3 = str2;
            if (!f0.g(str3, "")) {
                xb.a.f52693a.b(str3, this.L, this.I);
            }
        }
    }

    private final void H() {
        if (this.M == 1) {
            G();
        } else {
            F();
        }
    }

    private final void I() {
        this.J.clearAnimation();
        getLoadingAnimation().reset();
        xb.a.f52693a.a(this.L);
    }

    private final Animation getLoadingAnimation() {
        return (Animation) this.S.getValue();
    }

    private final void setLoadingIconVisibility(boolean z10) {
        if (z10) {
            this.J.setVisibility(0);
            this.L.setVisibility(8);
            return;
        }
        this.J.setVisibility(8);
        this.L.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        H();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        I();
        super.onDetachedFromWindow();
    }

    public final void setLoadingDescription(@StringRes int i10) {
        setContentDescription(this.I.getString(i10));
    }

    public final void setLoadingDescription(@Nullable CharSequence charSequence) {
        setContentDescription(charSequence);
    }

    public final void setLoadingIcon(@DrawableRes int i10) {
        this.J.setImageResource(i10);
    }

    public final void setLoadingIcon(@Nullable Drawable drawable) {
        this.J.setImageDrawable(drawable);
    }

    public void setLoadingIconTint(@ColorRes int i10) {
        this.J.setImageTintList(a.a(this.I, i10));
    }

    public void setLoadingIconTint(@Nullable ColorStateList colorStateList) {
        this.J.setImageTintList(colorStateList);
    }

    public final void setLoadingLabel(@StringRes int i10) {
        this.K.setText(i10);
        CharSequence text = this.K.getText();
        f0.o(text, "loadingLabel.text");
        boolean z10 = true;
        setLoadingLabelVisibility(text.length() > 0);
        CharSequence contentDescription = getContentDescription();
        if (!(contentDescription == null || contentDescription.length() == 0)) {
            z10 = false;
        }
        if (z10) {
            setLoadingDescription(i10);
        }
    }

    public final void setLoadingLabel(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        this.K.setText(charSequence);
        CharSequence text = this.K.getText();
        f0.o(text, "loadingLabel.text");
        boolean z10 = true;
        setLoadingLabelVisibility(text.length() > 0);
        CharSequence contentDescription = getContentDescription();
        if (!(contentDescription == null || contentDescription.length() == 0)) {
            z10 = false;
        }
        if (z10) {
            setLoadingDescription(charSequence);
        }
    }

    public final void setLoadingLabelAppearance(@StyleRes int i10) {
        TextViewCompat.E(this.K, i10);
    }

    public void setLoadingLabelColor(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "color");
        this.K.setTextColor(colorStateList);
    }

    public final void setLoadingLabelVisibility(boolean z10) {
        this.K.setVisibility(z10 ? 0 : 8);
    }

    public final void setLoadingMode(int i10) {
        this.M = i10;
        if (i10 == 1) {
            G();
        } else {
            F();
        }
    }

    public final void setPagFilePath(@Nullable String str) {
        this.P = str;
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 == 0) {
            H();
        } else {
            I();
        }
    }
}
