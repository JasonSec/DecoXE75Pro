package com.tplink.tpm5.component.more.voip.voicemail.view;

import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.voicemail.viewmodel.h;
import gk.jt;
import java.util.Objects;
import nk.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class VoiceSettingInputFragment extends BaseMvvmModalSheet<jt> {

    /* renamed from: x2  reason: collision with root package name */
    public static final String f69183x2 = "title";

    /* renamed from: y2  reason: collision with root package name */
    public static final String f69184y2 = "input";
    private int V1 = 5;

    /* renamed from: b2  reason: collision with root package name */
    private int f69185b2 = 60;

    /* renamed from: i2  reason: collision with root package name */
    private String f69186i2;

    /* renamed from: v2  reason: collision with root package name */
    private h f69187v2;

    /* renamed from: w2  reason: collision with root package name */
    private TPTopBar f69188w2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            VoiceSettingInputFragment.this.y3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A3() {
        int i10;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("title");
            D2(string);
            String string2 = arguments.getString(f69184y2);
            this.f69186i2 = string2;
            ((jt) this.Y).f83058b.setText(string2);
            if (getString(R.string.telephony_voice_mail_setting_no_answer_time).equals(string)) {
                ((jt) this.Y).f83060d.setText(R.string.telephony_voice_mail_setting_no_answer_time_sub_title);
                ((jt) this.Y).f83058b.setHelperText(getResources().getString(R.string.telephony_voice_mail_setting_no_answer_time_illusion));
                this.V1 = 5;
                i10 = 60;
            } else {
                ((jt) this.Y).f83060d.setText(R.string.telephony_voice_mail_setting_mail_duration_sub_title);
                ((jt) this.Y).f83058b.setHelperText(getResources().getString(R.string.telephony_voice_mail_setting_mail_duration_illusion));
                this.V1 = 20;
                i10 = 120;
            }
            this.f69185b2 = i10;
        }
    }

    private void B3() {
        ((jt) this.Y).f83058b.addTextChangedListener(new a());
        if (((jt) this.Y).f83058b.getEditText() != null) {
            ((jt) this.Y).f83058b.getEditText().setSelection(((jt) this.Y).f83058b.getEditText().length());
        }
        b.A(requireActivity(), requireDialog(), ((jt) this.Y).f83058b.getEditText());
        EditText editText = ((jt) this.Y).f83058b.getEditText();
        Objects.requireNonNull(editText);
        editText.setImeOptions(6);
        EditText editText2 = ((jt) this.Y).f83058b.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText3 = ((jt) this.Y).f83058b.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnEditorActionListener(new p0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean C3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        z3();
        return false;
    }

    public static VoiceSettingInputFragment D3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("title", str);
        bundle.putString(f69184y2, str2);
        VoiceSettingInputFragment voiceSettingInputFragment = new VoiceSettingInputFragment();
        voiceSettingInputFragment.setArguments(bundle);
        return voiceSettingInputFragment;
    }

    /* access modifiers changed from: private */
    public void E3(Boolean bool) {
        int i10 = 0;
        this.f69188w2.setEndOptionLoadingIndicatorVisible(bool == null);
        if (bool != null) {
            EditText editText = ((jt) this.Y).f83058b.getEditText();
            Objects.requireNonNull(editText);
            editText.setFocusable(true);
            EditText editText2 = ((jt) this.Y).f83058b.getEditText();
            Objects.requireNonNull(editText2);
            editText2.setFocusableInTouchMode(true);
            if (bool.booleanValue()) {
                dismiss();
                return;
            }
            Dialog dialog = getDialog();
            String string = getString(R.string.common_save_failed);
            if (W0() != null) {
                i10 = W0().getMeasuredHeight();
            }
            b.B(dialog, string, i10);
        }
    }

    private void F3() {
        this.f69187v2.l().j(getViewLifecycleOwner(), new o0(this));
    }

    private boolean x3() {
        int i10;
        Resources resources;
        try {
            int parseInt = Integer.parseInt(((jt) this.Y).f83058b.getText().trim());
            if (parseInt < this.V1 || parseInt > this.f69185b2) {
                h2(Boolean.FALSE);
                TPTextField tPTextField = ((jt) this.Y).f83058b;
                if (this.V1 == 5) {
                    resources = getResources();
                    i10 = R.string.telephony_voice_mail_setting_no_answer_time_illusion;
                } else {
                    resources = getResources();
                    i10 = R.string.telephony_voice_mail_setting_mail_duration_illusion;
                }
                tPTextField.setError((CharSequence) resources.getString(i10));
                return false;
            }
            h2(Boolean.valueOf(!String.valueOf(parseInt).equals(this.f69186i2)));
            ((jt) this.Y).f83058b.setError((CharSequence) null);
            return true;
        } catch (NumberFormatException unused) {
            td.a.A("stringToInt NumberFormatException");
            return false;
        }
    }

    /* access modifiers changed from: private */
    public void y3() {
        int i10;
        String str;
        TPTextField tPTextField;
        int i11;
        Resources resources;
        try {
            i10 = Integer.parseInt(((jt) this.Y).f83058b.getText().trim());
        } catch (NumberFormatException unused) {
            td.a.A("stringToInt NumberFormatException");
            i10 = -1;
        }
        if (i10 > this.f69185b2) {
            h2(Boolean.FALSE);
            tPTextField = ((jt) this.Y).f83058b;
            if (this.V1 == 5) {
                resources = getResources();
                i11 = R.string.telephony_voice_mail_setting_no_answer_time_illusion;
            } else {
                resources = getResources();
                i11 = R.string.telephony_voice_mail_setting_mail_duration_illusion;
            }
            str = resources.getString(i11);
        } else {
            h2(Boolean.valueOf(!String.valueOf(i10).equals(this.f69186i2)));
            tPTextField = ((jt) this.Y).f83058b;
            str = null;
        }
        tPTextField.setError((CharSequence) str);
    }

    /* access modifiers changed from: private */
    public void z3() {
        int i10;
        if (x3()) {
            try {
                i10 = Integer.parseInt(((jt) this.Y).f83058b.getText().trim());
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
                i10 = 0;
            }
            EditText editText = ((jt) this.Y).f83058b.getEditText();
            Objects.requireNonNull(editText);
            editText.setFocusable(false);
            EditText editText2 = ((jt) this.Y).f83058b.getEditText();
            Objects.requireNonNull(editText2);
            editText2.setFocusableInTouchMode(false);
            if (this.V1 == 5) {
                this.f69187v2.x(i10);
            } else {
                this.f69187v2.v(i10);
            }
        }
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f69188w2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@androidx.annotation.Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.telephony_voice_mail_setting_mail_duration));
        o2(Integer.valueOf(R.string.common_save));
        h2(bool);
        S1(Integer.valueOf(R.layout.sheet_voice_setting_input));
        m2(new q0(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@androidx.annotation.Nullable Bundle bundle) {
        this.f69187v2 = (h) new w0((a1) this, (w0.b) new i((Fragment) this)).a(h.class);
        A3();
        B3();
        F3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public jt G2(@NonNull View view, @androidx.annotation.Nullable Bundle bundle) {
        return jt.a(view);
    }
}
