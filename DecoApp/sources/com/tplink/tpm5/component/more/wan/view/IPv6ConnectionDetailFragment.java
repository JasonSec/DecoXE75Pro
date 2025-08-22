package com.tplink.tpm5.component.more.wan.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6LanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv6Result;
import com.tplink.tpm5.component.more.wan.viewmodel.a1;
import com.tplink.tpm5.component.more.wan.viewmodel.f1;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.ca;
import gk.rl;
import gk.sl;
import gk.tl;
import java.util.ArrayList;
import java.util.Objects;

public class IPv6ConnectionDetailFragment extends BaseMvvmFragment<ca> {
    private static final int C = 0;
    private static final int D = 1;
    private static final int E = 2;
    private final androidx.activity.result.g<Intent> A = j2();
    private sb.c B;

    /* renamed from: j  reason: collision with root package name */
    private a1 f70571j;

    /* renamed from: k  reason: collision with root package name */
    private f1 f70572k;

    /* renamed from: l  reason: collision with root package name */
    private ca f70573l;

    /* renamed from: m  reason: collision with root package name */
    private sl f70574m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public tl f70575n;

    /* renamed from: o  reason: collision with root package name */
    private rl f70576o;

    /* renamed from: p  reason: collision with root package name */
    private String f70577p;

    /* renamed from: q  reason: collision with root package name */
    private String f70578q;

    /* renamed from: r  reason: collision with root package name */
    private String f70579r;

    /* renamed from: s  reason: collision with root package name */
    private String f70580s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f70581t = true;

    /* renamed from: u  reason: collision with root package name */
    private EnumWanConnectType f70582u;

    /* renamed from: v  reason: collision with root package name */
    private EnumWanConnectType f70583v = EnumWanConnectType.DYNAMIC_IPV6;

    /* renamed from: w  reason: collision with root package name */
    private EnumIPv6AddressType f70584w = EnumIPv6AddressType.AUTO;

    /* renamed from: x  reason: collision with root package name */
    private EnumWanAssignedType f70585x = EnumWanAssignedType.SLAAC;

    /* renamed from: y  reason: collision with root package name */
    private final androidx.activity.result.g<Intent> f70586y = h2();

    /* renamed from: z  reason: collision with root package name */
    private final androidx.activity.result.g<Intent> f70587z = i2();

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            IPv6ConnectionDetailFragment.this.f70575n.f85524d.setError((CharSequence) null);
            IPv6ConnectionDetailFragment.this.X2();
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
            IPv6ConnectionDetailFragment.this.f70575n.f85523c.setError((CharSequence) null);
            IPv6ConnectionDetailFragment.this.X2();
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
            IPv6ConnectionDetailFragment.this.b2(true, 0);
            IPv6ConnectionDetailFragment.this.X2();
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
            IPv6ConnectionDetailFragment.this.b2(true, 1);
            IPv6ConnectionDetailFragment.this.X2();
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
            IPv6ConnectionDetailFragment.this.b2(true, 2);
            IPv6ConnectionDetailFragment.this.X2();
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
            IPv6ConnectionDetailFragment.this.X2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    static /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f70594a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f70595b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f70596c;

        /* JADX WARNING: Can't wrap try/catch for region: R(27:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|(2:23|24)|25|27|28|29|30|31|32|33|34|(3:35|36|38)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(30:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|27|28|29|30|31|32|33|34|(3:35|36|38)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(31:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|27|28|29|30|31|32|33|34|(3:35|36|38)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0073 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x007d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0087 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0091 */
        static {
            /*
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType[] r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f70596c = r0
                r1 = 1
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r2 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.ND_PROXY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f70596c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r3 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.SLAAC     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f70596c     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r4 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.DHCPV6     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f70596c     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.RDNSS     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType[] r4 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f70595b = r4
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.STATEFUL     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r4 = f70595b     // Catch:{ NoSuchFieldError -> 0x004e }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.STATELESS     // Catch:{ NoSuchFieldError -> 0x004e }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r4[r5] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r4 = f70595b     // Catch:{ NoSuchFieldError -> 0x0058 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.NON_ADDRESS     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r4[r5] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r4 = f70595b     // Catch:{ NoSuchFieldError -> 0x0062 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.AUTO     // Catch:{ NoSuchFieldError -> 0x0062 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0062 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0062 }
            L_0x0062:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType[] r4 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f70594a = r4
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DYNAMIC_IPV6     // Catch:{ NoSuchFieldError -> 0x0073 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0073 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0073 }
            L_0x0073:
                int[] r1 = f70594a     // Catch:{ NoSuchFieldError -> 0x007d }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r4 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V6     // Catch:{ NoSuchFieldError -> 0x007d }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x007d }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x007d }
            L_0x007d:
                int[] r0 = f70594a     // Catch:{ NoSuchFieldError -> 0x0087 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.IPV6TOIPV4     // Catch:{ NoSuchFieldError -> 0x0087 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0087 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0087 }
            L_0x0087:
                int[] r0 = f70594a     // Catch:{ NoSuchFieldError -> 0x0091 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.BRIDGE     // Catch:{ NoSuchFieldError -> 0x0091 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0091 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0091 }
            L_0x0091:
                int[] r0 = f70594a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.IPV6_6RD     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv6ConnectionDetailFragment.g.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            p2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(CompoundButton compoundButton, boolean z10, boolean z11) {
        this.f70576o.f85041e.setVisibility(z10 ? 8 : 0);
        X2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view, boolean z10) {
        if (z10) {
            this.f70576o.f85040d.setError((CharSequence) null);
        } else {
            b2(false, 0);
        }
        X2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view, boolean z10) {
        if (z10) {
            this.f70576o.f85045i.setError((CharSequence) null);
        } else {
            b2(false, 1);
        }
        X2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view, boolean z10) {
        if (z10) {
            this.f70576o.f85043g.setError((CharSequence) null);
        } else {
            b2(false, 2);
        }
        X2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view, boolean z10) {
        TPTextField tPTextField;
        String string;
        if (z10) {
            this.f70576o.f85047k.setError((CharSequence) null);
            this.f70576o.f85047k.getEditText().setHint("X.X.X.X");
        } else {
            this.f70576o.f85047k.getEditText().setHint(R.string.common_required);
            String text = this.f70576o.f85047k.getText();
            if (!com.tplink.tpm5.component.more.wan.b.g(text)) {
                tPTextField = this.f70576o.f85047k;
                string = getString(R.string.advanced_6rd_prefix_invalid);
            } else if (TextUtils.isEmpty(text)) {
                tPTextField = this.f70576o.f85047k;
                string = getString(R.string.common_required);
            } else {
                this.f70576o.f85047k.setError((CharSequence) null);
            }
            tPTextField.setError((CharSequence) string);
        }
        X2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(CompoundButton compoundButton, boolean z10, boolean z11) {
        this.f70574m.f85309b.setActionChecked(z10);
        X2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        if (this.B == null) {
            this.B = new sb.c();
        }
        if (!this.B.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv6ConnectionDetailFragment", "lambda$initDynamicIPView$7", new Object[]{view}))) {
            m2(R.string.advanced_get_ipv6_address, d2(this.f70584w), f2());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(CompoundButton compoundButton, boolean z10, boolean z11) {
        this.f70575n.f85526f.setActionChecked(z10);
        X2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(CompoundButton compoundButton, boolean z10, boolean z11) {
        int i10 = 8;
        this.f70575n.f85524d.setVisibility(z10 ? 8 : 0);
        TPTextField tPTextField = this.f70575n.f85523c;
        if (!z10) {
            i10 = 0;
        }
        tPTextField.setVisibility(i10);
        if (z10 && !this.f70571j.X() && this.f70583v == EnumWanConnectType.PPPOE_V6) {
            nk.b.D(getString(R.string.advanced_ipv6_pppoe_username_empty), this.f70573l.getRoot());
            this.f70575n.f85525e.setActionChecked(false);
            this.f70575n.f85524d.setVisibility(0);
            this.f70575n.f85523c.setVisibility(0);
        }
        X2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.B == null) {
            this.B = new sb.c();
        }
        if (!this.B.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv6ConnectionDetailFragment", "lambda$initPPPoEView$9", new Object[]{view}))) {
            m2(R.string.advanced_get_ipv6_address, d2(this.f70584w), f2());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view) {
        if (this.B == null) {
            this.B = new sb.c();
        }
        if (!this.B.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv6ConnectionDetailFragment", "lambda$initView$2", new Object[]{view}))) {
            k2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(View view) {
        if (this.B == null) {
            this.B = new sb.c();
        }
        if (!this.B.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv6ConnectionDetailFragment", "lambda$initView$3", new Object[]{view}))) {
            l2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.B == null) {
            this.B = new sb.c();
        }
        if (!this.B.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv6ConnectionDetailFragment", "lambda$initView$4", new Object[]{view}))) {
            m2(R.string.advanced_ipv6_assigned_type_title, e2(this.f70585x), g2());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            b3(z10);
            X2();
        }
    }

    private void P1(IPv6WanBean iPv6WanBean, IPv6LanBean iPv6LanBean, IPInfoBean iPInfoBean) {
        iPv6WanBean.setAddressType(this.f70584w);
        iPv6WanBean.setEnableAutoDNS(Boolean.valueOf(this.f70581t));
        if (!this.f70581t) {
            iPInfoBean.setPrimaryDNS(this.f70577p);
            iPInfoBean.setSecondaryDNS(this.f70578q);
            iPv6WanBean.setIpInfoBean(iPInfoBean);
        }
        if (this.f70571j.B()) {
            iPv6WanBean.setEnablePrefixDelegation(Boolean.valueOf(this.f70574m.f85309b.I()));
            iPv6LanBean.setAssignedType(this.f70585x);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(Void voidR) {
        Y2((IPv6InfoBean) this.f70571j.j().f());
        Z2(this.f70571j.h().f());
    }

    private void Q1(IPv6WanBean iPv6WanBean, IPv6LanBean iPv6LanBean, IPInfoBean iPInfoBean) {
        iPv6WanBean.setEnableAutoDNS(Boolean.valueOf(this.f70581t));
        if (!this.f70581t) {
            iPInfoBean.setPrimaryDNS(this.f70577p);
            iPInfoBean.setSecondaryDNS(this.f70578q);
            iPv6WanBean.setIpInfoBean(iPInfoBean);
        }
        if (this.f70571j.B()) {
            iPv6LanBean.setAssignedType(this.f70585x);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(Boolean bool) {
        q2(bool != null && bool.booleanValue());
    }

    private void R1(IPv6WanBean iPv6WanBean, IPv6LanBean iPv6LanBean, IPInfoBean iPInfoBean) {
        iPInfoBean.setAutoConfig(Boolean.valueOf(this.f70576o.f85039c.I()));
        if (!this.f70576o.f85039c.I()) {
            iPInfoBean.setIpv4MaskLength(ExtensionsKt.c(this.f70576o.f85040d.getText()));
            iPInfoBean.setIp6rdPrefixLength(ExtensionsKt.c(this.f70576o.f85045i.getText()));
            iPInfoBean.setIp6rdPrefix(this.f70576o.f85043g.getText());
            iPInfoBean.setRelayIPv4Address(this.f70576o.f85047k.getText());
        }
        iPv6WanBean.setEnableAutoDNS(Boolean.valueOf(this.f70581t));
        if (!this.f70581t) {
            iPInfoBean.setPrimaryDNS(this.f70577p);
            iPInfoBean.setSecondaryDNS(this.f70578q);
        }
        if (this.f70571j.B()) {
            iPv6LanBean.setAssignedType(this.f70585x);
        }
        iPv6WanBean.setIpInfoBean(iPInfoBean);
    }

    private void R2() {
        this.f70574m.getRoot().setVisibility(8);
        this.f70575n.getRoot().setVisibility(8);
        this.f70576o.getRoot().setVisibility(8);
        this.f70573l.f80985k.setVisibility(8);
        this.f70573l.f80983i.setVisibility(8);
    }

    private void S1(IPv6WanBean iPv6WanBean, UserInfoBean userInfoBean) {
        boolean z10;
        boolean I = this.f70575n.f85525e.I();
        iPv6WanBean.setEnableShareIPv4UserInfo(Boolean.valueOf(I));
        if (!I) {
            if (this.f70582u == EnumWanConnectType.PPPOE_V6) {
                boolean z11 = true;
                if ((this.f70579r == null || this.f70575n.f85524d.getText().equals(this.f70579r)) && (this.f70579r != null || TextUtils.isEmpty(this.f70575n.f85524d.getText()))) {
                    z10 = false;
                } else {
                    userInfoBean.setUsername(this.f70575n.f85524d.getText());
                    z10 = true;
                }
                if ((this.f70580s == null || this.f70575n.f85523c.getText().equals(this.f70580s)) && (this.f70580s != null || TextUtils.isEmpty(this.f70575n.f85523c.getText()))) {
                    z11 = z10;
                } else {
                    userInfoBean.setPassword(this.f70575n.f85523c.getText());
                }
                if (!z11) {
                    userInfoBean = null;
                }
            } else {
                userInfoBean.setUsername(this.f70575n.f85524d.getText());
                userInfoBean.setPassword(this.f70575n.f85523c.getText());
            }
            iPv6WanBean.setUserInfoBean(userInfoBean);
        }
    }

    /* access modifiers changed from: private */
    public void S2(Integer num) {
        TPTextField tPTextField;
        int i10;
        int intValue = num.intValue();
        if (intValue == 12) {
            tPTextField = this.f70575n.f85524d;
            i10 = R.string.advanced_pppep_username_invalid;
        } else if (intValue == 13) {
            tPTextField = this.f70575n.f85523c;
            i10 = R.string.advanced_pppep_password_invalid;
        } else {
            return;
        }
        tPTextField.setError((CharSequence) getString(i10));
    }

    private void T1(IPv6WanBean iPv6WanBean, IPv6LanBean iPv6LanBean, IPInfoBean iPInfoBean, UserInfoBean userInfoBean) {
        iPv6WanBean.setAddressType(this.f70584w);
        iPv6WanBean.setEnableAutoDNS(Boolean.valueOf(this.f70581t));
        if (!this.f70581t) {
            iPInfoBean.setPrimaryDNS(this.f70577p);
            iPInfoBean.setSecondaryDNS(this.f70578q);
            iPv6WanBean.setIpInfoBean(iPInfoBean);
        }
        if (this.f70571j.p()) {
            V1(iPv6WanBean, userInfoBean);
        } else {
            S1(iPv6WanBean, userInfoBean);
        }
        if (this.f70571j.B()) {
            iPv6WanBean.setEnablePrefixDelegation(Boolean.valueOf(this.f70575n.f85526f.I()));
            iPv6LanBean.setAssignedType(this.f70585x);
        }
    }

    /* access modifiers changed from: private */
    public void T2(boolean z10) {
        View view;
        this.f70573l.f80978d.setEnabled(!z10);
        this.f70573l.f80981g.setEnabled(!z10);
        this.f70573l.f80984j.setEnabled(!z10);
        this.f70573l.f80986l.setEnabled(!z10);
        this.f70573l.f80989o.setEnabled(!z10);
        int i10 = g.f70594a[this.f70583v.ordinal()];
        if (i10 == 1) {
            this.f70574m.f85309b.setEnabled(!z10);
            view = this.f70574m.f85310c;
        } else if (i10 == 2) {
            this.f70575n.f85523c.getEditText().setEnabled(!z10);
            this.f70575n.f85524d.getEditText().setEnabled(!z10);
            this.f70575n.f85526f.setEnabled(!z10);
            this.f70575n.f85527g.setEnabled(!z10);
            view = this.f70575n.f85525e;
        } else {
            return;
        }
        view.setEnabled(!z10);
    }

    private void U2(EnumWanConnectType enumWanConnectType) {
        TPTwoLineItemView tPTwoLineItemView;
        int i10;
        R2();
        int i11 = g.f70594a[enumWanConnectType.ordinal()];
        if (i11 == 1) {
            this.f70574m.getRoot().setVisibility(0);
            this.f70573l.f80985k.setVisibility(0);
            this.f70573l.f80983i.setVisibility(0);
            tPTwoLineItemView = this.f70573l.f80981g;
            i10 = R.string.advanced_dynamic_ip;
        } else if (i11 == 2) {
            this.f70575n.getRoot().setVisibility(0);
            if (!"********".equals(this.f70575n.f85523c.getText()) || this.f70580s != null) {
                this.f70575n.f85523c.setInputType(129);
                this.f70575n.f85523c.setPasswordVisibilityToggleEnabled(true);
            } else {
                this.f70575n.f85523c.setInputType(145);
                this.f70575n.f85523c.setPasswordVisibilityToggleEnabled(false);
            }
            if (!this.f70571j.X()) {
                this.f70575n.f85525e.setActionChecked(false);
            }
            this.f70573l.f80985k.setVisibility(0);
            this.f70573l.f80983i.setVisibility(0);
            tPTwoLineItemView = this.f70573l.f80981g;
            i10 = R.string.advanced_pppoe;
        } else if (i11 == 3) {
            this.f70573l.f80985k.setVisibility(0);
            this.f70573l.f80983i.setVisibility(0);
            tPTwoLineItemView = this.f70573l.f80981g;
            i10 = R.string.advanced_tunnel_6to4;
        } else if (i11 == 4) {
            tPTwoLineItemView = this.f70573l.f80981g;
            i10 = R.string.advanced_bridge_ipv6;
        } else if (i11 == 5) {
            this.f70576o.getRoot().setVisibility(0);
            this.f70573l.f80985k.setVisibility(0);
            this.f70573l.f80983i.setVisibility(0);
            tPTwoLineItemView = this.f70573l.f80981g;
            i10 = R.string.advanced_6rd;
        } else {
            return;
        }
        tPTwoLineItemView.setContentText(i10);
    }

    private void V1(IPv6WanBean iPv6WanBean, UserInfoBean userInfoBean) {
        DslIspProfileBean X = this.f70572k.X();
        if ("custom".equals(X.getType())) {
            S1(iPv6WanBean, userInfoBean);
        } else if ("pppoe".equals(X.getDialType())) {
            if ("pppoev6".equals(X.getIPv6DialType())) {
                iPv6WanBean.setEnableShareIPv4UserInfo(Boolean.TRUE);
            }
        } else if ("pppoev6".equals(X.getIPv6DialType())) {
            iPv6WanBean.setEnableShareIPv4UserInfo(Boolean.FALSE);
            userInfoBean.setUsername(this.f70575n.f85524d.getText());
            userInfoBean.setPassword(this.f70575n.f85523c.getText());
            iPv6WanBean.setUserInfoBean(userInfoBean);
        }
    }

    private void V2(int i10) {
        EditText editText = this.f70576o.f85045i.getEditText();
        Objects.requireNonNull(editText);
        editText.setHint(getString(R.string.advanced_vlan_error_range_hint_format, 1, Integer.valueOf(i10)));
    }

    private boolean W1(boolean z10, int i10) {
        if (TextUtils.isEmpty(this.f70576o.f85040d.getText())) {
            if (z10) {
                this.f70576o.f85040d.setError((CharSequence) null);
            } else if (i10 == 0) {
                this.f70576o.f85040d.setError((CharSequence) getString(R.string.common_required));
            }
            V2(64);
            return false;
        }
        Integer c10 = ExtensionsKt.c(this.f70576o.f85040d.getText());
        int intValue = (c10 == null ? 32 : c10.intValue()) + 32;
        if (c10 == null || (c10.intValue() >= 0 && c10.intValue() <= 32)) {
            this.f70576o.f85040d.setError((CharSequence) null);
            V2(intValue);
            return true;
        }
        this.f70576o.f85040d.setError((CharSequence) getString(R.string.advanced_6rd_param_out_of_range, 0, 32));
        V2(64);
        return false;
    }

    private void W2(IPv6WanBean iPv6WanBean) {
        int i10 = 8;
        if (iPv6WanBean.getIpInfoBean() == null) {
            this.f70576o.f85039c.setActionChecked(true);
            this.f70576o.f85041e.setVisibility(8);
            return;
        }
        TPSingleLineItemView tPSingleLineItemView = this.f70576o.f85039c;
        Boolean bool = Boolean.FALSE;
        tPSingleLineItemView.setActionChecked(true ^ bool.equals(iPv6WanBean.getIpInfoBean().getAutoConfig()));
        Group group = this.f70576o.f85041e;
        boolean equals = bool.equals(iPv6WanBean.getIpInfoBean().getAutoConfig());
        int i11 = 0;
        if (equals) {
            i10 = 0;
        }
        group.setVisibility(i10);
        TPTextField tPTextField = this.f70576o.f85040d;
        if (iPv6WanBean.getIpInfoBean().getIpv4MaskLength() != null) {
            i11 = iPv6WanBean.getIpInfoBean().getIpv4MaskLength().intValue();
        }
        tPTextField.setText(ExtensionsKt.a(Integer.valueOf(i11)));
        this.f70576o.f85045i.setText(ExtensionsKt.a(Integer.valueOf(iPv6WanBean.getIpInfoBean().getIp6rdPrefixLength() == null ? 32 : iPv6WanBean.getIpInfoBean().getIp6rdPrefixLength().intValue())));
        this.f70576o.f85043g.setText(iPv6WanBean.getIpInfoBean().getIp6rdPrefix());
        this.f70576o.f85047k.setText(iPv6WanBean.getIpInfoBean().getRelayIPv4Address());
    }

    private void X1(boolean z10, int i10) {
        int i11;
        TPTextField tPTextField;
        String text = this.f70576o.f85043g.getText();
        if (!TextUtils.isEmpty(text)) {
            if (text.contains(com.tplink.tpm5.component.more.wan.b.K)) {
                tPTextField = this.f70576o.f85043g;
                i11 = R.string.advanced_6rd_prefix_contain_mask_code_error;
            } else if (!text.matches(com.tplink.tpm5.component.more.wan.b.J)) {
                tPTextField = this.f70576o.f85043g;
                i11 = R.string.advanced_6rd_prefix_invalid;
            }
            tPTextField.setError((CharSequence) getString(i11));
            return;
        } else if (!z10) {
            if (i10 == 2) {
                tPTextField = this.f70576o.f85043g;
                i11 = R.string.common_required;
                tPTextField.setError((CharSequence) getString(i11));
                return;
            }
            return;
        }
        this.f70576o.f85043g.setError((CharSequence) null);
    }

    /* access modifiers changed from: private */
    public void X2() {
        if (this.f70571j.p()) {
            e3();
        } else {
            c3();
        }
    }

    private void Y1(boolean z10, int i10) {
        String str;
        TPTextField tPTextField;
        if (TextUtils.isEmpty(this.f70576o.f85045i.getText())) {
            if (!z10) {
                if (i10 == 1) {
                    tPTextField = this.f70576o.f85045i;
                    str = getString(R.string.common_required);
                } else {
                    return;
                }
            }
            this.f70576o.f85045i.setError((CharSequence) null);
            return;
        }
        Integer c10 = ExtensionsKt.c(this.f70576o.f85045i.getText());
        if (c10 != null && (c10.intValue() < 1 || c10.intValue() > 64)) {
            tPTextField = this.f70576o.f85045i;
            str = getString(R.string.advanced_6rd_param_out_of_range, 1, 64);
        }
        this.f70576o.f85045i.setError((CharSequence) null);
        return;
        tPTextField.setError((CharSequence) str);
    }

    /* access modifiers changed from: private */
    public void Y2(IPv6InfoBean iPv6InfoBean) {
        if (iPv6InfoBean != null) {
            b3(iPv6InfoBean.isEnable());
            if (!(!iPv6InfoBean.isEnable() || iPv6InfoBean.getIPv6WanBean() == null || iPv6InfoBean.getIPv6WanBean().getWanConnectType() == null)) {
                this.f70583v = iPv6InfoBean.getIPv6WanBean().getWanConnectType();
                this.f70582u = iPv6InfoBean.getIPv6WanBean().getWanConnectType();
                a3(iPv6InfoBean, true);
            }
            IPv6InfoBean T = this.f70571j.T();
            if (!(T == null || T.getIPv6WanBean() == null || T.getIPv6WanBean().getWanConnectType() == null || (T.getIPv6WanBean().getWanConnectType() == this.f70583v && iPv6InfoBean.isEnable()))) {
                if (!iPv6InfoBean.isEnable()) {
                    this.f70583v = T.getIPv6WanBean().getWanConnectType();
                    this.f70582u = T.getIPv6WanBean().getWanConnectType();
                }
                a3(T, !iPv6InfoBean.isEnable());
            }
        }
        U2(this.f70583v);
        if (this.f70571j.p()) {
            f3();
        }
        X2();
    }

    private boolean Z1(boolean z10, int i10) {
        if (TextUtils.isEmpty(this.f70576o.f85045i.getText())) {
            if (z10) {
                this.f70576o.f85045i.setError((CharSequence) null);
            } else if (i10 == 1) {
                this.f70576o.f85045i.setError((CharSequence) getString(R.string.common_required));
            }
            return false;
        }
        Integer c10 = ExtensionsKt.c(this.f70576o.f85045i.getText());
        Integer c11 = ExtensionsKt.c(this.f70576o.f85040d.getText());
        int intValue = (c11 == null ? 32 : c11.intValue()) + 32;
        if (c10 == null || (c10.intValue() >= 1 && c10.intValue() <= intValue)) {
            this.f70576o.f85045i.setError((CharSequence) null);
            return true;
        }
        this.f70576o.f85045i.setError((CharSequence) getString(R.string.advanced_6rd_param_out_of_range, 1, Integer.valueOf(intValue)));
        return false;
    }

    /* access modifiers changed from: private */
    public void Z2(EnumWanConnectType enumWanConnectType) {
        if (!EnumWanConnectType.PPPOE_V4.equals(enumWanConnectType) && EnumWanConnectType.PPPOE_V6.equals(this.f70583v)) {
            this.f70575n.f85525e.setActionChecked(false);
            this.f70575n.f85524d.setVisibility(0);
            this.f70575n.f85523c.setVisibility(0);
        }
    }

    private boolean a2(boolean z10, int i10) {
        TPTextField tPTextField;
        int i11;
        String text = this.f70576o.f85043g.getText();
        Integer c10 = ExtensionsKt.c(this.f70576o.f85045i.getText());
        if (TextUtils.isEmpty(text)) {
            if (z10) {
                this.f70576o.f85043g.setError((CharSequence) null);
            } else if (i10 == 2) {
                this.f70576o.f85043g.setError((CharSequence) getString(R.string.common_required));
            }
            return false;
        }
        if (text.contains(com.tplink.tpm5.component.more.wan.b.K)) {
            tPTextField = this.f70576o.f85043g;
            i11 = R.string.advanced_6rd_prefix_contain_mask_code_error;
        } else {
            if (text.matches(com.tplink.tpm5.component.more.wan.b.J)) {
                if (this.f70571j.K(text, Integer.valueOf(c10 == null ? 32 : c10.intValue()))) {
                    this.f70576o.f85043g.setError((CharSequence) null);
                    return true;
                }
            }
            tPTextField = this.f70576o.f85043g;
            i11 = R.string.advanced_6rd_prefix_invalid;
        }
        tPTextField.setError((CharSequence) getString(i11));
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a3(com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean r4, boolean r5) {
        /*
            r3 = this;
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean r0 = r4.getIPv6WanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6LanBean r4 = r4.getIPv6LanBean()
            if (r5 == 0) goto L_0x0058
            boolean r5 = r0.isAutoDNS()
            r3.f70581t = r5
            com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r5 = r0.getAddressType()
            if (r5 == 0) goto L_0x001c
            com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r5 = r0.getAddressType()
            r3.f70584w = r5
        L_0x001c:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r5 = r0.getIpInfoBean()
            java.lang.String r1 = ""
            if (r5 == 0) goto L_0x0030
            java.lang.String r2 = r5.getPrimaryDNS()
            if (r2 != 0) goto L_0x002b
            goto L_0x0030
        L_0x002b:
            java.lang.String r2 = r5.getPrimaryDNS()
            goto L_0x0031
        L_0x0030:
            r2 = r1
        L_0x0031:
            r3.f70577p = r2
            if (r5 == 0) goto L_0x0040
            java.lang.String r2 = r5.getSecondaryDNS()
            if (r2 != 0) goto L_0x003c
            goto L_0x0040
        L_0x003c:
            java.lang.String r1 = r5.getSecondaryDNS()
        L_0x0040:
            r3.f70578q = r1
            com.tplink.tpm5.component.more.wan.viewmodel.a1 r5 = r3.f70571j
            boolean r5 = r5.B()
            if (r5 == 0) goto L_0x0058
            if (r4 == 0) goto L_0x0058
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r5 = r4.getAssignedType()
            if (r5 == 0) goto L_0x0058
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r4 = r4.getAssignedType()
            r3.f70585x = r4
        L_0x0058:
            gk.ca r4 = r3.f70573l
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f80986l
            boolean r5 = r3.f70581t
            if (r5 == 0) goto L_0x0064
            r5 = 2131952030(0x7f13019e, float:1.9540491E38)
            goto L_0x0067
        L_0x0064:
            r5 = 2131954366(0x7f130abe, float:1.954523E38)
        L_0x0067:
            r4.setContentText((int) r5)
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r4 = r0.getWanConnectType()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DYNAMIC_IPV6
            if (r4 != r5) goto L_0x0097
            gk.sl r4 = r3.f70574m
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f85310c
            android.content.Context r5 = r3.requireContext()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r1 = r3.f70584w
            java.lang.String r5 = com.tplink.tpm5.component.more.wan.b.c(r5, r1)
            r4.setContentText((java.lang.String) r5)
            com.tplink.tpm5.component.more.wan.viewmodel.a1 r4 = r3.f70571j
            boolean r4 = r4.B()
            if (r4 == 0) goto L_0x00bd
            gk.sl r4 = r3.f70574m
            com.tplink.design.list.TPSingleLineItemView r4 = r4.f85309b
        L_0x008f:
            boolean r5 = r0.enablePrefixDelegation()
            r4.setActionChecked(r5)
            goto L_0x00bd
        L_0x0097:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r4 = r0.getWanConnectType()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V6
            if (r4 != r5) goto L_0x00bd
            gk.tl r4 = r3.f70575n
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f85527g
            android.content.Context r5 = r3.requireContext()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r1 = r3.f70584w
            java.lang.String r5 = com.tplink.tpm5.component.more.wan.b.c(r5, r1)
            r4.setContentText((java.lang.String) r5)
            com.tplink.tpm5.component.more.wan.viewmodel.a1 r4 = r3.f70571j
            boolean r4 = r4.B()
            if (r4 == 0) goto L_0x00bd
            gk.tl r4 = r3.f70575n
            com.tplink.design.list.TPSingleLineItemView r4 = r4.f85526f
            goto L_0x008f
        L_0x00bd:
            gk.ca r4 = r3.f70573l
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f80984j
            android.content.Context r5 = r3.requireContext()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r1 = r3.f70585x
            java.lang.String r5 = com.tplink.tpm5.component.more.wan.b.a(r5, r1)
            r4.setContentText((java.lang.String) r5)
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r4 = r0.getWanConnectType()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V6
            if (r4 != r5) goto L_0x00da
            r3.d3(r0)
            goto L_0x00e5
        L_0x00da:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r4 = r0.getWanConnectType()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.IPV6_6RD
            if (r4 != r5) goto L_0x00e5
            r3.W2(r0)
        L_0x00e5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv6ConnectionDetailFragment.a3(com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean, boolean):void");
    }

    /* access modifiers changed from: private */
    public void b2(boolean z10, int i10) {
        if (!W1(z10, i10)) {
            Y1(z10, i10);
        } else if (Z1(z10, i10)) {
            a2(z10, i10);
            return;
        }
        X1(z10, i10);
    }

    private void b3(boolean z10) {
        this.f70573l.f80978d.setActionChecked(z10);
        this.f70573l.f80976b.setVisibility(z10 ? 0 : 8);
    }

    private boolean c2() {
        if (this.f70571j.p()) {
            DslIspProfileBean X = this.f70572k.X();
            WanIspResult W = this.f70572k.W();
            if (W == null || W.getIpv6() == null || W.getIsp() == null) {
                return false;
            }
            String name = W.getIsp().getName();
            String type = W.getIsp().getType();
            if (!Objects.equals(type, X.getType())) {
                return true;
            }
            if ("custom".equals(type)) {
                return v2(W);
            }
            if (!Objects.equals(name, X.getIspName())) {
                return true;
            }
            return v2(W);
        } else if (this.f70571j.O() == null) {
            return false;
        } else {
            if (this.f70571j.O().isEnable() != this.f70573l.f80978d.I()) {
                return true;
            }
            if (this.f70573l.f80978d.I()) {
                return x2();
            }
            return false;
        }
    }

    private void c3() {
        this.f70571j.j0(U1());
        this.f70571j.h0(Boolean.valueOf(c2()));
    }

    private int d2(EnumIPv6AddressType enumIPv6AddressType) {
        int i10 = g.f70595b[enumIPv6AddressType.ordinal()];
        if (i10 == 1) {
            return R.string.advanced_address_stateful;
        }
        if (i10 == 2) {
            return R.string.advanced_get_ipv6_stateless;
        }
        if (i10 == 3) {
            return R.string.advanced_ipv6_address_type_non_address;
        }
        if (i10 != 4) {
            return 0;
        }
        return R.string.advanced_ipv6_address_type_auto;
    }

    private void d3(IPv6WanBean iPv6WanBean) {
        String str;
        if (this.f70583v == EnumWanConnectType.PPPOE_V6) {
            this.f70575n.f85525e.setActionChecked(iPv6WanBean.isShareIPv4UserInfo());
        }
        UserInfoBean userInfoBean = iPv6WanBean.getUserInfoBean();
        if (userInfoBean == null) {
            str = null;
            this.f70579r = null;
        } else {
            this.f70579r = userInfoBean.getUsername();
            str = userInfoBean.getPassword();
        }
        this.f70580s = str;
        String str2 = this.f70580s;
        if (TextUtils.isEmpty(this.f70579r) || this.f70580s != null) {
            this.f70575n.f85523c.setInputType(129);
            this.f70575n.f85523c.setPasswordVisibilityToggleEnabled(true);
        } else {
            this.f70575n.f85523c.setInputType(145);
            this.f70575n.f85523c.setPasswordVisibilityToggleEnabled(false);
            str2 = "********";
        }
        this.f70575n.f85524d.setText(this.f70579r);
        this.f70575n.f85523c.setText(str2);
        if (this.f70571j.p()) {
            DslIspProfileBean X = this.f70572k.X();
            boolean equals = "pppoe".equals(X.getDialType());
            boolean equals2 = "pppoev6".equals(X.getIPv6DialType());
            if (equals) {
                if (equals2) {
                    this.f70575n.f85525e.setActionChecked(true);
                    this.f70575n.f85525e.K(false);
                    this.f70575n.f85525e.setVisibility(0);
                    this.f70575n.f85524d.setVisibility(8);
                    this.f70575n.f85523c.setVisibility(8);
                    this.f70575n.f85525e.setEnabled(false);
                    this.f70575n.f85525e.setEnabled(false);
                    this.f70575n.f85525e.getTitle().setEnabled(false);
                }
            } else if (equals2) {
                this.f70575n.f85525e.setActionChecked(false);
                this.f70575n.f85525e.K(true);
                this.f70575n.f85525e.setVisibility(8);
                this.f70575n.f85524d.setVisibility(0);
                this.f70575n.f85523c.setVisibility(0);
            }
        }
    }

    private int e2(EnumWanAssignedType enumWanAssignedType) {
        int i10 = g.f70596c[enumWanAssignedType.ordinal()];
        if (i10 == 1) {
            return R.string.advanced_ipv6_assigned_type_nd_proxy;
        }
        if (i10 == 2) {
            return R.string.advanced_ipv6_assigned_type_slaac_stateless_dhcp;
        }
        if (i10 == 3) {
            return R.string.advanced_ipv6_assigned_type_dhcp_v6;
        }
        if (i10 != 4) {
            return 0;
        }
        return R.string.advanced_ipv6_assigned_type_slaac_rdnss;
    }

    private void e3() {
        boolean c22 = c2();
        this.f70572k.d0((Boolean) null, Boolean.valueOf(c22));
        if (c22) {
            IPv6InfoBean U1 = U1();
            boolean w22 = w2(U1);
            this.f70572k.e0((Boolean) null, Boolean.valueOf(w22));
            if (w22) {
                WanIPv6Result wanIPv6Result = new WanIPv6Result();
                wanIPv6Result.setEnableIPv6(U1.isEnable());
                wanIPv6Result.setIPv6WanBean(U1.getIPv6WanBean());
                wanIPv6Result.setIPv6LanBean(U1.getIPv6LanBean());
                this.f70572k.g0(wanIPv6Result);
                return;
            }
            return;
        }
        this.f70572k.e0((Boolean) null, Boolean.FALSE);
    }

    private ArrayList<Integer> f2() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(Integer.valueOf(R.string.advanced_address_stateful));
        arrayList.add(Integer.valueOf(R.string.advanced_get_ipv6_stateless));
        if (this.f70571j.B()) {
            arrayList.add(Integer.valueOf(R.string.advanced_ipv6_address_type_non_address));
            arrayList.add(Integer.valueOf(R.string.advanced_ipv6_address_type_auto));
        }
        return arrayList;
    }

    private void f3() {
        DslIspProfileBean X = this.f70572k.X();
        if ("isp".equals(X.getType())) {
            this.f70573l.f80981g.setEnabled(false);
            EnumVLANMode N = this.f70572k.N(X.getIspName());
            if (!(N == null || N == EnumVLANMode.CUSTOM)) {
                this.f70573l.f80988n.setVisibility(0);
                this.f70573l.f80989o.setContentText(String.valueOf(N.getVlanId()));
                return;
            }
        } else {
            this.f70573l.f80981g.setEnabled(true);
        }
        this.f70573l.f80988n.setVisibility(8);
    }

    private ArrayList<Integer> g2() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(Integer.valueOf(R.string.advanced_ipv6_assigned_type_nd_proxy));
        arrayList.add(Integer.valueOf(R.string.advanced_ipv6_assigned_type_slaac_stateless_dhcp));
        arrayList.add(Integer.valueOf(R.string.advanced_ipv6_assigned_type_dhcp_v6));
        arrayList.add(Integer.valueOf(R.string.advanced_ipv6_assigned_type_slaac_rdnss));
        return arrayList;
    }

    private androidx.activity.result.g<Intent> h2() {
        return registerForActivityResult(new b.n(), new x0(this));
    }

    private androidx.activity.result.g<Intent> i2() {
        return registerForActivityResult(new b.n(), new m1(this));
    }

    private androidx.activity.result.g<Intent> j2() {
        return registerForActivityResult(new b.n(), new p1(this));
    }

    private void k2() {
        Intent intent = new Intent(requireActivity(), ConnectionTypeSelectActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable(ConnectionTypeSelectActivity.f70519y1, this.f70583v);
        bundle.putBoolean(ConnectionTypeSelectActivity.V1, true);
        bundle.putBoolean(ConnectionTypeSelectActivity.f70516b2, this.f70571j.W());
        bundle.putBoolean(ConnectionTypeSelectActivity.f70517i2, this.f70571j.Y());
        intent.putExtras(bundle);
        this.f70586y.b(intent);
    }

    private void l2() {
        Intent intent = new Intent(requireActivity(), WanDnsAddressActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean(WanDnsAddressActivity.f70622x1, false);
        bundle.putBoolean(WanDnsAddressActivity.f70623y1, this.f70581t);
        bundle.putString(WanDnsAddressActivity.V1, this.f70577p);
        bundle.putString(WanDnsAddressActivity.f70621b2, this.f70578q);
        intent.putExtras(bundle);
        this.f70587z.b(intent);
    }

    private void m2(int i10, int i11, ArrayList<Integer> arrayList) {
        Intent intent = new Intent(requireActivity(), WanCommonSelectActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt(WanCommonSelectActivity.Z, i10);
        bundle.putInt(WanCommonSelectActivity.f70620i1, i11);
        bundle.putIntegerArrayList(WanCommonSelectActivity.f70619b1, arrayList);
        intent.putExtras(bundle);
        this.A.b(intent);
    }

    private void n2(Intent intent) {
        EnumWanConnectType enumWanConnectType = (EnumWanConnectType) intent.getSerializableExtra(ConnectionTypeSelectActivity.f70519y1);
        boolean booleanExtra = intent.getBooleanExtra(ConnectionTypeSelectActivity.V1, true);
        if (enumWanConnectType != null && booleanExtra) {
            this.f70583v = enumWanConnectType;
            U2(enumWanConnectType);
        }
        X2();
    }

    private void o2(Intent intent) {
        this.f70581t = intent.getBooleanExtra(WanDnsAddressActivity.f70623y1, true);
        String stringExtra = intent.getStringExtra(WanDnsAddressActivity.V1);
        String stringExtra2 = intent.getStringExtra(WanDnsAddressActivity.f70621b2);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f70577p = stringExtra;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f70578q = stringExtra2;
        this.f70573l.f80986l.setContentText(this.f70581t ? R.string.advanced_ipv6_address_type_auto : R.string.internet_connection_dns_manual);
        X2();
    }

    private void p2(Intent intent) {
        EnumWanAssignedType enumWanAssignedType;
        EnumIPv6AddressType enumIPv6AddressType;
        int intExtra = intent.getIntExtra(WanCommonSelectActivity.f70620i1, 0);
        if (intExtra == R.string.advanced_address_stateful) {
            enumIPv6AddressType = EnumIPv6AddressType.STATEFUL;
        } else if (intExtra == R.string.advanced_get_ipv6_stateless) {
            enumIPv6AddressType = EnumIPv6AddressType.STATELESS;
        } else if (intExtra == R.string.advanced_ipv6_address_type_non_address) {
            enumIPv6AddressType = EnumIPv6AddressType.NON_ADDRESS;
        } else if (intExtra == R.string.advanced_ipv6_address_type_auto) {
            enumIPv6AddressType = EnumIPv6AddressType.AUTO;
        } else {
            if (intExtra == R.string.advanced_ipv6_assigned_type_nd_proxy) {
                enumWanAssignedType = EnumWanAssignedType.ND_PROXY;
            } else if (intExtra == R.string.advanced_ipv6_assigned_type_slaac_stateless_dhcp) {
                enumWanAssignedType = EnumWanAssignedType.SLAAC;
            } else if (intExtra == R.string.advanced_ipv6_assigned_type_dhcp_v6) {
                enumWanAssignedType = EnumWanAssignedType.DHCPV6;
            } else {
                if (intExtra == R.string.advanced_ipv6_assigned_type_slaac_rdnss) {
                    enumWanAssignedType = EnumWanAssignedType.RDNSS;
                }
                this.f70574m.f85310c.setContentText(com.tplink.tpm5.component.more.wan.b.c(requireContext(), this.f70584w));
                this.f70575n.f85527g.setContentText(com.tplink.tpm5.component.more.wan.b.c(requireContext(), this.f70584w));
                this.f70573l.f80984j.setContentText(com.tplink.tpm5.component.more.wan.b.a(requireContext(), this.f70585x));
                X2();
            }
            this.f70585x = enumWanAssignedType;
            this.f70574m.f85310c.setContentText(com.tplink.tpm5.component.more.wan.b.c(requireContext(), this.f70584w));
            this.f70575n.f85527g.setContentText(com.tplink.tpm5.component.more.wan.b.c(requireContext(), this.f70584w));
            this.f70573l.f80984j.setContentText(com.tplink.tpm5.component.more.wan.b.a(requireContext(), this.f70585x));
            X2();
        }
        this.f70584w = enumIPv6AddressType;
        this.f70574m.f85310c.setContentText(com.tplink.tpm5.component.more.wan.b.c(requireContext(), this.f70584w));
        this.f70575n.f85527g.setContentText(com.tplink.tpm5.component.more.wan.b.c(requireContext(), this.f70584w));
        this.f70573l.f80984j.setContentText(com.tplink.tpm5.component.more.wan.b.a(requireContext(), this.f70585x));
        X2();
    }

    private void q2(boolean z10) {
        if (z10) {
            com.tplink.design.dialog.b.d();
            requireActivity().finish();
        }
    }

    private void r2() {
        this.f70576o.f85039c.getActionSwitch().setOnUserCheckedChangeListener(new u0(this));
        this.f70576o.f85040d.addTextChangedListener(new c());
        EditText editText = this.f70576o.f85040d.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new f1(this));
        EditText editText2 = this.f70576o.f85040d.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setHint(getString(R.string.advanced_vlan_error_range_hint_format, 0, 32));
        this.f70576o.f85045i.addTextChangedListener(new d());
        EditText editText3 = this.f70576o.f85045i.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnFocusChangeListener(new j1(this));
        V2(64);
        this.f70576o.f85043g.addTextChangedListener(new e());
        this.f70576o.f85043g.getEditText().setOnFocusChangeListener(new k1(this));
        this.f70576o.f85047k.addTextChangedListener(new f());
        this.f70576o.f85047k.getEditText().setOnFocusChangeListener(new l1(this));
        this.f70576o.f85040d.setText(ExtensionsKt.a(0));
        this.f70576o.f85045i.setText(ExtensionsKt.a(32));
    }

    private void s2() {
        this.f70574m.f85309b.setActionChecked(true);
        this.f70574m.f85309b.setActionCheckedChangeListener(new n1(this));
        this.f70574m.f85310c.setOnClickListener(new o1(this));
    }

    private void t2() {
        this.f70575n.f85525e.setActionCheckedChangeListener(new q1(this));
        this.f70575n.f85524d.addTextChangedListener(new a());
        this.f70575n.f85523c.addTextChangedListener(new b());
        this.f70575n.f85527g.setOnClickListener(new v0(this));
        this.f70575n.f85526f.setActionChecked(true);
        this.f70575n.f85526f.setActionCheckedChangeListener(new w0(this));
    }

    private void u2() {
        this.f70573l.f80981g.setOnClickListener(new e1(this));
        this.f70573l.f80986l.setOnClickListener(new g1(this));
        this.f70573l.f80984j.setOnClickListener(new h1(this));
        s2();
        t2();
        r2();
        this.f70573l.f80977c.setVisibility(0);
        this.f70573l.f80978d.setActionCheckedChangeListener(new i1(this));
        this.f70573l.f80986l.setContentText(this.f70581t ? R.string.advanced_ipv6_address_type_auto : R.string.internet_connection_dns_manual);
        this.f70574m.f85310c.setContentText(com.tplink.tpm5.component.more.wan.b.c(requireContext(), this.f70584w));
        this.f70575n.f85527g.setContentText(com.tplink.tpm5.component.more.wan.b.c(requireContext(), this.f70584w));
        this.f70573l.f80984j.setContentText(com.tplink.tpm5.component.more.wan.b.a(requireContext(), this.f70585x));
    }

    private boolean v2(WanIspResult wanIspResult) {
        if (wanIspResult.getIpv6().isEnableIPv6() != this.f70573l.f80978d.I()) {
            return true;
        }
        if (this.f70573l.f80978d.I()) {
            return x2();
        }
        return false;
    }

    private boolean w2(IPv6InfoBean iPv6InfoBean) {
        if (iPv6InfoBean == null) {
            return false;
        }
        if (iPv6InfoBean.isEnable()) {
            return this.f70571j.a0(iPv6InfoBean);
        }
        return true;
    }

    private boolean x2() {
        return this.f70571j.Z(this.f70583v, this.f70584w, this.f70575n.f85525e.I(), this.f70575n.f85524d.getText(), this.f70575n.f85523c.getText(), this.f70576o.f85039c.I(), ExtensionsKt.c(this.f70576o.f85040d.getText()), ExtensionsKt.c(this.f70576o.f85045i.getText()), this.f70576o.f85043g.getText(), this.f70576o.f85047k.getText(), this.f70581t, this.f70577p, this.f70578q, (this.f70583v == EnumWanConnectType.DYNAMIC_IPV6 ? this.f70574m.f85309b : this.f70575n.f85526f).I(), this.f70585x);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            n2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            o2(b10);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: O1 */
    public ca q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ca d10 = ca.d(layoutInflater, viewGroup, false);
        this.f70573l = d10;
        this.f70574m = d10.f80979e;
        this.f70575n = d10.f80987m;
        this.f70576o = d10.f80982h;
        return d10;
    }

    public IPv6InfoBean U1() {
        boolean I = this.f70573l.f80978d.I();
        IPv6InfoBean iPv6InfoBean = new IPv6InfoBean();
        iPv6InfoBean.setEnable(I);
        if (I) {
            IPv6WanBean iPv6WanBean = new IPv6WanBean();
            IPInfoBean iPInfoBean = new IPInfoBean();
            UserInfoBean userInfoBean = new UserInfoBean();
            IPv6LanBean iPv6LanBean = new IPv6LanBean();
            iPv6WanBean.setWanConnectType(this.f70583v);
            int i10 = g.f70594a[this.f70583v.ordinal()];
            if (i10 == 1) {
                P1(iPv6WanBean, iPv6LanBean, iPInfoBean);
            } else if (i10 == 2) {
                T1(iPv6WanBean, iPv6LanBean, iPInfoBean, userInfoBean);
            } else if (i10 == 3) {
                Q1(iPv6WanBean, iPv6LanBean, iPInfoBean);
            } else if (i10 == 5) {
                R1(iPv6WanBean, iPv6LanBean, iPInfoBean);
            }
            iPv6InfoBean.setIPv6WanBean(iPv6WanBean);
            if (this.f70571j.B()) {
                iPv6InfoBean.setIPv6LanBean(iPv6LanBean);
            }
        }
        return iPv6InfoBean;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f70571j = (a1) new w0((androidx.lifecycle.a1) requireActivity(), (w0.b) new i(requireActivity())).a(a1.class);
        this.f70572k = (f1) new w0((androidx.lifecycle.a1) requireActivity(), (w0.b) new i(requireActivity())).a(f1.class);
        this.f70571j.P().j(getViewLifecycleOwner(), new y0(this));
        this.f70571j.j().j(getViewLifecycleOwner(), new z0(this));
        this.f70571j.h().j(getViewLifecycleOwner(), new a1(this));
        this.f70571j.R().j(getViewLifecycleOwner(), new b1(this));
        this.f70571j.Q().j(getViewLifecycleOwner(), new c1(this));
        if (!this.f70571j.p()) {
            this.f70571j.e().j(this, new d1(this));
            this.f70571j.V();
        }
        u2();
    }
}
