package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.google.android.material.resources.b;
import com.google.android.material.resources.c;
import v2.a;

final class a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final CalendarItemStyle f23714a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final CalendarItemStyle f23715b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final CalendarItemStyle f23716c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    final CalendarItemStyle f23717d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    final CalendarItemStyle f23718e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    final CalendarItemStyle f23719f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    final CalendarItemStyle f23720g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    final Paint f23721h;

    a(@NonNull Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(b.g(context, a.c.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), a.o.MaterialCalendar);
        this.f23714a = CalendarItemStyle.create(context, obtainStyledAttributes.getResourceId(a.o.MaterialCalendar_dayStyle, 0));
        this.f23720g = CalendarItemStyle.create(context, obtainStyledAttributes.getResourceId(a.o.MaterialCalendar_dayInvalidStyle, 0));
        this.f23715b = CalendarItemStyle.create(context, obtainStyledAttributes.getResourceId(a.o.MaterialCalendar_daySelectedStyle, 0));
        this.f23716c = CalendarItemStyle.create(context, obtainStyledAttributes.getResourceId(a.o.MaterialCalendar_dayTodayStyle, 0));
        ColorStateList a10 = c.a(context, obtainStyledAttributes, a.o.MaterialCalendar_rangeFillColor);
        this.f23717d = CalendarItemStyle.create(context, obtainStyledAttributes.getResourceId(a.o.MaterialCalendar_yearStyle, 0));
        this.f23718e = CalendarItemStyle.create(context, obtainStyledAttributes.getResourceId(a.o.MaterialCalendar_yearSelectedStyle, 0));
        this.f23719f = CalendarItemStyle.create(context, obtainStyledAttributes.getResourceId(a.o.MaterialCalendar_yearTodayStyle, 0));
        Paint paint = new Paint();
        this.f23721h = paint;
        paint.setColor(a10.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
