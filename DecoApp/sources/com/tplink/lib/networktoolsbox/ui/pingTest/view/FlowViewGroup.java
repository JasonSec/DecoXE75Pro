package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.lib.networktoolsbox.ui.pingTest.d;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010*\u001a\u00020\u001d¢\u0006\u0004\b+\u0010,B\u001b\b\u0016\u0012\u0006\u0010*\u001a\u00020\u001d\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b+\u0010-B#\b\u0016\u0012\u0006\u0010*\u001a\u00020\u001d\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010.\u001a\u00020\u0006¢\u0006\u0004\b+\u0010/J\b\u0010\u0003\u001a\u00020\u0002H\u0002J0\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0014J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0014J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fRD\u0010&\u001a2\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#0!j\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#`#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u00060"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/FlowViewGroup;", "Landroid/view/ViewGroup;", "Lkotlin/d1;", "b", "", "changed", "", "l", "t", "r", "onLayout", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/util/AttributeSet;", "attrs", "Landroid/view/ViewGroup$LayoutParams;", "generateLayoutParams", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/d;", "adapter", "setAdapter", "a", "I", "mPaddingTop", "mPaddingLeft", "c", "mPaddingRight", "d", "mPaddingBottom", "Landroid/content/Context;", "e", "Landroid/content/Context;", "mContext", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "lines", "g", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/d;", "mAdapter", "context", "<init>", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class FlowViewGroup extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    private int f54491a;

    /* renamed from: b  reason: collision with root package name */
    private int f54492b;

    /* renamed from: c  reason: collision with root package name */
    private int f54493c;

    /* renamed from: d  reason: collision with root package name */
    private int f54494d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private Context f54495e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final ArrayList<ArrayList<View>> f54496f = new ArrayList<>();
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private d f54497g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowViewGroup(@NotNull Context context) {
        super(context);
        f0.p(context, "context");
        this.f54495e = context;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowViewGroup(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        f0.p(context, "context");
        this.f54495e = context;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowViewGroup(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f54495e = context;
    }

    private final void b() {
        removeAllViews();
        d dVar = this.f54497g;
        if (dVar != null) {
            f0.m(dVar);
            if (dVar.a() != 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(generateDefaultLayoutParams());
                d dVar2 = this.f54497g;
                f0.m(dVar2);
                int a10 = dVar2.a();
                int i10 = 0;
                while (i10 < a10) {
                    d dVar3 = this.f54497g;
                    f0.m(dVar3);
                    View d10 = dVar3.d(i10);
                    if (d10 != null) {
                        addView(d10, i10, marginLayoutParams);
                        i10++;
                    } else {
                        throw new NullPointerException("item layout is null, please check getView()...");
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void setAdapter$lambda$0(FlowViewGroup flowViewGroup) {
        f0.p(flowViewGroup, "this$0");
        flowViewGroup.b();
    }

    @NotNull
    public ViewGroup.LayoutParams generateLayoutParams(@Nullable AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int size = this.f54496f.size();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < size) {
            i15 += i16;
            ArrayList<View> arrayList = this.f54496f.get(i14);
            f0.o(arrayList, "lines[i]");
            Iterator it2 = arrayList.iterator();
            int i17 = 0;
            int i18 = 0;
            while (it2.hasNext()) {
                View view = (View) it2.next();
                if (view.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    f0.n(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    view.layout(marginLayoutParams.leftMargin + i18 + this.f54492b, marginLayoutParams.topMargin + i15 + this.f54491a, view.getMeasuredWidth() + i18 + marginLayoutParams.leftMargin + this.f54492b, view.getMeasuredHeight() + i15 + marginLayoutParams.topMargin + this.f54491a);
                    i17 = u.u(i17, view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                    i18 += view.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                }
            }
            i14++;
            i16 = i17;
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        this.f54496f.clear();
        this.f54491a = getPaddingTop();
        this.f54492b = getPaddingLeft();
        this.f54493c = getPaddingRight();
        this.f54494d = getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() == 8) {
                int i19 = i11;
                i13 = size2;
                i12 = childCount;
            } else {
                measureChild(childAt, i10, i11);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                i13 = size2;
                f0.n(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int measuredWidth = childAt.getMeasuredWidth() + 0;
                i12 = childCount;
                if (i14 == 0) {
                    measuredWidth += this.f54492b;
                }
                int i20 = measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + 0;
                i18 += i20;
                if (i18 > size - this.f54493c) {
                    i18 = this.f54492b + i20;
                    i15 += i16;
                    this.f54496f.add(arrayList);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(childAt);
                    arrayList = arrayList2;
                    i16 = measuredHeight;
                } else {
                    arrayList.add(childAt);
                    i16 = u.u(i16, measuredHeight);
                    i17 = u.u(i17, i18);
                }
            }
            i14++;
            size2 = i13;
            childCount = i12;
        }
        int i21 = size2;
        this.f54496f.add(arrayList);
        int i22 = i15 + this.f54491a + this.f54494d + i16;
        if (mode != 1073741824) {
            size = i17 + this.f54493c;
        }
        setMeasuredDimension(size, mode2 == 1073741824 ? i21 : i22);
    }

    public final void setAdapter(@Nullable d dVar) {
        if (dVar != null) {
            this.f54497g = dVar;
            dVar.f(new a(this));
            dVar.e();
            return;
        }
        throw new NullPointerException("TagFlowAdapter is null, please check setAdapter(TagFlowAdapter adapter)...");
    }
}
