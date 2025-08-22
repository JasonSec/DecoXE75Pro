package com.zyyoona7.picker.ex;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.zyyoona7.wheel.WheelView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import uk.b;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u00016B'\b\u0007\u0012\u0006\u00100\u001a\u00020/\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u0012\b\b\u0002\u00103\u001a\u00020\u0005¢\u0006\u0004\b4\u00105J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u001a\u0010\u000b\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J$\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u0005H\u0007J\"\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007J\u0010\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0005H\u0014R*\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010*\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010.¨\u00067"}, d2 = {"Lcom/zyyoona7/picker/ex/WheelHourView;", "Lcom/zyyoona7/wheel/WheelView;", "Lkotlin/d1;", "updateHourData", "updateHourRange", "", "calculateDataHeight", "", "item", "", "isCompareFormatText", "indexOf", "hour", "isSmoothScroll", "smoothDuration", "setSelectedHour", "minHour", "maxHour", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "overRangeMode", "setSelectedHourRange", "Luk/b;", "amPmChangedListener", "setOnAmPmChangedListener", "scrollOffsetY", "onWheelScrollChanged", "value", "is24Hour", "Z", "()Z", "set24Hour", "(Z)V", "Lcom/zyyoona7/picker/ex/WheelHourView$HourType;", "hourType", "Lcom/zyyoona7/picker/ex/WheelHourView$HourType;", "getHourType", "()Lcom/zyyoona7/picker/ex/WheelHourView$HourType;", "setHourType", "(Lcom/zyyoona7/picker/ex/WheelHourView$HourType;)V", "dataHeight", "I", "currentOffsetCount", "currentOffsetYDirection", "Lkotlin/ranges/l;", "hourRange", "Lkotlin/ranges/l;", "Luk/b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "HourType", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class WheelHourView extends WheelView {
    @Nullable
    private b amPmChangedListener;
    private int currentOffsetCount;
    private int currentOffsetYDirection;
    private int dataHeight;
    @NotNull
    private l hourRange;
    @NotNull
    private HourType hourType;
    private boolean is24Hour;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/zyyoona7/picker/ex/WheelHourView$HourType;", "", "(Ljava/lang/String;I)V", "DEFAULT", "AM", "PM", "libtpdesign_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum HourType {
        DEFAULT,
        AM,
        PM
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WheelHourView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WheelHourView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WheelHourView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.is24Hour = true;
        this.hourType = HourType.DEFAULT;
        this.currentOffsetYDirection = 1;
        this.hourRange = u.n2(0, 24);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.WheelHourView);
            f0.o(obtainStyledAttributes, "context.obtainStyledAttr….styleable.WheelHourView)");
            set24Hour(obtainStyledAttributes.getBoolean(b.q.WheelHourView_wv_is24Hour, true));
            int i11 = obtainStyledAttributes.getInt(b.q.WheelHourView_wv_selectedHour, 1);
            int i12 = obtainStyledAttributes.getInt(b.q.WheelHourView_wv_minSelectedHour, -1);
            int i13 = obtainStyledAttributes.getInt(b.q.WheelHourView_wv_maxSelectedHour, -1);
            obtainStyledAttributes.recycle();
            initSelectedPositionAndRange(WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i12), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i13), false, 2, (Object) null));
        }
        updateHourData();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WheelHourView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final int calculateDataHeight() {
        return getItemHeight() * getItemCount();
    }

    public static /* synthetic */ void setSelectedHour$default(WheelHourView wheelHourView, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z10 = false;
        }
        if ((i12 & 4) != 0) {
            i11 = 250;
        }
        wheelHourView.setSelectedHour(i10, z10, i11);
    }

    public static /* synthetic */ void setSelectedHourRange$default(WheelHourView wheelHourView, int i10, int i11, WheelView.OverRangeMode overRangeMode, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            overRangeMode = WheelView.OverRangeMode.NORMAL;
        }
        wheelHourView.setSelectedHourRange(i10, i11, overRangeMode);
    }

    private final void updateHourData() {
        ArrayList arrayList = new ArrayList();
        updateHourRange();
        l lVar = this.hourRange;
        int m10 = lVar.m();
        int n10 = lVar.n();
        if (m10 <= n10) {
            while (true) {
                arrayList.add((this.is24Hour || m10 != 0) ? Integer.valueOf(m10) : 12);
                if (m10 == n10) {
                    break;
                }
                m10++;
            }
        }
        setData(arrayList);
        this.dataHeight = calculateDataHeight();
    }

    private final void updateHourRange() {
        this.hourRange = this.is24Hour ? u.n2(0, 24) : new l(0, 11);
    }

    @NotNull
    public final HourType getHourType() {
        return this.hourType;
    }

    public int indexOf(@Nullable Object obj, boolean z10) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        boolean z11 = false;
        if (!this.is24Hour && f0.g(obj, 12)) {
            return 0;
        }
        l lVar = this.hourRange;
        int m10 = lVar.m();
        int n10 = lVar.n();
        Number number = (Number) obj;
        int intValue = number.intValue();
        if (m10 <= intValue && intValue <= n10) {
            z11 = true;
        }
        if (z11) {
            return number.intValue();
        }
        return -1;
    }

    public final boolean is24Hour() {
        return this.is24Hour;
    }

    /* access modifiers changed from: protected */
    public void onWheelScrollChanged(int i10) {
        super.onWheelScrollChanged(i10);
        if (!this.is24Hour || isCyclic()) {
            if (this.hourType == HourType.DEFAULT) {
                this.hourType = HourType.AM;
            }
            if (this.dataHeight <= 0) {
                this.dataHeight = calculateDataHeight();
            }
            if (this.dataHeight != 0) {
                int itemHeight = (i10 < 0 ? getItemHeight() + i10 : i10) / this.dataHeight;
                boolean z10 = true;
                int i11 = i10 >= 0 ? 1 : -1;
                if (this.currentOffsetCount != itemHeight || this.currentOffsetYDirection != i11) {
                    this.currentOffsetYDirection = i11;
                    this.currentOffsetCount = itemHeight;
                    HourType hourType2 = this.hourType;
                    HourType hourType3 = HourType.AM;
                    HourType hourType4 = hourType2 == hourType3 ? HourType.PM : hourType3;
                    this.hourType = hourType4;
                    uk.b bVar = this.amPmChangedListener;
                    if (bVar != null) {
                        if (hourType4 != hourType3) {
                            z10 = false;
                        }
                        bVar.c(this, z10);
                    }
                }
            }
        }
    }

    public final void set24Hour(boolean z10) {
        if (z10 != this.is24Hour) {
            this.is24Hour = z10;
            updateHourData();
        }
    }

    public final void setHourType(@NotNull HourType hourType2) {
        f0.p(hourType2, "<set-?>");
        this.hourType = hourType2;
    }

    public final void setOnAmPmChangedListener(@Nullable uk.b bVar) {
        this.amPmChangedListener = bVar;
    }

    @JvmOverloads
    public final void setSelectedHour(int i10) {
        setSelectedHour$default(this, i10, false, 0, 6, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedHour(int i10, boolean z10) {
        setSelectedHour$default(this, i10, z10, 0, 4, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedHour(int i10, boolean z10, int i11) {
        setSelectedPosition(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), z10, i11);
    }

    @JvmOverloads
    public final void setSelectedHourRange(int i10, int i11) {
        setSelectedHourRange$default(this, i10, i11, (WheelView.OverRangeMode) null, 4, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedHourRange(int i10, int i11, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(overRangeMode, "overRangeMode");
        setSelectableRange(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null), overRangeMode);
    }
}
