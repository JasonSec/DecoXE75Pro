package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.a0;
import com.google.android.material.internal.j0;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;
import v2.a;

class ChipTextInputComboView extends FrameLayout implements Checkable {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Chip f25295a;

    /* renamed from: b  reason: collision with root package name */
    private final TextInputLayout f25296b;

    /* renamed from: c  reason: collision with root package name */
    private final EditText f25297c;

    /* renamed from: d  reason: collision with root package name */
    private TextWatcher f25298d;

    /* renamed from: e  reason: collision with root package name */
    private TextView f25299e;

    private class b extends a0 {

        /* renamed from: b  reason: collision with root package name */
        private static final String f25300b = "00";

        private b() {
        }

        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f25295a.setText(ChipTextInputComboView.this.d(f25300b));
                return;
            }
            String a10 = ChipTextInputComboView.this.d(editable);
            Chip b10 = ChipTextInputComboView.this.f25295a;
            if (TextUtils.isEmpty(a10)) {
                a10 = ChipTextInputComboView.this.d(f25300b);
            }
            b10.setText(a10);
        }
    }

    public ChipTextInputComboView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ChipTextInputComboView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip2 = (Chip) from.inflate(a.k.material_time_chip, this, false);
        this.f25295a = chip2;
        chip2.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(a.k.material_time_input, this, false);
        this.f25296b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f25297c = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.f25298d = bVar;
        editText.addTextChangedListener(bVar);
        k();
        addView(chip2);
        addView(textInputLayout);
        this.f25299e = (TextView) findViewById(a.h.material_label);
        editText.setId(ViewCompat.D());
        ViewCompat.U1(this.f25299e, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }

    /* access modifiers changed from: private */
    public String d(CharSequence charSequence) {
        return TimeModel.b(getResources(), charSequence);
    }

    private void k() {
        this.f25297c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    public void c(InputFilter inputFilter) {
        InputFilter[] filters = this.f25297c.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        this.f25297c.setFilters(inputFilterArr);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public CharSequence e() {
        return this.f25295a.getText();
    }

    public TextInputLayout f() {
        return this.f25296b;
    }

    public void g(androidx.core.view.a aVar) {
        ViewCompat.B1(this.f25295a, aVar);
    }

    public void h(boolean z10) {
        this.f25297c.setCursorVisible(z10);
    }

    public void i(CharSequence charSequence) {
        this.f25299e.setText(charSequence);
    }

    public boolean isChecked() {
        return this.f25295a.isChecked();
    }

    public void j(CharSequence charSequence) {
        String d10 = d(charSequence);
        this.f25295a.setText(d10);
        if (!TextUtils.isEmpty(d10)) {
            this.f25297c.removeTextChangedListener(this.f25298d);
            this.f25297c.setText(d10);
            this.f25297c.addTextChangedListener(this.f25298d);
        }
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        k();
    }

    public void setChecked(boolean z10) {
        this.f25295a.setChecked(z10);
        int i10 = 0;
        this.f25297c.setVisibility(z10 ? 0 : 4);
        Chip chip2 = this.f25295a;
        if (z10) {
            i10 = 8;
        }
        chip2.setVisibility(i10);
        if (isChecked()) {
            j0.v(this.f25297c);
        }
    }

    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f25295a.setOnClickListener(onClickListener);
    }

    public void setTag(int i10, Object obj) {
        this.f25295a.setTag(i10, obj);
    }

    public void toggle() {
        this.f25295a.toggle();
    }
}
