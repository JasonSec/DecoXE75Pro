package com.tplink.tpm5.component.more.voip.voicemail.view;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailSettingBean;
import com.tplink.tpm5.component.more.voip.voicemail.viewmodel.h;
import gk.ht;
import java.util.Objects;
import nk.b;
import org.jetbrains.annotations.NotNull;

public class VoiceRemoteAccessFragment extends BaseMvvmModalSheet<ht> {

    /* renamed from: v2  reason: collision with root package name */
    public static final String f69179v2 = "remote_access";
    private h V1;

    /* renamed from: b2  reason: collision with root package name */
    private TPTopBar f69180b2;

    /* renamed from: i2  reason: collision with root package name */
    private VoiceMailSettingBean.RemoteAccess f69181i2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (((ht) VoiceRemoteAccessFragment.this.Y).f82527b.getText().trim().matches("[0-9]{0,8}")) {
                ((ht) VoiceRemoteAccessFragment.this.Y).f82527b.setError((CharSequence) null);
                VoiceRemoteAccessFragment voiceRemoteAccessFragment = VoiceRemoteAccessFragment.this;
                voiceRemoteAccessFragment.h2(Boolean.valueOf(voiceRemoteAccessFragment.H3()));
                return;
            }
            VoiceRemoteAccessFragment.this.h2(Boolean.FALSE);
            ((ht) VoiceRemoteAccessFragment.this.Y).f82527b.setError((CharSequence) VoiceRemoteAccessFragment.this.getString(R.string.quicksetup_sim_pin_code_invalid_note));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void E3() {
        if (((ht) this.Y).f82527b.getText().trim().matches("[0-9]{4,8}")) {
            ((ht) this.Y).f82527b.setError((CharSequence) null);
            h2(Boolean.valueOf(H3()));
            return;
        }
        h2(Boolean.FALSE);
        ((ht) this.Y).f82527b.setError((CharSequence) getString(R.string.quicksetup_sim_pin_code_invalid_note));
    }

    private void F3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            VoiceMailSettingBean.RemoteAccess remoteAccess = (VoiceMailSettingBean.RemoteAccess) arguments.getSerializable(f69179v2);
            this.f69181i2 = remoteAccess;
            if (remoteAccess != null) {
                ((ht) this.Y).f82529d.getActionSwitch().setChecked(this.f69181i2.isEnable());
                ((ht) this.Y).f82527b.setText(this.f69181i2.getPin());
            }
        }
    }

    private void G3() {
        ((ht) this.Y).f82527b.addTextChangedListener(new a());
        EditText editText = ((ht) this.Y).f82527b.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new j0(this));
        if (((ht) this.Y).f82527b.getEditText() != null) {
            ((ht) this.Y).f82527b.getEditText().setSelection(((ht) this.Y).f82527b.getEditText().length());
        }
        EditText editText2 = ((ht) this.Y).f82527b.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeOptions(6);
        EditText editText3 = ((ht) this.Y).f82527b.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText4 = ((ht) this.Y).f82527b.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnEditorActionListener(new k0(this));
        ((ht) this.Y).f82529d.getActionSwitch().setOnUserCheckedChangeListener(new l0(this));
    }

    /* access modifiers changed from: private */
    public boolean H3() {
        return this.f69181i2.isEnable() != ((ht) this.Y).f82529d.getActionSwitch().isChecked() || !this.f69181i2.getPin().equals(((ht) this.Y).f82527b.getText().trim());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3() {
        if (!((ht) this.Y).f82527b.getText().trim().matches("[0-9]{4,8}")) {
            ((ht) this.Y).f82527b.setError((CharSequence) getString(R.string.quicksetup_sim_pin_code_invalid_note));
            h2(Boolean.FALSE);
            return;
        }
        this.V1.y(((ht) this.Y).f82529d.getActionSwitch().isChecked(), ((ht) this.Y).f82527b.getText().trim());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(View view, boolean z10) {
        if (!z10) {
            E3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean K3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        ((ht) this.Y).f82527b.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(CompoundButton compoundButton, boolean z10, boolean z11) {
        E3();
    }

    public static VoiceRemoteAccessFragment M3(VoiceMailSettingBean.RemoteAccess remoteAccess) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f69179v2, remoteAccess);
        VoiceRemoteAccessFragment voiceRemoteAccessFragment = new VoiceRemoteAccessFragment();
        voiceRemoteAccessFragment.setArguments(bundle);
        return voiceRemoteAccessFragment;
    }

    /* access modifiers changed from: private */
    public void N3(Boolean bool) {
        int i10 = 0;
        this.f69180b2.setEndOptionLoadingIndicatorVisible(bool == null);
        if (bool == null) {
            return;
        }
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

    private void O3() {
        this.V1.l().j(getViewLifecycleOwner(), new n0(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: D3 */
    public ht G2(@NonNull View view, @Nullable Bundle bundle) {
        return ht.a(view);
    }

    public void L1(@NotNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f69180b2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.telephony_voice_mail_setting_remote_access));
        o2(Integer.valueOf(R.string.common_save));
        h2(bool);
        S1(Integer.valueOf(R.layout.sheet_voice_remote_access));
        m2(new m0(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (h) new w0((a1) this, (w0.b) new i((Fragment) this)).a(h.class);
        G3();
        F3();
        O3();
    }
}
