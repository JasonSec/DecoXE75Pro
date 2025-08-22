package com.tplink.tpm5.component.more.sms.view;

import android.os.Bundle;
import android.telephony.SmsMessage;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.design.toast.TPToast;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsSendParams;
import com.tplink.tpm5.component.more.sms.viewmodel.q;
import gk.ns;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;

public class SmsEditFragment extends BaseMvvmModalSheet<ns> {

    /* renamed from: w2  reason: collision with root package name */
    private static final String f65044w2 = "\\+?\\d+";

    /* renamed from: x2  reason: collision with root package name */
    protected static final String f65045x2 = "boxType";

    /* renamed from: y2  reason: collision with root package name */
    protected static final String f65046y2 = "number";
    private c V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f65047b2;

    /* renamed from: i2  reason: collision with root package name */
    private q f65048i2;

    /* renamed from: v2  reason: collision with root package name */
    private TPTopBar f65049v2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            SmsEditFragment.this.F3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            try {
                if (SmsMessage.calculateLength(editable, false)[3] == 3) {
                    ((ns) SmsEditFragment.this.Y).f83971c.setCounterMaxLength(335);
                } else {
                    ((ns) SmsEditFragment.this.Y).f83971c.setCounterMaxLength(765);
                }
            } catch (SecurityException e10) {
                td.a.e("smsContentEdit", e10.toString());
                ((ns) SmsEditFragment.this.Y).f83971c.setCounterMaxLength(335);
            }
            if (editable.length() > ((ns) SmsEditFragment.this.Y).f83971c.getCounterMaxLength()) {
                tPTextField = ((ns) SmsEditFragment.this.Y).f83971c;
                str = SmsEditFragment.this.getString(R.string.sms_content_count_limit_exceeded);
            } else {
                tPTextField = ((ns) SmsEditFragment.this.Y).f83971c;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            SmsEditFragment.this.F3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface c {
        void a();
    }

    private boolean E3(String str) {
        return Pattern.compile(f65044w2).matcher(str).matches() && str.length() <= 21;
    }

    /* access modifiers changed from: private */
    public void F3() {
        Boolean bool;
        boolean z10 = true;
        if (((ns) this.Y).f83973e.isEnabled()) {
            if (TextUtils.isEmpty(((ns) this.Y).f83973e.getText()) || !E3(((ns) this.Y).f83973e.getText()) || TextUtils.isEmpty(((ns) this.Y).f83971c.getText()) || ((ns) this.Y).f83971c.getText().length() > ((ns) this.Y).f83971c.getCounterMaxLength()) {
                z10 = false;
            }
            bool = Boolean.valueOf(z10);
        } else {
            bool = Boolean.valueOf(!TextUtils.isEmpty(((ns) this.Y).f83971c.getText()));
        }
        h2(bool);
    }

    /* access modifiers changed from: private */
    public void H3(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public void I3(Integer num) {
        if (num == null) {
            this.f65049v2.setEndOptionLoadingIndicatorVisible(true);
            return;
        }
        this.f65049v2.setEndOptionLoadingIndicatorVisible(false);
        o2(Integer.valueOf(R.string.common_send));
        int intValue = num.intValue();
        if (intValue != 0) {
            R3(getString(intValue != 4 ? intValue != 6 ? intValue != 9 ? intValue != 12 ? intValue != 15 ? R.string.sms_send_error_code_unknown : R.string.sms_send_error_code_capacity : R.string.sms_send_timeout_tip : R.string.sms_send_error_code_network : R.string.sms_send_error_code_sim : R.string.sms_send_error_code_memory));
            return;
        }
        i2(Boolean.TRUE);
        TPToast.r(requireContext(), new e());
        c cVar = this.V1;
        if (cVar != null) {
            cVar.a();
        }
        dismiss();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x006e, code lost:
        if (((gk.ns) r4.Y).f83973e.getEditText() != null) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0070, code lost:
        ((gk.ns) r4.Y).f83973e.getEditText().requestFocus();
        r0 = requireActivity();
        r2 = requireDialog();
        r3 = ((gk.ns) r4.Y).f83973e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0096, code lost:
        if (((gk.ns) r4.Y).f83973e.getEditText() != null) goto L_0x0070;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void J3() {
        /*
            r4 = this;
            android.os.Bundle r0 = r4.getArguments()
            r1 = 2131959537(0x7f131ef1, float:1.9555717E38)
            if (r0 == 0) goto L_0x008c
            java.lang.String r2 = "boxType"
            java.lang.String r2 = r0.getString(r2)
            if (r2 == 0) goto L_0x0064
            java.lang.String r3 = "number"
            java.lang.String r0 = r0.getString(r3)
            T r3 = r4.Y
            gk.ns r3 = (gk.ns) r3
            com.tplink.design.text.TPTextField r3 = r3.f83973e
            r3.setText(r0)
            java.lang.String r0 = "inbox"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0035
            T r0 = r4.Y
            gk.ns r0 = (gk.ns) r0
            com.tplink.design.text.TPTextField r0 = r0.f83973e
            r1 = 0
            r0.setEnabled(r1)
            r1 = 2131959540(0x7f131ef4, float:1.9555723E38)
        L_0x0035:
            T r0 = r4.Y
            gk.ns r0 = (gk.ns) r0
            com.tplink.design.text.TPTextField r0 = r0.f83971c
            android.widget.EditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x0099
            T r0 = r4.Y
            gk.ns r0 = (gk.ns) r0
            com.tplink.design.text.TPTextField r0 = r0.f83971c
            android.widget.EditText r0 = r0.getEditText()
            r0.requestFocus()
            androidx.fragment.app.FragmentActivity r0 = r4.requireActivity()
            android.app.Dialog r2 = r4.requireDialog()
            T r3 = r4.Y
            gk.ns r3 = (gk.ns) r3
            com.tplink.design.text.TPTextField r3 = r3.f83971c
        L_0x005c:
            android.widget.EditText r3 = r3.getEditText()
            nk.b.A(r0, r2, r3)
            goto L_0x0099
        L_0x0064:
            T r0 = r4.Y
            gk.ns r0 = (gk.ns) r0
            com.tplink.design.text.TPTextField r0 = r0.f83973e
            android.widget.EditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x0099
        L_0x0070:
            T r0 = r4.Y
            gk.ns r0 = (gk.ns) r0
            com.tplink.design.text.TPTextField r0 = r0.f83973e
            android.widget.EditText r0 = r0.getEditText()
            r0.requestFocus()
            androidx.fragment.app.FragmentActivity r0 = r4.requireActivity()
            android.app.Dialog r2 = r4.requireDialog()
            T r3 = r4.Y
            gk.ns r3 = (gk.ns) r3
            com.tplink.design.text.TPTextField r3 = r3.f83973e
            goto L_0x005c
        L_0x008c:
            T r0 = r4.Y
            gk.ns r0 = (gk.ns) r0
            com.tplink.design.text.TPTextField r0 = r0.f83973e
            android.widget.EditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x0099
            goto L_0x0070
        L_0x0099:
            T r0 = r4.Y
            gk.ns r0 = (gk.ns) r0
            com.tplink.design.text.TPTextField r0 = r0.f83973e
            com.tplink.tpm5.component.more.sms.view.SmsEditFragment$a r2 = new com.tplink.tpm5.component.more.sms.view.SmsEditFragment$a
            r2.<init>()
            r0.addTextChangedListener(r2)
            T r0 = r4.Y
            gk.ns r0 = (gk.ns) r0
            com.tplink.design.text.TPTextField r0 = r0.f83971c
            com.tplink.tpm5.component.more.sms.view.SmsEditFragment$b r2 = new com.tplink.tpm5.component.more.sms.view.SmsEditFragment$b
            r2.<init>()
            r0.addTextChangedListener(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r4.C2(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.sms.view.SmsEditFragment.J3():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(TPModalBottomSheet tPModalBottomSheet) {
        O3();
    }

    public static SmsEditFragment M3() {
        return new SmsEditFragment();
    }

    public static SmsEditFragment N3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(f65045x2, str);
        bundle.putString("number", str2);
        SmsEditFragment smsEditFragment = new SmsEditFragment();
        smsEditFragment.setArguments(bundle);
        return smsEditFragment;
    }

    private void O3() {
        this.f65048i2.M(new SmsSendParams(((ns) this.Y).f83971c.getText(), ((ns) this.Y).f83973e.getText(), System.currentTimeMillis() / 1000));
    }

    private void R3(String str) {
        nk.b.B(getDialog(), str, W0() != null ? W0().getMeasuredHeight() : 0);
    }

    private void S3() {
        this.f65048i2.t().j(getViewLifecycleOwner(), new c(this));
        this.f65048i2.s().j(getViewLifecycleOwner(), new d(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: D3 */
    public ns G2(@NonNull View view, @Nullable Bundle bundle) {
        return ns.a(view);
    }

    /* access modifiers changed from: protected */
    public Class<? extends q> G3() {
        return q.class;
    }

    public void L1(@NotNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f65049v2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        h2(Boolean.FALSE);
        C2(Integer.valueOf(R.string.sms_new_message));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_send));
        V1(new f(this));
        S1(Integer.valueOf(R.layout.sheet_sms_edit));
    }

    public void P3(c cVar) {
        this.V1 = cVar;
    }

    public void Q3(c cVar) {
        this.f65047b2 = cVar;
    }

    public void dismiss() {
        c cVar = this.f65047b2;
        if (cVar != null) {
            cVar.a();
        }
        super.dismiss();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f65048i2 = (q) new w0((a1) this, (w0.b) new i((Fragment) this)).a(G3());
        J3();
        S3();
    }
}
