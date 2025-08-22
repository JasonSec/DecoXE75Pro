package cc;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aK\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Landroid/view/View;", "itemLayout", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/drawable/Drawable;", "divider", "", "left", "right", "", "alpha", "Lkotlin/d1;", "a", "(Landroid/view/View;Landroid/graphics/Canvas;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)V", "top", "bottom", "c", "libNetworkToolsBox_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final void a(@NotNull View view, @NotNull Canvas canvas, @NotNull Drawable drawable, @Nullable Integer num, @Nullable Integer num2, @Nullable Float f10) {
        f0.p(view, "itemLayout");
        f0.p(canvas, "canvas");
        f0.p(drawable, "divider");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.m mVar = (RecyclerView.m) layoutParams;
        int intValue = (num != null ? num.intValue() : view.getLeft() + ((int) view.getTranslationX())) - mVar.leftMargin;
        int intValue2 = (num2 != null ? num2.intValue() : view.getRight() + ((int) view.getTranslationX())) + mVar.rightMargin;
        drawable.setAlpha(255);
        if (f10 != null) {
            drawable.setAlpha((int) (f10.floatValue() * ((float) 255)));
        }
        int bottom = view.getBottom() + mVar.bottomMargin + ((int) view.getTranslationY());
        drawable.setBounds(intValue, bottom, intValue2, drawable.getIntrinsicHeight() + bottom);
        drawable.draw(canvas);
        int top = (view.getTop() - mVar.topMargin) + ((int) view.getTranslationY());
        drawable.setBounds(intValue, top - drawable.getIntrinsicHeight(), intValue2, top);
        drawable.draw(canvas);
    }

    public static /* synthetic */ void b(View view, Canvas canvas, Drawable drawable, Integer num, Integer num2, Float f10, int i10, Object obj) {
        a(view, canvas, drawable, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : num2, (i10 & 32) != 0 ? null : f10);
    }

    public static final void c(@NotNull View view, @NotNull Canvas canvas, @NotNull Drawable drawable, @Nullable Integer num, @Nullable Integer num2, @Nullable Float f10) {
        f0.p(view, "itemLayout");
        f0.p(canvas, "canvas");
        f0.p(drawable, "divider");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.m mVar = (RecyclerView.m) layoutParams;
        int intValue = (num != null ? num.intValue() : view.getTop() + ((int) view.getTranslationY())) - mVar.topMargin;
        int intValue2 = (num2 != null ? num2.intValue() : view.getBottom() + ((int) view.getTranslationY())) + mVar.bottomMargin;
        drawable.setAlpha(255);
        if (f10 != null) {
            drawable.setAlpha((int) (f10.floatValue() * ((float) 255)));
        }
        int right = view.getRight() + mVar.rightMargin + ((int) view.getTranslationX());
        drawable.setBounds(right, intValue, drawable.getIntrinsicWidth() + right, intValue2);
        drawable.draw(canvas);
        int left = (view.getLeft() - mVar.leftMargin) + ((int) view.getTranslationX());
        drawable.setBounds(left - drawable.getIntrinsicWidth(), intValue, left, intValue2);
        drawable.draw(canvas);
    }

    public static /* synthetic */ void d(View view, Canvas canvas, Drawable drawable, Integer num, Integer num2, Float f10, int i10, Object obj) {
        c(view, canvas, drawable, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : num2, (i10 & 32) != 0 ? null : f10);
    }
}
