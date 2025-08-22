package com.tplink.tpm5.component.more.wan.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.lan.view.DHCPServerSettingActivity;
import com.tplink.tpm5.component.more.lan.view.LanIPSettingActivity;
import com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.ServiceInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv4Result;
import com.tplink.tpm5.component.more.wan.viewmodel.f1;
import com.tplink.tpm5.component.more.wan.viewmodel.v0;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.DsLiteType;
import com.tplink.tpm5.component.quicksetup.repository.bo.DsLiteTypeAftr;
import gk.ba;
import gk.pl;
import gk.ql;
import gk.ul;
import gk.vl;
import gk.wl;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

public class IPv4ConnectionDetailFragment extends BaseMvvmFragment<ba> {
    private static sb.c W;
    private String A;
    private String B;
    private String C;
    private String D;
    private String E = "";
    private String F = "";
    private EnumWanConnectType G;
    private EnumWanConnectType H;
    private EnumWanConnectType I;
    private final androidx.activity.result.g<Intent> J;
    private final androidx.activity.result.g<Intent> K;
    private final androidx.activity.result.g<Intent> L;
    private final androidx.activity.result.g<Intent> M;
    private boolean P;
    private Integer Q;
    private sb.c S;

    /* renamed from: j  reason: collision with root package name */
    private v0 f70523j;

    /* renamed from: k  reason: collision with root package name */
    private f1 f70524k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public ba f70525l;

    /* renamed from: m  reason: collision with root package name */
    private ql f70526m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public wl f70527n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public vl f70528o;

    /* renamed from: p  reason: collision with root package name */
    private ul f70529p;

    /* renamed from: q  reason: collision with root package name */
    private ul f70530q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public pl f70531r;

    /* renamed from: s  reason: collision with root package name */
    private final AtomicBoolean f70532s = new AtomicBoolean(false);

    /* renamed from: t  reason: collision with root package name */
    private boolean f70533t = true;

    /* renamed from: u  reason: collision with root package name */
    private boolean f70534u = true;

    /* renamed from: v  reason: collision with root package name */
    private String f70535v;

    /* renamed from: w  reason: collision with root package name */
    private String f70536w;

    /* renamed from: x  reason: collision with root package name */
    private String f70537x;

    /* renamed from: y  reason: collision with root package name */
    private String f70538y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f70539z;

    class a extends s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ul f70540a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(ul ulVar) {
            super((j) null);
            this.f70540a = ulVar;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (xd.b.d(editable.toString()) > 255) {
                tPTextField = this.f70540a.f85742f;
                str = IPv4ConnectionDetailFragment.this.getString(R.string.common_invalid_params_exceed_limit, 255);
            } else {
                tPTextField = this.f70540a.f85742f;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class b extends s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ul f70542a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ul ulVar) {
            super((j) null);
            this.f70542a = ulVar;
        }

        public void afterTextChanged(Editable editable) {
            this.f70542a.f85749m.setError((CharSequence) null);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class c extends s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ul f70544a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(ul ulVar) {
            super((j) null);
            this.f70544a = ulVar;
        }

        public void afterTextChanged(Editable editable) {
            this.f70544a.f85741e.setError((CharSequence) null);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class d extends s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ul f70546a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(ul ulVar) {
            super((j) null);
            this.f70546a = ulVar;
        }

        public void afterTextChanged(Editable editable) {
            this.f70546a.f85747k.setError((CharSequence) null);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class e extends s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ul f70548a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(ul ulVar) {
            super((j) null);
            this.f70548a = ulVar;
        }

        public void afterTextChanged(Editable editable) {
            this.f70548a.f85739c.setError((CharSequence) null);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class f extends s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ul f70550a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(ul ulVar) {
            super((j) null);
            this.f70550a = ulVar;
        }

        public void afterTextChanged(Editable editable) {
            this.f70550a.f85740d.setError((CharSequence) null);
            if (this.f70550a.f85743g.getError() == IPv4ConnectionDetailFragment.this.getString(R.string.advanced_ipv4_pri_dns_conflict_with_sec_dns)) {
                this.f70550a.f85743g.setError((CharSequence) null);
            }
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class g extends s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ul f70552a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(ul ulVar) {
            super((j) null);
            this.f70552a = ulVar;
        }

        public void afterTextChanged(Editable editable) {
            this.f70552a.f85743g.setError((CharSequence) null);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class h extends s {
        h() {
            super((j) null);
        }

        public void afterTextChanged(Editable editable) {
            IPv4ConnectionDetailFragment.this.f70531r.f84491c.setError((CharSequence) null);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    static /* synthetic */ class i {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f70555a;

        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType[] r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f70555a = r0
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DYNAMIC_IPV4     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V4     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.STATIC_IP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DS_LITE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DS_LITE_OTHER     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.V6_PLUS     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.OCN     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.MAP_E_V6_PLUS     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.MAP_E_IPV6_OPTION     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.MAP_E_OCN     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DS_LITE_TRANSIX     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DS_LITE_XPASS     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f70555a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DS_LITE_V6_CONNECT     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv4ConnectionDetailFragment.i.<clinit>():void");
        }
    }

    class j implements TextWatcher {
        j() {
        }

        public void afterTextChanged(Editable editable) {
            IPv4ConnectionDetailFragment.this.f70525l.f80708l.setError((CharSequence) null);
            IPv4ConnectionDetailFragment.this.e3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class k extends s {
        k() {
            super((j) null);
        }

        public void afterTextChanged(Editable editable) {
            IPv4ConnectionDetailFragment.this.f70527n.f86215d.setError((CharSequence) null);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class l extends s {
        l() {
            super((j) null);
        }

        public void afterTextChanged(Editable editable) {
            IPv4ConnectionDetailFragment.this.f70527n.f86213b.setError((CharSequence) null);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class m extends s {
        m() {
            super((j) null);
        }

        public void afterTextChanged(Editable editable) {
            IPv4ConnectionDetailFragment.this.f70527n.f86217f.setError((CharSequence) null);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class n extends s {
        n() {
            super((j) null);
        }

        public void afterTextChanged(Editable editable) {
            IPv4ConnectionDetailFragment.this.f70527n.f86214c.setError((CharSequence) null);
            if (IPv4ConnectionDetailFragment.this.f70527n.f86216e.getError() == IPv4ConnectionDetailFragment.this.getString(R.string.advanced_ipv4_pri_dns_conflict_with_sec_dns)) {
                IPv4ConnectionDetailFragment.this.f70527n.f86216e.setError((CharSequence) null);
            }
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class o extends s {
        o() {
            super((j) null);
        }

        public void afterTextChanged(Editable editable) {
            IPv4ConnectionDetailFragment.this.f70527n.f86216e.setError((CharSequence) null);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class p extends s {
        p() {
            super((j) null);
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (xd.b.d(editable.toString()) > 255) {
                tPTextField = IPv4ConnectionDetailFragment.this.f70528o.f86000l;
                str = IPv4ConnectionDetailFragment.this.getString(R.string.common_invalid_params_exceed_limit, 255);
            } else {
                tPTextField = IPv4ConnectionDetailFragment.this.f70528o.f86000l;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class q extends s {
        q() {
            super((j) null);
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (xd.b.d(editable.toString()) > 255) {
                tPTextField = IPv4ConnectionDetailFragment.this.f70528o.f85999k;
                str = IPv4ConnectionDetailFragment.this.getString(R.string.common_invalid_params_exceed_limit, 255);
            } else {
                tPTextField = IPv4ConnectionDetailFragment.this.f70528o.f85999k;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    class r extends s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ul f70564a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(ul ulVar) {
            super((j) null);
            this.f70564a = ulVar;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (xd.b.d(editable.toString()) > 255) {
                tPTextField = this.f70564a.f85748l;
                str = IPv4ConnectionDetailFragment.this.getString(R.string.common_invalid_params_exceed_limit, 255);
            } else {
                tPTextField = this.f70564a.f85748l;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            IPv4ConnectionDetailFragment.this.e3();
        }
    }

    private static class s implements TextWatcher {
        private s() {
        }

        /* synthetic */ s(j jVar) {
            this();
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public IPv4ConnectionDetailFragment() {
        EnumWanConnectType enumWanConnectType = EnumWanConnectType.DYNAMIC_IPV4;
        this.H = enumWanConnectType;
        this.I = enumWanConnectType;
        this.J = a2();
        this.K = e2();
        this.L = b2();
        this.M = c2();
        this.P = false;
    }

    private boolean A2() {
        return (this.f70525l.f80699c.getVisibility() != 0 || (!TextUtils.isEmpty(this.f70525l.f80708l.getText()) && TextUtils.isEmpty(this.f70525l.f80708l.getError()))) && !TextUtils.isEmpty(this.f70527n.f86215d.getText()) && TextUtils.isEmpty(this.f70527n.f86215d.getError()) && !TextUtils.isEmpty(this.f70527n.f86213b.getText()) && TextUtils.isEmpty(this.f70527n.f86213b.getError()) && !TextUtils.isEmpty(this.f70527n.f86217f.getText()) && TextUtils.isEmpty(this.f70527n.f86217f.getError()) && !TextUtils.isEmpty(this.f70527n.f86214c.getText()) && TextUtils.isEmpty(this.f70527n.f86214c.getError());
    }

    private boolean B2() {
        if (this.f70523j.g0(this.H)) {
            return true;
        }
        EnumWanConnectType enumWanConnectType = this.H;
        if (enumWanConnectType == EnumWanConnectType.DYNAMIC_IPV4) {
            return this.f70523j.l0(this.f70533t, this.f70535v, this.f70536w, P1(this.f70525l.f80708l.getText()));
        }
        if (enumWanConnectType == EnumWanConnectType.PPPOE_V4) {
            return this.f70523j.l0(this.f70534u, this.f70537x, this.f70538y, P1(this.f70525l.f80708l.getText())) || x2();
        }
        if (enumWanConnectType == EnumWanConnectType.STATIC_IP) {
            return this.f70523j.u0(this.f70527n.f86215d.getText(), this.f70527n.f86217f.getText(), this.f70527n.f86213b.getText(), this.f70527n.f86214c.getText(), this.f70527n.f86216e.getText(), P1(this.f70525l.f80708l.getText()));
        }
        if (enumWanConnectType == EnumWanConnectType.L2TP) {
            return this.f70523j.o0(this.f70529p.f85748l.getText(), this.f70529p.f85742f.getText(), this.f70529p.f85749m.getText(), this.I, this.f70529p.f85741e.getText(), this.f70529p.f85747k.getText(), this.f70529p.f85739c.getText(), this.f70529p.f85740d.getText(), this.f70529p.f85743g.getText(), P1(this.f70525l.f80708l.getText()));
        }
        if (enumWanConnectType == EnumWanConnectType.PPTP) {
            return this.f70523j.o0(this.f70530q.f85748l.getText(), this.f70530q.f85742f.getText(), this.f70530q.f85749m.getText(), this.I, this.f70530q.f85741e.getText(), this.f70530q.f85747k.getText(), this.f70530q.f85739c.getText(), this.f70530q.f85740d.getText(), this.f70530q.f85743g.getText(), P1(this.f70525l.f80708l.getText()));
        }
        if (enumWanConnectType == EnumWanConnectType.DS_LITE || enumWanConnectType == EnumWanConnectType.DS_LITE_OTHER) {
            return this.f70523j.k0(this.f70531r.f84493e.I(), this.f70531r.f84491c.getText());
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            l2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            m2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            this.f70532s.set(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            n2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        j2(DHCPServerSettingActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        j2(LanIPSettingActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(CompoundButton compoundButton, boolean z10, boolean z11) {
        this.f70531r.f84490b.setVisibility(z10 ? 8 : 0);
        e3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv4ConnectionDetailFragment", "lambda$initDynamicIPView$4", new Object[]{view}))) {
            i2(true, this.f70533t);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv4ConnectionDetailFragment", "lambda$initL2tpPptpView$10", new Object[]{view}))) {
            h2(this.I, false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv4ConnectionDetailFragment", "lambda$initPPPoEView$5", new Object[]{view}))) {
            k2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv4ConnectionDetailFragment", "lambda$initPPPoEView$6", new Object[]{view}))) {
            i2(false, this.f70534u);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv4ConnectionDetailFragment", "lambda$initPPPoEView$7", new Object[]{view}))) {
            k2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.f70528o.f85991c.setVisibility(z10 ? 8 : 0);
            e3();
        }
    }

    private Integer P1(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv4ConnectionDetailFragment", "lambda$initPPPoEView$9", new Object[]{view}))) {
            d3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv4ConnectionDetailFragment", "lambda$initView$3", new Object[]{view}))) {
            h2(this.H, true);
        }
    }

    private void R1(IPv4WanBean iPv4WanBean) {
        if (this.f70531r.f84493e.getVisibility() != 0 || !this.f70531r.f84493e.I()) {
            iPv4WanBean.setAftrType("manual");
            iPv4WanBean.setAftrName(this.f70531r.f84491c.getText());
            return;
        }
        iPv4WanBean.setAftrType("auto");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void R2(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (W == null) {
            W = new sb.c();
        }
        if (!W.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/IPv4ConnectionDetailFragment", "lambda$showWanIspAccountDialog$18", new Object[]{view}))) {
            tPModalBottomSheet.dismissAllowingStateLoss();
        }
    }

    private void S1(IPv4WanBean iPv4WanBean) {
        iPv4WanBean.setEnableAutoDNS(Boolean.valueOf(this.f70533t));
        iPv4WanBean.setMtuSize(P1(this.f70525l.f80708l.getText()));
        if (!iPv4WanBean.isAutoDns()) {
            IPInfoBean iPInfoBean = new IPInfoBean();
            iPInfoBean.setPrimaryDNS(this.f70535v);
            iPInfoBean.setSecondaryDNS(this.f70536w);
            iPv4WanBean.setIpInfoBean(iPInfoBean);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003c, code lost:
        if (r2.equals(r1) == false) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0050, code lost:
        if (java.util.Objects.equals(r2, "********") == false) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005e, code lost:
        if (android.text.TextUtils.isEmpty(r2) == false) goto L_0x0064;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void T1(com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r7, gk.ul r8) {
        /*
            r6 = this;
            com.tplink.design.text.TPTextField r0 = r8.f85749m
            java.lang.String r0 = r0.getText()
            com.tplink.design.text.TPTextField r1 = r8.f85748l
            java.lang.String r1 = r1.getText()
            com.tplink.design.text.TPTextField r2 = r8.f85742f
            java.lang.String r2 = r2.getText()
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r3 = new com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean
            r3.<init>()
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r4 = r6.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = r6.G
            if (r4 != r5) goto L_0x0061
            java.lang.String r4 = r6.C
            if (r4 == 0) goto L_0x0027
            boolean r4 = java.util.Objects.equals(r1, r4)
            if (r4 == 0) goto L_0x0031
        L_0x0027:
            java.lang.String r4 = r6.C
            if (r4 != 0) goto L_0x0034
            boolean r4 = android.text.TextUtils.isEmpty(r1)
            if (r4 != 0) goto L_0x0034
        L_0x0031:
            r3.setUsername(r1)
        L_0x0034:
            java.lang.String r1 = r6.D
            if (r1 == 0) goto L_0x003e
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0064
        L_0x003e:
            java.lang.String r1 = r6.D
            if (r1 != 0) goto L_0x0067
            java.lang.String r1 = r6.C
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0052
            java.lang.String r1 = "********"
            boolean r1 = java.util.Objects.equals(r2, r1)
            if (r1 == 0) goto L_0x0064
        L_0x0052:
            java.lang.String r1 = r6.C
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L_0x0067
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 != 0) goto L_0x0067
            goto L_0x0064
        L_0x0061:
            r3.setUsername(r1)
        L_0x0064:
            r3.setPassword(r2)
        L_0x0067:
            r3.setVpnServer(r0)
            r7.setUserInfoBean(r3)
            gk.ba r0 = r6.f70525l
            com.tplink.design.text.TPTextField r0 = r0.f80708l
            java.lang.String r0 = r0.getText()
            java.lang.Integer r0 = r6.P1(r0)
            r7.setMtuSize(r0)
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = r6.I
            r7.setSecondaryConnection(r0)
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = r6.I
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.STATIC_IP
            if (r0 != r1) goto L_0x00bc
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r0 = new com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean
            r0.<init>()
            com.tplink.design.text.TPTextField r1 = r8.f85741e
            java.lang.String r1 = r1.getText()
            r0.setIp(r1)
            com.tplink.design.text.TPTextField r1 = r8.f85747k
            java.lang.String r1 = r1.getText()
            r0.setMask(r1)
            com.tplink.design.text.TPTextField r1 = r8.f85739c
            java.lang.String r1 = r1.getText()
            r0.setGateway(r1)
            com.tplink.design.text.TPTextField r1 = r8.f85740d
            java.lang.String r1 = r1.getText()
            r0.setPrimaryDNS(r1)
            com.tplink.design.text.TPTextField r8 = r8.f85743g
            java.lang.String r8 = r8.getText()
            r0.setSecondaryDNS(r8)
            r7.setConnectionInfo(r0)
        L_0x00bc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv4ConnectionDetailFragment.T1(com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean, gk.ul):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(Void voidR) {
        h3((IPv4InfoBean) this.f70523j.j().f());
    }

    private void U1(IPv4WanBean iPv4WanBean) {
        iPv4WanBean.setEnableAutoDNS(Boolean.valueOf(this.f70534u));
        iPv4WanBean.setMtuSize(P1(this.f70525l.f80708l.getText()));
        if (!iPv4WanBean.isAutoDns()) {
            IPInfoBean iPInfoBean = new IPInfoBean();
            iPInfoBean.setPrimaryDNS(this.f70537x);
            iPInfoBean.setSecondaryDNS(this.f70538y);
            iPv4WanBean.setIpInfoBean(iPInfoBean);
        }
        UserInfoBean V1 = V1();
        if (this.f70523j.r0()) {
            ServiceInfoBean serviceInfoBean = new ServiceInfoBean();
            serviceInfoBean.setEnable(this.f70539z);
            serviceInfoBean.setServerName(this.F);
            serviceInfoBean.setServiceName(this.E);
            iPv4WanBean.setServiceInfoBean(serviceInfoBean);
        }
        iPv4WanBean.setUserInfoBean(V1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(Boolean bool) {
        o2(bool != null && bool.booleanValue());
    }

    private UserInfoBean V1() {
        boolean z10;
        String text = this.f70528o.f86000l.getText();
        String text2 = this.f70528o.f85999k.getText();
        UserInfoBean userInfoBean = new UserInfoBean();
        if (this.G == EnumWanConnectType.PPPOE_V4) {
            String str = this.A;
            boolean z11 = true;
            if ((str == null || Objects.equals(text, str)) && (this.A != null || TextUtils.isEmpty(text))) {
                z10 = false;
            } else {
                userInfoBean.setUsername(text);
                z10 = true;
            }
            String str2 = this.B;
            if ((str2 == null || Objects.equals(text2, str2)) && (this.B != null || ((TextUtils.isEmpty(this.A) || Objects.equals(text2, "********")) && (!TextUtils.isEmpty(this.A) || TextUtils.isEmpty(text2))))) {
                z11 = z10;
            } else {
                userInfoBean.setPassword(text2);
            }
            if (!z11) {
                userInfoBean = null;
            }
        } else {
            userInfoBean.setUsername(text);
            userInfoBean.setPassword(text2);
        }
        if (this.f70523j.p() && "isp".equals(this.f70524k.X().getType())) {
            if (userInfoBean == null) {
                userInfoBean = new UserInfoBean();
            }
            if (this.f70524k.X().isAutoAccountProfile()) {
                boolean I2 = this.f70528o.f85996h.I();
                userInfoBean.setAutoConfig(Boolean.valueOf(I2));
                if (I2) {
                    userInfoBean.setUsername(this.f70524k.X().getUsername());
                    userInfoBean.setPassword(this.f70524k.X().getPassword());
                }
            } else {
                userInfoBean.setAutoConfig(Boolean.FALSE);
            }
            userInfoBean.setUsername(text);
            userInfoBean.setPassword(text2);
        }
        return userInfoBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(Boolean bool) {
        Z2(bool.booleanValue());
    }

    private void W1(IPv4WanBean iPv4WanBean) {
        IPInfoBean iPInfoBean = new IPInfoBean();
        iPInfoBean.setIp(this.f70527n.f86215d.getText());
        iPInfoBean.setMask(this.f70527n.f86217f.getText());
        iPInfoBean.setGateway(this.f70527n.f86213b.getText());
        iPInfoBean.setPrimaryDNS(this.f70527n.f86214c.getText());
        iPInfoBean.setSecondaryDNS(this.f70527n.f86216e.getText());
        iPv4WanBean.setIpInfoBean(iPInfoBean);
        iPv4WanBean.setMtuSize(P1(this.f70525l.f80708l.getText()));
    }

    private void W2() {
        this.f70526m.getRoot().setVisibility(8);
        this.f70527n.getRoot().setVisibility(8);
        this.f70528o.getRoot().setVisibility(8);
        this.f70529p.getRoot().setVisibility(8);
        this.f70530q.getRoot().setVisibility(8);
        this.f70531r.getRoot().setVisibility(8);
    }

    private IPv4WanBean X1() {
        ul ulVar;
        IPv4WanBean iPv4WanBean = new IPv4WanBean();
        iPv4WanBean.setWanConnectType(this.H);
        switch (i.f70555a[this.H.ordinal()]) {
            case 1:
                S1(iPv4WanBean);
                break;
            case 2:
                U1(iPv4WanBean);
                break;
            case 3:
                W1(iPv4WanBean);
                break;
            case 4:
                ulVar = this.f70529p;
                break;
            case 5:
                ulVar = this.f70530q;
                break;
            case 6:
            case 7:
                R1(iPv4WanBean);
                break;
        }
        T1(iPv4WanBean, ulVar);
        p3(iPv4WanBean);
        if (this.f70523j.p()) {
            WanIspResult W2 = this.f70524k.W();
            if (!(!"isp".equals(this.f70524k.X().getType()) || W2 == null || W2.getIpv4() == null)) {
                WanIPv4Result ipv4 = W2.getIpv4();
                Boolean supportMtuSize = (ipv4 == null || ipv4.getIPv4WanBean() == null) ? null : ipv4.getIPv4WanBean().getSupportMtuSize();
                Integer W3 = this.f70523j.W(iPv4WanBean.getWanConnectType());
                iPv4WanBean.setSupportMtuSize(supportMtuSize);
                Boolean bool = Boolean.TRUE;
                if (bool.equals(supportMtuSize) && W3 != null) {
                    iPv4WanBean.setSupportMtuSize(bool);
                    iPv4WanBean.setMtuSize(W3);
                }
            }
        }
        return iPv4WanBean;
    }

    private void X2(TPTextField tPTextField, SpannableString spannableString) {
        TextView textView = (TextView) tPTextField.findViewById(R.id.textinput_error);
        if (textView != null) {
            tPTextField.setError((CharSequence) spannableString);
            textView.setClickable(true);
            textView.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        }
    }

    private void Y1(TPTextField tPTextField, SpannableString spannableString) {
        if (this.f70523j.j0()) {
            X2(tPTextField, spannableString);
        } else {
            tPTextField.setError((CharSequence) getString(R.string.advanced_ip_invalid));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x016e, code lost:
        r0 = getString(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0187, code lost:
        r3 = r2.f70527n.f86215d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x018b, code lost:
        r0 = getString(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x018f, code lost:
        r3.setError((java.lang.CharSequence) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0198, code lost:
        if (r2.f70523j.p() != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x019a, code lost:
        e3();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005f, code lost:
        Y1(r3, f2());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x009d, code lost:
        if (r3 == com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP) goto L_0x0112;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00ad, code lost:
        X2(r3, g2());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0108, code lost:
        r3 = r2.f70529p;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x010a, code lost:
        r3 = r3.f85741e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0110, code lost:
        if (r3 == com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP) goto L_0x0112;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0112, code lost:
        r3 = r2.f70530q;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Y2(java.lang.Integer r3) {
        /*
            r2 = this;
            int r3 = r3.intValue()
            r0 = 2131952018(0x7f130192, float:1.9540467E38)
            r1 = 2131951981(0x7f13016d, float:1.9540392E38)
            switch(r3) {
                case 3: goto L_0x0187;
                case 4: goto L_0x0182;
                case 5: goto L_0x017d;
                case 6: goto L_0x0178;
                case 7: goto L_0x0173;
                case 8: goto L_0x0167;
                case 9: goto L_0x015f;
                case 10: goto L_0x000d;
                case 11: goto L_0x000d;
                case 12: goto L_0x000d;
                case 13: goto L_0x000d;
                case 14: goto L_0x0145;
                case 15: goto L_0x012b;
                case 16: goto L_0x0115;
                case 17: goto L_0x0102;
                case 18: goto L_0x00ef;
                case 19: goto L_0x00dc;
                case 20: goto L_0x00c9;
                case 21: goto L_0x00b6;
                case 22: goto L_0x00a1;
                case 23: goto L_0x0079;
                case 24: goto L_0x0068;
                case 25: goto L_0x005b;
                case 26: goto L_0x0056;
                case 27: goto L_0x000d;
                case 28: goto L_0x000d;
                case 29: goto L_0x0044;
                case 30: goto L_0x0032;
                case 31: goto L_0x002c;
                case 32: goto L_0x000d;
                case 33: goto L_0x0019;
                case 34: goto L_0x000f;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x0192
        L_0x000f:
            gk.ba r3 = r2.f70525l
            com.tplink.design.text.TPTextField r3 = r3.f80708l
            java.lang.String r0 = r2.d2()
            goto L_0x018f
        L_0x0019:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            if (r3 != r1) goto L_0x0025
            gk.ul r3 = r2.f70529p
        L_0x0021:
            com.tplink.design.text.TPTextField r3 = r3.f85743g
            goto L_0x016e
        L_0x0025:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r1) goto L_0x0192
            gk.ul r3 = r2.f70530q
            goto L_0x0021
        L_0x002c:
            gk.wl r3 = r2.f70527n
            com.tplink.design.text.TPTextField r3 = r3.f86216e
            goto L_0x016e
        L_0x0032:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            if (r3 != r0) goto L_0x003d
            gk.ul r3 = r2.f70529p
        L_0x003a:
            com.tplink.design.text.TPTextField r3 = r3.f85743g
            goto L_0x005f
        L_0x003d:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r0) goto L_0x0192
            gk.ul r3 = r2.f70530q
            goto L_0x003a
        L_0x0044:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            if (r3 != r0) goto L_0x004f
            gk.ul r3 = r2.f70529p
        L_0x004c:
            com.tplink.design.text.TPTextField r3 = r3.f85740d
            goto L_0x005f
        L_0x004f:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r0) goto L_0x0192
            gk.ul r3 = r2.f70530q
            goto L_0x004c
        L_0x0056:
            gk.wl r3 = r2.f70527n
            com.tplink.design.text.TPTextField r3 = r3.f86216e
            goto L_0x005f
        L_0x005b:
            gk.wl r3 = r2.f70527n
            com.tplink.design.text.TPTextField r3 = r3.f86214c
        L_0x005f:
            android.text.SpannableString r0 = r2.f2()
            r2.Y1(r3, r0)
            goto L_0x0192
        L_0x0068:
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r3 = r2.f70523j
            boolean r3 = r3.i0()
            if (r3 == 0) goto L_0x0192
            gk.pl r3 = r2.f70531r
            com.tplink.design.text.TPTextField r3 = r3.f84491c
            r0 = 2131952008(0x7f130188, float:1.9540447E38)
            goto L_0x016e
        L_0x0079:
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r3 = r2.f70523j
            boolean r3 = r3.p0()
            if (r3 == 0) goto L_0x0093
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            if (r3 != r0) goto L_0x008c
            gk.ul r3 = r2.f70529p
        L_0x0089:
            com.tplink.design.text.TPTextField r3 = r3.f85741e
            goto L_0x00ad
        L_0x008c:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r0) goto L_0x0192
            gk.ul r3 = r2.f70530q
            goto L_0x0089
        L_0x0093:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            if (r3 != r0) goto L_0x009b
            goto L_0x0108
        L_0x009b:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r0) goto L_0x0192
            goto L_0x0112
        L_0x00a1:
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r3 = r2.f70523j
            boolean r3 = r3.p0()
            if (r3 == 0) goto L_0x0187
            gk.wl r3 = r2.f70527n
            com.tplink.design.text.TPTextField r3 = r3.f86215d
        L_0x00ad:
            android.text.SpannableString r0 = r2.g2()
            r2.X2(r3, r0)
            goto L_0x0192
        L_0x00b6:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            if (r3 != r0) goto L_0x00c2
            gk.ul r3 = r2.f70529p
        L_0x00be:
            com.tplink.design.text.TPTextField r3 = r3.f85743g
            goto L_0x018b
        L_0x00c2:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r0) goto L_0x0192
            gk.ul r3 = r2.f70530q
            goto L_0x00be
        L_0x00c9:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            if (r3 != r0) goto L_0x00d5
            gk.ul r3 = r2.f70529p
        L_0x00d1:
            com.tplink.design.text.TPTextField r3 = r3.f85740d
            goto L_0x018b
        L_0x00d5:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r0) goto L_0x0192
            gk.ul r3 = r2.f70530q
            goto L_0x00d1
        L_0x00dc:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            if (r3 != r0) goto L_0x00e8
            gk.ul r3 = r2.f70529p
        L_0x00e4:
            com.tplink.design.text.TPTextField r3 = r3.f85739c
            goto L_0x018b
        L_0x00e8:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r0) goto L_0x0192
            gk.ul r3 = r2.f70530q
            goto L_0x00e4
        L_0x00ef:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            if (r3 != r0) goto L_0x00fb
            gk.ul r3 = r2.f70529p
        L_0x00f7:
            com.tplink.design.text.TPTextField r3 = r3.f85747k
            goto L_0x018b
        L_0x00fb:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r0) goto L_0x0192
            gk.ul r3 = r2.f70530q
            goto L_0x00f7
        L_0x0102:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            if (r3 != r0) goto L_0x010e
        L_0x0108:
            gk.ul r3 = r2.f70529p
        L_0x010a:
            com.tplink.design.text.TPTextField r3 = r3.f85741e
            goto L_0x018b
        L_0x010e:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r0) goto L_0x0192
        L_0x0112:
            gk.ul r3 = r2.f70530q
            goto L_0x010a
        L_0x0115:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            r1 = 2131952158(0x7f13021e, float:1.954075E38)
            if (r3 != r0) goto L_0x0124
            gk.ul r3 = r2.f70529p
        L_0x0120:
            com.tplink.design.text.TPTextField r3 = r3.f85749m
            goto L_0x018b
        L_0x0124:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r0) goto L_0x0192
            gk.ul r3 = r2.f70530q
            goto L_0x0120
        L_0x012b:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            if (r3 != r0) goto L_0x0139
            gk.ul r3 = r2.f70529p
            com.tplink.design.text.TPTextField r3 = r3.f85742f
            r0 = 2131952046(0x7f1301ae, float:1.9540524E38)
            goto L_0x016e
        L_0x0139:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r0) goto L_0x0192
            gk.ul r3 = r2.f70530q
            com.tplink.design.text.TPTextField r3 = r3.f85742f
            r0 = 2131952118(0x7f1301f6, float:1.954067E38)
            goto L_0x016e
        L_0x0145:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r3 = r2.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            if (r3 != r0) goto L_0x0153
            gk.ul r3 = r2.f70529p
            com.tplink.design.text.TPTextField r3 = r3.f85748l
            r0 = 2131952047(0x7f1301af, float:1.9540526E38)
            goto L_0x016e
        L_0x0153:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            if (r3 != r0) goto L_0x0192
            gk.ul r3 = r2.f70530q
            com.tplink.design.text.TPTextField r3 = r3.f85748l
            r0 = 2131952119(0x7f1301f7, float:1.9540672E38)
            goto L_0x016e
        L_0x015f:
            gk.vl r3 = r2.f70528o
            com.tplink.design.text.TPTextField r3 = r3.f85999k
            r0 = 2131952115(0x7f1301f3, float:1.9540664E38)
            goto L_0x016e
        L_0x0167:
            gk.vl r3 = r2.f70528o
            com.tplink.design.text.TPTextField r3 = r3.f86000l
            r0 = 2131952116(0x7f1301f4, float:1.9540666E38)
        L_0x016e:
            java.lang.String r0 = r2.getString(r0)
            goto L_0x018f
        L_0x0173:
            gk.wl r3 = r2.f70527n
            com.tplink.design.text.TPTextField r3 = r3.f86216e
            goto L_0x018b
        L_0x0178:
            gk.wl r3 = r2.f70527n
            com.tplink.design.text.TPTextField r3 = r3.f86214c
            goto L_0x018b
        L_0x017d:
            gk.wl r3 = r2.f70527n
            com.tplink.design.text.TPTextField r3 = r3.f86213b
            goto L_0x018b
        L_0x0182:
            gk.wl r3 = r2.f70527n
            com.tplink.design.text.TPTextField r3 = r3.f86217f
            goto L_0x018b
        L_0x0187:
            gk.wl r3 = r2.f70527n
            com.tplink.design.text.TPTextField r3 = r3.f86215d
        L_0x018b:
            java.lang.String r0 = r2.getString(r1)
        L_0x018f:
            r3.setError((java.lang.CharSequence) r0)
        L_0x0192:
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r3 = r2.f70523j
            boolean r3 = r3.p()
            if (r3 != 0) goto L_0x019d
            r2.e3()
        L_0x019d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv4ConnectionDetailFragment.Y2(java.lang.Integer):void");
    }

    private boolean Z1() {
        switch (i.f70555a[this.H.ordinal()]) {
            case 1:
            case 2:
                if (this.f70525l.f80699c.getVisibility() == 0 && (TextUtils.isEmpty(this.f70525l.f80708l.getText()) || !TextUtils.isEmpty(this.f70525l.f80708l.getError()))) {
                    return false;
                }
            case 3:
                if (!A2()) {
                    return false;
                }
                break;
            case 4:
                if (!w2()) {
                    return false;
                }
                break;
            case 5:
                if (!z2()) {
                    return false;
                }
                break;
            case 6:
            case 7:
                if (this.f70531r.f84490b.getVisibility() == 0 && (TextUtils.isEmpty(this.f70531r.f84491c.getText()) || !TextUtils.isEmpty(this.f70531r.f84491c.getError()))) {
                    return false;
                }
        }
        return y2();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x01d4, code lost:
        r0.setEnabled(!r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x00cb, code lost:
        r0 = r0.f85749m;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x00cd, code lost:
        r0 = r0.getEditText();
        java.util.Objects.requireNonNull(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Z2(boolean r3) {
        /*
            r2 = this;
            gk.ba r0 = r2.f70525l
            com.tplink.design.text.TPTextField r0 = r0.f80708l
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ba r0 = r2.f70525l
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f80703g
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ba r0 = r2.f70525l
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f80705i
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ba r0 = r2.f70525l
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f80714r
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            int[] r0 = com.tplink.tpm5.component.more.wan.view.IPv4ConnectionDetailFragment.i.f70555a
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = r2.H
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L_0x01d0;
                case 2: goto L_0x0199;
                case 3: goto L_0x0153;
                case 4: goto L_0x00d6;
                case 5: goto L_0x0050;
                case 6: goto L_0x003a;
                case 7: goto L_0x003a;
                default: goto L_0x0038;
            }
        L_0x0038:
            goto L_0x01d9
        L_0x003a:
            gk.pl r0 = r2.f70531r
            com.tplink.design.text.TPTextField r0 = r0.f84491c
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.pl r0 = r2.f70531r
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f84493e
            goto L_0x01d4
        L_0x0050:
            gk.ul r0 = r2.f70530q
            com.tplink.design.text.TPTextField r0 = r0.f85739c
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70530q
            com.tplink.design.text.TPTextField r0 = r0.f85740d
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70530q
            com.tplink.design.text.TPTextField r0 = r0.f85741e
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70530q
            com.tplink.design.text.TPTextField r0 = r0.f85742f
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70530q
            com.tplink.design.text.TPTextField r0 = r0.f85743g
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70530q
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85746j
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70530q
            com.tplink.design.text.TPTextField r0 = r0.f85747k
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70530q
            com.tplink.design.text.TPTextField r0 = r0.f85748l
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70530q
        L_0x00cb:
            com.tplink.design.text.TPTextField r0 = r0.f85749m
        L_0x00cd:
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            goto L_0x01d4
        L_0x00d6:
            gk.ul r0 = r2.f70529p
            com.tplink.design.text.TPTextField r0 = r0.f85739c
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70529p
            com.tplink.design.text.TPTextField r0 = r0.f85740d
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70529p
            com.tplink.design.text.TPTextField r0 = r0.f85741e
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70529p
            com.tplink.design.text.TPTextField r0 = r0.f85742f
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70529p
            com.tplink.design.text.TPTextField r0 = r0.f85743g
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70529p
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85746j
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70529p
            com.tplink.design.text.TPTextField r0 = r0.f85747k
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70529p
            com.tplink.design.text.TPTextField r0 = r0.f85748l
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.ul r0 = r2.f70529p
            goto L_0x00cb
        L_0x0153:
            gk.wl r0 = r2.f70527n
            com.tplink.design.text.TPTextField r0 = r0.f86213b
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.wl r0 = r2.f70527n
            com.tplink.design.text.TPTextField r0 = r0.f86215d
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.wl r0 = r2.f70527n
            com.tplink.design.text.TPTextField r0 = r0.f86214c
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.wl r0 = r2.f70527n
            com.tplink.design.text.TPTextField r0 = r0.f86216e
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.wl r0 = r2.f70527n
            com.tplink.design.text.TPTextField r0 = r0.f86217f
            goto L_0x00cd
        L_0x0199:
            gk.vl r0 = r2.f70528o
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85996h
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.vl r0 = r2.f70528o
            com.tplink.design.text.TPTextField r0 = r0.f85999k
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.vl r0 = r2.f70528o
            com.tplink.design.text.TPTextField r0 = r0.f86000l
            android.widget.EditText r0 = r0.getEditText()
            java.util.Objects.requireNonNull(r0)
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.vl r0 = r2.f70528o
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85994f
            r1 = r3 ^ 1
            r0.setEnabled(r1)
            gk.vl r0 = r2.f70528o
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f85998j
            goto L_0x01d4
        L_0x01d0:
            gk.ql r0 = r2.f70526m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f84789c
        L_0x01d4:
            r3 = r3 ^ 1
            r0.setEnabled(r3)
        L_0x01d9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv4ConnectionDetailFragment.Z2(boolean):void");
    }

    private androidx.activity.result.g<Intent> a2() {
        return registerForActivityResult(new b.n(), new s(this));
    }

    private void a3(TPTextField tPTextField) {
        if (tPTextField.getEditText() != null) {
            tPTextField.getEditText().setSelection(tPTextField.getText().length());
        }
    }

    private androidx.activity.result.g<Intent> b2() {
        return registerForActivityResult(new b.n(), new w(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0066, code lost:
        r12.f70525l.f80699c.setVisibility(8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x02a5, code lost:
        r13.setText(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b3(com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r13) {
        /*
            r12 = this;
            r12.W2()
            int[] r0 = com.tplink.tpm5.component.more.wan.view.IPv4ConnectionDetailFragment.i.f70555a
            int r1 = r13.ordinal()
            r0 = r0[r1]
            r1 = 2131952030(0x7f13019e, float:1.9540491E38)
            r2 = 2131954366(0x7f130abe, float:1.954523E38)
            r3 = 145(0x91, float:2.03E-43)
            r4 = 129(0x81, float:1.81E-43)
            java.lang.String r5 = "********"
            r6 = 1500(0x5dc, float:2.102E-42)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            r8 = 2131957921(0x7f1318a1, float:1.955244E38)
            r9 = 1
            r10 = 8
            r11 = 0
            switch(r0) {
                case 1: goto L_0x0347;
                case 2: goto L_0x02aa;
                case 3: goto L_0x0237;
                case 4: goto L_0x017e;
                case 5: goto L_0x00c4;
                case 6: goto L_0x006f;
                case 7: goto L_0x006f;
                case 8: goto L_0x0057;
                case 9: goto L_0x0057;
                case 10: goto L_0x0057;
                case 11: goto L_0x0057;
                case 12: goto L_0x0057;
                case 13: goto L_0x0029;
                case 14: goto L_0x0029;
                case 15: goto L_0x0029;
                default: goto L_0x0027;
            }
        L_0x0027:
            goto L_0x03a1
        L_0x0029:
            gk.ba r0 = r12.f70525l
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f80703g
            android.content.Context r1 = r12.requireContext()
            java.lang.String r13 = com.tplink.tpm5.component.more.wan.b.f(r1, r13)
            r0.setContentText((java.lang.String) r13)
            gk.pl r13 = r12.f70531r
            android.widget.LinearLayout r13 = r13.getRoot()
            r13.setVisibility(r11)
            gk.pl r13 = r12.f70531r
            android.widget.TextView r13 = r13.f84494f
            r13.setVisibility(r11)
            gk.pl r13 = r12.f70531r
            com.tplink.design.card.TPConstraintCardView r13 = r13.f84492d
            r13.setVisibility(r10)
            gk.pl r13 = r12.f70531r
            com.tplink.design.card.TPConstraintCardView r13 = r13.f84490b
            r13.setVisibility(r10)
            goto L_0x0066
        L_0x0057:
            gk.ba r0 = r12.f70525l
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f80703g
            android.content.Context r1 = r12.requireContext()
            java.lang.String r13 = com.tplink.tpm5.component.more.wan.b.f(r1, r13)
            r0.setContentText((java.lang.String) r13)
        L_0x0066:
            gk.ba r13 = r12.f70525l
            androidx.constraintlayout.widget.ConstraintLayout r13 = r13.f80699c
            r13.setVisibility(r10)
            goto L_0x03a1
        L_0x006f:
            gk.pl r0 = r12.f70531r
            android.widget.LinearLayout r0 = r0.getRoot()
            r0.setVisibility(r11)
            gk.pl r0 = r12.f70531r
            com.tplink.design.card.TPConstraintCardView r0 = r0.f84492d
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r1 = r12.f70523j
            boolean r1 = r1.h0()
            if (r1 == 0) goto L_0x0086
            r1 = r11
            goto L_0x0087
        L_0x0086:
            r1 = r10
        L_0x0087:
            r0.setVisibility(r1)
            gk.pl r0 = r12.f70531r
            com.tplink.design.card.TPConstraintCardView r0 = r0.f84490b
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r1 = r12.f70523j
            boolean r1 = r1.h0()
            if (r1 == 0) goto L_0x00a2
            gk.pl r1 = r12.f70531r
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f84493e
            boolean r1 = r1.I()
            if (r1 == 0) goto L_0x00a2
            r1 = r10
            goto L_0x00a3
        L_0x00a2:
            r1 = r11
        L_0x00a3:
            r0.setVisibility(r1)
            gk.pl r0 = r12.f70531r
            android.widget.TextView r0 = r0.f84494f
            r0.setVisibility(r11)
            gk.ba r0 = r12.f70525l
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f80703g
            android.content.Context r1 = r12.requireContext()
            java.lang.String r13 = com.tplink.tpm5.component.more.wan.b.f(r1, r13)
            r0.setContentText((java.lang.String) r13)
            gk.pl r13 = r12.f70531r
            com.tplink.design.text.TPTextField r13 = r13.f84491c
            r12.a3(r13)
            goto L_0x0066
        L_0x00c4:
            gk.ul r13 = r12.f70530q
            android.widget.LinearLayout r13 = r13.getRoot()
            r13.setVisibility(r11)
            gk.ba r13 = r12.f70525l
            com.tplink.design.list.TPTwoLineItemView r13 = r13.f80703g
            r0 = 2131958793(0x7f131c09, float:1.9554208E38)
            r13.setContentText((int) r0)
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85742f
            java.lang.String r13 = r13.getText()
            boolean r13 = r5.equals(r13)
            if (r13 == 0) goto L_0x00f8
            java.lang.String r13 = r12.D
            if (r13 != 0) goto L_0x00f8
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85742f
            r13.setInputType(r3)
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85742f
            r13.setPasswordVisibilityToggleEnabled(r11)
            goto L_0x0106
        L_0x00f8:
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85742f
            r13.setInputType(r4)
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85742f
            r13.setPasswordVisibilityToggleEnabled(r9)
        L_0x0106:
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85748l
            r12.a3(r13)
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85742f
            r12.a3(r13)
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85749m
            r12.a3(r13)
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85741e
            r12.a3(r13)
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85747k
            r12.a3(r13)
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85739c
            r12.a3(r13)
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85740d
            r12.a3(r13)
            gk.ul r13 = r12.f70530q
            com.tplink.design.text.TPTextField r13 = r13.f85743g
            r12.a3(r13)
            boolean r13 = r12.P
            if (r13 == 0) goto L_0x0066
            gk.ba r13 = r12.f70525l
            androidx.constraintlayout.widget.ConstraintLayout r13 = r13.f80699c
            r13.setVisibility(r11)
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r13 = r12.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = r12.G
            r1 = 1420(0x58c, float:1.99E-42)
            if (r13 != r0) goto L_0x0161
            java.lang.Integer r13 = r12.Q
            if (r13 == 0) goto L_0x0161
            gk.ba r0 = r12.f70525l
            com.tplink.design.text.TPTextField r0 = r0.f80708l
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r0.setText(r13)
            goto L_0x016c
        L_0x0161:
            gk.ba r13 = r12.f70525l
            com.tplink.design.text.TPTextField r13 = r13.f80708l
            java.lang.String r0 = java.lang.String.valueOf(r1)
            r13.setText(r0)
        L_0x016c:
            gk.ba r13 = r12.f70525l
            android.widget.TextView r13 = r13.f80709m
            java.lang.Object[] r0 = new java.lang.Object[r9]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0[r11] = r1
            java.lang.String r0 = r12.getString(r8, r0)
            goto L_0x02a5
        L_0x017e:
            gk.ul r13 = r12.f70529p
            android.widget.LinearLayout r13 = r13.getRoot()
            r13.setVisibility(r11)
            gk.ba r13 = r12.f70525l
            com.tplink.design.list.TPTwoLineItemView r13 = r13.f80703g
            r0 = 2131952011(0x7f13018b, float:1.9540453E38)
            r13.setContentText((int) r0)
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85742f
            java.lang.String r13 = r13.getText()
            boolean r13 = r5.equals(r13)
            if (r13 == 0) goto L_0x01b2
            java.lang.String r13 = r12.D
            if (r13 != 0) goto L_0x01b2
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85742f
            r13.setInputType(r3)
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85742f
            r13.setPasswordVisibilityToggleEnabled(r11)
            goto L_0x01c0
        L_0x01b2:
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85742f
            r13.setInputType(r4)
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85742f
            r13.setPasswordVisibilityToggleEnabled(r9)
        L_0x01c0:
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85748l
            r12.a3(r13)
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85742f
            r12.a3(r13)
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85749m
            r12.a3(r13)
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85741e
            r12.a3(r13)
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85747k
            r12.a3(r13)
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85739c
            r12.a3(r13)
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85740d
            r12.a3(r13)
            gk.ul r13 = r12.f70529p
            com.tplink.design.text.TPTextField r13 = r13.f85743g
            r12.a3(r13)
            boolean r13 = r12.P
            if (r13 == 0) goto L_0x0066
            gk.ba r13 = r12.f70525l
            androidx.constraintlayout.widget.ConstraintLayout r13 = r13.f80699c
            r13.setVisibility(r11)
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r13 = r12.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = r12.G
            r1 = 1460(0x5b4, float:2.046E-42)
            if (r13 != r0) goto L_0x021b
            java.lang.Integer r13 = r12.Q
            if (r13 == 0) goto L_0x021b
            gk.ba r0 = r12.f70525l
            com.tplink.design.text.TPTextField r0 = r0.f80708l
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r0.setText(r13)
            goto L_0x0226
        L_0x021b:
            gk.ba r13 = r12.f70525l
            com.tplink.design.text.TPTextField r13 = r13.f80708l
            java.lang.String r0 = java.lang.String.valueOf(r1)
            r13.setText(r0)
        L_0x0226:
            gk.ba r13 = r12.f70525l
            android.widget.TextView r13 = r13.f80709m
            java.lang.Object[] r0 = new java.lang.Object[r9]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0[r11] = r1
            java.lang.String r0 = r12.getString(r8, r0)
            goto L_0x02a5
        L_0x0237:
            gk.wl r13 = r12.f70527n
            androidx.constraintlayout.widget.ConstraintLayout r13 = r13.getRoot()
            r13.setVisibility(r11)
            gk.ba r13 = r12.f70525l
            com.tplink.design.list.TPTwoLineItemView r13 = r13.f80703g
            r0 = 2131952131(0x7f130203, float:1.9540696E38)
            r13.setContentText((int) r0)
            gk.wl r13 = r12.f70527n
            com.tplink.design.text.TPTextField r13 = r13.f86215d
            r12.a3(r13)
            gk.wl r13 = r12.f70527n
            com.tplink.design.text.TPTextField r13 = r13.f86213b
            r12.a3(r13)
            gk.wl r13 = r12.f70527n
            com.tplink.design.text.TPTextField r13 = r13.f86217f
            r12.a3(r13)
            gk.wl r13 = r12.f70527n
            com.tplink.design.text.TPTextField r13 = r13.f86214c
            r12.a3(r13)
            gk.wl r13 = r12.f70527n
            com.tplink.design.text.TPTextField r13 = r13.f86216e
            r12.a3(r13)
            boolean r13 = r12.P
            if (r13 == 0) goto L_0x0066
            gk.ba r13 = r12.f70525l
            androidx.constraintlayout.widget.ConstraintLayout r13 = r13.f80699c
            r13.setVisibility(r11)
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r13 = r12.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = r12.G
            if (r13 != r0) goto L_0x028e
            java.lang.Integer r13 = r12.Q
            if (r13 == 0) goto L_0x028e
            gk.ba r0 = r12.f70525l
            com.tplink.design.text.TPTextField r0 = r0.f80708l
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r0.setText(r13)
            goto L_0x0299
        L_0x028e:
            gk.ba r13 = r12.f70525l
            com.tplink.design.text.TPTextField r13 = r13.f80708l
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r13.setText(r0)
        L_0x0299:
            gk.ba r13 = r12.f70525l
            android.widget.TextView r13 = r13.f80709m
            java.lang.Object[] r0 = new java.lang.Object[r9]
            r0[r11] = r7
            java.lang.String r0 = r12.getString(r8, r0)
        L_0x02a5:
            r13.setText(r0)
            goto L_0x03a1
        L_0x02aa:
            gk.vl r13 = r12.f70528o
            androidx.constraintlayout.widget.ConstraintLayout r13 = r13.getRoot()
            r13.setVisibility(r11)
            gk.ba r13 = r12.f70525l
            com.tplink.design.list.TPTwoLineItemView r13 = r13.f80703g
            r0 = 2131952117(0x7f1301f5, float:1.9540668E38)
            r13.setContentText((int) r0)
            gk.vl r13 = r12.f70528o
            com.tplink.design.text.TPTextField r13 = r13.f85999k
            java.lang.String r13 = r13.getText()
            boolean r13 = r5.equals(r13)
            if (r13 == 0) goto L_0x02de
            java.lang.String r13 = r12.B
            if (r13 != 0) goto L_0x02de
            gk.vl r13 = r12.f70528o
            com.tplink.design.text.TPTextField r13 = r13.f85999k
            r13.setInputType(r3)
            gk.vl r13 = r12.f70528o
            com.tplink.design.text.TPTextField r13 = r13.f85999k
            r13.setPasswordVisibilityToggleEnabled(r11)
            goto L_0x02ec
        L_0x02de:
            gk.vl r13 = r12.f70528o
            com.tplink.design.text.TPTextField r13 = r13.f85999k
            r13.setInputType(r4)
            gk.vl r13 = r12.f70528o
            com.tplink.design.text.TPTextField r13 = r13.f85999k
            r13.setPasswordVisibilityToggleEnabled(r9)
        L_0x02ec:
            gk.vl r13 = r12.f70528o
            com.tplink.design.list.TPTwoLineItemView r13 = r13.f85998j
            boolean r0 = r12.f70534u
            if (r0 == 0) goto L_0x02f5
            goto L_0x02f6
        L_0x02f5:
            r1 = r2
        L_0x02f6:
            r13.setContentText((int) r1)
            gk.vl r13 = r12.f70528o
            com.tplink.design.text.TPTextField r13 = r13.f86000l
            r12.a3(r13)
            gk.vl r13 = r12.f70528o
            com.tplink.design.text.TPTextField r13 = r13.f85999k
            r12.a3(r13)
            boolean r13 = r12.P
            if (r13 == 0) goto L_0x0066
            gk.ba r13 = r12.f70525l
            androidx.constraintlayout.widget.ConstraintLayout r13 = r13.f80699c
            r13.setVisibility(r11)
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r13 = r12.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = r12.G
            r1 = 1480(0x5c8, float:2.074E-42)
            if (r13 != r0) goto L_0x032a
            java.lang.Integer r13 = r12.Q
            if (r13 == 0) goto L_0x032a
            gk.ba r0 = r12.f70525l
            com.tplink.design.text.TPTextField r0 = r0.f80708l
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r0.setText(r13)
            goto L_0x0335
        L_0x032a:
            gk.ba r13 = r12.f70525l
            com.tplink.design.text.TPTextField r13 = r13.f80708l
            java.lang.String r0 = java.lang.String.valueOf(r1)
            r13.setText(r0)
        L_0x0335:
            gk.ba r13 = r12.f70525l
            android.widget.TextView r13 = r13.f80709m
            java.lang.Object[] r0 = new java.lang.Object[r9]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0[r11] = r1
            java.lang.String r0 = r12.getString(r8, r0)
            goto L_0x02a5
        L_0x0347:
            gk.ql r13 = r12.f70526m
            androidx.constraintlayout.widget.ConstraintLayout r13 = r13.getRoot()
            r13.setVisibility(r11)
            gk.ba r13 = r12.f70525l
            com.tplink.design.list.TPTwoLineItemView r13 = r13.f80703g
            r0 = 2131951933(0x7f13013d, float:1.9540294E38)
            r13.setContentText((int) r0)
            gk.ql r13 = r12.f70526m
            com.tplink.design.list.TPTwoLineItemView r13 = r13.f84789c
            boolean r0 = r12.f70533t
            if (r0 == 0) goto L_0x0363
            goto L_0x0364
        L_0x0363:
            r1 = r2
        L_0x0364:
            r13.setContentText((int) r1)
            boolean r13 = r12.P
            if (r13 == 0) goto L_0x0066
            gk.ba r13 = r12.f70525l
            androidx.constraintlayout.widget.ConstraintLayout r13 = r13.f80699c
            r13.setVisibility(r11)
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r13 = r12.H
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r0 = r12.G
            if (r13 != r0) goto L_0x0388
            java.lang.Integer r13 = r12.Q
            if (r13 == 0) goto L_0x0388
            gk.ba r0 = r12.f70525l
            com.tplink.design.text.TPTextField r0 = r0.f80708l
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r0.setText(r13)
            goto L_0x0393
        L_0x0388:
            gk.ba r13 = r12.f70525l
            com.tplink.design.text.TPTextField r13 = r13.f80708l
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r13.setText(r0)
        L_0x0393:
            gk.ba r13 = r12.f70525l
            android.widget.TextView r13 = r13.f80709m
            java.lang.Object[] r0 = new java.lang.Object[r9]
            r0[r11] = r7
            java.lang.String r0 = r12.getString(r8, r0)
            goto L_0x02a5
        L_0x03a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.IPv4ConnectionDetailFragment.b3(com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType):void");
    }

    private androidx.activity.result.g<Intent> c2() {
        return registerForActivityResult(new b.n(), new q(this));
    }

    private void c3(EnumWanConnectType enumWanConnectType) {
        TPConstraintCardView tPConstraintCardView;
        int i10;
        int i11 = i.f70555a[enumWanConnectType.ordinal()];
        int i12 = 8;
        if (i11 == 1) {
            TPTwoLineItemView tPTwoLineItemView = this.f70529p.f85746j;
            i10 = R.string.advanced_dynamic_ip;
            tPTwoLineItemView.setContentText((int) R.string.advanced_dynamic_ip);
            tPConstraintCardView = this.f70529p.f85744h;
        } else if (i11 != 3) {
            this.f70529p.f85746j.setContentText("");
            this.f70529p.f85744h.setVisibility(8);
            this.f70530q.f85746j.setContentText("");
            this.f70530q.f85744h.setVisibility(i12);
        } else {
            TPTwoLineItemView tPTwoLineItemView2 = this.f70529p.f85746j;
            i10 = R.string.advanced_static_ip;
            tPTwoLineItemView2.setContentText((int) R.string.advanced_static_ip);
            tPConstraintCardView = this.f70529p.f85744h;
            i12 = 0;
        }
        tPConstraintCardView.setVisibility(i12);
        this.f70530q.f85746j.setContentText(i10);
        this.f70530q.f85744h.setVisibility(i12);
    }

    private String d2() {
        int i10 = i.f70555a[this.H.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return getString(R.string.mtu_invalid_params_with_range, 576, 1492);
            } else if (i10 != 3) {
                if (i10 == 4) {
                    return getString(R.string.mtu_invalid_params_with_range, 576, 1460);
                } else if (i10 != 5) {
                    return null;
                } else {
                    return getString(R.string.mtu_invalid_params_with_range, 576, 1420);
                }
            }
        }
        return getString(R.string.mtu_invalid_params_with_range, 576, 1500);
    }

    private void d3() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_info).z(false).h(false).m(R.drawable.mp_svg_nav_cross).j(R.string.talkback_close).s(new u()).f(R.layout.sheet_wan_isp_account_guide).g(new y()).L(getParentFragmentManager(), "WAN_ISP_ACCOUNT_GUIDE");
    }

    private androidx.activity.result.g<Intent> e2() {
        return registerForActivityResult(new b.n(), new j(this));
    }

    /* access modifiers changed from: private */
    public void e3() {
        if (this.f70523j.p()) {
            q3();
        } else {
            l3();
        }
    }

    private SpannableString f2() {
        return com.tplink.tpm5.util.spannable.d.H().o(requireContext(), R.string.advanced_ipv4_wan_dns_conflict_with_lan_dns, getString(R.string.advanced_dhcp_server_title), "sans-serif-medium", true, nk.b.g(this), R.color.color_error_alpha_70, new x(this));
    }

    private void f3(IPv4WanBean iPv4WanBean) {
        this.f70531r.f84491c.setText(iPv4WanBean.getAftrName() == null ? "" : iPv4WanBean.getAftrName());
        if (this.f70523j.h0()) {
            this.f70531r.f84493e.setActionChecked(iPv4WanBean.getAftrType() == null || "auto".equals(iPv4WanBean.getAftrType()));
            this.f70531r.f84493e.setVisibility(0);
            return;
        }
        this.f70531r.f84493e.setVisibility(8);
    }

    private SpannableString g2() {
        return com.tplink.tpm5.util.spannable.d.H().o(requireContext(), R.string.advanced_ipv4_wan_ip_conflict_with_lan_ip, getString(R.string.advanced_lan_ip_title), "sans-serif-medium", true, nk.b.g(this), R.color.color_error_alpha_70, new p(this));
    }

    private void g3(IPv4WanBean iPv4WanBean) {
        this.f70526m.f84789c.setContentText(iPv4WanBean.isAutoDns() ? R.string.advanced_ipv6_address_type_auto : R.string.internet_connection_dns_manual);
    }

    private void h2(EnumWanConnectType enumWanConnectType, boolean z10) {
        Intent intent = new Intent(requireActivity(), ConnectionTypeSelectActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable(ConnectionTypeSelectActivity.f70519y1, enumWanConnectType);
        bundle.putBoolean(ConnectionTypeSelectActivity.f70518x1, z10);
        intent.putExtras(bundle);
        this.J.b(intent);
    }

    /* access modifiers changed from: private */
    public void h3(IPv4InfoBean iPv4InfoBean) {
        if (!this.f70532s.get() && iPv4InfoBean != null) {
            IPv4WanBean iPv4WanBean = iPv4InfoBean.getIPv4WanBean();
            if (!(iPv4WanBean == null || iPv4WanBean.getWanConnectType() == null)) {
                j3(iPv4WanBean);
                i3(iPv4WanBean);
            }
            b3(this.H);
            c3(this.I);
            IPv4InfoBean c02 = this.f70523j.c0();
            EnumWanConnectType wanConnectType = (iPv4WanBean == null || iPv4WanBean.getWanConnectType() == null) ? EnumWanConnectType.DYNAMIC_IPV4 : iPv4WanBean.getWanConnectType();
            if (!(c02 == null || c02.getIPv4WanBean() == null || c02.getIPv4WanBean().getWanConnectType() == null || c02.getIPv4WanBean().getWanConnectType() == wanConnectType)) {
                i3(c02.getIPv4WanBean());
            }
            Integer num = this.Q;
            if (num != null) {
                this.f70525l.f80708l.setText(String.valueOf(num));
            }
            if (this.f70523j.p()) {
                r3();
            }
        }
    }

    private void i2(boolean z10, boolean z11) {
        Intent intent = new Intent(requireActivity(), WanDnsAddressActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean(WanDnsAddressActivity.f70622x1, true);
        bundle.putBoolean(WanDnsAddressActivity.f70623y1, z11);
        bundle.putString(WanDnsAddressActivity.V1, z10 ? this.f70535v : this.f70537x);
        bundle.putString(WanDnsAddressActivity.f70621b2, z10 ? this.f70536w : this.f70538y);
        intent.putExtras(bundle);
        this.L.b(intent);
    }

    private void i3(IPv4WanBean iPv4WanBean) {
        ul ulVar;
        switch (i.f70555a[iPv4WanBean.getWanConnectType().ordinal()]) {
            case 1:
                g3(iPv4WanBean);
                return;
            case 2:
                n3(iPv4WanBean);
                return;
            case 3:
                o3(iPv4WanBean);
                return;
            case 4:
                ulVar = this.f70529p;
                break;
            case 5:
                ulVar = this.f70530q;
                break;
            case 6:
                f3(iPv4WanBean);
                return;
            default:
                return;
        }
        k3(iPv4WanBean, ulVar);
    }

    private void j2(Class<?> cls) {
        this.M.b(new Intent(requireActivity(), cls));
        this.f70532s.set(true);
    }

    private void j3(IPv4WanBean iPv4WanBean) {
        boolean isAutoDns = iPv4WanBean.isAutoDns();
        EnumWanConnectType g10 = this.f70523j.g(iPv4WanBean.getWanConnectType(), iPv4WanBean.getAftrType(), iPv4WanBean.getDsliteType(), iPv4WanBean.getCarrier(), this.f70523j.i());
        this.H = g10;
        this.f70523j.E(g10);
        this.G = this.f70523j.g(iPv4WanBean.getWanConnectType(), iPv4WanBean.getAftrType(), iPv4WanBean.getDsliteType(), iPv4WanBean.getCarrier(), this.f70523j.i());
        this.P = iPv4WanBean.getSupportMtuSize() != null && iPv4WanBean.getSupportMtuSize().booleanValue();
        this.Q = iPv4WanBean.getMtuSize();
        IPInfoBean ipInfoBean = iPv4WanBean.getIpInfoBean();
        String str = "";
        String primaryDNS = (ipInfoBean == null || ipInfoBean.getPrimaryDNS() == null) ? str : ipInfoBean.getPrimaryDNS();
        if (!(ipInfoBean == null || ipInfoBean.getSecondaryDNS() == null)) {
            str = ipInfoBean.getSecondaryDNS();
        }
        EnumWanConnectType enumWanConnectType = this.H;
        if (enumWanConnectType == EnumWanConnectType.STATIC_IP) {
            this.f70533t = true;
            this.f70534u = true;
        } else if (enumWanConnectType == EnumWanConnectType.DYNAMIC_IPV4) {
            this.f70533t = isAutoDns;
            this.f70535v = primaryDNS;
            this.f70536w = str;
        } else if (enumWanConnectType == EnumWanConnectType.PPPOE_V4) {
            this.f70534u = isAutoDns;
            this.f70537x = primaryDNS;
            this.f70538y = str;
        }
        if (iPv4WanBean.getSecondaryConnection() != null) {
            this.I = iPv4WanBean.getSecondaryConnection();
        }
    }

    private void k2() {
        Intent intent = new Intent(requireActivity(), WanPPPoEAdvancedActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean(WanPPPoEAdvancedActivity.Z, this.f70539z);
        bundle.putString(WanPPPoEAdvancedActivity.f70639b1, this.E);
        bundle.putString(WanPPPoEAdvancedActivity.f70640i1, this.F);
        intent.putExtras(bundle);
        this.K.b(intent);
    }

    private void k3(IPv4WanBean iPv4WanBean, ul ulVar) {
        String str;
        UserInfoBean userInfoBean = iPv4WanBean.getUserInfoBean();
        if (userInfoBean == null) {
            str = null;
            this.C = null;
            this.D = null;
        } else {
            this.C = userInfoBean.getUsername();
            this.D = userInfoBean.getPassword();
            str = userInfoBean.getVpnServer();
        }
        String str2 = this.D;
        if (TextUtils.isEmpty(this.C) || this.D != null) {
            ulVar.f85742f.setInputType(129);
            ulVar.f85742f.setPasswordVisibilityToggleEnabled(true);
        } else {
            ulVar.f85742f.setInputType(145);
            ulVar.f85742f.setPasswordVisibilityToggleEnabled(false);
            str2 = "********";
        }
        ulVar.f85748l.setText(this.C);
        ulVar.f85742f.setText(str2);
        ulVar.f85749m.setText(str);
        IPInfoBean ipInfoBean2 = iPv4WanBean.getIpInfoBean2();
        String str3 = "";
        if (ipInfoBean2 == null) {
            ulVar.f85741e.setText(str3);
            ulVar.f85747k.setText(str3);
            ulVar.f85739c.setText(str3);
            ulVar.f85740d.setText(str3);
            ulVar.f85743g.setText(str3);
            return;
        }
        ulVar.f85741e.setText(ipInfoBean2.getIp() == null ? str3 : ipInfoBean2.getIp());
        ulVar.f85747k.setText(ipInfoBean2.getMask() == null ? str3 : ipInfoBean2.getMask());
        ulVar.f85739c.setText(ipInfoBean2.getGateway() == null ? str3 : ipInfoBean2.getGateway());
        ulVar.f85740d.setText(ipInfoBean2.getPrimaryDNS() == null ? str3 : ipInfoBean2.getPrimaryDNS());
        TPTextField tPTextField = ulVar.f85743g;
        if (ipInfoBean2.getSecondaryDNS() != null) {
            str3 = ipInfoBean2.getSecondaryDNS();
        }
        tPTextField.setText(str3);
    }

    private void l2(Intent intent) {
        EnumWanConnectType enumWanConnectType = (EnumWanConnectType) intent.getSerializableExtra(ConnectionTypeSelectActivity.f70519y1);
        boolean booleanExtra = intent.getBooleanExtra(ConnectionTypeSelectActivity.f70518x1, true);
        if (enumWanConnectType != null) {
            if (booleanExtra) {
                this.H = enumWanConnectType;
                b3(enumWanConnectType);
                this.f70523j.E(this.H);
            } else {
                this.I = enumWanConnectType;
                c3(enumWanConnectType);
            }
        }
        e3();
    }

    private void l3() {
        this.f70523j.G0(X1());
        this.f70523j.E0(Z1());
    }

    private void m2(Intent intent) {
        TPTwoLineItemView tPTwoLineItemView;
        boolean booleanExtra = intent.getBooleanExtra(WanDnsAddressActivity.f70623y1, true);
        String stringExtra = intent.getStringExtra(WanDnsAddressActivity.V1);
        String stringExtra2 = intent.getStringExtra(WanDnsAddressActivity.f70621b2);
        int i10 = booleanExtra ? R.string.advanced_ipv6_address_type_auto : R.string.internet_connection_dns_manual;
        EnumWanConnectType enumWanConnectType = this.H;
        if (enumWanConnectType == EnumWanConnectType.DYNAMIC_IPV4) {
            this.f70533t = booleanExtra;
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.f70535v = stringExtra;
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            this.f70536w = stringExtra2;
            tPTwoLineItemView = this.f70526m.f84789c;
        } else {
            if (enumWanConnectType == EnumWanConnectType.PPPOE_V4) {
                this.f70534u = booleanExtra;
                if (stringExtra == null) {
                    stringExtra = "";
                }
                this.f70537x = stringExtra;
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                this.f70538y = stringExtra2;
                tPTwoLineItemView = this.f70528o.f85998j;
            }
            e3();
        }
        tPTwoLineItemView.setContentText(i10);
        e3();
    }

    private void m3(IPv4WanBean iPv4WanBean) {
        if (this.f70523j.r0()) {
            ServiceInfoBean serviceInfoBean = iPv4WanBean.getServiceInfoBean();
            this.f70539z = serviceInfoBean != null && serviceInfoBean.isEnable();
            String str = "";
            this.E = (serviceInfoBean == null || serviceInfoBean.getServiceName() == null) ? str : serviceInfoBean.getServiceName();
            if (!(serviceInfoBean == null || serviceInfoBean.getServerName() == null)) {
                str = serviceInfoBean.getServerName();
            }
            this.F = str;
        }
    }

    private void n2(Intent intent) {
        this.f70539z = intent.getBooleanExtra(WanPPPoEAdvancedActivity.Z, false);
        String stringExtra = intent.getStringExtra(WanPPPoEAdvancedActivity.f70639b1);
        String stringExtra2 = intent.getStringExtra(WanPPPoEAdvancedActivity.f70640i1);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.E = stringExtra;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.F = stringExtra2;
        e3();
    }

    private void n3(IPv4WanBean iPv4WanBean) {
        String str;
        TextView textView;
        TPConstraintCardView tPConstraintCardView;
        UserInfoBean userInfoBean = iPv4WanBean.getUserInfoBean();
        if (userInfoBean == null) {
            str = null;
            this.A = null;
        } else {
            this.A = userInfoBean.getUsername();
            str = userInfoBean.getPassword();
        }
        this.B = str;
        String str2 = this.B;
        boolean z10 = true;
        int i10 = 0;
        if (TextUtils.isEmpty(this.A) || this.B != null) {
            this.f70528o.f85999k.setInputType(129);
            this.f70528o.f85999k.setPasswordVisibilityToggleEnabled(true);
        } else {
            this.f70528o.f85999k.setInputType(145);
            this.f70528o.f85999k.setPasswordVisibilityToggleEnabled(false);
            str2 = "********";
        }
        this.f70528o.f86000l.setText(this.A);
        this.f70528o.f85999k.setText(str2);
        this.f70528o.f85998j.setContentText(iPv4WanBean.isAutoDns() ? R.string.advanced_ipv6_address_type_auto : R.string.internet_connection_dns_manual);
        m3(iPv4WanBean);
        if (!this.f70523j.p() || !"isp".equals(this.f70524k.X().getType())) {
            this.f70528o.f85993e.setVisibility(0);
            this.f70528o.f85990b.setVisibility(0);
            this.f70528o.f85995g.setVisibility(8);
            this.f70528o.f85991c.setVisibility(0);
            textView = this.f70528o.f85992d;
        } else {
            if (this.f70524k.X().isTelecomIspProfile()) {
                this.f70528o.f85992d.setVisibility(0);
            } else {
                this.f70528o.f85992d.setVisibility(8);
            }
            if (this.f70524k.X().isAutoAccountProfile()) {
                if (userInfoBean == null || !Boolean.TRUE.equals(userInfoBean.getAutoConfig())) {
                    z10 = false;
                }
                this.f70528o.f85995g.setVisibility(0);
                this.f70528o.f85996h.setActionChecked(z10);
                tPConstraintCardView = this.f70528o.f85991c;
                if (z10) {
                    i10 = 8;
                }
            } else {
                this.f70528o.f85995g.setVisibility(8);
                tPConstraintCardView = this.f70528o.f85991c;
            }
            tPConstraintCardView.setVisibility(i10);
            this.f70528o.f85993e.setVisibility(8);
            textView = this.f70528o.f85990b;
        }
        textView.setVisibility(8);
    }

    private void o2(boolean z10) {
        if (z10) {
            requireActivity().finish();
        }
    }

    private void o3(IPv4WanBean iPv4WanBean) {
        IPInfoBean ipInfoBean = iPv4WanBean.getIpInfoBean();
        String str = "";
        if (ipInfoBean == null) {
            this.f70527n.f86215d.setText(str);
            this.f70527n.f86217f.setText(str);
            this.f70527n.f86213b.setText(str);
            this.f70527n.f86214c.setText(str);
            this.f70527n.f86216e.setText(str);
            return;
        }
        this.f70527n.f86215d.setText(ipInfoBean.getIp() == null ? str : ipInfoBean.getIp());
        this.f70527n.f86217f.setText(ipInfoBean.getMask() == null ? str : ipInfoBean.getMask());
        this.f70527n.f86213b.setText(ipInfoBean.getGateway() == null ? str : ipInfoBean.getGateway());
        this.f70527n.f86214c.setText(ipInfoBean.getPrimaryDNS() == null ? str : ipInfoBean.getPrimaryDNS());
        TPTextField tPTextField = this.f70527n.f86216e;
        if (ipInfoBean.getSecondaryDNS() != null) {
            str = ipInfoBean.getSecondaryDNS();
        }
        tPTextField.setText(str);
    }

    private void p2() {
        this.f70531r.f84492d.setVisibility(this.f70523j.h0() ? 0 : 8);
        this.f70531r.f84493e.setActionCheckedChangeListener(new r(this));
        this.f70531r.f84491c.addTextChangedListener(new h());
        boolean m02 = this.f70523j.m0();
        this.f70531r.f84493e.setEnabled(!m02);
        this.f70531r.f84491c.setEnabled(!m02);
    }

    private void p3(IPv4WanBean iPv4WanBean) {
        int i10;
        String str;
        if (EnumWanConnectType.DS_LITE_TRANSIX.equals(this.H)) {
            iPv4WanBean.setWanConnectType(EnumWanConnectType.DS_LITE);
            iPv4WanBean.setAftrType("manual");
            iPv4WanBean.setDsliteType(DsLiteType.TRANSIX);
            str = DsLiteTypeAftr.TRANSIX_AFTR;
        } else if (EnumWanConnectType.DS_LITE_XPASS.equals(this.H)) {
            iPv4WanBean.setWanConnectType(EnumWanConnectType.DS_LITE);
            iPv4WanBean.setAftrType("manual");
            iPv4WanBean.setDsliteType(DsLiteType.XPASS);
            str = DsLiteTypeAftr.XPASS_AFTR;
        } else if (EnumWanConnectType.DS_LITE_V6_CONNECT.equals(this.H)) {
            iPv4WanBean.setWanConnectType(EnumWanConnectType.DS_LITE);
            iPv4WanBean.setAftrType("manual");
            iPv4WanBean.setDsliteType(DsLiteType.V6_CONNECT);
            str = DsLiteTypeAftr.V6_CONNECT_AFTR;
        } else if (EnumWanConnectType.DS_LITE_OTHER.equals(this.H)) {
            iPv4WanBean.setWanConnectType(EnumWanConnectType.DS_LITE);
            iPv4WanBean.setDsliteType("other");
            return;
        } else {
            if (EnumWanConnectType.MAP_E_V6_PLUS.equals(this.H)) {
                iPv4WanBean.setWanConnectType(EnumWanConnectType.V6_PLUS);
                i10 = 1;
            } else if (EnumWanConnectType.MAP_E_IPV6_OPTION.equals(this.H)) {
                iPv4WanBean.setWanConnectType(EnumWanConnectType.V6_PLUS);
                i10 = 2;
            } else if (EnumWanConnectType.MAP_E_OCN.equals(this.H)) {
                iPv4WanBean.setWanConnectType(EnumWanConnectType.OCN);
                return;
            } else {
                return;
            }
            iPv4WanBean.setCarrier(Integer.valueOf(i10));
            return;
        }
        iPv4WanBean.setAftrName(str);
    }

    private void q2() {
        this.f70526m.f84789c.setContentText(this.f70533t ? R.string.advanced_ipv6_address_type_auto : R.string.internet_connection_dns_manual);
        this.f70526m.f84789c.setOnClickListener(new v(this));
        this.f70526m.f84789c.setEnabled(!this.f70523j.m0());
    }

    private void q3() {
        boolean Z1 = Z1();
        boolean y22 = y2();
        this.f70524k.d0(Boolean.valueOf(y22), (Boolean) null);
        if (!Z1 || !y22) {
            this.f70524k.e0(Boolean.FALSE, (Boolean) null);
            return;
        }
        IPv4WanBean X1 = X1();
        boolean t02 = this.f70523j.t0(X1);
        this.f70524k.e0(Boolean.valueOf(t02), (Boolean) null);
        if (t02) {
            this.f70524k.f0(X1);
        }
    }

    private void r2(ul ulVar) {
        ulVar.f85748l.addTextChangedListener(new r(ulVar));
        ulVar.f85742f.addTextChangedListener(new a(ulVar));
        ulVar.f85749m.addTextChangedListener(new b(ulVar));
        ulVar.f85746j.setOnClickListener(new t(this));
        ulVar.f85741e.addTextChangedListener(new c(ulVar));
        ulVar.f85747k.addTextChangedListener(new d(ulVar));
        ulVar.f85739c.addTextChangedListener(new e(ulVar));
        ulVar.f85740d.addTextChangedListener(new f(ulVar));
        ulVar.f85743g.addTextChangedListener(new g(ulVar));
        boolean m02 = this.f70523j.m0();
        ulVar.f85748l.setEnabled(!m02);
        ulVar.f85742f.setEnabled(!m02);
        ulVar.f85749m.setEnabled(!m02);
        ulVar.f85746j.setEnabled(!m02);
        ulVar.f85741e.setEnabled(!m02);
        ulVar.f85747k.setEnabled(!m02);
        ulVar.f85739c.setEnabled(!m02);
        ulVar.f85740d.setEnabled(!m02);
        ulVar.f85743g.setEnabled(!m02);
    }

    private void r3() {
        DslIspProfileBean X = this.f70524k.X();
        if ("isp".equals(X.getType())) {
            this.f70525l.f80703g.setEnabled(false);
            EnumVLANMode N = this.f70524k.N(X.getIspName());
            if (N == null || N == EnumVLANMode.CUSTOM) {
                this.f70525l.f80713q.setVisibility(8);
            } else {
                this.f70525l.f80713q.setVisibility(0);
                this.f70525l.f80714r.setContentText(String.valueOf(N.getVlanId()));
            }
            if ("pppoe".equals(X.getDialType())) {
                this.f70525l.f80704h.setVisibility(0);
                this.f70525l.f80706j.setVisibility(0);
                e3();
            }
        } else {
            this.f70525l.f80703g.setEnabled(true);
            this.f70528o.f85993e.setVisibility(0);
            this.f70528o.f85990b.setVisibility(0);
            this.f70525l.f80713q.setVisibility(8);
        }
        this.f70525l.f80704h.setVisibility(8);
        this.f70525l.f80706j.setVisibility(8);
        e3();
    }

    private void s2() {
        this.f70525l.f80708l.addTextChangedListener(new j());
        this.f70525l.f80708l.setEnabled(!this.f70523j.m0());
    }

    private void t2() {
        this.f70525l.f80705i.setOnClickListener(new a0(this));
        this.f70528o.f86000l.addTextChangedListener(new p());
        this.f70528o.f85999k.addTextChangedListener(new q());
        this.f70528o.f85998j.setOnClickListener(new b0(this));
        this.f70528o.f85994f.setOnClickListener(new c0(this));
        this.f70528o.f85993e.setVisibility(this.f70523j.r0() ? 0 : 8);
        this.f70528o.f85998j.setContentText(this.f70534u ? R.string.advanced_ipv6_address_type_auto : R.string.internet_connection_dns_manual);
        this.f70528o.f85996h.setActionCheckedChangeListener(new d0(this));
        this.f70528o.f85992d.setOnClickListener(new e0(this));
        boolean m02 = this.f70523j.m0();
        this.f70525l.f80705i.setEnabled(!m02);
        this.f70528o.f86000l.setEnabled(!m02);
        this.f70528o.f85999k.setEnabled(!m02);
        this.f70528o.f85998j.setEnabled(!m02);
        this.f70528o.f85994f.setEnabled(!m02);
        this.f70528o.f85996h.setEnabled(!m02);
        this.f70528o.f85992d.setEnabled(!m02);
    }

    private void u2() {
        this.f70527n.f86215d.addTextChangedListener(new k());
        this.f70527n.f86213b.addTextChangedListener(new l());
        this.f70527n.f86217f.addTextChangedListener(new m());
        this.f70527n.f86214c.addTextChangedListener(new n());
        this.f70527n.f86216e.addTextChangedListener(new o());
        boolean m02 = this.f70523j.m0();
        this.f70527n.f86215d.setEnabled(!m02);
        this.f70527n.f86213b.setEnabled(!m02);
        this.f70527n.f86217f.setEnabled(!m02);
        this.f70527n.f86214c.setEnabled(!m02);
        this.f70527n.f86216e.setEnabled(!m02);
    }

    private void v2() {
        this.f70525l.f80703g.setOnClickListener(new o(this));
        this.f70525l.f80703g.setEnabled(!this.f70523j.m0());
        u2();
        q2();
        t2();
        r2(this.f70529p);
        r2(this.f70530q);
        p2();
        s2();
    }

    private boolean w2() {
        if ((this.f70525l.f80699c.getVisibility() == 0 && (TextUtils.isEmpty(this.f70525l.f80708l.getText()) || !TextUtils.isEmpty(this.f70525l.f80708l.getError()))) || TextUtils.isEmpty(this.f70529p.f85749m.getText()) || !TextUtils.isEmpty(this.f70529p.f85749m.getError())) {
            return false;
        }
        if (this.f70529p.f85744h.getVisibility() == 0) {
            return !TextUtils.isEmpty(this.f70529p.f85741e.getText()) && TextUtils.isEmpty(this.f70529p.f85741e.getError()) && !TextUtils.isEmpty(this.f70529p.f85739c.getText()) && TextUtils.isEmpty(this.f70529p.f85739c.getError()) && !TextUtils.isEmpty(this.f70529p.f85747k.getText()) && TextUtils.isEmpty(this.f70529p.f85747k.getError()) && !TextUtils.isEmpty(this.f70529p.f85740d.getText()) && TextUtils.isEmpty(this.f70529p.f85740d.getError());
        }
        return true;
    }

    private boolean x2() {
        return this.f70523j.q0(Boolean.valueOf((!this.f70523j.p() || !this.f70524k.X().isAutoAccountProfile()) ? false : this.f70528o.f85996h.I()), this.f70528o.f86000l.getText(), this.f70528o.f85999k.getText(), this.f70539z, this.F, this.E, P1(this.f70525l.f80708l.getText()));
    }

    private boolean y2() {
        if (!this.f70523j.p()) {
            return B2();
        }
        WanIspResult W2 = this.f70524k.W();
        if (W2 == null || W2.getIsp() == null) {
            return false;
        }
        String name = W2.getIsp().getName();
        String type = W2.getIsp().getType();
        if (!Objects.equals(type, this.f70524k.X().getType())) {
            return true;
        }
        if ("custom".equals(type)) {
            return B2();
        }
        if (!Objects.equals(name, this.f70524k.X().getIspName())) {
            return true;
        }
        return B2();
    }

    private boolean z2() {
        if ((this.f70525l.f80699c.getVisibility() == 0 && (TextUtils.isEmpty(this.f70525l.f80708l.getText()) || !TextUtils.isEmpty(this.f70525l.f80708l.getError()))) || TextUtils.isEmpty(this.f70530q.f85749m.getText()) || !TextUtils.isEmpty(this.f70530q.f85749m.getError())) {
            return false;
        }
        if (this.f70530q.f85744h.getVisibility() == 0) {
            return !TextUtils.isEmpty(this.f70530q.f85741e.getText()) && TextUtils.isEmpty(this.f70530q.f85741e.getError()) && !TextUtils.isEmpty(this.f70530q.f85739c.getText()) && TextUtils.isEmpty(this.f70530q.f85739c.getError()) && !TextUtils.isEmpty(this.f70530q.f85747k.getText()) && TextUtils.isEmpty(this.f70530q.f85747k.getError()) && !TextUtils.isEmpty(this.f70530q.f85740d.getText()) && TextUtils.isEmpty(this.f70530q.f85740d.getError());
        }
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: Q1 */
    public ba q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ba d10 = ba.d(layoutInflater, viewGroup, false);
        this.f70525l = d10;
        this.f70526m = d10.f80701e;
        this.f70527n = d10.f80712p;
        this.f70528o = d10.f80710n;
        this.f70529p = d10.f80707k;
        this.f70530q = d10.f80711o;
        this.f70531r = d10.f80700d;
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f70523j = (v0) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.i(requireActivity())).a(v0.class);
        this.f70524k = (f1) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.i(requireActivity())).a(f1.class);
        this.f70523j.X().j(getViewLifecycleOwner(), new f0(this));
        this.f70523j.j().j(getViewLifecycleOwner(), new k(this));
        this.f70523j.a0().j(getViewLifecycleOwner(), new l(this));
        if (!this.f70523j.p()) {
            this.f70523j.e().j(getViewLifecycleOwner(), new m(this));
            this.f70523j.e0();
        }
        this.f70523j.Z().j(getViewLifecycleOwner(), new n(this));
        v2();
    }
}
