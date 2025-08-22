package com.tplink.tpm5.component.antivirus.tm.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.CategoryOrRuleListResult;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.ch;
import gk.dh;
import gk.zh;
import java.util.ArrayList;
import java.util.List;

public class SecurityItemAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: g  reason: collision with root package name */
    private static sb.c f59869g;

    /* renamed from: a  reason: collision with root package name */
    private Context f59870a;

    /* renamed from: b  reason: collision with root package name */
    private List<wf.a> f59871b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f59872c;

    /* renamed from: d  reason: collision with root package name */
    private CategoryOrRuleListResult f59873d;

    /* renamed from: e  reason: collision with root package name */
    private CategoryOrRuleListResult f59874e;

    /* renamed from: f  reason: collision with root package name */
    private sb.c f59875f;

    private @interface ItemViewType {
        public static final int EMPTY = 1;
        public static final int SECURITY_ITEM = 0;
        public static final int SECURITY_TITLE = 2;
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f59876a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType[] r0 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f59876a = r0
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r1 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.PREVENT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f59876a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r1 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.PREVENT_AUC     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f59876a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r1 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.INFECTED_BLOCK     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f59876a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r1 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.INFECTED_BLOCK_AUC     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f59876a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r1 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.BLOCK     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f59876a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r1 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.BLOCK_AUC     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.antivirus.tm.adapter.SecurityItemAdapter.a.<clinit>():void");
        }
    }

    static class b extends RecyclerView.a0 {
        ch I;

        b(ch chVar) {
            super(chVar.getRoot());
            this.I = chVar;
        }
    }

    static class c extends RecyclerView.a0 {
        dh I;

        c(dh dhVar) {
            super(dhVar.getRoot());
            this.I = dhVar;
        }
    }

    static class d extends RecyclerView.a0 {
        zh I;

        d(zh zhVar) {
            super(zhVar.getRoot());
            this.I = zhVar;
        }
    }

    public SecurityItemAdapter(Context context) {
        this.f59870a = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x014a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void A(com.tplink.tpm5.component.antivirus.tm.adapter.SecurityItemAdapter.b r8, int r9) {
        /*
            r7 = this;
            java.util.List<wf.a> r0 = r7.f59871b
            java.lang.Object r9 = r0.get(r9)
            wf.a r9 = (wf.a) r9
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81057i
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r1 = new com.tplink.tpm5.component.network.client.repository.bo.ClientBean
            java.lang.String r2 = r9.g()
            java.lang.String r3 = r9.e()
            r1.<init>(r2, r3)
            gk.ch r2 = r8.I
            android.widget.TextView r2 = r2.f81057i
            android.content.Context r2 = r2.getContext()
            java.lang.String r1 = com.tplink.tpm5.util.extensions.b.n(r1, r2)
            r0.setText(r1)
            gk.ch r0 = r8.I
            android.widget.ImageView r0 = r0.f81051c
            java.lang.String r1 = r9.e()
            int r1 = com.tplink.tpm5.util.extensions.b.q(r1)
            r0.setImageResource(r1)
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81054f
            android.content.Context r1 = r7.f59870a
            long r2 = r9.i()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r4
            java.lang.String r1 = jk.a.H(r1, r2)
            r0.setText(r1)
            gk.ch r0 = r8.I
            android.widget.ImageView r0 = r0.f81052d
            r1 = 0
            r0.setVisibility(r1)
            gk.ch r0 = r8.I
            android.widget.ImageView r0 = r0.f81052d
            r0.setTag(r9)
            gk.ch r0 = r8.I
            android.widget.ImageView r0 = r0.f81052d
            com.tplink.tpm5.component.antivirus.tm.adapter.k r2 = new com.tplink.tpm5.component.antivirus.tm.adapter.k
            r2.<init>(r7)
            r0.setOnClickListener(r2)
            int[] r0 = com.tplink.tpm5.component.antivirus.tm.adapter.SecurityItemAdapter.a.f59876a
            com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r2 = r9.j()
            int r2 = r2.ordinal()
            r0 = r0[r2]
            r2 = 2131959351(0x7f131e37, float:1.955534E38)
            java.lang.String r3 = " "
            switch(r0) {
                case 1: goto L_0x00e5;
                case 2: goto L_0x00e5;
                case 3: goto L_0x007c;
                case 4: goto L_0x007c;
                case 5: goto L_0x007c;
                case 6: goto L_0x007c;
                default: goto L_0x007a;
            }
        L_0x007a:
            goto L_0x0124
        L_0x007c:
            com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r0 = r9.j()
            com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r4 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.INFECTED_BLOCK
            if (r0 == r4) goto L_0x00b1
            com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r0 = r9.j()
            com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType r4 = com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType.INFECTED_BLOCK_AUC
            if (r0 != r4) goto L_0x008d
            goto L_0x00b1
        L_0x008d:
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81055g
            android.content.Context r4 = r7.f59870a
            r5 = 1
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r6 = 2131953165(0x7f13060d, float:1.9542793E38)
            java.lang.String r6 = r4.getString(r6)
            r5[r1] = r6
            r1 = 2131954172(0x7f1309fc, float:1.9544836E38)
            java.lang.String r1 = r4.getString(r1, r5)
            r0.setText(r1)
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81058j
            r1 = 2131959353(0x7f131e39, float:1.9555344E38)
            goto L_0x00c8
        L_0x00b1:
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81055g
            android.content.Context r1 = r7.f59870a
            r4 = 2131957939(0x7f1318b3, float:1.9552476E38)
            java.lang.String r1 = r1.getString(r4)
            r0.setText(r1)
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81058j
            r1 = 2131959352(0x7f131e38, float:1.9555342E38)
        L_0x00c8:
            r0.setText(r1)
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81056h
            r0.setText(r2)
            java.lang.String r0 = r9.a()
            gk.ch r1 = r8.I
            android.widget.TextView r1 = r1.f81058j
            r1.append(r3)
            gk.ch r1 = r8.I
            android.widget.TextView r1 = r1.f81058j
            r1.append(r0)
            goto L_0x0112
        L_0x00e5:
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81055g
            r1 = 2131954179(0x7f130a03, float:1.954485E38)
            r0.setText(r1)
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81058j
            r1 = 2131959350(0x7f131e36, float:1.9555338E38)
            r0.setText(r1)
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81058j
            r0.append(r3)
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81058j
            java.lang.String r1 = r9.a()
            r0.append(r1)
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81056h
            r0.setText(r2)
        L_0x0112:
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81056h
            r0.append(r3)
            gk.ch r0 = r8.I
            android.widget.TextView r0 = r0.f81056h
            java.lang.String r9 = r7.n(r9)
            r0.append(r9)
        L_0x0124:
            gk.ch r9 = r8.I
            android.widget.ImageView r9 = r9.f81052d
            com.tplink.design.util.accessibility.d r9 = com.tplink.design.util.accessibility.g.g(r9)
            com.tplink.design.util.accessibility.d r9 = r9.g()
            com.tplink.tpm5.component.antivirus.tm.adapter.l r0 = new com.tplink.tpm5.component.antivirus.tm.adapter.l
            r0.<init>(r7)
            r9.r(r0)
            android.content.Context r9 = r7.f59870a
            boolean r9 = com.tplink.design.util.accessibility.g.q(r9)
            if (r9 == 0) goto L_0x014a
            gk.ch r9 = r8.I
            androidx.constraintlayout.helper.widget.Layer r9 = r9.f81060l
            com.tplink.tpm5.component.antivirus.tm.adapter.m r0 = new com.tplink.tpm5.component.antivirus.tm.adapter.m
            r0.<init>(r8)
            goto L_0x0153
        L_0x014a:
            gk.ch r9 = r8.I
            android.widget.ImageView r9 = r9.f81062n
            com.tplink.tpm5.component.antivirus.tm.adapter.n r0 = new com.tplink.tpm5.component.antivirus.tm.adapter.n
            r0.<init>(r8)
        L_0x0153:
            r9.setOnClickListener(r0)
            gk.ch r9 = r8.I
            androidx.constraintlayout.helper.widget.Layer r9 = r9.f81060l
            com.tplink.design.util.accessibility.d r9 = com.tplink.design.util.accessibility.g.g(r9)
            com.tplink.design.util.accessibility.d r9 = r9.g()
            com.tplink.tpm5.component.antivirus.tm.adapter.o r0 = new com.tplink.tpm5.component.antivirus.tm.adapter.o
            r0.<init>(r7, r8)
            com.tplink.design.util.accessibility.d r9 = r9.r(r0)
            com.tplink.tpm5.component.antivirus.tm.adapter.p r0 = new com.tplink.tpm5.component.antivirus.tm.adapter.p
            r0.<init>(r7, r8)
            r9.h(r0)
            gk.ch r9 = r8.I
            androidx.constraintlayout.helper.widget.Layer r9 = r9.f81059k
            com.tplink.design.util.accessibility.d r9 = com.tplink.design.util.accessibility.g.g(r9)
            com.tplink.tpm5.component.antivirus.tm.adapter.q r0 = new com.tplink.tpm5.component.antivirus.tm.adapter.q
            r0.<init>(r8)
            r9.r(r0)
            gk.ch r9 = r8.I
            androidx.constraintlayout.helper.widget.Layer r9 = r9.f81061m
            com.tplink.design.util.accessibility.d r9 = com.tplink.design.util.accessibility.g.g(r9)
            com.tplink.tpm5.component.antivirus.tm.adapter.r r0 = new com.tplink.tpm5.component.antivirus.tm.adapter.r
            r0.<init>(r8)
            r9.r(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.antivirus.tm.adapter.SecurityItemAdapter.A(com.tplink.tpm5.component.antivirus.tm.adapter.SecurityItemAdapter$b, int):void");
    }

    private String n(wf.a aVar) {
        switch (a.f59876a[aVar.j().ordinal()]) {
            case 1:
                return p(aVar.c());
            case 2:
            case 4:
            case 6:
                return aVar.b();
            case 3:
                return (vd.b.j(aVar.a()) || vd.b.l(aVar.a())) ? p(aVar.c()) : m(aVar.c());
            case 5:
                return m(aVar.c());
            default:
                return "";
        }
    }

    private void q(d dVar) {
        dVar.I.f86910b.getTitle().setText(R.string.network_antivirus_threats_blocked);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(View view) {
        View.OnClickListener onClickListener;
        if (this.f59875f == null) {
            this.f59875f = new sb.c();
        }
        if (!this.f59875f.b(sb.d.b("com/tplink/tpm5/component/antivirus/tm/adapter/SecurityItemAdapter", "lambda$onBindBodyViewHolder$0", new Object[]{view})) && (onClickListener = this.f59872c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String t() {
        return this.f59870a.getString(R.string.m6_setting_more_title);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void u(b bVar, View view) {
        int i10;
        ImageView imageView;
        if (f59869g == null) {
            f59869g = new sb.c();
        }
        if (!f59869g.b(sb.d.b("com/tplink/tpm5/component/antivirus/tm/adapter/SecurityItemAdapter", "lambda$onBindBodyViewHolder$2", new Object[]{view}))) {
            if (bVar.I.f81063o.isShown()) {
                bVar.I.f81063o.setVisibility(8);
                imageView = bVar.I.f81062n;
                i10 = R.drawable.mp_svg_arrow_down;
            } else {
                bVar.I.f81063o.setVisibility(0);
                imageView = bVar.I.f81062n;
                i10 = R.drawable.mp_svg_arrow_up;
            }
            imageView.setImageResource(i10);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void v(b bVar, View view) {
        int i10;
        ImageView imageView;
        if (f59869g == null) {
            f59869g = new sb.c();
        }
        if (!f59869g.b(sb.d.b("com/tplink/tpm5/component/antivirus/tm/adapter/SecurityItemAdapter", "lambda$onBindBodyViewHolder$3", new Object[]{view}))) {
            if (bVar.I.f81063o.isShown()) {
                bVar.I.f81063o.setVisibility(8);
                imageView = bVar.I.f81062n;
                i10 = R.drawable.mp_svg_arrow_down;
            } else {
                bVar.I.f81063o.setVisibility(0);
                imageView = bVar.I.f81062n;
                i10 = R.drawable.mp_svg_arrow_up;
            }
            imageView.setImageResource(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w(b bVar) {
        if (bVar.I.f81063o.isShown()) {
            return g.s(bVar.I.f81055g.getText().toString(), this.f59870a.getString(R.string.mp_security_expanded));
        }
        return g.s(bVar.I.f81055g.getText().toString(), this.f59870a.getString(R.string.mp_security_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x(b bVar) {
        Context context;
        int i10;
        if (bVar.I.f81063o.isShown()) {
            context = this.f59870a;
            i10 = R.string.mp_security_collapsed_details;
        } else {
            context = this.f59870a;
            i10 = R.string.mp_security_expanded_details;
        }
        return context.getString(i10);
    }

    public void B(List<wf.a> list, CategoryOrRuleListResult categoryOrRuleListResult, CategoryOrRuleListResult categoryOrRuleListResult2) {
        this.f59873d = categoryOrRuleListResult;
        this.f59874e = categoryOrRuleListResult2;
        this.f59871b = list;
        notifyDataSetChanged();
    }

    public void C(View.OnClickListener onClickListener) {
        this.f59872c = onClickListener;
    }

    public int getItemCount() {
        List<wf.a> list = this.f59871b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public int getItemViewType(int i10) {
        wf.a aVar = this.f59871b.get(i10);
        if (aVar.k()) {
            return 1;
        }
        return aVar.l() ? 2 : 0;
    }

    public String m(String str) {
        return ExtensionsKt.k(this.f59873d, str);
    }

    public List<wf.a> o() {
        return this.f59871b;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 0) {
            A((b) a0Var, i10);
        } else if (itemViewType == 2) {
            q((d) a0Var);
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 2 ? new d(zh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : i10 == 0 ? new b(ch.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : new c(dh.d(LayoutInflater.from(this.f59870a), viewGroup, false));
    }

    public String p(String str) {
        return ExtensionsKt.k(this.f59874e, str);
    }

    public boolean r() {
        List<wf.a> list = this.f59871b;
        return list != null && list.size() > 1;
    }
}
