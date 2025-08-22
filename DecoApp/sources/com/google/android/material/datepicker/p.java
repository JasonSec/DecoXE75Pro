package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.internal.CheckableImageButton;
import cq.b;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import sb.c;
import sb.d;
import skin.support.content.res.e;
import skin.support.widget.m;

@SuppressLint({"RestrictedApi"})
public class p {

    /* renamed from: a  reason: collision with root package name */
    private static c f23760a;

    class a extends FragmentManager.m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MaterialDatePicker f23761a;

        a(MaterialDatePicker materialDatePicker) {
            this.f23761a = materialDatePicker;
        }

        public void k(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            super.k(fragmentManager, fragment);
            p.e(this.f23761a);
        }

        public void m(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
            super.m(fragmentManager, fragment, view, bundle);
            p.k(this.f23761a);
        }
    }

    private p() {
    }

    public static void d(FragmentManager fragmentManager, MaterialDatePicker<?> materialDatePicker) {
        a aVar = new a(materialDatePicker);
        fragmentManager.B1(aVar, false);
        materialDatePicker.addOnCancelListener(new n(fragmentManager, aVar));
        materialDatePicker.addOnDismissListener(new o(fragmentManager, aVar));
    }

    public static void e(MaterialDatePicker<?> materialDatePicker) {
        try {
            Field declaredField = materialDatePicker.getClass().getDeclaredField("calendar");
            declaredField.setAccessible(true);
            MaterialCalendar materialCalendar = (MaterialCalendar) declaredField.get(materialDatePicker);
            j(materialCalendar, (materialCalendar == null || materialCalendar.getView() == null) ? null : (RecyclerView) materialCalendar.getView().findViewById(b.h.mtrl_calendar_months));
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            e10.printStackTrace();
        }
    }

    private static void f(Context context, CalendarItemStyle calendarItemStyle, int i10) {
        if (i10 != 0) {
            m C = m.C(context, i10, b.o.MaterialCalendarItem);
            int s10 = C.s(b.o.MaterialCalendarItem_itemFillColor, 0);
            C.G();
            if (s10 != 0) {
                try {
                    Field declaredField = calendarItemStyle.getClass().getDeclaredField("backgroundColor");
                    declaredField.setAccessible(true);
                    declaredField.set(calendarItemStyle, e.f(context, s10));
                } catch (IllegalAccessException | NoSuchFieldException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    private static void g(Context context, CalendarItemStyle calendarItemStyle, int i10) {
        if (i10 != 0) {
            m C = m.C(context, i10, b.o.MaterialCalendarItem);
            int s10 = C.s(b.o.MaterialCalendarItem_itemStrokeColor, 0);
            int s11 = C.s(b.o.MaterialCalendarItem_itemTextColor, 0);
            C.G();
            if (s10 != 0) {
                try {
                    Field declaredField = calendarItemStyle.getClass().getDeclaredField("strokeColor");
                    declaredField.setAccessible(true);
                    declaredField.set(calendarItemStyle, e.f(context, s10));
                } catch (IllegalAccessException | NoSuchFieldException e10) {
                    e10.printStackTrace();
                }
            }
            if (s11 != 0) {
                try {
                    Field declaredField2 = calendarItemStyle.getClass().getDeclaredField("textColor");
                    declaredField2.setAccessible(true);
                    declaredField2.set(calendarItemStyle, e.f(context, s11));
                } catch (IllegalAccessException | NoSuchFieldException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    static a h(Context context) {
        a aVar = new a(context);
        i(context, aVar);
        return aVar;
    }

    private static void i(Context context, a aVar) {
        m C = m.C(context, com.google.android.material.resources.b.g(context, b.c.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), b.o.MaterialCalendar);
        int i10 = b.o.MaterialCalendar_rangeFillColor;
        int s10 = C.A(i10) ? C.s(i10, 0) : 0;
        int s11 = C.s(b.o.MaterialCalendar_daySelectedStyle, 0);
        int s12 = C.s(b.o.MaterialCalendar_yearSelectedStyle, 0);
        int s13 = C.s(b.o.MaterialCalendar_dayTodayStyle, 0);
        int s14 = C.s(b.o.MaterialCalendar_yearTodayStyle, 0);
        C.G();
        f(context, aVar.f23715b, s11);
        f(context, aVar.f23718e, s12);
        g(context, aVar.f23716c, s13);
        g(context, aVar.f23719f, s14);
        if (s10 != 0) {
            aVar.f23721h.setColor(e.f(context, s10).getDefaultColor());
        }
    }

    private static void j(MaterialCalendar<?> materialCalendar, RecyclerView recyclerView) throws NoSuchFieldException, IllegalAccessException {
        if (materialCalendar != null && recyclerView != null && (recyclerView.getAdapter() instanceof MonthsPagerAdapter)) {
            MonthsPagerAdapter monthsPagerAdapter = (MonthsPagerAdapter) recyclerView.getAdapter();
            Class<?> cls = monthsPagerAdapter.getClass();
            Context requireContext = materialCalendar.requireContext();
            Field declaredField = cls.getDeclaredField("onDayClickListener");
            declaredField.setAccessible(true);
            Field declaredField2 = MaterialCalendar.class.getDeclaredField("dayViewDecorator");
            declaredField2.setAccessible(true);
            DayViewDecorator dayViewDecorator = (DayViewDecorator) declaredField2.get(materialCalendar);
            Context context = requireContext;
            recyclerView.setAdapter(new s(context, materialCalendar.getDateSelector(), materialCalendar.getCalendarConstraints(), dayViewDecorator, (MaterialCalendar.l) declaredField.get(monthsPagerAdapter)));
            i(requireContext, materialCalendar.getCalendarStyle());
        }
    }

    public static void k(MaterialDatePicker<?> materialDatePicker) {
        try {
            Field declaredField = materialDatePicker.getClass().getDeclaredField("headerToggleButton");
            declaredField.setAccessible(true);
            CheckableImageButton checkableImageButton = (CheckableImageButton) declaredField.get(materialDatePicker);
            if (checkableImageButton != null) {
                checkableImageButton.setOnClickListener(new m(checkableImageButton, materialDatePicker));
            }
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            e10.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void n(CheckableImageButton checkableImageButton, MaterialDatePicker materialDatePicker, View view) {
        if (f23760a == null) {
            f23760a = new c();
        }
        if (!f23760a.b(d.b("com/google/android/material/datepicker/SkinMaterialDatePicker", "lambda$applyToggleSkin$2", new Object[]{view}))) {
            checkableImageButton.toggle();
            o(materialDatePicker);
            p(materialDatePicker, checkableImageButton);
            e(materialDatePicker);
        }
    }

    private static void o(MaterialDatePicker<?> materialDatePicker) {
        Class<?> cls = materialDatePicker.getClass();
        try {
            Field declaredField = cls.getDeclaredField("confirmButton");
            declaredField.setAccessible(true);
            Button button = (Button) declaredField.get(materialDatePicker);
            Field declaredField2 = cls.getDeclaredField("dateSelector");
            declaredField2.setAccessible(true);
            DateSelector dateSelector = (DateSelector) declaredField2.get(materialDatePicker);
            if (button != null && dateSelector != null) {
                button.setEnabled(dateSelector.m3());
            }
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            e10.printStackTrace();
        }
    }

    private static void p(MaterialDatePicker<?> materialDatePicker, CheckableImageButton checkableImageButton) {
        Class<?> cls = materialDatePicker.getClass();
        try {
            Method declaredMethod = cls.getDeclaredMethod("updateToggleContentDescription", new Class[]{CheckableImageButton.class});
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = cls.getDeclaredMethod("startPickerFragment", new Class[0]);
            declaredMethod2.setAccessible(true);
            declaredMethod.invoke(materialDatePicker, new Object[]{checkableImageButton});
            declaredMethod2.invoke(materialDatePicker, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            e10.printStackTrace();
        }
    }
}
