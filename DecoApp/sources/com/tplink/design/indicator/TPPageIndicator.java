package com.tplink.design.indicator;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.annotation.AnimatorRes;
import androidx.annotation.DrawableRes;
import androidx.core.view.ViewCompat;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import yb.b;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\tB1\b\u0007\u0012\u0006\u0010\"\u001a\u00020 \u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;\u0012\b\b\u0002\u0010=\u001a\u00020\u0002\u0012\b\b\u0002\u0010>\u001a\u00020\u0002¢\u0006\u0004\b?\u0010@J\u001c\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\bH\u0002J&\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0016\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002J\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0002J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u000fH\u0016J\u0012\u0010\u001a\u001a\u00020\b2\b\b\u0001\u0010\u0019\u001a\u00020\u0002H\u0016J\u0010\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\rJ\u0012\u0010\u001f\u001a\u00020\b2\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u001dR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010!R\"\u0010(\u001a\u00020\u00028\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010#R\u0016\u0010*\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0016\u0010+\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u00108\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00103R\u0018\u0010:\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00103¨\u0006A"}, d2 = {"Lcom/tplink/design/indicator/TPPageIndicator;", "Landroid/widget/LinearLayout;", "", "animatorResId", "animatorReverseResId", "Landroid/animation/Animator;", "d", "orientation", "Lkotlin/d1;", "a", "c", "Landroid/view/View;", "view", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/content/res/ColorStateList;", "tintColor", "b", "count", "currentPosition", "e", "position", "f", "indicatorColor", "setTintIndicator", "indicatorResId", "setIndicatorResource", "indicatorRes", "setIndicator", "Lcom/tplink/design/indicator/a;", "indicatorCreatedListener", "setIndicatorCreatedListener", "Landroid/content/Context;", "Landroid/content/Context;", "context", "I", "getLastPosition", "()I", "setLastPosition", "(I)V", "lastPosition", "indicatorWidth", "indicatorHeight", "indicatorMargin", "Landroid/graphics/drawable/Drawable;", "g", "Landroid/content/res/ColorStateList;", "indicatorTintColor", "h", "Lcom/tplink/design/indicator/a;", "i", "Landroid/animation/Animator;", "animatorOut", "j", "animatorIn", "k", "immediateAnimatorOut", "l", "immediateAnimatorIn", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPPageIndicator extends LinearLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Context f46304a;

    /* renamed from: b  reason: collision with root package name */
    private int f46305b;

    /* renamed from: c  reason: collision with root package name */
    private int f46306c;

    /* renamed from: d  reason: collision with root package name */
    private int f46307d;

    /* renamed from: e  reason: collision with root package name */
    private int f46308e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Drawable f46309f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private ColorStateList f46310g;
    @Nullable
    @androidx.annotation.Nullable

    /* renamed from: h  reason: collision with root package name */
    private a f46311h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Animator f46312i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Animator f46313j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private Animator f46314k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private Animator f46315l;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/design/indicator/TPPageIndicator$a;", "Landroid/view/animation/Interpolator;", "", "value", "getInterpolation", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    private static final class a implements Interpolator {
        public float getInterpolation(float f10) {
            return Math.abs(1.0f - f10);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPPageIndicator(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPPageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPPageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPPageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(b.a(context, attributeSet, i10, i11), attributeSet, i10, i11);
        f0.p(context, "context");
        this.f46304a = context;
        this.f46305b = -1;
        this.f46306c = -1;
        this.f46307d = -1;
        this.f46308e = -1;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.f46304a = context2;
        int dimensionPixelSize = getResources().getDimensionPixelSize(b.f.tpds_page_indicator_size);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPPageIndicator, i10, i11);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…tr, defStyleRes\n        )");
        this.f46306c = obtainStyledAttributes.getDimensionPixelSize(b.q.TPPageIndicator_indicatorWidth, dimensionPixelSize);
        this.f46307d = obtainStyledAttributes.getDimensionPixelSize(b.q.TPPageIndicator_indicatorHeight, dimensionPixelSize);
        this.f46308e = obtainStyledAttributes.getDimensionPixelSize(b.q.TPPageIndicator_indicatorMargin, dimensionPixelSize);
        this.f46309f = e.a.b(this.f46304a, obtainStyledAttributes.getResourceId(b.q.TPPageIndicator_indicatorIcon, b.g.tpds_page_indicator_icon));
        this.f46310g = obtainStyledAttributes.getColorStateList(b.q.TPPageIndicator_indicatorIconTint);
        int i12 = obtainStyledAttributes.getInt(b.q.TPPageIndicator_indicatorOrientation, -1);
        int i13 = obtainStyledAttributes.getInt(b.q.TPPageIndicator_indicatorGravity, -1);
        int resourceId = obtainStyledAttributes.getResourceId(b.q.TPPageIndicator_indicatorAnimator, b.C0421b.tpds_page_indicator_icon);
        int i14 = 0;
        int resourceId2 = obtainStyledAttributes.getResourceId(b.q.TPPageIndicator_indicatorAnimatorReverse, 0);
        int i15 = obtainStyledAttributes.getInt(b.q.TPPageIndicator_indicatorCount, 0);
        int i16 = obtainStyledAttributes.getInt(b.q.TPPageIndicator_indicatorPosition, 0);
        obtainStyledAttributes.recycle();
        setOrientation(i12 == 1 ? 1 : i14);
        setGravity(i13 < 0 ? 17 : i13);
        this.f46312i = AnimatorInflater.loadAnimator(this.f46304a, resourceId);
        Animator loadAnimator = AnimatorInflater.loadAnimator(this.f46304a, resourceId);
        this.f46314k = loadAnimator;
        f0.m(loadAnimator);
        loadAnimator.setDuration(0);
        this.f46313j = d(resourceId, resourceId2);
        Animator d10 = d(resourceId, resourceId2);
        this.f46315l = d10;
        f0.m(d10);
        d10.setDuration(0);
        if (i15 > 0) {
            e(i15, Math.min(i15 - 1, i16));
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPPageIndicator(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.pageIndicatorStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_PageIndicator : i11);
    }

    private final void a(int i10) {
        View view = new View(this.f46304a);
        LinearLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = this.f46306c;
        generateDefaultLayoutParams.height = this.f46307d;
        if (i10 == 0) {
            int i11 = this.f46308e;
            generateDefaultLayoutParams.leftMargin = i11;
            generateDefaultLayoutParams.rightMargin = i11;
        } else {
            int i12 = this.f46308e;
            generateDefaultLayoutParams.topMargin = i12;
            generateDefaultLayoutParams.bottomMargin = i12;
        }
        addView(view, generateDefaultLayoutParams);
    }

    private final void b(View view, Drawable drawable, @androidx.annotation.Nullable ColorStateList colorStateList) {
        ViewCompat.I1(view, drawable);
        ViewCompat.J1(view, colorStateList);
    }

    private final void c() {
        int childCount = getChildCount();
        if (childCount > 0) {
            int i10 = 0;
            while (i10 < childCount) {
                View childAt = getChildAt(i10);
                f0.o(childAt, "getChildAt(i)");
                b(childAt, this.f46309f, this.f46310g);
                childAt.setSelected(i10 == this.f46305b);
                i10++;
            }
        }
    }

    private final Animator d(@AnimatorRes int i10, @AnimatorRes int i11) {
        if (i11 == 0) {
            Animator loadAnimator = AnimatorInflater.loadAnimator(this.f46304a, i10);
            f0.o(loadAnimator, "loadAnimator(context, animatorResId)");
            loadAnimator.setInterpolator(new a());
            return loadAnimator;
        }
        Animator loadAnimator2 = AnimatorInflater.loadAnimator(this.f46304a, i11);
        f0.o(loadAnimator2, "loadAnimator(context, animatorReverseResId)");
        return loadAnimator2;
    }

    public final void e(int i10, int i11) {
        Animator animator;
        Animator animator2 = this.f46314k;
        f0.m(animator2);
        if (animator2.isRunning()) {
            Animator animator3 = this.f46314k;
            f0.m(animator3);
            animator3.end();
            Animator animator4 = this.f46314k;
            f0.m(animator4);
            animator4.cancel();
        }
        Animator animator5 = this.f46315l;
        f0.m(animator5);
        if (animator5.isRunning()) {
            Animator animator6 = this.f46315l;
            f0.m(animator6);
            animator6.end();
            Animator animator7 = this.f46315l;
            f0.m(animator7);
            animator7.cancel();
        }
        int childCount = getChildCount();
        if (i10 < childCount) {
            removeViews(i10, childCount - i10);
        } else if (i10 > childCount) {
            int i12 = i10 - childCount;
            int orientation = getOrientation();
            for (int i13 = 0; i13 < i12; i13++) {
                a(orientation);
            }
        }
        int i14 = 0;
        while (i14 < i10) {
            View childAt = getChildAt(i14);
            f0.o(childAt, "getChildAt(i)");
            childAt.setSelected(i11 == i14);
            b(childAt, this.f46309f, this.f46310g);
            if (i11 == i14) {
                Animator animator8 = this.f46314k;
                f0.m(animator8);
                animator8.setTarget(childAt);
                Animator animator9 = this.f46314k;
                f0.m(animator9);
                animator9.start();
                animator = this.f46314k;
            } else {
                Animator animator10 = this.f46315l;
                f0.m(animator10);
                animator10.setTarget(childAt);
                Animator animator11 = this.f46315l;
                f0.m(animator11);
                animator11.start();
                animator = this.f46315l;
            }
            f0.m(animator);
            animator.end();
            a aVar = this.f46311h;
            if (aVar != null) {
                f0.m(aVar);
                aVar.a(childAt, i14);
            }
            i14++;
        }
        this.f46305b = i11;
    }

    public final void f(int i10) {
        View childAt;
        if (this.f46305b != i10) {
            Animator animator = this.f46313j;
            f0.m(animator);
            if (animator.isRunning()) {
                Animator animator2 = this.f46313j;
                f0.m(animator2);
                animator2.end();
                Animator animator3 = this.f46313j;
                f0.m(animator3);
                animator3.cancel();
            }
            Animator animator4 = this.f46312i;
            f0.m(animator4);
            if (animator4.isRunning()) {
                Animator animator5 = this.f46312i;
                f0.m(animator5);
                animator5.end();
                Animator animator6 = this.f46312i;
                f0.m(animator6);
                animator6.cancel();
            }
            int i11 = this.f46305b;
            if (i11 >= 0 && (childAt = getChildAt(i11)) != null) {
                childAt.setSelected(false);
                Animator animator7 = this.f46313j;
                f0.m(animator7);
                animator7.setTarget(childAt);
                Animator animator8 = this.f46313j;
                f0.m(animator8);
                animator8.start();
            }
            View childAt2 = getChildAt(i10);
            if (childAt2 != null) {
                childAt2.setSelected(true);
                Animator animator9 = this.f46312i;
                f0.m(animator9);
                animator9.setTarget(childAt2);
                Animator animator10 = this.f46312i;
                f0.m(animator10);
                animator10.start();
            }
            this.f46305b = i10;
        }
    }

    /* access modifiers changed from: protected */
    public final int getLastPosition() {
        return this.f46305b;
    }

    public final void setIndicator(@Nullable Drawable drawable) {
        this.f46309f = drawable;
        c();
    }

    public final void setIndicatorCreatedListener(@Nullable @androidx.annotation.Nullable a aVar) {
        this.f46311h = aVar;
    }

    public void setIndicatorResource(@DrawableRes int i10) {
        this.f46309f = e.a.b(this.f46304a, i10);
        c();
    }

    /* access modifiers changed from: protected */
    public final void setLastPosition(int i10) {
        this.f46305b = i10;
    }

    public void setTintIndicator(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "indicatorColor");
        this.f46310g = colorStateList;
        c();
    }
}
