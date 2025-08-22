package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIpInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.MeshDialTypeSelectFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import gk.kk;
import gk.nk;
import gk.oa;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class MeshRouterWanV1Fragment extends MeshOnboardingBaseFragment<oa, v> {
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public kk f77476r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public nk f77477s;

    /* renamed from: t  reason: collision with root package name */
    private QsWanBean f77478t = null;

    /* renamed from: u  reason: collision with root package name */
    private sb.c f77479u;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 255) {
                tPTextField = MeshRouterWanV1Fragment.this.f77476r.f83242e;
                str = MeshRouterWanV1Fragment.this.getString(R.string.quicksetup_ip_setting_username_invalid);
            } else {
                tPTextField = MeshRouterWanV1Fragment.this.f77476r.f83242e;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanV1Fragment.this.j2();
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
            if (editable.toString().length() > 255) {
                tPTextField = MeshRouterWanV1Fragment.this.f77476r.f83244g;
                str = MeshRouterWanV1Fragment.this.getString(R.string.wireless_psw_invalid);
            } else {
                tPTextField = MeshRouterWanV1Fragment.this.f77476r.f83244g;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanV1Fragment.this.j2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class c implements TextWatcher {
        c() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = MeshRouterWanV1Fragment.this.f77477s.f83932c;
                str = MeshRouterWanV1Fragment.this.getString(R.string.advanced_ip_invalid);
            } else {
                tPTextField = MeshRouterWanV1Fragment.this.f77477s.f83932c;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanV1Fragment.this.j2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class d implements TextWatcher {
        d() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = MeshRouterWanV1Fragment.this.f77477s.f83936g;
                str = MeshRouterWanV1Fragment.this.getString(R.string.quicksetup_ip_setting_mask_invalid);
            } else {
                tPTextField = MeshRouterWanV1Fragment.this.f77477s.f83936g;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanV1Fragment.this.j2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class e implements TextWatcher {
        e() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = MeshRouterWanV1Fragment.this.f77477s.f83931b;
                str = MeshRouterWanV1Fragment.this.getString(R.string.quicksetup_ip_setting_gateway_invalid);
            } else {
                tPTextField = MeshRouterWanV1Fragment.this.f77477s.f83931b;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanV1Fragment.this.j2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class f implements TextWatcher {
        f() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = MeshRouterWanV1Fragment.this.f77477s.f83933d;
                str = MeshRouterWanV1Fragment.this.getString(R.string.quicksetup_ip_setting_dns_invalid);
            } else {
                tPTextField = MeshRouterWanV1Fragment.this.f77477s.f83933d;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanV1Fragment.this.j2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class g implements TextWatcher {
        g() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = MeshRouterWanV1Fragment.this.f77477s.f83934e;
                str = MeshRouterWanV1Fragment.this.getString(R.string.quicksetup_ip_setting_dns_invalid);
            } else {
                tPTextField = MeshRouterWanV1Fragment.this.f77477s.f83934e;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanV1Fragment.this.j2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private boolean P1() {
        TPTextField tPTextField;
        int i10;
        String text = this.f77476r.f83242e.getText();
        String text2 = this.f77476r.f83244g.getText();
        if (text.length() > 255) {
            tPTextField = this.f77476r.f83242e;
            i10 = R.string.quicksetup_ip_setting_username_invalid;
        } else {
            this.f77476r.f83242e.setError((CharSequence) null);
            if (text2.length() > 255) {
                tPTextField = this.f77476r.f83244g;
                i10 = R.string.wireless_psw_invalid;
            } else {
                this.f77476r.f83244g.setError((CharSequence) null);
                return true;
            }
        }
        tPTextField.setError((CharSequence) getString(i10));
        return false;
    }

    private boolean Q1() {
        int i10;
        TPTextField tPTextField;
        String text = this.f77477s.f83932c.getText();
        String text2 = this.f77477s.f83936g.getText();
        String text3 = this.f77477s.f83931b.getText();
        String text4 = this.f77477s.f83933d.getText();
        String text5 = this.f77477s.f83934e.getText();
        if (!com.tplink.tpm5.component.quicksetup.view.common.d.m(text)) {
            tPTextField = this.f77477s.f83932c;
            i10 = R.string.advanced_ip_invalid;
        } else {
            this.f77477s.f83932c.setError((CharSequence) null);
            if (!com.tplink.tpm5.component.quicksetup.view.common.d.l(text2)) {
                tPTextField = this.f77477s.f83936g;
                i10 = R.string.quicksetup_ip_setting_mask_invalid;
            } else {
                this.f77477s.f83936g.setError((CharSequence) null);
                if (!com.tplink.tpm5.component.quicksetup.view.common.d.j(text3)) {
                    tPTextField = this.f77477s.f83931b;
                    i10 = R.string.quicksetup_ip_setting_gateway_invalid;
                } else {
                    this.f77477s.f83931b.setError((CharSequence) null);
                    boolean k10 = com.tplink.tpm5.component.quicksetup.view.common.d.k(text4);
                    i10 = R.string.quicksetup_ip_setting_dns_invalid;
                    if (!k10) {
                        tPTextField = this.f77477s.f83933d;
                    } else {
                        this.f77477s.f83933d.setError((CharSequence) null);
                        if (!com.tplink.tpm5.component.quicksetup.view.common.d.s(text5)) {
                            tPTextField = this.f77477s.f83934e;
                        } else {
                            this.f77477s.f83934e.setError((CharSequence) null);
                            return true;
                        }
                    }
                }
            }
        }
        tPTextField.setError((CharSequence) getString(i10));
        return false;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int R1(@androidx.annotation.NonNull java.lang.String r3) {
        /*
            r2 = this;
            r3.hashCode()
            int r0 = r3.hashCode()
            r1 = -1
            switch(r0) {
                case -2081758056: goto L_0x0023;
                case -285428441: goto L_0x0018;
                case 106882118: goto L_0x000d;
                default: goto L_0x000b;
            }
        L_0x000b:
            r3 = r1
            goto L_0x002d
        L_0x000d:
            java.lang.String r0 = "pppoe"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0016
            goto L_0x000b
        L_0x0016:
            r3 = 2
            goto L_0x002d
        L_0x0018:
            java.lang.String r0 = "dynamic_ip"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0021
            goto L_0x000b
        L_0x0021:
            r3 = 1
            goto L_0x002d
        L_0x0023:
            java.lang.String r0 = "static_ip"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x002c
            goto L_0x000b
        L_0x002c:
            r3 = 0
        L_0x002d:
            switch(r3) {
                case 0: goto L_0x0039;
                case 1: goto L_0x0035;
                case 2: goto L_0x0031;
                default: goto L_0x0030;
            }
        L_0x0030:
            return r1
        L_0x0031:
            r3 = 2131952117(0x7f1301f5, float:1.9540668E38)
            return r3
        L_0x0035:
            r3 = 2131951933(0x7f13013d, float:1.9540294E38)
            return r3
        L_0x0039:
            r3 = 2131952131(0x7f130203, float:1.9540696E38)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanV1Fragment.R1(java.lang.String):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0064, code lost:
        ((gk.oa) r13.f21616j).f84162d.setEnabled(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0073, code lost:
        r13.f77478t = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0075, code lost:
        V1(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void S1() {
        /*
            r13 = this;
            V r0 = r13.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.v) r0
            androidx.lifecycle.LiveData r0 = r0.n()
            java.lang.Object r0 = r0.f()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "dynamic_ip"
            if (r0 != 0) goto L_0x0013
            r0 = r1
        L_0x0013:
            int r2 = r0.hashCode()
            java.lang.String r3 = "pppoe"
            java.lang.String r4 = "static_ip"
            r5 = 1
            r6 = 0
            r7 = -1
            switch(r2) {
                case -2081758056: goto L_0x0034;
                case -285428441: goto L_0x002b;
                case 106882118: goto L_0x0022;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x003c
        L_0x0022:
            boolean r2 = r0.equals(r3)
            if (r2 != 0) goto L_0x0029
            goto L_0x003c
        L_0x0029:
            r7 = 2
            goto L_0x003c
        L_0x002b:
            boolean r2 = r0.equals(r1)
            if (r2 != 0) goto L_0x0032
            goto L_0x003c
        L_0x0032:
            r7 = r5
            goto L_0x003c
        L_0x0034:
            boolean r2 = r0.equals(r4)
            if (r2 != 0) goto L_0x003b
            goto L_0x003c
        L_0x003b:
            r7 = r6
        L_0x003c:
            switch(r7) {
                case 0: goto L_0x0079;
                case 1: goto L_0x006e;
                case 2: goto L_0x0041;
                default: goto L_0x003f;
            }
        L_0x003f:
            goto L_0x00b3
        L_0x0041:
            gk.kk r1 = r13.f77476r
            com.tplink.design.text.TPTextField r1 = r1.f83242e
            java.lang.String r1 = r1.getText()
            gk.kk r2 = r13.f77476r
            com.tplink.design.text.TPTextField r2 = r2.f83244g
            java.lang.String r2 = r2.getText()
            boolean r4 = r13.P1()
            if (r4 == 0) goto L_0x0064
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r4 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean
            r4.<init>(r1, r2)
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r1 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean
            r1.<init>((java.lang.String) r3, (boolean) r5, (com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean) r4)
            r13.f77478t = r1
            goto L_0x0075
        L_0x0064:
            T r0 = r13.f21616j
            gk.oa r0 = (gk.oa) r0
            android.widget.Button r0 = r0.f84162d
            r0.setEnabled(r6)
            goto L_0x00b3
        L_0x006e:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r2 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean
            r2.<init>(r1, r5)
        L_0x0073:
            r13.f77478t = r2
        L_0x0075:
            r13.V1(r0)
            goto L_0x00b3
        L_0x0079:
            gk.nk r1 = r13.f77477s
            com.tplink.design.text.TPTextField r1 = r1.f83932c
            java.lang.String r8 = r1.getText()
            gk.nk r1 = r13.f77477s
            com.tplink.design.text.TPTextField r1 = r1.f83936g
            java.lang.String r9 = r1.getText()
            gk.nk r1 = r13.f77477s
            com.tplink.design.text.TPTextField r1 = r1.f83931b
            java.lang.String r10 = r1.getText()
            gk.nk r1 = r13.f77477s
            com.tplink.design.text.TPTextField r1 = r1.f83933d
            java.lang.String r11 = r1.getText()
            gk.nk r1 = r13.f77477s
            com.tplink.design.text.TPTextField r1 = r1.f83934e
            java.lang.String r12 = r1.getText()
            boolean r1 = r13.Q1()
            if (r1 == 0) goto L_0x0064
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpInfoBean r1 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsIpInfoBean
            r7 = r1
            r7.<init>(r8, r9, r10, r11, r12)
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r2 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean
            r2.<init>((java.lang.String) r4, (boolean) r6, (com.tplink.tpm5.component.quicksetup.repository.bo.QsIpInfoBean) r1)
            goto L_0x0073
        L_0x00b3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanV1Fragment.S1():void");
    }

    private void T1() {
        QsWanBean qsWanBean = this.f77478t;
        MeshDialTypeSelectFragment.x3(false, qsWanBean != null ? qsWanBean.getDialType() : null).show(getChildFragmentManager(), MeshDialTypeSelectFragment.class.getName());
    }

    private void U1() {
        if (this.f77478t != null && this.f77877q != null) {
            this.f77876p.b().setWanBean(this.f77478t);
            this.f77877q.G(new com.tplink.tpm5.component.quicksetup.view.ap.flow.d());
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    private void V1(String str) {
        if (!"online".equals(this.f77876p.b().getMeshInfoBean().getMasterInternetStatus()) || !"dynamic_ip".equals(str)) {
            i2();
        } else {
            U1();
        }
    }

    private void W1() {
        kk kkVar = ((oa) this.f21616j).f84163e;
        this.f77476r = kkVar;
        kkVar.f83242e.addTextChangedListener(new a());
        this.f77476r.f83244g.addTextChangedListener(new b());
    }

    private void X1() {
        nk nkVar = ((oa) this.f21616j).f84164f;
        this.f77477s = nkVar;
        nkVar.f83932c.addTextChangedListener(new c());
        EditText editText = this.f77477s.f83932c.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new g1(this));
        this.f77477s.f83936g.addTextChangedListener(new d());
        EditText editText2 = this.f77477s.f83936g.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setOnFocusChangeListener(new h1(this));
        this.f77477s.f83931b.addTextChangedListener(new e());
        EditText editText3 = this.f77477s.f83931b.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnFocusChangeListener(new i1(this));
        this.f77477s.f83933d.addTextChangedListener(new f());
        EditText editText4 = this.f77477s.f83933d.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnFocusChangeListener(new j1(this));
        this.f77477s.f83934e.addTextChangedListener(new g());
        EditText editText5 = this.f77477s.f83934e.getEditText();
        Objects.requireNonNull(editText5);
        editText5.setOnFocusChangeListener(new k1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(String str) {
        nk.b.D(str, ((oa) this.f21616j).getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            if (TextUtils.isEmpty(this.f77477s.f83932c.getText()) || com.tplink.tpm5.component.quicksetup.view.common.d.m(this.f77477s.f83932c.getText())) {
                tPTextField = this.f77477s.f83932c;
                str = null;
            } else {
                tPTextField = this.f77477s.f83932c;
                str = getString(R.string.advanced_ip_invalid);
            }
            tPTextField.setError((CharSequence) str);
            j2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            if (TextUtils.isEmpty(this.f77477s.f83936g.getText()) || com.tplink.tpm5.component.quicksetup.view.common.d.l(this.f77477s.f83936g.getText())) {
                tPTextField = this.f77477s.f83936g;
                str = null;
            } else {
                tPTextField = this.f77477s.f83936g;
                str = getString(R.string.quicksetup_ip_setting_mask_invalid);
            }
            tPTextField.setError((CharSequence) str);
            j2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            if (TextUtils.isEmpty(this.f77477s.f83931b.getText()) || com.tplink.tpm5.component.quicksetup.view.common.d.j(this.f77477s.f83931b.getText())) {
                tPTextField = this.f77477s.f83931b;
                str = null;
            } else {
                tPTextField = this.f77477s.f83931b;
                str = getString(R.string.quicksetup_ip_setting_gateway_invalid);
            }
            tPTextField.setError((CharSequence) str);
            j2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            if (TextUtils.isEmpty(this.f77477s.f83933d.getText()) || com.tplink.tpm5.component.quicksetup.view.common.d.k(this.f77477s.f83933d.getText())) {
                tPTextField = this.f77477s.f83933d;
                str = null;
            } else {
                tPTextField = this.f77477s.f83933d;
                str = getString(R.string.quicksetup_ip_setting_dns_invalid);
            }
            tPTextField.setError((CharSequence) str);
            j2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            if (!com.tplink.tpm5.component.quicksetup.view.common.d.s(this.f77477s.f83934e.getText())) {
                tPTextField = this.f77477s.f83934e;
                str = getString(R.string.quicksetup_ip_setting_dns_invalid);
            } else {
                tPTextField = this.f77477s.f83934e;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            j2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(View view) {
        if (this.f77479u == null) {
            this.f77479u = new sb.c();
        }
        if (!this.f77479u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshRouterWanV1Fragment", "lambda$initView$1", new Object[]{view}))) {
            T1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(View view) {
        if (this.f77479u == null) {
            this.f77479u = new sb.c();
        }
        if (!this.f77479u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshRouterWanV1Fragment", "lambda$initView$2", new Object[]{view}))) {
            S1();
        }
    }

    @NonNull
    public static MeshRouterWanV1Fragment g2(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshRouterWanV1Fragment meshRouterWanV1Fragment = new MeshRouterWanV1Fragment();
        meshRouterWanV1Fragment.setArguments(bundle);
        return meshRouterWanV1Fragment;
    }

    /* access modifiers changed from: private */
    public void h2(String str) {
        QsIpInfoBean ipInfo;
        QsIpAccountBean userInfo;
        this.f77476r.f83242e.setError((CharSequence) null);
        this.f77476r.f83244g.setError((CharSequence) null);
        this.f77477s.f83932c.setError((CharSequence) null);
        this.f77477s.f83936g.setError((CharSequence) null);
        this.f77477s.f83931b.setError((CharSequence) null);
        this.f77477s.f83933d.setError((CharSequence) null);
        this.f77477s.f83934e.setError((CharSequence) null);
        if (R1(str) > 0) {
            ((oa) this.f21616j).f84161c.setContentText(R1(str));
        }
        str.hashCode();
        if (!str.equals("static_ip")) {
            if (!str.equals("pppoe")) {
                ((oa) this.f21616j).f84163e.getRoot().setVisibility(8);
            } else {
                QsWanBean qsWanBean = this.f77478t;
                if (!(qsWanBean == null || (userInfo = qsWanBean.getUserInfo()) == null)) {
                    this.f77476r.f83242e.setText(userInfo.getUsername());
                    this.f77476r.f83244g.setText(userInfo.getPassword());
                }
                ((oa) this.f21616j).f84163e.getRoot().setVisibility(0);
            }
            ((oa) this.f21616j).f84164f.getRoot().setVisibility(8);
        } else {
            QsWanBean qsWanBean2 = this.f77478t;
            if (!(qsWanBean2 == null || (ipInfo = qsWanBean2.getIpInfo()) == null)) {
                this.f77477s.f83932c.setText(ipInfo.getIp());
                this.f77477s.f83936g.setText(ipInfo.getMask());
                this.f77477s.f83931b.setText(ipInfo.getGateway());
                this.f77477s.f83933d.setText(ipInfo.getDns1());
                this.f77477s.f83934e.setText(ipInfo.getDns2());
            }
            ((oa) this.f21616j).f84163e.getRoot().setVisibility(8);
            ((oa) this.f21616j).f84164f.getRoot().setVisibility(0);
        }
        j2();
    }

    private void i2() {
        if (this.f77877q != null) {
            this.f77875o.i3(true);
            this.f77876p.b().setWanBean(this.f77478t);
            this.f77877q.Z(this.f77876p);
            this.f77877q.d();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00b4, code lost:
        if (r6.f77477s.f83934e.getError() == null) goto L_0x00cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00c9, code lost:
        if (r6.f77476r.f83244g.getError() == null) goto L_0x00cb;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j2() {
        /*
            r6 = this;
            V r0 = r6.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.v) r0
            androidx.lifecycle.LiveData r0 = r0.n()
            java.lang.Object r0 = r0.f()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "dynamic_ip"
            if (r0 != 0) goto L_0x0013
            r0 = r1
        L_0x0013:
            int r2 = r0.hashCode()
            r3 = -2081758056(0xffffffff83eae498, float:-1.38057665E-36)
            r4 = 0
            r5 = 1
            if (r2 == r3) goto L_0x003b
            r3 = -285428441(0xffffffffeefcb527, float:-3.910461E28)
            if (r2 == r3) goto L_0x0033
            r1 = 106882118(0x65ee446, float:4.1921268E-35)
            if (r2 == r1) goto L_0x0029
            goto L_0x0045
        L_0x0029:
            java.lang.String r1 = "pppoe"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0045
            r0 = r4
            goto L_0x0046
        L_0x0033:
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0045
            r0 = 2
            goto L_0x0046
        L_0x003b:
            java.lang.String r1 = "static_ip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0045
            r0 = r5
            goto L_0x0046
        L_0x0045:
            r0 = -1
        L_0x0046:
            if (r0 == 0) goto L_0x00b7
            if (r0 == r5) goto L_0x004c
            goto L_0x00cd
        L_0x004c:
            gk.nk r0 = r6.f77477s
            com.tplink.design.text.TPTextField r0 = r0.f83932c
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00cc
            gk.nk r0 = r6.f77477s
            com.tplink.design.text.TPTextField r0 = r0.f83932c
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x00cc
            gk.nk r0 = r6.f77477s
            com.tplink.design.text.TPTextField r0 = r0.f83936g
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00cc
            gk.nk r0 = r6.f77477s
            com.tplink.design.text.TPTextField r0 = r0.f83936g
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x00cc
            gk.nk r0 = r6.f77477s
            com.tplink.design.text.TPTextField r0 = r0.f83931b
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00cc
            gk.nk r0 = r6.f77477s
            com.tplink.design.text.TPTextField r0 = r0.f83931b
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x00cc
            gk.nk r0 = r6.f77477s
            com.tplink.design.text.TPTextField r0 = r0.f83933d
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00cc
            gk.nk r0 = r6.f77477s
            com.tplink.design.text.TPTextField r0 = r0.f83933d
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x00cc
            gk.nk r0 = r6.f77477s
            com.tplink.design.text.TPTextField r0 = r0.f83934e
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00cc
            goto L_0x00cb
        L_0x00b7:
            gk.kk r0 = r6.f77476r
            com.tplink.design.text.TPTextField r0 = r0.f83242e
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00cc
            gk.kk r0 = r6.f77476r
            com.tplink.design.text.TPTextField r0 = r0.f83244g
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00cc
        L_0x00cb:
            r4 = r5
        L_0x00cc:
            r5 = r4
        L_0x00cd:
            T r0 = r6.f21616j
            gk.oa r0 = (gk.oa) r0
            android.widget.Button r0 = r0.f84162d
            r0.setEnabled(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanV1Fragment.j2():void");
    }

    /* access modifiers changed from: protected */
    /* renamed from: O1 */
    public oa q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return oa.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        String tipMessage;
        this.f77875o.m3();
        if (this.f77876p.b().getWanBean() != null) {
            this.f77478t = this.f77876p.b().getWanBean();
        }
        if (this.f77876p.b().getMeshInfoBean() != null && (tipMessage = this.f77876p.b().getMeshInfoBean().getTipMessage()) != null) {
            this.f21617k.postDelayed(new n1(this, tipMessage), 800);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((oa) this.f21616j).f84167i.f22378b);
        ((oa) this.f21616j).f84167i.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((oa) this.f21616j).f84167i.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((oa) this.f21616j).f84160b.setOnClickListener(new l1(this));
        ((oa) this.f21616j).f84162d.setOnClickListener(new m1(this));
        W1();
        X1();
        QsWanBean qsWanBean = this.f77478t;
        if (qsWanBean != null) {
            h2(qsWanBean.getDialType());
        }
        T t10 = this.f21616j;
        com.tplink.design.util.accessibility.g.x(((oa) t10).f84167i.f22378b, ((oa) t10).f84166h);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((v) this.f77872l).n().j(getViewLifecycleOwner(), new f1(this));
    }
}
