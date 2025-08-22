package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;

class h implements TextView.OnEditorActionListener, View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    private final ChipTextInputComboView f25414a;

    /* renamed from: b  reason: collision with root package name */
    private final ChipTextInputComboView f25415b;

    /* renamed from: c  reason: collision with root package name */
    private final TimeModel f25416c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f25417d = false;

    h(ChipTextInputComboView chipTextInputComboView, ChipTextInputComboView chipTextInputComboView2, TimeModel timeModel) {
        this.f25414a = chipTextInputComboView;
        this.f25415b = chipTextInputComboView2;
        this.f25416c = timeModel;
    }

    private void b(EditText editText) {
        if (editText.getSelectionStart() == 0 && editText.length() == 2) {
            editText.getText().clear();
        }
    }

    private void c(int i10) {
        boolean z10 = true;
        this.f25415b.setChecked(i10 == 12);
        ChipTextInputComboView chipTextInputComboView = this.f25414a;
        if (i10 != 10) {
            z10 = false;
        }
        chipTextInputComboView.setChecked(z10);
        this.f25416c.f25389f = i10;
    }

    private boolean d(int i10, KeyEvent keyEvent, EditText editText) {
        Editable text = editText.getText();
        if (text == null) {
            return false;
        }
        if (i10 >= 7 && i10 <= 16 && keyEvent.getAction() == 1 && editText.getSelectionStart() == 2 && text.length() == 2) {
            c(12);
            return true;
        }
        b(editText);
        return false;
    }

    private boolean e(int i10, KeyEvent keyEvent, EditText editText) {
        if (i10 == 67 && keyEvent.getAction() == 0 && TextUtils.isEmpty(editText.getText())) {
            c(10);
            return true;
        }
        b(editText);
        return false;
    }

    public void a() {
        TextInputLayout f10 = this.f25414a.f();
        TextInputLayout f11 = this.f25415b.f();
        EditText editText = f10.getEditText();
        EditText editText2 = f11.getEditText();
        editText.setImeOptions(268435461);
        editText2.setImeOptions(268435462);
        editText.setOnEditorActionListener(this);
        editText.setOnKeyListener(this);
        editText2.setOnKeyListener(this);
    }

    public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        boolean z10 = i10 == 5;
        if (z10) {
            c(12);
        }
        return z10;
    }

    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (this.f25417d) {
            return false;
        }
        this.f25417d = true;
        EditText editText = (EditText) view;
        boolean e10 = this.f25416c.f25389f == 12 ? e(i10, keyEvent, editText) : d(i10, keyEvent, editText);
        this.f25417d = false;
        return e10;
    }
}
