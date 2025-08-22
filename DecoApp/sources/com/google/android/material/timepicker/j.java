package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.core.view.accessibility.f0;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.a0;
import com.google.android.material.internal.j0;
import com.google.android.material.timepicker.TimePickerView;
import java.lang.reflect.Field;
import java.util.Locale;
import v2.a;

class j implements TimePickerView.f, g {

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f25419a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final TimeModel f25420b;

    /* renamed from: c  reason: collision with root package name */
    private final TextWatcher f25421c = new a();

    /* renamed from: d  reason: collision with root package name */
    private final TextWatcher f25422d = new b();

    /* renamed from: e  reason: collision with root package name */
    private final ChipTextInputComboView f25423e;

    /* renamed from: f  reason: collision with root package name */
    private final ChipTextInputComboView f25424f;

    /* renamed from: g  reason: collision with root package name */
    private final h f25425g;

    /* renamed from: h  reason: collision with root package name */
    private final EditText f25426h;

    /* renamed from: i  reason: collision with root package name */
    private final EditText f25427i;

    /* renamed from: j  reason: collision with root package name */
    private MaterialButtonToggleGroup f25428j;

    class a extends a0 {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    j.this.f25420b.p(0);
                    return;
                }
                j.this.f25420b.p(Integer.parseInt(editable.toString()));
            } catch (NumberFormatException unused) {
            }
        }
    }

    class b extends a0 {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    j.this.f25420b.n(0);
                    return;
                }
                j.this.f25420b.n(Integer.parseInt(editable.toString()));
            } catch (NumberFormatException unused) {
            }
        }
    }

    class c implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f25432b;

        c() {
        }

        public void onClick(View view) {
            if (this.f25432b == null) {
                this.f25432b = new sb.c();
            }
            if (!this.f25432b.b(sb.d.b("com/google/android/material/timepicker/TimePickerTextInputPresenter$3", "onClick", new Object[]{view}))) {
                j.this.e(((Integer) view.getTag(a.h.selection_type)).intValue());
            }
        }
    }

    class d extends a {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ TimeModel f25433e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, TimeModel timeModel) {
            super(context, i10);
            this.f25433e = timeModel;
        }

        public void C(View view, f0 f0Var) {
            super.C(view, f0Var);
            f0Var.d1(view.getResources().getString(this.f25433e.d(), new Object[]{String.valueOf(this.f25433e.f())}));
        }
    }

    class e extends a {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ TimeModel f25435e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(Context context, int i10, TimeModel timeModel) {
            super(context, i10);
            this.f25435e = timeModel;
        }

        public void C(View view, f0 f0Var) {
            super.C(view, f0Var);
            f0Var.d1(view.getResources().getString(a.m.material_minute_suffix, new Object[]{String.valueOf(this.f25435e.f25388e)}));
        }
    }

    public j(LinearLayout linearLayout, TimeModel timeModel) {
        this.f25419a = linearLayout;
        this.f25420b = timeModel;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(a.h.material_minute_text_input);
        this.f25423e = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(a.h.material_hour_text_input);
        this.f25424f = chipTextInputComboView2;
        int i10 = a.h.material_label;
        ((TextView) chipTextInputComboView.findViewById(i10)).setText(resources.getString(a.m.material_timepicker_minute));
        ((TextView) chipTextInputComboView2.findViewById(i10)).setText(resources.getString(a.m.material_timepicker_hour));
        int i11 = a.h.selection_type;
        chipTextInputComboView.setTag(i11, 12);
        chipTextInputComboView2.setTag(i11, 10);
        if (timeModel.f25386c == 0) {
            n();
        }
        c cVar = new c();
        chipTextInputComboView2.setOnClickListener(cVar);
        chipTextInputComboView.setOnClickListener(cVar);
        chipTextInputComboView2.c(timeModel.i());
        chipTextInputComboView.c(timeModel.k());
        this.f25426h = chipTextInputComboView2.f().getEditText();
        this.f25427i = chipTextInputComboView.f().getEditText();
        this.f25425g = new h(chipTextInputComboView2, chipTextInputComboView, timeModel);
        chipTextInputComboView2.g(new d(linearLayout.getContext(), a.m.material_hour_selection, timeModel));
        chipTextInputComboView.g(new e(linearLayout.getContext(), a.m.material_minute_selection, timeModel));
        b();
    }

    private void f() {
        this.f25426h.addTextChangedListener(this.f25422d);
        this.f25427i.addTextChangedListener(this.f25421c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
        if (z10) {
            this.f25420b.s(i10 == a.h.material_clock_period_pm_button ? 1 : 0);
        }
    }

    private void j() {
        this.f25426h.removeTextChangedListener(this.f25422d);
        this.f25427i.removeTextChangedListener(this.f25421c);
    }

    private static void l(EditText editText, @ColorInt int i10) {
        Class<TextView> cls = TextView.class;
        try {
            Context context = editText.getContext();
            Field declaredField = cls.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i11 = declaredField.getInt(editText);
            Field declaredField2 = cls.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(editText);
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            Drawable b10 = e.a.b(context, i11);
            b10.setColorFilter(i10, PorterDuff.Mode.SRC_IN);
            declaredField3.set(obj, new Drawable[]{b10, b10});
        } catch (Throwable unused) {
        }
    }

    private void m(TimeModel timeModel) {
        j();
        Locale locale = this.f25419a.getResources().getConfiguration().locale;
        String format = String.format(locale, TimeModel.f25382h, new Object[]{Integer.valueOf(timeModel.f25388e)});
        String format2 = String.format(locale, TimeModel.f25382h, new Object[]{Integer.valueOf(timeModel.f())});
        this.f25423e.j(format);
        this.f25424f.j(format2);
        f();
        o();
    }

    private void n() {
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f25419a.findViewById(a.h.material_clock_period_toggle);
        this.f25428j = materialButtonToggleGroup;
        materialButtonToggleGroup.b(new i(this));
        this.f25428j.setVisibility(0);
        o();
    }

    private void o() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f25428j;
        if (materialButtonToggleGroup != null) {
            materialButtonToggleGroup.e(this.f25420b.f25390g == 0 ? a.h.material_clock_period_am_button : a.h.material_clock_period_pm_button);
        }
    }

    public void a() {
        this.f25419a.setVisibility(0);
        e(this.f25420b.f25389f);
    }

    public void b() {
        f();
        m(this.f25420b);
        this.f25425g.a();
    }

    public void e(int i10) {
        this.f25420b.f25389f = i10;
        boolean z10 = true;
        this.f25423e.setChecked(i10 == 12);
        ChipTextInputComboView chipTextInputComboView = this.f25424f;
        if (i10 != 10) {
            z10 = false;
        }
        chipTextInputComboView.setChecked(z10);
        o();
    }

    public void g() {
        View focusedChild = this.f25419a.getFocusedChild();
        if (focusedChild != null) {
            j0.o(focusedChild);
        }
        this.f25419a.setVisibility(8);
    }

    public void h() {
        this.f25423e.setChecked(false);
        this.f25424f.setChecked(false);
    }

    public void invalidate() {
        m(this.f25420b);
    }

    public void k() {
        boolean z10 = true;
        this.f25423e.setChecked(this.f25420b.f25389f == 12);
        ChipTextInputComboView chipTextInputComboView = this.f25424f;
        if (this.f25420b.f25389f != 10) {
            z10 = false;
        }
        chipTextInputComboView.setChecked(z10);
    }
}
