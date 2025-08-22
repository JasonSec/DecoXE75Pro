package com.skydoves.progressview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.Px;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010M\u001a\u00020L\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N¢\u0006\u0004\bP\u0010QJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0014J\u0006\u0010\b\u001a\u00020\u0002R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR*\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR*\u0010\"\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020!8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010(\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020!8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R*\u0010+\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0019\u001a\u0004\b,\u0010\u001b\"\u0004\b-\u0010\u001dR*\u0010.\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0019\u001a\u0004\b/\u0010\u001b\"\u0004\b0\u0010\u001dR*\u00101\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0019\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u0010\u001dR*\u00104\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0019\u001a\u0004\b5\u0010\u001b\"\u0004\b6\u0010\u001dR.\u00108\u001a\u0004\u0018\u0001072\b\u0010\u0010\u001a\u0004\u0018\u0001078\u0006@FX\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R*\u0010?\u001a\u00020>2\u0006\u0010\u0010\u001a\u00020>8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010F\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006R"}, d2 = {"Lcom/skydoves/progressview/HighlightView;", "Landroid/widget/FrameLayout;", "Lkotlin/d1;", "updateBodyView", "updateStrokeView", "updateHighlighting", "updateOnClickListener", "onFinishInflate", "updateHighlightView", "Landroid/widget/LinearLayout;", "bodyView", "Landroid/widget/LinearLayout;", "Landroid/view/View;", "strokeView", "Landroid/view/View;", "", "value", "highlighting", "Z", "getHighlighting", "()Z", "setHighlighting", "(Z)V", "", "highlightThickness", "I", "getHighlightThickness", "()I", "setHighlightThickness", "(I)V", "highlightColor", "getHighlightColor", "setHighlightColor", "", "highlightAlpha", "F", "getHighlightAlpha", "()F", "setHighlightAlpha", "(F)V", "radius", "getRadius", "setRadius", "padding", "getPadding", "setPadding", "color", "getColor", "setColor", "colorGradientStart", "getColorGradientStart", "setColorGradientStart", "colorGradientEnd", "getColorGradientEnd", "setColorGradientEnd", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/graphics/drawable/Drawable;", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "setDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Lcom/skydoves/progressview/ProgressViewOrientation;", "orientation", "Lcom/skydoves/progressview/ProgressViewOrientation;", "getOrientation", "()Lcom/skydoves/progressview/ProgressViewOrientation;", "setOrientation", "(Lcom/skydoves/progressview/ProgressViewOrientation;)V", "Lcom/skydoves/progressview/OnProgressClickListener;", "onProgressClickListener", "Lcom/skydoves/progressview/OnProgressClickListener;", "getOnProgressClickListener", "()Lcom/skydoves/progressview/OnProgressClickListener;", "setOnProgressClickListener", "(Lcom/skydoves/progressview/OnProgressClickListener;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "progressview_release"}, k = 1, mv = {1, 4, 0})
public final class HighlightView extends FrameLayout {
    private final LinearLayout bodyView;
    @ColorInt
    private int color;
    @ColorInt
    private int colorGradientEnd;
    @ColorInt
    private int colorGradientStart;
    @Nullable
    private Drawable drawable;
    @FloatRange(from = 0.0d, to = 1.0d)
    private float highlightAlpha;
    @ColorInt
    private int highlightColor;
    @Px
    private int highlightThickness;
    private boolean highlighting;
    @Nullable
    private OnProgressClickListener onProgressClickListener;
    @NotNull
    private ProgressViewOrientation orientation;
    @Px
    private int padding;
    private float radius;
    private final View strokeView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HighlightView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        f0.q(context, "context");
        this.bodyView = new LinearLayout(context);
        this.strokeView = new View(context);
        this.highlightThickness = ViewExtensionKt.dp2Px(this, 0);
        this.highlightColor = ViewExtensionKt.accentColor(this);
        this.highlightAlpha = 1.0f;
        this.radius = (float) ViewExtensionKt.dp2Px(this, 5);
        this.padding = ViewExtensionKt.dp2Px(this, 0);
        this.color = ViewExtensionKt.accentColor(this);
        this.colorGradientStart = 65555;
        this.colorGradientEnd = 65555;
        this.orientation = ProgressViewOrientation.HORIZONTAL;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HighlightView(Context context, AttributeSet attributeSet, int i10, u uVar) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    private final void updateBodyView() {
        if (this.colorGradientStart == 65555 || this.colorGradientEnd == 65555) {
            Drawable drawable2 = this.drawable;
            if (drawable2 == null) {
                LinearLayout linearLayout = this.bodyView;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(this.radius);
                gradientDrawable.setColor(this.color);
                linearLayout.setBackground(gradientDrawable);
            } else {
                this.bodyView.setBackground(drawable2);
            }
        } else {
            GradientDrawable.Orientation orientation2 = GradientDrawable.Orientation.LEFT_RIGHT;
            if (this.orientation == ProgressViewOrientation.VERTICAL) {
                orientation2 = GradientDrawable.Orientation.TOP_BOTTOM;
            }
            LinearLayout linearLayout2 = this.bodyView;
            GradientDrawable gradientDrawable2 = new GradientDrawable(orientation2, new int[]{this.colorGradientStart, this.colorGradientEnd});
            gradientDrawable2.setCornerRadius(this.radius);
            linearLayout2.setBackground(gradientDrawable2);
        }
        ViewGroup.LayoutParams layoutParams = this.bodyView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            int i10 = this.padding;
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i10, i10, i10, i10);
        }
        removeView(this.bodyView);
        addView(this.bodyView);
    }

    private final void updateHighlighting() {
        float f10;
        View view;
        if (this.highlighting) {
            view = this.strokeView;
            f10 = this.highlightAlpha;
        } else {
            view = this.strokeView;
            f10 = 0.0f;
        }
        view.setAlpha(f10);
    }

    private final void updateOnClickListener() {
        this.strokeView.setOnClickListener(new HighlightView$updateOnClickListener$1(this));
    }

    private final void updateStrokeView() {
        View view = this.strokeView;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius(this.radius);
        gradientDrawable.setStroke(this.highlightThickness, this.highlightColor);
        view.setBackground(gradientDrawable);
        ViewGroup.LayoutParams layoutParams = this.strokeView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            int i10 = this.padding;
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i10, i10, i10, i10);
        }
        removeView(this.strokeView);
        addView(this.strokeView);
    }

    public final int getColor() {
        return this.color;
    }

    public final int getColorGradientEnd() {
        return this.colorGradientEnd;
    }

    public final int getColorGradientStart() {
        return this.colorGradientStart;
    }

    @Nullable
    public final Drawable getDrawable() {
        return this.drawable;
    }

    public final float getHighlightAlpha() {
        return this.highlightAlpha;
    }

    public final int getHighlightColor() {
        return this.highlightColor;
    }

    public final int getHighlightThickness() {
        return this.highlightThickness;
    }

    public final boolean getHighlighting() {
        return this.highlighting;
    }

    @Nullable
    public final OnProgressClickListener getOnProgressClickListener() {
        return this.onProgressClickListener;
    }

    @NotNull
    public final ProgressViewOrientation getOrientation() {
        return this.orientation;
    }

    public final int getPadding() {
        return this.padding;
    }

    public final float getRadius() {
        return this.radius;
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        updateHighlightView();
    }

    public final void setColor(int i10) {
        this.color = i10;
        updateHighlightView();
    }

    public final void setColorGradientEnd(int i10) {
        this.colorGradientEnd = i10;
        updateHighlightView();
    }

    public final void setColorGradientStart(int i10) {
        this.colorGradientStart = i10;
        updateHighlightView();
    }

    public final void setDrawable(@Nullable Drawable drawable2) {
        this.drawable = drawable2;
        updateHighlightView();
    }

    public final void setHighlightAlpha(float f10) {
        this.highlightAlpha = f10;
        updateHighlightView();
    }

    public final void setHighlightColor(int i10) {
        this.highlightColor = i10;
        updateHighlightView();
    }

    public final void setHighlightThickness(int i10) {
        this.highlightThickness = i10;
        updateHighlightView();
    }

    public final void setHighlighting(boolean z10) {
        this.highlighting = z10;
        updateHighlighting();
    }

    public final void setOnProgressClickListener(@Nullable OnProgressClickListener onProgressClickListener2) {
        this.onProgressClickListener = onProgressClickListener2;
    }

    public final void setOrientation(@NotNull ProgressViewOrientation progressViewOrientation) {
        f0.q(progressViewOrientation, "value");
        this.orientation = progressViewOrientation;
        updateHighlightView();
    }

    public final void setPadding(int i10) {
        this.padding = i10;
        updateHighlightView();
    }

    public final void setRadius(float f10) {
        this.radius = f10;
        updateHighlightView();
    }

    public final void updateHighlightView() {
        updateBodyView();
        updateStrokeView();
        updateHighlighting();
        updateOnClickListener();
    }
}
