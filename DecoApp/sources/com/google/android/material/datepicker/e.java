package com.google.android.material.datepicker;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class e implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText[] f23744a;

    public /* synthetic */ e(EditText[] editTextArr) {
        this.f23744a = editTextArr;
    }

    public final void onFocusChange(View view, boolean z10) {
        DateSelector.L0(this.f23744a, view, z10);
    }
}
