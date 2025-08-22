package com.tplink.tpm5.component.more.portforwarding.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import gk.jr;
import org.jetbrains.annotations.Nullable;
import wh.q;

public class PortForwardingExternalIpFragment extends BaseMvvmModalSheet<jr> {
    private static final String O2 = "item_externalIp";
    private static final String V2 = "item_subnet";
    /* access modifiers changed from: private */
    public jr V1;

    /* renamed from: b2  reason: collision with root package name */
    private q f64278b2;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public String f64279i2;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public String f64280v2;
    /* access modifiers changed from: private */

    /* renamed from: w2  reason: collision with root package name */
    public String f64281w2 = "";
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public String f64282x2 = "";

    /* renamed from: y2  reason: collision with root package name */
    private c f64283y2 = null;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            PortForwardingExternalIpFragment portForwardingExternalIpFragment = PortForwardingExternalIpFragment.this;
            String unused = portForwardingExternalIpFragment.f64279i2 = portForwardingExternalIpFragment.V1.f83050e.getText().trim();
            PortForwardingExternalIpFragment portForwardingExternalIpFragment2 = PortForwardingExternalIpFragment.this;
            String unused2 = portForwardingExternalIpFragment2.f64280v2 = portForwardingExternalIpFragment2.V1.f83052g.getText().trim();
            PortForwardingExternalIpFragment portForwardingExternalIpFragment3 = PortForwardingExternalIpFragment.this;
            portForwardingExternalIpFragment3.h2(Boolean.valueOf(!portForwardingExternalIpFragment3.f64281w2.equals(PortForwardingExternalIpFragment.this.f64279i2) || !PortForwardingExternalIpFragment.this.f64282x2.equals(PortForwardingExternalIpFragment.this.f64280v2)));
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
            PortForwardingExternalIpFragment portForwardingExternalIpFragment = PortForwardingExternalIpFragment.this;
            String unused = portForwardingExternalIpFragment.f64279i2 = portForwardingExternalIpFragment.V1.f83050e.getText().trim();
            PortForwardingExternalIpFragment portForwardingExternalIpFragment2 = PortForwardingExternalIpFragment.this;
            String unused2 = portForwardingExternalIpFragment2.f64280v2 = portForwardingExternalIpFragment2.V1.f83052g.getText().trim();
            PortForwardingExternalIpFragment portForwardingExternalIpFragment3 = PortForwardingExternalIpFragment.this;
            portForwardingExternalIpFragment3.h2(Boolean.valueOf(!portForwardingExternalIpFragment3.f64281w2.equals(PortForwardingExternalIpFragment.this.f64279i2) || !PortForwardingExternalIpFragment.this.f64282x2.equals(PortForwardingExternalIpFragment.this.f64280v2)));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface c {
        void a(String str, String str2);
    }

    private boolean F3(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt < 1 || parseInt > 32;
        } catch (NumberFormatException unused) {
            return true;
        }
    }

    private boolean G3() {
        if (!this.f64278b2.w() || ((this.f64280v2.isEmpty() || !this.f64279i2.isEmpty()) && !L3(this.f64280v2))) {
            return !this.f64278b2.v() || ((TextUtils.isEmpty(this.f64279i2) || vd.b.j(this.f64279i2)) && !J3());
        }
        return false;
    }

    private void H3() {
        this.V1.f83050e.setText(this.f64279i2);
        if (this.f64278b2.w()) {
            this.V1.f83052g.setText(this.f64280v2);
        }
    }

    private void I3() {
        this.V1.f83049d.setText(com.tplink.tpm5.component.more.wan.b.K);
        int i10 = this.f64278b2.w() ? 0 : 8;
        this.V1.f83049d.setVisibility(i10);
        this.V1.f83053h.setVisibility(i10);
        this.V1.f83052g.setHelperText("");
        if (!(this.f64279i2 == null || this.f64280v2 == null)) {
            H3();
        }
        this.V1.f83050e.addTextChangedListener(new a());
        this.V1.f83052g.addTextChangedListener(new b());
        if (this.V1.f83050e.getEditText() != null) {
            this.V1.f83050e.getEditText().setOnFocusChangeListener(new u0(this));
        }
        if (this.V1.f83052g.getEditText() != null) {
            this.V1.f83052g.getEditText().setOnFocusChangeListener(new v0(this));
        }
    }

    private boolean J3() {
        if (this.f64279i2 == null) {
            return true;
        }
        if (!this.f64278b2.w()) {
            return false;
        }
        if (TextUtils.isEmpty(this.f64279i2) || !vd.b.j(this.f64279i2)) {
            return true;
        }
        int a10 = vd.b.a(this.f64279i2);
        if (a10 == 0) {
            return false;
        }
        if ((a10 & 255) != 255 && vd.b.i(this.f64279i2)) {
            return this.f64278b2.x(this.f64279i2);
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000a, code lost:
        r0 = vd.b.a(r2.f64279i2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean K3() {
        /*
            r2 = this;
            java.lang.String r0 = r2.f64279i2
            boolean r0 = vd.b.j(r0)
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            java.lang.String r0 = r2.f64279i2
            int r0 = vd.b.a(r0)
            if (r0 == 0) goto L_0x0017
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 != 0) goto L_0x0017
            r1 = 1
        L_0x0017:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.portforwarding.view.PortForwardingExternalIpFragment.K3():boolean");
    }

    private boolean L3(String str) {
        if (this.f64279i2 == null || this.f64280v2 == null || !this.f64278b2.w()) {
            return false;
        }
        R3((!this.f64279i2.isEmpty() || str.isEmpty()) ? null : getString(R.string.port_forwarding_external_ip_error));
        if (K3()) {
            return str.isEmpty() || F3(str);
        }
        if (str.isEmpty()) {
            return false;
        }
        return F3(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(TPModalBottomSheet tPModalBottomSheet) {
        com.tplink.libtputility.platform.a.m(requireActivity());
        if (this.f64283y2 == null || !G3()) {
            Q3();
            return;
        }
        this.f64283y2.a(this.f64279i2, this.f64280v2);
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(View view, boolean z10) {
        if (!z10) {
            Q3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view, boolean z10) {
        if (!z10) {
            Q3();
        }
    }

    @NonNull
    public static PortForwardingExternalIpFragment P3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(O2, str);
        bundle.putString(V2, str2);
        PortForwardingExternalIpFragment portForwardingExternalIpFragment = new PortForwardingExternalIpFragment();
        portForwardingExternalIpFragment.setArguments(bundle);
        return portForwardingExternalIpFragment;
    }

    private void Q3() {
        String str;
        boolean L3 = L3(this.V1.f83052g.getText());
        if (!J3() || L3) {
            if (!J3() && L3) {
                str = String.format("%s. %s", new Object[]{getString(R.string.common_invalid_format), getString(R.string.port_forwarding_external_ip_subnet_error)});
            } else if (J3()) {
                str = String.format("%s. %s %s", new Object[]{getString(R.string.common_invalid_format), getString(R.string.port_forwarding_external_ip_error), getString(R.string.port_forwarding_external_ip_subnet_error)});
            } else {
                str = null;
            }
        } else if (this.f64278b2.x(this.f64279i2)) {
            str = getString(R.string.port_forwarding_ip_same_check);
        } else {
            str = String.format("%s. %s", new Object[]{getString(R.string.common_invalid_format), getString(R.string.port_forwarding_external_ip_error)});
        }
        R3(str);
    }

    private void R3(String str) {
        if (str == null || str.isEmpty()) {
            this.V1.f83047b.setVisibility(8);
            return;
        }
        this.V1.f83047b.setVisibility(0);
        this.V1.f83047b.setText(str);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: E3 */
    public jr G2(@NonNull View view, @Nullable Bundle bundle) {
        jr a10 = jr.a(view);
        this.V1 = a10;
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        C2(Integer.valueOf(R.string.port_forwarding_external_ip));
        o2(Integer.valueOf(R.string.common_done));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_port_forwarding_external_ip));
        V1(new w0(this));
    }

    public void S3(c cVar) {
        this.f64283y2 = cVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f64278b2 = (q) new w0((a1) this, (w0.b) new i((Fragment) this)).a(q.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.getString(O2) != null) {
                String string = arguments.getString(O2);
                this.f64279i2 = string;
                this.f64281w2 = string;
            }
            if (arguments.getString(V2) != null) {
                String string2 = arguments.getString(V2);
                this.f64280v2 = string2;
                this.f64282x2 = string2;
            }
        }
        I3();
    }
}
