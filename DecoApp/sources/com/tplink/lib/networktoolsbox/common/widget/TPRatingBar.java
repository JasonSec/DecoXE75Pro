package com.tplink.lib.networktoolsbox.common.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tplink.lib.networktoolsbox.c;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 .2\u00020\u0001:\u0002\u0015\u000eB'\b\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\b\b\u0002\u0010+\u001a\u00020\u0002¢\u0006\u0004\b,\u0010-J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0014J\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002J\u0010\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0018\u0010(\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006/"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/widget/TPRatingBar;", "Landroid/widget/LinearLayout;", "", "starCount", "Lkotlin/d1;", "setStarCount", "d", "rating", "", "fromUser", "c", "Landroid/widget/ImageView;", "iv", "index", "b", "onFinishInflate", "setRating", "Lcom/tplink/lib/networktoolsbox/common/widget/TPRatingBar$b;", "l", "setOnRatingChangeListener", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "mEmptyDrawable", "mFullDrawable", "I", "mStarCount", "e", "mRating", "", "f", "F", "mDistance", "g", "mHorizontalMargin", "h", "Lcom/tplink/lib/networktoolsbox/common/widget/TPRatingBar$b;", "mOnRatingChangeListener", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "i", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class TPRatingBar extends LinearLayout {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f54235i = new a((u) null);

    /* renamed from: j  reason: collision with root package name */
    private static final int f54236j = 5;

    /* renamed from: k  reason: collision with root package name */
    private static c f54237k;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f54238a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Drawable f54239b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Drawable f54240c;

    /* renamed from: d  reason: collision with root package name */
    private int f54241d;

    /* renamed from: e  reason: collision with root package name */
    private int f54242e;

    /* renamed from: f  reason: collision with root package name */
    private final float f54243f;

    /* renamed from: g  reason: collision with root package name */
    private final int f54244g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private b f54245h;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/widget/TPRatingBar$a;", "", "", "DEFAULT_STAR_COUNT", "I", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\n"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/widget/TPRatingBar$b;", "", "Lcom/tplink/lib/networktoolsbox/common/widget/TPRatingBar;", "tpRatingBar", "", "rating", "", "formUser", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@Nullable TPRatingBar tPRatingBar, int i10, boolean z10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPRatingBar(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "mContext");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPRatingBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "mContext");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPRatingBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "mContext");
        this.f54238a = context;
        setOrientation(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.t.ToolsTPRatingBar);
        f0.o(obtainStyledAttributes, "mContext.obtainStyledAtt…yleable.ToolsTPRatingBar)");
        Drawable drawable = obtainStyledAttributes.getDrawable(c.t.ToolsTPRatingBar_starEmpty);
        f0.n(drawable, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
        this.f54239b = drawable;
        Drawable drawable2 = obtainStyledAttributes.getDrawable(c.t.ToolsTPRatingBar_starFull);
        f0.n(drawable2, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
        this.f54240c = drawable2;
        int integer = obtainStyledAttributes.getInteger(c.t.ToolsTPRatingBar_starCount, 5);
        this.f54241d = integer;
        if (integer <= 0) {
            this.f54241d = 5;
        }
        int integer2 = obtainStyledAttributes.getInteger(c.t.ToolsTPRatingBar_rating, 0);
        this.f54242e = integer2;
        if (integer2 > this.f54241d) {
            this.f54242e = 0;
        }
        float dimension = obtainStyledAttributes.getDimension(c.t.ToolsTPRatingBar_starDistance, 0.0f);
        this.f54243f = dimension;
        this.f54244g = (int) (dimension / ((float) 2));
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPRatingBar(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void b(ImageView imageView, int i10) {
        imageView.setOnClickListener(new a());
    }

    private final void c(int i10, boolean z10) {
        if (i10 != this.f54242e && i10 <= this.f54241d) {
            this.f54242e = i10;
            d();
            b bVar = this.f54245h;
            if (bVar != null) {
                f0.m(bVar);
                bVar.a(this, this.f54242e, z10);
            }
        }
    }

    private final void d() {
        int i10 = this.f54242e - 1;
        int childCount = getChildCount();
        if (i10 <= childCount) {
            int i11 = 0;
            while (i11 < childCount) {
                View childAt = getChildAt(i11);
                f0.n(childAt, "null cannot be cast to non-null type android.widget.ImageView");
                ImageView imageView = (ImageView) childAt;
                imageView.setImageDrawable(i11 <= i10 ? this.f54240c : this.f54239b);
                imageView.setImportantForAccessibility(2);
                i11++;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void setOnStarClickListener$lambda$0(View view) {
        if (f54237k == null) {
            f54237k = new sb.c();
        }
        f54237k.b(d.b("com/tplink/lib/networktoolsbox/common/widget/TPRatingBar", "setOnStarClickListener$lambda$0", new Object[]{view}));
    }

    private final void setStarCount(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            ImageView imageView = new ImageView(this.f54238a);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i11 != 0) {
                layoutParams.setMarginStart(this.f54244g);
            }
            if (i11 != i10 - 1) {
                layoutParams.setMarginEnd(this.f54244g);
            }
            b(imageView, i11);
            addView(imageView, layoutParams);
        }
        d();
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        setStarCount(this.f54241d);
    }

    public final void setOnRatingChangeListener(@Nullable b bVar) {
        this.f54245h = bVar;
    }

    public final void setRating(int i10) {
        c(i10, false);
    }
}
