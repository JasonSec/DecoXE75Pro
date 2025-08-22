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

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB'\b\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J$\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\bH\u0007J\u001a\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0007J\"\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¨\u0006\u001c"}, d2 = {"Lcom/tplink/design/picker/internal/TPWheelMonthView;", "Lcom/tplink/design/picker/TPWheelView;", "Lkotlin/d1;", "updateMonthData", "", "item", "", "isCompareFormatText", "", "indexOf", "month", "isSmoothScroll", "smoothDuration", "setSelectedMonth", "minMonth", "maxMonth", "setSelectedMonthRange", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "overRangeMode", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPWheelMonthView extends TPWheelView {
    @NotNull
    public static final a Companion = new a((u) null);
    public static final int MAX_MONTH = 12;
    public static final int MIN_MONTH = 1;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/design/picker/internal/TPWheelMonthView$a;", "", "", "MAX_MONTH", "I", "MIN_MONTH", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelMonthView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelMonthView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelMonthView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.TPWheelMonthView);
            f0.o(obtainStyledAttributes, "context.obtainStyledAttr…yleable.TPWheelMonthView)");
            int i11 = obtainStyledAttributes.getInt(b.q.TPWheelMonthView_wv_selectedMonth, 1);
            int i12 = obtainStyledAttributes.getInt(b.q.TPWheelMonthView_wv_minSelectedMonth, -1);
            int i13 = obtainStyledAttributes.getInt(b.q.TPWheelMonthView_wv_maxSelectedMonth, -1);
            obtainStyledAttributes.recycle();
            initSelectedPositionAndRange(WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i12), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i13), false, 2, (Object) null));
        }
        updateMonthData();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPWheelMonthView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public static /* synthetic */ void setSelectedMonth$default(TPWheelMonthView tPWheelMonthView, int i10, boolean z10, int i11, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 2) != 0) {
                z10 = false;
            }
            if ((i12 & 4) != 0) {
                i11 = 250;
            }
            tPWheelMonthView.setSelectedMonth(i10, z10, i11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedMonth");
    }

    public static /* synthetic */ void setSelectedMonthRange$default(TPWheelMonthView tPWheelMonthView, int i10, int i11, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 1) != 0) {
                i10 = 1;
            }
            tPWheelMonthView.setSelectedMonthRange(i10, i11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedMonthRange");
    }

    public static /* synthetic */ void setSelectedMonthRange$default(TPWheelMonthView tPWheelMonthView, int i10, int i11, WheelView.OverRangeMode overRangeMode, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 1) != 0) {
                i10 = 1;
            }
            tPWheelMonthView.setSelectedMonthRange(i10, i11, overRangeMode);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedMonthRange");
    }

    private final void updateMonthData() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 < 13; i10++) {
            arrayList.add(Integer.valueOf(i10));
        }
        setData(arrayList);
    }

    public int indexOf(@Nullable Object obj, boolean z10) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        Number number = (Number) obj;
        int intValue = number.intValue();
        boolean z11 = false;
        if (1 <= intValue && intValue < 13) {
            z11 = true;
        }
        if (z11) {
            return number.intValue() - 1;
        }
        return -1;
    }

    @JvmOverloads
    public final void setSelectedMonth(int i10) {
        setSelectedMonth$default(this, i10, false, 0, 6, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedMonth(int i10, boolean z10) {
        setSelectedMonth$default(this, i10, z10, 0, 4, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedMonth(int i10, boolean z10, int i11) {
        setSelectedPosition(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), z10, i11);
    }

    @JvmOverloads
    public final void setSelectedMonthRange(int i10) {
        setSelectedMonthRange$default(this, 0, i10, 1, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedMonthRange(int i10, int i11) {
        setSelectableRange(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null));
    }

    @JvmOverloads
    public final void setSelectedMonthRange(int i10, int i11, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(overRangeMode, "overRangeMode");
        setSelectableRange(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null), overRangeMode);
    }

    @JvmOverloads
    public final void setSelectedMonthRange(int i10, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(overRangeMode, "overRangeMode");
        setSelectedMonthRange$default(this, 0, i10, overRangeMode, 1, (Object) null);
    }
}
