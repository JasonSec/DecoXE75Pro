package com.tplink.tpm5.component.account.security.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.accessibility.f0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfo;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.account.guide.view.LoginGuideContainerActivity;
import com.tplink.tpm5.component.account.security.bean.OperationType;
import com.tplink.tpm5.component.account.security.viewmodel.f;
import com.tplink.tpm5.component.account.security.viewmodel.v0;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.util.spannable.d;
import gk.ro;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.d1;
import sb.c;

public class VerificationCodeFragment extends BaseMvvmModalSheet<ro> {
    private static final String E3 = "current_email";
    private static final long E4 = 800;
    private static final int G5 = 24;
    private static final long M3 = 1000;
    private static final int M4 = 60;
    private static final int S4 = 6;

    /* renamed from: w3  reason: collision with root package name */
    private static final String f58821w3 = "operation_type";
    private f O2;
    private Runnable V1;
    private c V2;

    /* renamed from: b2  reason: collision with root package name */
    private int f58822b2 = 60;

    /* renamed from: i2  reason: collision with root package name */
    private String f58823i2;

    /* renamed from: v2  reason: collision with root package name */
    private String f58824v2;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f58825w2 = true;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public final List<TextView> f58826x2 = new ArrayList();

    /* renamed from: y2  reason: collision with root package name */
    private v0 f58827y2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            String str;
            TextView textView;
            char[] charArray = editable.toString().toCharArray();
            for (int i10 = 0; i10 < VerificationCodeFragment.this.f58826x2.size(); i10++) {
                if (i10 < charArray.length) {
                    textView = (TextView) VerificationCodeFragment.this.f58826x2.get(i10);
                    str = String.valueOf(charArray[i10]);
                } else {
                    textView = (TextView) VerificationCodeFragment.this.f58826x2.get(i10);
                    str = null;
                }
                textView.setText(str);
            }
            VerificationCodeFragment.this.H4(true);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EditText f58829a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ EditText f58830b;

        b(EditText editText, EditText editText2) {
            this.f58829a = editText;
            this.f58830b = editText2;
        }

        public void afterTextChanged(Editable editable) {
            if (!VerificationCodeFragment.this.e4()) {
                if (this.f58830b == null) {
                    EditText editText = this.f58829a;
                    editText.setSelection(editText.length());
                } else if (!TextUtils.isEmpty(this.f58829a.getText())) {
                    this.f58830b.requestFocus();
                }
                VerificationCodeFragment.this.z4(false);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            EditText editText;
            CharSequence charSequence2;
            if (i12 == 1 && charSequence.length() == 2) {
                if (i10 == 1) {
                    editText = this.f58829a;
                    charSequence2 = charSequence.subSequence(1, 2);
                } else {
                    editText = this.f58829a;
                    charSequence2 = charSequence.subSequence(0, 1);
                }
                editText.setText(charSequence2);
            }
        }
    }

    private void A4(@NonNull EditText editText, EditText editText2, EditText editText3) {
        editText.setImeOptions(6);
        editText.setOnEditorActionListener(new b2(this, editText));
        editText.setOnFocusChangeListener(new c2(editText));
        editText.addTextChangedListener(new b(editText, editText3));
        if (editText2 != null && !e4()) {
            editText.setOnKeyListener(new d2(editText, editText2));
        }
    }

    private void B4(int i10) {
        String str;
        x2.b bVar = new x2.b(requireContext());
        if (i10 == 1) {
            str = getString(R.string.mfa_request_limit_description_1);
        } else {
            str = getString(R.string.mfa_request_limit_description, 24);
        }
        bVar.n(str).d(false).B(R.string.common_ok, new a2(this)).O();
    }

    private void C4() {
        new x2.b(requireContext()).m(R.string.mfa_maybe_later_dialog).B(R.string.common_ok, new e2(this)).O();
    }

    private void D4() {
        new SetNewEmailFragment().show(getParentFragmentManager(), SetNewEmailFragment.class.getName());
    }

    private void E4() {
        new x2.b(requireContext()).m(R.string.mfa_session_time_out).d(false).B(R.string.common_ok, new m2(this)).O();
    }

    private void F4() {
        ((ro) this.Y).f85065l.setText(String.format(Locale.getDefault(), "%s (%ds)", new Object[]{getString(R.string.mfa_resend_code), 60}));
        ((ro) this.Y).f85065l.setVisibility(0);
        ((ro) this.Y).f85066m.setVisibility(8);
        U2().postDelayed(this.V1, 1000);
    }

    private void G4() {
        this.f58827y2.S().j(getViewLifecycleOwner(), new j2(this));
        this.f58827y2.T().j(getViewLifecycleOwner(), new k2(this));
        this.f58827y2.J().j(getViewLifecycleOwner(), new l2(this));
    }

    /* access modifiers changed from: private */
    public void H4(boolean z10) {
        int length = R3().length();
        boolean z11 = length == 6;
        if (z11) {
            length--;
        }
        int i10 = 0;
        while (i10 < this.f58826x2.size()) {
            TextView textView = this.f58826x2.get(i10);
            textView.setActivated(false);
            textView.setSelected(i10 == length && z10);
            i10++;
        }
        ((ro) this.Y).f85056c.setEnabled(d4());
        if (z11 && this.f58825w2 && ((ro) this.Y).f85056c.isEnabled()) {
            this.f58825w2 = false;
            Y3(((ro) this.Y).f85057d);
        }
    }

    private SpannableString Q3() {
        return d.H().p(requireContext(), R.string.mfa_technical_support_description, getString(R.string.common_technical_support), true, nk.b.t(this), nk.b.w(this), new x1(this));
    }

    @NonNull
    private String R3() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((ro) this.Y).f85058e.getText());
        sb2.append(((ro) this.Y).f85059f.getText());
        sb2.append(((ro) this.Y).f85060g.getText());
        sb2.append(((ro) this.Y).f85061h.getText());
        sb2.append(((ro) this.Y).f85062i.getText());
        sb2.append(((ro) this.Y).f85063j.getText());
        return new String(sb2);
    }

    /* access modifiers changed from: private */
    public void S3(List<CandidateTerminalInfo> list) {
        if (list == null) {
            ((ro) this.Y).f85056c.setInProgress(true);
            return;
        }
        com.tplink.design.dialog.b.u(requireContext(), Integer.valueOf(R.string.billing_success), (CharSequence) null);
        U2().postDelayed(new i2(this, list), E4);
    }

    /* access modifiers changed from: private */
    public void T3(@NonNull Integer num) {
        int i10;
        int intValue = num.intValue();
        if (intValue == -21001) {
            i10 = 1;
        } else if (intValue == -20681) {
            E4();
            return;
        } else if (intValue == -20662) {
            i10 = 24;
        } else if (intValue != 0) {
            nk.b.B(getDialog(), getString(R.string.common_failed), W0() != null ? W0().getMeasuredHeight() : 0);
            return;
        } else {
            return;
        }
        B4(i10);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0060, code lost:
        if (r0.equals(com.tplink.tpm5.component.account.security.bean.OperationType.TURN_ON_2FA) == false) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void U3() {
        /*
            r5 = this;
            boolean r0 = r5.e4()
            r1 = 1
            if (r0 == 0) goto L_0x0027
            T r0 = r5.Y
            gk.ro r0 = (gk.ro) r0
            android.widget.EditText r0 = r0.f85057d
            java.lang.String r2 = ""
            r0.setText(r2)
            T r0 = r5.Y
            gk.ro r0 = (gk.ro) r0
            android.widget.TextView r0 = r0.f85064k
            r2 = 8
            r0.setVisibility(r2)
            T r0 = r5.Y
            gk.ro r0 = (gk.ro) r0
            android.widget.EditText r0 = r0.f85057d
            com.tplink.design.util.accessibility.g.b(r0)
            goto L_0x002a
        L_0x0027:
            r5.z4(r1)
        L_0x002a:
            android.content.Context r0 = r5.requireContext()
            boolean r0 = com.tplink.libtputility.platform.PlatformUtils.t(r0)
            r2 = 0
            if (r0 == 0) goto L_0x008e
            java.lang.String r0 = r5.f58823i2
            r0.hashCode()
            int r3 = r0.hashCode()
            r4 = -1
            switch(r3) {
                case 237256269: goto L_0x0063;
                case 729834511: goto L_0x005a;
                case 928755675: goto L_0x004f;
                case 1022805152: goto L_0x0044;
                default: goto L_0x0042;
            }
        L_0x0042:
            r1 = r4
            goto L_0x006d
        L_0x0044:
            java.lang.String r1 = "set_new_email"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x004d
            goto L_0x0042
        L_0x004d:
            r1 = 3
            goto L_0x006d
        L_0x004f:
            java.lang.String r1 = "turn_off_2fa"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0058
            goto L_0x0042
        L_0x0058:
            r1 = 2
            goto L_0x006d
        L_0x005a:
            java.lang.String r2 = "turn_on_2fa"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x006d
            goto L_0x0042
        L_0x0063:
            java.lang.String r1 = "change_email"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x006c
            goto L_0x0042
        L_0x006c:
            r1 = r2
        L_0x006d:
            switch(r1) {
                case 0: goto L_0x0085;
                case 1: goto L_0x007f;
                case 2: goto L_0x0079;
                case 3: goto L_0x0071;
                default: goto L_0x0070;
            }
        L_0x0070:
            goto L_0x008a
        L_0x0071:
            com.tplink.tpm5.component.account.security.viewmodel.v0 r0 = r5.f58827y2
            java.lang.String r1 = r5.f58824v2
            r0.Q(r1)
            goto L_0x008a
        L_0x0079:
            com.tplink.tpm5.component.account.security.viewmodel.v0 r0 = r5.f58827y2
            r0.K()
            goto L_0x008a
        L_0x007f:
            com.tplink.tpm5.component.account.security.viewmodel.v0 r0 = r5.f58827y2
            r0.L()
            goto L_0x008a
        L_0x0085:
            com.tplink.tpm5.component.account.security.viewmodel.v0 r0 = r5.f58827y2
            r0.R()
        L_0x008a:
            r5.F4()
            goto L_0x00aa
        L_0x008e:
            android.app.Dialog r0 = r5.getDialog()
            r1 = 2131954398(0x7f130ade, float:1.9545294E38)
            java.lang.String r1 = r5.getString(r1)
            com.tplink.design.topbar.TPTopBar r3 = r5.W0()
            if (r3 == 0) goto L_0x00a7
            com.tplink.design.topbar.TPTopBar r2 = r5.W0()
            int r2 = r2.getMeasuredHeight()
        L_0x00a7:
            nk.b.B(r0, r1, r2)
        L_0x00aa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.security.view.VerificationCodeFragment.U3():void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005d, code lost:
        if (W0() != null) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0081, code lost:
        if (W0() != null) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0083, code lost:
        r2 = W0().getMeasuredHeight();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x008b, code lost:
        nk.b.B(r1, r0, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0092, code lost:
        dismiss();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void V3() {
        /*
            r4 = this;
            java.lang.String r0 = r4.f58823i2
            r0.hashCode()
            int r1 = r0.hashCode()
            r2 = 0
            r3 = -1
            switch(r1) {
                case 237256269: goto L_0x0030;
                case 729834511: goto L_0x0025;
                case 928755675: goto L_0x001a;
                case 1022805152: goto L_0x000f;
                default: goto L_0x000e;
            }
        L_0x000e:
            goto L_0x003a
        L_0x000f:
            java.lang.String r1 = "set_new_email"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0018
            goto L_0x003a
        L_0x0018:
            r3 = 3
            goto L_0x003a
        L_0x001a:
            java.lang.String r1 = "turn_off_2fa"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0023
            goto L_0x003a
        L_0x0023:
            r3 = 2
            goto L_0x003a
        L_0x0025:
            java.lang.String r1 = "turn_on_2fa"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x002e
            goto L_0x003a
        L_0x002e:
            r3 = 1
            goto L_0x003a
        L_0x0030:
            java.lang.String r1 = "change_email"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0039
            goto L_0x003a
        L_0x0039:
            r3 = r2
        L_0x003a:
            r0 = 2131954398(0x7f130ade, float:1.9545294E38)
            switch(r3) {
                case 0: goto L_0x008f;
                case 1: goto L_0x0060;
                case 2: goto L_0x0041;
                case 3: goto L_0x0041;
                default: goto L_0x0040;
            }
        L_0x0040:
            goto L_0x0095
        L_0x0041:
            android.content.Context r1 = r4.requireContext()
            boolean r1 = com.tplink.libtputility.platform.PlatformUtils.t(r1)
            if (r1 == 0) goto L_0x0051
            com.tplink.tpm5.component.account.security.viewmodel.f r0 = r4.O2
            r0.t()
            goto L_0x0092
        L_0x0051:
            android.app.Dialog r1 = r4.getDialog()
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r3 = r4.W0()
            if (r3 == 0) goto L_0x008b
            goto L_0x0083
        L_0x0060:
            android.content.Context r1 = r4.requireContext()
            boolean r1 = com.tplink.libtputility.platform.PlatformUtils.t(r1)
            if (r1 == 0) goto L_0x0075
            com.tplink.tpm5.component.account.security.viewmodel.f r0 = r4.O2
            r0.t()
            com.tplink.tpm5.component.account.security.viewmodel.v0 r0 = r4.f58827y2
            r0.G()
            goto L_0x0095
        L_0x0075:
            android.app.Dialog r1 = r4.getDialog()
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r3 = r4.W0()
            if (r3 == 0) goto L_0x008b
        L_0x0083:
            com.tplink.design.topbar.TPTopBar r2 = r4.W0()
            int r2 = r2.getMeasuredHeight()
        L_0x008b:
            nk.b.B(r1, r0, r2)
            goto L_0x0095
        L_0x008f:
            r4.D4()
        L_0x0092:
            r4.dismiss()
        L_0x0095:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.security.view.VerificationCodeFragment.V3():void");
    }

    /* access modifiers changed from: private */
    public void W3(Integer num) {
        TextView textView;
        int i10;
        if (num == null) {
            ((ro) this.Y).f85056c.setInProgress(true);
            return;
        }
        int i11 = 0;
        ((ro) this.Y).f85056c.setInProgress(false);
        int intValue = num.intValue();
        if (intValue != -20681) {
            if (intValue == -20676) {
                textView = ((ro) this.Y).f85064k;
                i10 = R.string.mfa_request_new_code;
            } else if (intValue == -20607) {
                textView = ((ro) this.Y).f85064k;
                i10 = R.string.mfa_incorrect_code;
            } else if (intValue != 0) {
                Dialog dialog = getDialog();
                String string = getString(R.string.common_failed);
                if (W0() != null) {
                    i11 = W0().getMeasuredHeight();
                }
                nk.b.B(dialog, string, i11);
                return;
            } else {
                V3();
                return;
            }
            textView.setText(i10);
            ((ro) this.Y).f85064k.setVisibility(0);
            y4();
            return;
        }
        E4();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004b, code lost:
        if (r0.equals(com.tplink.tpm5.component.account.security.bean.OperationType.CHANGE_EMAIL) == false) goto L_0x0022;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void X3() {
        /*
            r5 = this;
            android.content.Context r0 = r5.requireContext()
            boolean r0 = com.tplink.libtputility.platform.PlatformUtils.t(r0)
            r1 = 0
            if (r0 == 0) goto L_0x007a
            T r0 = r5.Y
            gk.ro r0 = (gk.ro) r0
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f85056c
            r2 = 1
            r0.setInProgress(r2)
            java.lang.String r0 = r5.f58823i2
            r0.hashCode()
            int r3 = r0.hashCode()
            r4 = -1
            switch(r3) {
                case 237256269: goto L_0x0045;
                case 729834511: goto L_0x003a;
                case 928755675: goto L_0x002f;
                case 1022805152: goto L_0x0024;
                default: goto L_0x0022;
            }
        L_0x0022:
            r1 = r4
            goto L_0x004e
        L_0x0024:
            java.lang.String r1 = "set_new_email"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x002d
            goto L_0x0022
        L_0x002d:
            r1 = 3
            goto L_0x004e
        L_0x002f:
            java.lang.String r1 = "turn_off_2fa"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0038
            goto L_0x0022
        L_0x0038:
            r1 = 2
            goto L_0x004e
        L_0x003a:
            java.lang.String r1 = "turn_on_2fa"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0043
            goto L_0x0022
        L_0x0043:
            r1 = r2
            goto L_0x004e
        L_0x0045:
            java.lang.String r2 = "change_email"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x004e
            goto L_0x0022
        L_0x004e:
            switch(r1) {
                case 0: goto L_0x0070;
                case 1: goto L_0x0066;
                case 2: goto L_0x005c;
                case 3: goto L_0x0052;
                default: goto L_0x0051;
            }
        L_0x0051:
            goto L_0x009f
        L_0x0052:
            com.tplink.tpm5.component.account.security.viewmodel.v0 r0 = r5.f58827y2
            java.lang.String r1 = r5.R3()
            r0.B(r1)
            goto L_0x009f
        L_0x005c:
            com.tplink.tpm5.component.account.security.viewmodel.v0 r0 = r5.f58827y2
            java.lang.String r1 = r5.R3()
            r0.u0(r1)
            goto L_0x009f
        L_0x0066:
            com.tplink.tpm5.component.account.security.viewmodel.v0 r0 = r5.f58827y2
            java.lang.String r1 = r5.R3()
            r0.E(r1)
            goto L_0x009f
        L_0x0070:
            com.tplink.tpm5.component.account.security.viewmodel.v0 r0 = r5.f58827y2
            java.lang.String r1 = r5.R3()
            r0.C(r1)
            goto L_0x009f
        L_0x007a:
            T r0 = r5.Y
            gk.ro r0 = (gk.ro) r0
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f85056c
            r0.setInProgress(r1)
            android.app.Dialog r0 = r5.getDialog()
            r2 = 2131954398(0x7f130ade, float:1.9545294E38)
            java.lang.String r2 = r5.getString(r2)
            com.tplink.design.topbar.TPTopBar r3 = r5.W0()
            if (r3 == 0) goto L_0x009c
            com.tplink.design.topbar.TPTopBar r1 = r5.W0()
            int r1 = r1.getMeasuredHeight()
        L_0x009c:
            nk.b.B(r0, r2, r1)
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.security.view.VerificationCodeFragment.X3():void");
    }

    private void Y3(View view) {
        nk.b.y(requireActivity(), view);
        view.clearFocus();
        X3();
        g.b(((ro) this.Y).f85056c);
    }

    private void Z3() {
        g.g(((ro) this.Y).f85069p).t();
        g.g(((ro) this.Y).f85057d).n(View.class.getName()).r(new v1(this));
        g.g(((ro) this.Y).f85066m).g();
        g.g(((ro) this.Y).f85065l).o(new f2(this));
        x4();
        ((ro) this.Y).f85056c.setProgressLabelText((int) R.string.ada_2fa_code_verification_in_process);
    }

    private void a4() {
        if (getArguments() != null) {
            this.f58823i2 = getArguments().getString(f58821w3, "");
            this.f58824v2 = getArguments().getString(E3, "");
        }
    }

    private void b4() {
        this.f58822b2 = 60;
        this.V1 = new z1(this);
    }

    private void c4() {
        EditText editText;
        Dialog dialog;
        FragmentActivity fragmentActivity;
        int i10;
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        String str = this.f58823i2;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 237256269:
                if (str.equals(OperationType.CHANGE_EMAIL)) {
                    c10 = 0;
                    break;
                }
                break;
            case 729834511:
                if (str.equals(OperationType.TURN_ON_2FA)) {
                    c10 = 1;
                    break;
                }
                break;
            case 928755675:
                if (str.equals(OperationType.TURN_OFF_2FA)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                ((ro) this.Y).f85069p.setText(R.string.mfa_verify_current_email);
                break;
            case 1:
                tPIndeterminateProgressButton = ((ro) this.Y).f85056c;
                i10 = R.string.common_turn_on;
                break;
            case 2:
                tPIndeterminateProgressButton = ((ro) this.Y).f85056c;
                i10 = R.string.common_turn_off;
                break;
        }
        tPIndeterminateProgressButton.setDefaultText(i10);
        ((ro) this.Y).f85068o.setText(getString(R.string.mfa_enter_verification_description, this.f58827y2.N(this.f58824v2)));
        ((ro) this.Y).f85067n.setText(Q3());
        ((ro) this.Y).f85067n.setMovementMethod(LinkMovementMethod.getInstance());
        ((ro) this.Y).f85066m.setOnClickListener(new n2(this));
        ((ro) this.Y).f85056c.setOnClickListener(new w1(this));
        ((ro) this.Y).f85056c.setEnabled(false);
        this.f58826x2.add(((ro) this.Y).f85058e);
        T t10 = this.Y;
        A4(((ro) t10).f85058e, (EditText) null, ((ro) t10).f85059f);
        this.f58826x2.add(((ro) this.Y).f85059f);
        T t11 = this.Y;
        A4(((ro) t11).f85059f, ((ro) t11).f85058e, ((ro) t11).f85060g);
        this.f58826x2.add(((ro) this.Y).f85060g);
        T t12 = this.Y;
        A4(((ro) t12).f85060g, ((ro) t12).f85059f, ((ro) t12).f85061h);
        this.f58826x2.add(((ro) this.Y).f85061h);
        T t13 = this.Y;
        A4(((ro) t13).f85061h, ((ro) t13).f85060g, ((ro) t13).f85062i);
        this.f58826x2.add(((ro) this.Y).f85062i);
        T t14 = this.Y;
        A4(((ro) t14).f85062i, ((ro) t14).f85061h, ((ro) t14).f85063j);
        this.f58826x2.add(((ro) this.Y).f85063j);
        T t15 = this.Y;
        A4(((ro) t15).f85063j, ((ro) t15).f85062i, (EditText) null);
        Z3();
        if (e4()) {
            ((ro) this.Y).f85057d.requestFocus();
            fragmentActivity = requireActivity();
            dialog = requireDialog();
            editText = ((ro) this.Y).f85057d;
        } else {
            ((ro) this.Y).f85058e.requestFocus();
            fragmentActivity = requireActivity();
            dialog = requireDialog();
            editText = ((ro) this.Y).f85058e;
        }
        nk.b.A(fragmentActivity, dialog, editText);
    }

    private boolean d4() {
        if (!TextUtils.isEmpty(((ro) this.Y).f85058e.getText()) && !TextUtils.isEmpty(((ro) this.Y).f85059f.getText()) && !TextUtils.isEmpty(((ro) this.Y).f85060g.getText()) && !TextUtils.isEmpty(((ro) this.Y).f85061h.getText()) && !TextUtils.isEmpty(((ro) this.Y).f85062i.getText())) {
            return !TextUtils.isEmpty(((ro) this.Y).f85063j.getText());
        }
        return false;
    }

    /* access modifiers changed from: private */
    public boolean e4() {
        return g.q(((ro) this.Y).f85069p.getContext());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(TPModalBottomSheet tPModalBottomSheet) {
        if ((requireActivity() instanceof LoginGuideContainerActivity) || (requireActivity() instanceof MainActivity)) {
            C4();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        FeedBackWebActivity.g4(requireActivity());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(List list) {
        ((ro) this.Y).f85056c.setInProgress(false);
        if (list.size() > 1) {
            new ManageTrustDeviceFragment(list).show(getParentFragmentManager(), VerificationCodeFragment.class.getName());
        } else if (requireActivity() instanceof LoginGuideContainerActivity) {
            this.f58827y2.F();
        }
        dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i4() {
        String R3 = R3();
        if (TextUtils.isEmpty(R3)) {
            return g.s(getString(R.string.ada_2fa_verification_code_entry), getString(R.string.ada_2fa_enter_your_verification_code));
        }
        return g.s(getString(R.string.ada_2fa_verification_code_entry), R3, getString(R.string.ada_2fa_verification_code_index, Integer.valueOf(R3.length()), 6));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 j4(View view, f0 f0Var) {
        f0Var.Z0(Button.class.getName());
        f0Var.O1(w4());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4() {
        int i10 = this.f58822b2 - 1;
        this.f58822b2 = i10;
        if (i10 < 1) {
            this.f58822b2 = 60;
            ((ro) this.Y).f85066m.setVisibility(0);
            ((ro) this.Y).f85065l.setVisibility(8);
            U2().removeCallbacks(this.V1);
            return;
        }
        ((ro) this.Y).f85065l.setText(String.format(Locale.getDefault(), "%s (%ds)", new Object[]{getString(R.string.mfa_resend_code), Integer.valueOf(this.f58822b2)}));
        ((ro) this.Y).f85065l.setVisibility(0);
        ((ro) this.Y).f85066m.setVisibility(8);
        U2().postDelayed(this.V1, 1000);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(View view) {
        if (this.V2 == null) {
            this.V2 = new c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/tpm5/component/account/security/view/VerificationCodeFragment", "lambda$initView$2", new Object[]{view}))) {
            U3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m4(View view) {
        if (this.V2 == null) {
            this.V2 = new c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/tpm5/component/account/security/view/VerificationCodeFragment", "lambda$initView$3", new Object[]{view}))) {
            X3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean n4(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !d4()) {
            return false;
        }
        ((ro) this.Y).f85056c.setEnabled(true);
        Y3(((ro) this.Y).f85057d);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(View view, boolean z10) {
        if (z10) {
            T t10 = this.Y;
            ((ro) t10).f85057d.setSelection(((ro) t10).f85057d.length());
        }
        H4(z10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean p4(EditText editText, EditText editText2, View view, int i10, KeyEvent keyEvent) {
        if (!TextUtils.isEmpty(editText.getText()) || i10 != 67 || keyEvent.getAction() != 0) {
            return false;
        }
        editText2.requestFocus();
        editText2.setText((CharSequence) null);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean q4(EditText editText, TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !d4()) {
            return false;
        }
        ((ro) this.Y).f85056c.setEnabled(true);
        Y3(editText);
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void r4(EditText editText, View view, boolean z10) {
        if (z10) {
            editText.setSelection(editText.length());
        }
        editText.setSelected(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(DialogInterface dialogInterface, int i10) {
        if (requireActivity() instanceof LoginGuideContainerActivity) {
            this.f58827y2.F();
            dialogInterface.dismiss();
            return;
        }
        dialogInterface.dismiss();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        dismiss();
    }

    @NonNull
    public static VerificationCodeFragment v4(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(f58821w3, str);
        bundle.putString(E3, str2);
        VerificationCodeFragment verificationCodeFragment = new VerificationCodeFragment();
        verificationCodeFragment.setArguments(bundle);
        return verificationCodeFragment;
    }

    @NonNull
    private String w4() {
        return g.s(getString(R.string.mfa_resend_code), getString(R.string.ada_2fa_available_in_seconds, Integer.valueOf(this.f58822b2)));
    }

    private void x4() {
        if (e4()) {
            ((ro) this.Y).f85057d.setVisibility(0);
            for (TextView next : this.f58826x2) {
                next.setFocusable(false);
                next.setFocusableInTouchMode(false);
                next.setImportantForAccessibility(2);
            }
        } else {
            ((ro) this.Y).f85057d.setVisibility(8);
            for (TextView next2 : this.f58826x2) {
                next2.setFocusable(true);
                next2.setFocusableInTouchMode(true);
                next2.setImportantForAccessibility(1);
            }
        }
        ((ro) this.Y).f85057d.setImeOptions(6);
        ((ro) this.Y).f85057d.setOnEditorActionListener(new g2(this));
        ((ro) this.Y).f85057d.setOnFocusChangeListener(new h2(this));
        ((ro) this.Y).f85057d.addTextChangedListener(new a());
    }

    private void y4() {
        for (TextView activated : this.f58826x2) {
            activated.setActivated(true);
        }
        ((ro) this.Y).f85056c.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public void z4(boolean z10) {
        ((ro) this.Y).f85064k.setVisibility(8);
        Iterator<TextView> it2 = this.f58826x2.iterator();
        TextView textView = null;
        while (true) {
            boolean z11 = false;
            if (!it2.hasNext()) {
                break;
            }
            TextView next = it2.next();
            if (z10) {
                next.setText((CharSequence) null);
                next.clearFocus();
            }
            next.setActivated(false);
            if (!z10 && next.hasFocus()) {
                z11 = true;
            }
            next.setSelected(z11);
            if (next.hasFocus()) {
                textView = next;
            }
        }
        ((ro) this.Y).f85056c.setEnabled(d4());
        if (this.f58825w2 && !z10 && textView != null && ((ro) this.Y).f85056c.isEnabled()) {
            this.f58825w2 = false;
            Y3(textView);
        }
        if (z10) {
            ((ro) this.Y).f85058e.requestFocus();
            nk.b.A(requireActivity(), requireDialog(), ((ro) this.Y).f85058e);
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_enter_verification_code));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        b2(new y1(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: P3 */
    public ro G2(@NonNull View view, @Nullable Bundle bundle) {
        return ro.a(view);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.O2 = (f) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(f.class);
        this.f58827y2 = (v0) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(v0.class);
        a4();
        c4();
        b4();
        F4();
        G4();
    }
}
