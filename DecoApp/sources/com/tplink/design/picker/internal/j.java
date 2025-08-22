package com.tplink.design.picker.internal;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.tplink.design.picker.TPTimePeriodPickerView;
import com.zyyoona7.wheel.WheelView;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ \u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/design/picker/internal/j;", "", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "Lkotlin/d1;", "a", "Lcom/tplink/design/picker/TPTimePeriodPickerView;", "Lcom/tplink/design/picker/TPTimePeriodPickerView;", "view", "<init>", "(Lcom/tplink/design/picker/TPTimePeriodPickerView;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class j {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final TPTimePeriodPickerView f46603a;

    public j(@NotNull TPTimePeriodPickerView tPTimePeriodPickerView) {
        f0.p(tPTimePeriodPickerView, "view");
        this.f46603a = tPTimePeriodPickerView;
    }

    public final void a(@Nullable AttributeSet attributeSet, int i10, int i11) {
        TypedArray obtainStyledAttributes = this.f46603a.getContext().obtainStyledAttributes(attributeSet, b.q.TimePickerView, i10, i11);
        f0.o(obtainStyledAttributes, "view.context.obtainStyle…efStyleAttr, defStyleRes)");
        this.f46603a.setVisibleItems(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_visibleItems, 5));
        TPTimePeriodPickerView tPTimePeriodPickerView = this.f46603a;
        int i12 = b.q.TimePickerView_tpv_textSize;
        WheelView.a aVar = WheelView.Companion;
        tPTimePeriodPickerView.setTextSize(obtainStyledAttributes.getDimensionPixelSize(i12, aVar.k()));
        this.f46603a.setTextPadding(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_textPadding, aVar.j()));
        this.f46603a.setRightTextGravity(aVar.e(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_rightTextGravity, 0)));
        this.f46603a.setRightTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_rightTextSize, aVar.k()));
        this.f46603a.setRightTextMarginLeft(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_rightTextMarginLeft, aVar.j()));
        this.f46603a.setRightTextColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_rightTextColor, -16777216));
        this.f46603a.setNormalTextColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_normalTextColor, WheelView.DEFAULT_NORMAL_TEXT_COLOR));
        this.f46603a.setSelectedTextColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_selectedTextColor, -16777216));
        this.f46603a.setShowDivider(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_showDivider, false));
        this.f46603a.setDividerType(aVar.c(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_dividerType, 0)));
        this.f46603a.setDividerColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_dividerColor, -16777216));
        this.f46603a.setDividerHeight(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_dividerHeight, aVar.g()));
        this.f46603a.setWheelDividerPadding(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_dividerPadding, aVar.j()));
        this.f46603a.setDividerOffsetY(obtainStyledAttributes.getDimensionPixelOffset(b.q.TimePickerView_tpv_dividerOffsetY, 0));
        CharSequence text = obtainStyledAttributes.getText(b.q.TimePickerView_tpv_hourRightText);
        String str = "";
        if (text == null) {
            text = str;
        }
        String str2 = (String) text;
        CharSequence text2 = obtainStyledAttributes.getText(b.q.TimePickerView_tpv_minuteRightText);
        if (text2 != null) {
            str = text2;
        }
        this.f46603a.setHourRightText(str2);
        this.f46603a.setMinuteRightText(str);
        this.f46603a.setShowCurtain(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_showCurtain, false));
        obtainStyledAttributes.recycle();
    }
}
