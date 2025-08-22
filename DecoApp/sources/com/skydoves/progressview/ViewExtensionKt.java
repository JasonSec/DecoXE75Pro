package com.skydoves.progressview;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import gm.l;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004H\u0000\u001a\f\u0010\t\u001a\u00020\u0001*\u00020\u0000H\u0000\u001a%\u0010\u0010\u001a\u00020\r*\u00020\n2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0000¨\u0006\u0011"}, d2 = {"Landroid/view/View;", "", "dp", "dp2Px", "", "sp", "sp2Px", "px", "px2Sp", "accentColor", "Landroid/view/ViewGroup;", "Lkotlin/Function1;", "Landroid/view/ViewGroup$LayoutParams;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "block", "updateLayoutParams", "progressview_release"}, k = 2, mv = {1, 4, 0})
public final class ViewExtensionKt {
    public static final int accentColor(@NotNull View view) {
        f0.q(view, "$this$accentColor");
        int i10 = R.attr.colorAccent;
        TypedValue typedValue = new TypedValue();
        Context context = view.getContext();
        f0.h(context, "context");
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.data;
    }

    public static final int dp2Px(@NotNull View view, int i10) {
        f0.q(view, "$this$dp2Px");
        Resources resources = view.getResources();
        f0.h(resources, "resources");
        return (int) (((float) i10) * resources.getDisplayMetrics().density);
    }

    public static final float px2Sp(@NotNull View view, float f10) {
        f0.q(view, "$this$px2Sp");
        Resources resources = view.getResources();
        f0.h(resources, "resources");
        return f10 / resources.getDisplayMetrics().scaledDensity;
    }

    public static final float sp2Px(@NotNull View view, float f10) {
        f0.q(view, "$this$sp2Px");
        Context context = view.getContext();
        f0.h(context, "context");
        Resources resources = context.getResources();
        f0.h(resources, "context.resources");
        return TypedValue.applyDimension(2, f10, resources.getDisplayMetrics());
    }

    public static final void updateLayoutParams(@NotNull ViewGroup viewGroup, @NotNull l<? super ViewGroup.LayoutParams, d1> lVar) {
        f0.q(viewGroup, "$this$updateLayoutParams");
        f0.q(lVar, "block");
        if (viewGroup.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                lVar.invoke(layoutParams);
                viewGroup.setLayoutParams(layoutParams);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }
}
