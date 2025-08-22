package com.tplink.libtpinappmessaging.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.RequiresApi;
import d3.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yc.b;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eB\u001b\b\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001d\u0010!B#\b\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010#B+\b\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010\"\u001a\u00020\u0007\u0012\u0006\u0010$\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010%J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0014J\b\u0010\u0006\u001a\u00020\u0002H\u0014J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\fJ\u0012\u0010\u000e\u001a\u00020\u00022\b\b\u0001\u0010\r\u001a\u00020\u0007H\u0007J\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/LoadingIndicator;", "Landroid/widget/FrameLayout;", "Lkotlin/d1;", "c", "d", "onAttachedToWindow", "onDetachedFromWindow", "", "visibility", "setVisibility", "icon", "setLoadingIcon", "Landroid/graphics/drawable/Drawable;", "color", "setLoadingIconTint", "Landroid/content/res/ColorStateList;", "colorStateList", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "loadingIcon", "Landroid/view/animation/Animation;", "b", "Lkotlin/p;", "getLoadingAnimation", "()Landroid/view/animation/Animation;", "loadingAnimation", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class LoadingIndicator extends FrameLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private ImageView f55726a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f55727b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public Map<Integer, View> f55728c;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @RequiresApi(21)
    public LoadingIndicator(@NotNull Context context) {
        this(context, (AttributeSet) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @RequiresApi(21)
    public LoadingIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, b.c.loadingIndicatorStyle);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @RequiresApi(21)
    public LoadingIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, b.o.Widget_TPDesign_LoadingIndicator);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @RequiresApi(21)
    public LoadingIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(a.c(context, attributeSet, i10, i11), attributeSet, i10, i11);
        f0.p(context, "context");
        this.f55728c = new LinkedHashMap();
        this.f55727b = r.a(LoadingIndicator$loadingAnimation$2.f55729a);
        View findViewById = View.inflate(context, b.k.layout_loading_indicator, this).findViewById(b.h.icon);
        f0.o(findViewById, "rootView.findViewById(R.id.icon)");
        this.f55726a = (ImageView) findViewById;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.p.LoadingIndicator, i10, i11);
        int resourceId = obtainStyledAttributes.getResourceId(b.p.LoadingIndicator_loadingIcon, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(b.p.LoadingIndicator_loadingIconTint, 0);
        obtainStyledAttributes.recycle();
        if (resourceId != 0) {
            setLoadingIcon(resourceId);
        }
        if (resourceId2 != 0) {
            setLoadingIconTint(resourceId2);
        }
    }

    private final void c() {
        this.f55726a.startAnimation(getLoadingAnimation());
    }

    private final void d() {
        this.f55726a.clearAnimation();
        getLoadingAnimation().reset();
    }

    private final Animation getLoadingAnimation() {
        return (Animation) this.f55727b.getValue();
    }

    public void a() {
        this.f55728c.clear();
    }

    @Nullable
    public View b(int i10) {
        Map<Integer, View> map = this.f55728c;
        View view = map.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i10);
        if (findViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i10), findViewById);
        return findViewById;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        d();
        super.onDetachedFromWindow();
    }

    public final void setLoadingIcon(@DrawableRes int i10) {
        this.f55726a.setImageResource(i10);
    }

    public final void setLoadingIcon(@Nullable Drawable drawable) {
        this.f55726a.setImageDrawable(drawable);
    }

    @RequiresApi(21)
    public final void setLoadingIconTint(@ColorRes int i10) {
        this.f55726a.setImageTintList(e.a.a(getContext(), i10));
    }

    @RequiresApi(21)
    public final void setLoadingIconTint(@Nullable ColorStateList colorStateList) {
        this.f55726a.setImageTintList(colorStateList);
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 == 0) {
            c();
        } else {
            d();
        }
    }
}
