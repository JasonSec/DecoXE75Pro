package com.tplink.tpm5.component.quicksetup.view.ap.step.devicesetting;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.jq;

public class MeshCustomLocationFragment extends BaseMvvmModalSheet<jq> {

    /* renamed from: i2  reason: collision with root package name */
    private static final String f76767i2 = "custom_name";
    private b V1;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public String f76768b2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            boolean z10 = editable != null && editable.toString().length() <= 64;
            MeshCustomLocationFragment.this.h2(Boolean.valueOf(editable != null && !editable.toString().isEmpty() && !editable.toString().equals(MeshCustomLocationFragment.this.f76768b2) && z10));
            ((jq) MeshCustomLocationFragment.this.Y).f83045b.setError((CharSequence) z10 ? null : MeshCustomLocationFragment.this.getString(R.string.vpn_server_ipsec_key_error, 1, 64));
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
    public /* synthetic */ boolean A3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !Boolean.TRUE.equals(a1())) {
            return false;
        }
        b bVar = this.V1;
        if (bVar != null) {
            bVar.a(((jq) this.Y).f83045b.getText());
        }
        dismiss();
        return false;
    }

    @NonNull
    public static MeshCustomLocationFragment B3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f76767i2, str);
        MeshCustomLocationFragment meshCustomLocationFragment = new MeshCustomLocationFragment();
        meshCustomLocationFragment.setArguments(bundle);
        return meshCustomLocationFragment;
    }

    private void y3() {
        String str = this.f76768b2;
        if (str != null && !str.isEmpty()) {
            ((jq) this.Y).f83045b.setText(this.f76768b2);
        }
        if (((jq) this.Y).f83045b.getEditText() != null) {
            ((jq) this.Y).f83045b.getEditText().setSelection(((jq) this.Y).f83045b.getText().length());
        }
        ((jq) this.Y).f83045b.addTextChangedListener(new a());
        if (((jq) this.Y).f83045b.getEditText() != null) {
            ((jq) this.Y).f83045b.getEditText().setImeOptions(6);
            ((jq) this.Y).f83045b.getEditText().setImeActionLabel(getString(R.string.common_done), 6);
            ((jq) this.Y).f83045b.getEditText().setOnEditorActionListener(new a(this));
        }
        com.tplink.libtputility.platform.a.u(getActivity(), requireDialog());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(TPModalBottomSheet tPModalBottomSheet) {
        b bVar = this.V1;
        if (bVar != null) {
            bVar.a(((jq) this.Y).f83045b.getText());
        }
        dismiss();
    }

    public void C3(b bVar) {
        this.V1 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.mesh_onboarding_custom_name));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        o2(Integer.valueOf(R.string.common_done));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_mesh_onboarding_device_setting_custom));
        V1(new b(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        if (getArguments() != null) {
            this.f76768b2 = getArguments().getString(f76767i2);
        }
        y3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public jq G2(@NonNull View view, @Nullable Bundle bundle) {
        return jq.a(view);
    }
}
