package com.tplink.tpm5.component.network.device.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.i9;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class DeviceLocationCustomFragment extends TPModalBottomSheet {

    /* renamed from: b1  reason: collision with root package name */
    private static final String f73416b1 = "location";
    /* access modifiers changed from: private */
    public i9 X;
    /* access modifiers changed from: private */
    public String Y;
    private b Z;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            boolean z10 = editable.toString().length() <= 64;
            DeviceLocationCustomFragment.this.h2(Boolean.valueOf(!TextUtils.isEmpty(editable.toString()) && !DeviceLocationCustomFragment.this.Y.equals(editable.toString()) && z10));
            DeviceLocationCustomFragment.this.X.f82635b.setError((CharSequence) z10 ? null : DeviceLocationCustomFragment.this.getString(R.string.vpn_server_ipsec_key_error, 1, 64));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface b {
        void a(String str);
    }

    /* access modifiers changed from: private */
    public void N2() {
        if (TextUtils.isEmpty(this.X.f82635b.getText()) || this.Y.equals(this.X.f82635b.getText())) {
            dismiss();
        } else {
            V2();
        }
    }

    private void O2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        h2(Boolean.FALSE);
        C2(Integer.valueOf(R.string.location_custom_location));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        w2(new x2(this));
        m2(new y2(this));
        S1(Integer.valueOf(R.layout.fragment_device_location_custom));
    }

    private void P2() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.Y = arguments.getString(f73416b1, "");
        }
        if (!TextUtils.isEmpty(this.Y)) {
            this.X.f82635b.setText(this.Y);
            this.X.f82635b.getEditText().setSelection(this.Y.length());
        }
        this.X.f82635b.addTextChangedListener(new a());
        nk.b.A(requireActivity(), requireDialog(), this.X.f82635b.getEditText());
        if (this.X.f82635b.getEditText() != null) {
            this.X.f82635b.getEditText().setImeOptions(6);
            this.X.f82635b.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
            this.X.f82635b.getEditText().setOnEditorActionListener(new w2(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2() {
        b bVar = this.Z;
        if (bVar != null) {
            bVar.a(this.X.f82635b.getText());
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean R2(TextView textView, int i10, KeyEvent keyEvent) {
        b bVar;
        if (6 != i10 || !Boolean.TRUE.equals(a1()) || (bVar = this.Z) == null) {
            return false;
        }
        bVar.a(this.X.f82635b.getText());
        dismiss();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(DialogInterface dialogInterface, int i10) {
        dismiss();
    }

    public static DeviceLocationCustomFragment T2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f73416b1, str);
        DeviceLocationCustomFragment deviceLocationCustomFragment = new DeviceLocationCustomFragment();
        deviceLocationCustomFragment.setArguments(bundle);
        return deviceLocationCustomFragment;
    }

    private void V2() {
        new x2.b(getContext()).B(R.string.common_leave, new z2(this)).r(R.string.common_stay, (DialogInterface.OnClickListener) null).m(R.string.advanced_change_alert_message).O();
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        this.X = i9.a(view);
        P2();
    }

    public void U2(b bVar) {
        this.Z = bVar;
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        N2();
        return true;
    }

    public void onCreate(@androidx.annotation.Nullable Bundle bundle) {
        super.onCreate(bundle);
        O2();
    }
}
