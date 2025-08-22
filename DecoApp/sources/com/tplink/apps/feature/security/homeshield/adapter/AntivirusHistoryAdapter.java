package com.tplink.apps.feature.security.homeshield.adapter;

import a7.d;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.bean.AttackType;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import o8.i;
import pb.b;

public class AntivirusHistoryAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f39113a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f39114b;

    /* renamed from: c  reason: collision with root package name */
    private final List<n8.a> f39115c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f39116d;

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f39117e;

    /* renamed from: f  reason: collision with root package name */
    private sb.c f39118f;

    private @interface ItemViewType {
        public static final int HISTORY = 1;
        public static final int TITLE = 0;
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f39119a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType[] r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f39119a = r0
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f39119a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f39119a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.adapter.AntivirusHistoryAdapter.a.<clinit>():void");
        }
    }

    static class b extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final i I;

        public b(i iVar) {
            super(iVar.getRoot());
            this.I = iVar;
        }
    }

    static class c extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final d I;

        public c(d dVar) {
            super(dVar.getRoot());
            this.I = dVar;
        }
    }

    public AntivirusHistoryAdapter(Context context, boolean z10) {
        this.f39113a = context;
        this.f39114b = z10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String A(String str) {
        return str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String B() {
        return this.f39113a.getString(c.f.mp_security_approve_this_website);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String C(String str) {
        return str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(b bVar, View view) {
        if (this.f39118f == null) {
            this.f39118f = new sb.c();
        }
        if (!this.f39118f.b(sb.d.b("com/tplink/apps/feature/security/homeshield/adapter/AntivirusHistoryAdapter", "lambda$setWebProtectionView$6", new Object[]{view}))) {
            this.f39117e.onClick(bVar.I.f49355l);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String E(String str) {
        return str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(n8.a aVar, View view) {
        if (this.f39118f == null) {
            this.f39118f = new sb.c();
        }
        if (!this.f39118f.b(sb.d.b("com/tplink/apps/feature/security/homeshield/adapter/AntivirusHistoryAdapter", "lambda$setWebProtectionView$8", new Object[]{view})) && this.f39117e != null && !aVar.m()) {
            this.f39117e.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String G(String str) {
        return str;
    }

    private void I(b bVar, n8.a aVar) {
        ImageView imageView;
        float f10;
        int i10 = 8;
        if (aVar.n()) {
            aVar.A(false);
            bVar.I.f49351h.setVisibility(8);
            bVar.I.f49353j.setVisibility(8);
            bVar.I.f49354k.setVisibility(8);
            bVar.I.f49352i.setVisibility(8);
            imageView = bVar.I.f49359p;
            f10 = 0.0f;
        } else {
            aVar.A(true);
            bVar.I.f49351h.setVisibility(0);
            bVar.I.f49353j.setVisibility(0);
            bVar.I.f49354k.setVisibility(0);
            TextView textView = bVar.I.f49352i;
            if (!aVar.o()) {
                i10 = 0;
            }
            textView.setVisibility(i10);
            imageView = bVar.I.f49359p;
            f10 = 180.0f;
        }
        imageView.setRotation(f10);
    }

    private void J(b bVar, n8.a aVar) {
        int i10;
        ImageView imageView;
        String str;
        if (AttackType.PORT_SCANNING.equals(aVar.b())) {
            imageView = bVar.I.f49346c;
            i10 = c.e.ic_card_malicious_content_nor;
        } else {
            imageView = bVar.I.f49346c;
            i10 = c.e.ic_card_intrusion_prevention_nor;
        }
        imageView.setImageResource(i10);
        bVar.I.f49348e.setText(r(aVar.b()));
        bVar.I.f49355l.setVisibility(8);
        if (AttackType.PORT_SCANNING.equals(aVar.b()) || AntivirusSecurityType.IOT_PROTECTION == aVar.a()) {
            bVar.I.f49351h.setText(this.f39113a.getString(c.f.security_antivirus_source_mac, new Object[]{s(aVar.i())}));
            bVar.I.f49353j.setText(this.f39113a.getString(c.f.security_antivirus_source_ip, new Object[]{s(aVar.h())}));
            bVar.I.f49354k.setText(this.f39113a.getString(c.f.security_antivirus_target_ip, new Object[]{s(aVar.k())}));
            str = g.s(this.f39113a.getString(c.f.mp_security_antivirus_source_mac, new Object[]{q(s(aVar.i()))}), this.f39113a.getString(c.f.mp_security_antivirus_source_ip, new Object[]{s(aVar.h())}), this.f39113a.getString(c.f.mp_security_antivirus_target_ip, new Object[]{s(aVar.k())}));
        } else {
            bVar.I.f49351h.setText(this.f39113a.getString(c.f.security_antivirus_attack_type, new Object[]{s(aVar.b())}));
            bVar.I.f49353j.setText(this.f39113a.getString(c.f.security_antivirus_source_mac, new Object[]{s(aVar.i())}));
            String s10 = g.s(bVar.I.f49351h.getText().toString(), this.f39113a.getString(c.f.mp_security_antivirus_source_mac, new Object[]{q(s(aVar.i()))}));
            if (aVar.h() == null || aVar.h().isEmpty()) {
                bVar.I.f49354k.setText(this.f39113a.getString(c.f.security_antivirus_target_ip, new Object[]{s(aVar.k())}));
                str = g.s(s10, this.f39113a.getString(c.f.mp_security_antivirus_target_ip, new Object[]{s(aVar.k())}));
            } else {
                bVar.I.f49354k.setText(this.f39113a.getString(c.f.security_antivirus_source_ip, new Object[]{s(aVar.h())}));
                bVar.I.f49352i.setText(this.f39113a.getString(c.f.security_antivirus_target_ip, new Object[]{s(aVar.k())}));
                str = g.s(s10, this.f39113a.getString(c.f.mp_security_antivirus_source_ip, new Object[]{s(aVar.h())}), this.f39113a.getString(c.f.mp_security_antivirus_target_ip, new Object[]{s(aVar.k())}));
            }
        }
        g.g(bVar.I.f49357n).r(new d(str));
    }

    private void K(b bVar, n8.a aVar) {
        if (AttackType.PORT_SCANNING.equals(aVar.b()) || AntivirusSecurityType.IOT_PROTECTION == aVar.a() || aVar.h() == null || aVar.h().isEmpty()) {
            L(bVar, aVar);
        } else {
            I(bVar, aVar);
        }
    }

    private void L(b bVar, n8.a aVar) {
        ImageView imageView;
        float f10;
        int i10 = 8;
        if (aVar.n()) {
            aVar.A(false);
            bVar.I.f49351h.setVisibility(8);
            bVar.I.f49353j.setVisibility(8);
            bVar.I.f49354k.setVisibility(8);
            imageView = bVar.I.f49359p;
            f10 = 0.0f;
        } else {
            aVar.A(true);
            bVar.I.f49351h.setVisibility(0);
            bVar.I.f49353j.setVisibility(0);
            TextView textView = bVar.I.f49354k;
            if (!aVar.o()) {
                i10 = 0;
            }
            textView.setVisibility(i10);
            imageView = bVar.I.f49359p;
            f10 = 180.0f;
        }
        imageView.setRotation(f10);
    }

    private void M(b bVar, n8.a aVar) {
        float f10;
        ImageView imageView;
        bVar.I.f49348e.setText(this.f39113a.getString(c.f.web_protection_blocked_access, new Object[]{s(aVar.f())}));
        bVar.I.f49351h.setText(this.f39113a.getString(c.f.home_care_antivirus_intercept_type, new Object[]{s(aVar.g())}));
        bVar.I.f49353j.setText(this.f39113a.getString(c.f.message_new_device_content_mac, new Object[]{s(aVar.i())}));
        String s10 = g.s(bVar.I.f49351h.getText().toString(), this.f39113a.getString(c.f.mp_security_device_content_mac, new Object[]{q(s(aVar.i()))}));
        if (this.f39114b) {
            if (aVar.n()) {
                bVar.I.f49351h.setVisibility(0);
                bVar.I.f49353j.setVisibility(0);
                bVar.I.f49355l.setVisibility(0);
                imageView = bVar.I.f49359p;
                f10 = 180.0f;
            } else {
                bVar.I.f49351h.setVisibility(8);
                bVar.I.f49353j.setVisibility(8);
                bVar.I.f49355l.setVisibility(8);
                imageView = bVar.I.f49359p;
                f10 = 0.0f;
            }
            imageView.setRotation(f10);
            bVar.I.f49355l.setText(aVar.m() ? c.f.security_web_protection_approved : c.f.parent_control_insights_approve_website);
            TextViewCompat.E(bVar.I.f49355l, aVar.m() ? b.p.Widget_TPDesign_TextView_Secondary_Body2 : b.p.Widget_TPDesign_TextView_Highlight_Body2);
            bVar.I.f49355l.setTag(aVar);
            s10 = g.s(s10, bVar.I.f49355l.getText().toString());
            if (!g.q(this.f39113a)) {
                bVar.I.f49355l.setOnClickListener(new n(this, aVar));
            } else if (this.f39117e == null || aVar.m()) {
                g.g(bVar.I.f49357n).r(new m(s10));
            } else {
                g.g(bVar.I.f49357n).g().h(new j(this)).r(new k(s10));
                bVar.I.f49357n.setOnClickListener(new l(this, bVar));
            }
        } else {
            bVar.I.f49355l.setVisibility(8);
        }
        g.g(bVar.I.f49357n).r(new e(s10));
    }

    private void N(b bVar, n8.a aVar) {
        ImageView imageView;
        float f10;
        int i10 = 8;
        if (aVar.n()) {
            aVar.A(false);
            bVar.I.f49351h.setVisibility(8);
            bVar.I.f49353j.setVisibility(8);
            bVar.I.f49355l.setVisibility(8);
            imageView = bVar.I.f49359p;
            f10 = 0.0f;
        } else {
            aVar.A(true);
            bVar.I.f49351h.setVisibility(0);
            bVar.I.f49353j.setVisibility(0);
            TPUnderlineButton tPUnderlineButton = bVar.I.f49355l;
            if (this.f39114b) {
                i10 = 0;
            }
            tPUnderlineButton.setVisibility(i10);
            imageView = bVar.I.f49359p;
            f10 = 180.0f;
        }
        imageView.setRotation(f10);
    }

    private void p(View view, b bVar, n8.a aVar) {
        int i10 = a.f39119a[aVar.a().ordinal()];
        if (i10 == 1) {
            N(bVar, aVar);
        } else if (i10 == 2 || i10 == 3) {
            K(bVar, aVar);
        }
        View.OnClickListener onClickListener = this.f39116d;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private String q(String str) {
        return str.equals(this.f39113a.getString(c.k.common_no_info)) ? str : str.replace("-", "");
    }

    private String s(String str) {
        return str == null ? this.f39113a.getString(c.k.common_no_info) : str;
    }

    private void t(List<n8.a> list) {
        for (n8.a next : list) {
            for (n8.a next2 : this.f39115c) {
                boolean equals = Objects.equals(next.i(), next2.i());
                boolean equals2 = Objects.equals(Long.valueOf(next.e()), Long.valueOf(next2.e()));
                if (equals && equals2) {
                    next.A(next2.n());
                }
            }
        }
    }

    private void u(b bVar, int i10) {
        View.OnClickListener onClickListener;
        View view;
        n8.a aVar = this.f39115c.get(i10);
        bVar.I.f49345b.setImageResource(aVar.d());
        if (aVar.j() == null || aVar.j().isEmpty()) {
            bVar.I.f49350g.setText(c.k.common_unknown);
        } else {
            bVar.I.f49350g.setText(aVar.j());
        }
        bVar.I.f49347d.setText(b7.b.F(this.f39113a, aVar.e()));
        bVar.I.f49347d.setContentDescription(b7.b.G(this.f39113a, aVar.e()));
        bVar.I.f49351h.setVisibility(8);
        bVar.I.f49353j.setVisibility(8);
        bVar.I.f49354k.setVisibility(8);
        bVar.I.f49352i.setVisibility(8);
        bVar.I.f49355l.setVisibility(8);
        bVar.I.f49359p.setTag(aVar.a());
        bVar.I.f49359p.setRotation(0.0f);
        int i11 = a.f39119a[aVar.a().ordinal()];
        if (i11 == 1) {
            M(bVar, aVar);
        } else if (i11 == 2 || i11 == 3) {
            J(bVar, aVar);
        }
        if (g.q(this.f39113a)) {
            view = bVar.I.f49358o;
            onClickListener = new f(this, bVar, aVar);
        } else {
            view = bVar.I.f49359p;
            onClickListener = new g(this, bVar, aVar);
        }
        view.setOnClickListener(onClickListener);
        g.g(bVar.I.f49356m).t();
        g.g(bVar.I.f49358o).g().r(new h(this, aVar, bVar)).h(new i(this, aVar));
    }

    private void v(c cVar, int i10) {
        cVar.I.f22373b.getTitle().setText(this.f39115c.get(i10).l());
        g.g(cVar.I.f22373b.getTitle()).t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(b bVar, n8.a aVar, View view) {
        if (this.f39118f == null) {
            this.f39118f = new sb.c();
        }
        if (!this.f39118f.b(sb.d.b("com/tplink/apps/feature/security/homeshield/adapter/AntivirusHistoryAdapter", "lambda$handleItemViewHolder$0", new Object[]{view}))) {
            p(bVar.I.f49359p, bVar, aVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(b bVar, n8.a aVar, View view) {
        if (this.f39118f == null) {
            this.f39118f = new sb.c();
        }
        if (!this.f39118f.b(sb.d.b("com/tplink/apps/feature/security/homeshield/adapter/AntivirusHistoryAdapter", "lambda$handleItemViewHolder$1", new Object[]{view}))) {
            p(view, bVar, aVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String y(n8.a aVar, b bVar) {
        if (aVar.n()) {
            return g.s(bVar.I.f49348e.getText().toString(), this.f39113a.getString(c.f.mp_security_expanded));
        }
        return g.s(bVar.I.f49348e.getText().toString(), this.f39113a.getString(c.f.mp_security_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String z(n8.a aVar) {
        Context context;
        int i10;
        if (aVar.n()) {
            context = this.f39113a;
            i10 = c.f.mp_security_collapsed_details;
        } else {
            context = this.f39113a;
            i10 = c.f.mp_security_expanded_details;
        }
        return context.getString(i10);
    }

    public void H(View.OnClickListener onClickListener) {
        this.f39116d = onClickListener;
    }

    public void O(View.OnClickListener onClickListener) {
        this.f39117e = onClickListener;
    }

    public void P(List<n8.a> list) {
        if (list != null) {
            t(list);
            this.f39115c.clear();
            this.f39115c.addAll(list);
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        return this.f39115c.size();
    }

    public int getItemViewType(int i10) {
        return this.f39115c.get(i10).p() ? 0 : 1;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (getItemViewType(i10) != 0) {
            u((b) a0Var, i10);
        } else {
            v((c) a0Var, i10);
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 != 0 ? new b(i.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : new c(d.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public String r(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 844309356:
                if (str.equals(AttackType.OUTGOING)) {
                    c10 = 0;
                    break;
                }
                break;
            case 875423782:
                if (str.equals(AttackType.INCOMING)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1471182410:
                if (str.equals(AttackType.ATTACK_DDOS)) {
                    c10 = 2;
                    break;
                }
                break;
            case 1611148158:
                if (str.equals(AttackType.PORT_SCANNING)) {
                    c10 = 3;
                    break;
                }
                break;
            case 2017367937:
                if (str.equals(AttackType.MALICIOUS_NETWORK_TRAFFIC)) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return this.f39113a.getString(c.f.security_antivirus_resist_attack_new, new Object[]{str});
            case 1:
                return this.f39113a.getString(c.f.security_antivirus_resist_attack_vowel, new Object[]{str});
            case 2:
            case 4:
                return this.f39113a.getString(c.f.security_antivirus_resist_attack_new, new Object[]{this.f39113a.getString(c.f.security_antivirus_ddos_attack)});
            case 3:
                return this.f39113a.getString(c.f.security_antivirus_resist_attack_post_scanning);
            default:
                return "";
        }
    }
}
