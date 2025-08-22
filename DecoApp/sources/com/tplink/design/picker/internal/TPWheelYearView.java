package com.tplink.design.picker.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.tplink.design.picker.TPWheelView;
import com.zyyoona7.wheel.WheelView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0016\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bJ$\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\bH\u0007J\u001a\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0007J\"\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006!"}, d2 = {"Lcom/tplink/design/picker/internal/TPWheelYearView;", "Lcom/tplink/design/picker/TPWheelView;", "Lkotlin/d1;", "updateYearData", "", "item", "", "isCompareFormatText", "", "indexOf", "start", "end", "setYearRange", "year", "isSmoothScroll", "smoothDuration", "setSelectedYear", "minYear", "maxYear", "setSelectedYearRange", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "overRangeMode", "Landroid/content/Context;", "context", "Landroid/content/Context;", "startYear", "I", "endYear", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPWheelYearView extends TPWheelView {
    @NotNull
    private Context context;
    private int endYear;
    private int startYear;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelYearView(@NotNull Context context2) {
        this(context2, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context2, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelYearView(@NotNull Context context2, @Nullable AttributeSet attributeSet) {
        this(context2, attributeSet, 0, 4, (u) null);
        f0.p(context2, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelYearView(@NotNull Context context2, @Nullable AttributeSet attributeSet, int i10) {
        super(context2, attributeSet, i10);
        f0.p(context2, "context");
        this.context = context2;
        this.startYear = 1970;
        this.endYear = 2100;
        if (attributeSet != null) {
            Context context3 = getContext();
            f0.o(context3, "getContext()");
            this.context = context3;
            TypedArray obtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, b.q.TPWheelYearView);
            f0.o(obtainStyledAttributes, "context.obtainStyledAttr…tyleable.TPWheelYearView)");
            this.startYear = obtainStyledAttributes.getInt(b.q.TPWheelYearView_wv_startYear, 1970);
            this.endYear = obtainStyledAttributes.getInt(b.q.TPWheelYearView_wv_endYear, 2100);
            int i11 = obtainStyledAttributes.getInt(b.q.TPWheelYearView_wv_selectedYear, this.startYear);
            int i12 = obtainStyledAttributes.getInt(b.q.TPWheelYearView_wv_maxSelectedYear, -1);
            int i13 = obtainStyledAttributes.getInt(b.q.TPWheelYearView_wv_minSelectedYear, -1);
            obtainStyledAttributes.recycle();
            initSelectedPositionAndRange(WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i13), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i12), false, 2, (Object) null));
        }
        updateYearData();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPWheelYearView(Context context2, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context2, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public static /* synthetic */ void setSelectedYear$default(TPWheelYearView tPWheelYearView, int i10, boolean z10, int i11, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 2) != 0) {
                z10 = false;
            }
            if ((i12 & 4) != 0) {
                i11 = 250;
            }
            tPWheelYearView.setSelectedYear(i10, z10, i11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedYear");
    }

    public static /* synthetic */ void setSelectedYearRange$default(TPWheelYearView tPWheelYearView, int i10, int i11, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 1) != 0) {
                i10 = tPWheelYearView.startYear;
            }
            tPWheelYearView.setSelectedYearRange(i10, i11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedYearRange");
    }

    public static /* synthetic */ void setSelectedYearRange$default(TPWheelYearView tPWheelYearView, int i10, int i11, WheelView.OverRangeMode overRangeMode, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 1) != 0) {
                i10 = tPWheelYearView.startYear;
            }
            tPWheelYearView.setSelectedYearRange(i10, i11, overRangeMode);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedYearRange");
    }

    private final void updateYearData() {
        ArrayList arrayList = new ArrayList();
        int i10 = this.startYear;
        int i11 = this.endYear;
        if (i10 <= i11) {
            while (true) {
                arrayList.add(Integer.valueOf(i10));
                if (i10 == i11) {
                    break;
                }
                i10++;
            }
        }
        setData(arrayList);
    }

    public int indexOf(@Nullable Object obj, boolean z10) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int i10 = this.startYear;
        int i11 = this.endYear;
        Number number = (Number) obj;
        int intValue = number.intValue();
        boolean z11 = false;
        if (i10 <= intValue && intValue <= i11) {
            z11 = true;
        }
        if (z11) {
            return number.intValue() - this.startYear;
        }
        return -1;
    }

    @JvmOverloads
    public final void setSelectedYear(int i10) {
        setSelectedYear$default(this, i10, false, 0, 6, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedYear(int i10, boolean z10) {
        setSelectedYear$default(this, i10, z10, 0, 4, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedYear(int i10, boolean z10, int i11) {
        setSelectedPosition(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), z10, i11);
    }

    @JvmOverloads
    public final void setSelectedYearRange(int i10) {
        setSelectedYearRange$default(this, 0, i10, 1, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedYearRange(int i10, int i11) {
        setSelectableRange(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null));
    }

    @JvmOverloads
    public final void setSelectedYearRange(int i10, int i11, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(overRangeMode, "overRangeMode");
        setSelectableRange(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null), overRangeMode);
    }

    @JvmOverloads
    public final void setSelectedYearRange(int i10, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(overRangeMode, "overRangeMode");
        setSelectedYearRange$default(this, 0, i10, overRangeMode, 1, (Object) null);
    }

    public final void setYearRange(int i10, int i11) {
        if (i10 <= i11) {
            this.startYear = i10;
            this.endYear = i11;
            updateYearData();
            return;
        }
        throw new IllegalArgumentException("endYear must be greater than startYear in WheelYearView.".toString());
    }
}
