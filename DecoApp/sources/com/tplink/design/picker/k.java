package com.tplink.design.picker;

import android.widget.CompoundButton;
import com.google.android.material.checkbox.MaterialCheckBox;

public final /* synthetic */ class k implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f46614a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialCheckBox f46615b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPWeekdayPickerView f46616c;

    public /* synthetic */ k(int i10, MaterialCheckBox materialCheckBox, TPWeekdayPickerView tPWeekdayPickerView) {
        this.f46614a = i10;
        this.f46615b = materialCheckBox;
        this.f46616c = tPWeekdayPickerView;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        TPWeekdayPickerView.J(this.f46614a, this.f46615b, this.f46616c, compoundButton, z10);
    }
}
