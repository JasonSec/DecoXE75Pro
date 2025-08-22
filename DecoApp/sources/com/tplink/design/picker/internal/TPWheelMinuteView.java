package com.tplink.design.picker.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.adapter.a;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002H\u0007J\"\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007J\u001c\u0010\u0011\u001a\u00020\u00072\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¨\u0006\u0019"}, d2 = {"Lcom/tplink/design/picker/internal/TPWheelMinuteView;", "Lcom/tplink/design/picker/internal/Wheel60View;", "", "minute", "", "isSmoothScroll", "smoothDuration", "Lkotlin/d1;", "setSelectedMinute", "minMinute", "maxMinute", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "overRangeMode", "setSelectedMinuteRange", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "position", "updateContentDescription", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPWheelMinuteView extends Wheel60View {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelMinuteView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelMinuteView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelMinuteView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.TPWheelMinuteView);
            f0.o(obtainStyledAttributes, "context.obtainStyledAttr…leable.TPWheelMinuteView)");
            int i11 = obtainStyledAttributes.getInt(b.q.TPWheelMinuteView_wv_selectedMinute, 0);
            int i12 = obtainStyledAttributes.getInt(b.q.TPWheelMinuteView_wv_minSelectedMinute, -1);
            int i13 = obtainStyledAttributes.getInt(b.q.TPWheelMinuteView_wv_maxSelectedMinute, -1);
            obtainStyledAttributes.recycle();
            initSelectedPositionAndRange(WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i12), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i13), false, 2, (Object) null));
        }
        updateData();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPWheelMinuteView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public static /* synthetic */ void setSelectedMinute$default(TPWheelMinuteView tPWheelMinuteView, int i10, boolean z10, int i11, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 2) != 0) {
                z10 = false;
            }
            if ((i12 & 4) != 0) {
                i11 = 250;
            }
            tPWheelMinuteView.setSelectedMinute(i10, z10, i11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedMinute");
    }

    public static /* synthetic */ void setSelectedMinuteRange$default(TPWheelMinuteView tPWheelMinuteView, int i10, int i11, WheelView.OverRangeMode overRangeMode, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 4) != 0) {
                overRangeMode = WheelView.OverRangeMode.NORMAL;
            }
            tPWheelMinuteView.setSelectedMinuteRange(i10, i11, overRangeMode);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedMinuteRange");
    }

    @JvmOverloads
    public final void setSelectedMinute(int i10) {
        setSelectedMinute$default(this, i10, false, 0, 6, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedMinute(int i10, boolean z10) {
        setSelectedMinute$default(this, i10, z10, 0, 4, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedMinute(int i10, boolean z10, int i11) {
        setSelectedPosition(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), z10, i11);
    }

    @JvmOverloads
    public final void setSelectedMinuteRange(int i10, int i11) {
        setSelectedMinuteRange$default(this, i10, i11, (WheelView.OverRangeMode) null, 4, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedMinuteRange(int i10, int i11, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(overRangeMode, "overRangeMode");
        setSelectableRange(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null), overRangeMode);
    }

    /* access modifiers changed from: protected */
    public void updateContentDescription(@NotNull a<?> aVar, int i10) {
        String str;
        f0.p(aVar, "adapter");
        if (i10 == 0 || i10 == 1) {
            s0 s0Var = s0.f92571a;
            String string = getContext().getString(b.o.tpds_time_picker_minute);
            f0.o(string, "context.getString(R.stri….tpds_time_picker_minute)");
            str = String.format(string, Arrays.copyOf(new Object[]{TPWheelExtViewKt.a(aVar.e(i10))}, 1));
        } else {
            s0 s0Var2 = s0.f92571a;
            String string2 = getContext().getString(b.o.tpds_time_picker_minutes);
            f0.o(string2, "context.getString(R.stri…tpds_time_picker_minutes)");
            str = String.format(string2, Arrays.copyOf(new Object[]{TPWheelExtViewKt.a(aVar.e(i10))}, 1));
        }
        f0.o(str, "format(format, *args)");
        setContentDescription(str);
    }
}
