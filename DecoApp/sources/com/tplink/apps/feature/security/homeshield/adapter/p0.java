package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.util.accessibility.g;
import o8.l;
import sb.c;
import sb.d;

public class p0 extends RecyclerView.Adapter<a> {

    /* renamed from: g  reason: collision with root package name */
    private static final String f39180g = "assets://pag/antivirus/intrusion_prevention.pag";

    /* renamed from: h  reason: collision with root package name */
    private static final String f39181h = "assets://pag/antivirus/iot_protection.pag";

    /* renamed from: a  reason: collision with root package name */
    private final Context f39182a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f39183b;

    /* renamed from: c  reason: collision with root package name */
    private final AntivirusSecurityType f39184c;

    /* renamed from: d  reason: collision with root package name */
    private AntivirusModelDetail f39185d;

    /* renamed from: e  reason: collision with root package name */
    private a.c f39186e;

    /* renamed from: f  reason: collision with root package name */
    private c f39187f;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final l I;

        public a(l lVar) {
            super(lVar.getRoot());
            this.I = lVar;
        }
    }

    public p0(Context context, AntivirusSecurityType antivirusSecurityType, boolean z10) {
        this.f39182a = context;
        this.f39184c = antivirusSecurityType;
        this.f39183b = z10;
    }

    private String g(String str) {
        return str == null ? this.f39182a.getString(c.k.common_no_info) : str;
    }

    private CharSequence h(int i10) {
        if (!this.f39183b) {
            return this.f39182a.getString(i10);
        }
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        Context context = this.f39182a;
        return H.A(context, context.getString(i10), c.b.svg_information_blank, false, 18, 18, this.f39186e);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i(a aVar) {
        Context context = this.f39182a;
        int i10 = c.f.mp_security_intrusion_prevention;
        String[] strArr = {aVar.I.f49364c.getText().toString(), context.getString(i10), aVar.I.f49365d.getText().toString(), aVar.I.f49366e.getText().toString()};
        Boolean bool = Boolean.TRUE;
        return g.s(g.t(strArr, bool), g.t(new String[]{aVar.I.f49367f.getText().toString(), this.f39182a.getString(i10), aVar.I.f49368g.getText().toString(), aVar.I.f49369h.getText().toString()}, bool));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        if (this.f39187f == null) {
            this.f39187f = new sb.c();
        }
        if (!this.f39187f.b(d.b("com/tplink/apps/feature/security/homeshield/adapter/SecuritySummaryAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            this.f39186e.onClick(view);
        }
    }

    private void n(String str, a aVar) {
        aVar.I.f49371j.setPath(str);
        aVar.I.f49371j.setRepeatCount(0);
        aVar.I.f49371j.play();
    }

    public int getItemCount() {
        return 1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00eb  */
    /* renamed from: k */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.apps.feature.security.homeshield.adapter.p0.a r3, int r4) {
        /*
            r2 = this;
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r4 = r2.f39185d
            if (r4 == 0) goto L_0x0108
            com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r4 = r2.f39184c
            com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION
            if (r4 != r0) goto L_0x002a
            o8.l r4 = r3.I
            com.tplink.design.text.TPTextView r4 = r4.f49373l
            int r0 = com.tplink.apps.feature.security.homeshield.c.f.intrusion_prevention_card_title
            java.lang.CharSequence r0 = r2.h(r0)
            r4.setText(r0)
            o8.l r4 = r3.I
            android.widget.TextView r4 = r4.f49370i
            int r0 = com.tplink.apps.feature.security.homeshield.c.f.intrusion_prevention_no_record_in_recent_year
            r4.setText(r0)
            java.lang.String r4 = "assets://pag/antivirus/intrusion_prevention.pag"
        L_0x0026:
            r2.n(r4, r3)
            goto L_0x004b
        L_0x002a:
            com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION
            if (r4 != r0) goto L_0x004b
            o8.l r4 = r3.I
            com.tplink.design.text.TPTextView r4 = r4.f49373l
            int r0 = com.tplink.apps.feature.security.homeshield.c.f.iot_protection_card_title
            java.lang.CharSequence r0 = r2.h(r0)
            r4.setText(r0)
            o8.l r4 = r3.I
            android.widget.TextView r4 = r4.f49370i
            int r0 = com.tplink.apps.feature.security.homeshield.c.f.iot_protection_no_record_in_recent_year
            r4.setText(r0)
            java.lang.String r4 = "assets://pag/antivirus/iot_protection.pag"
            goto L_0x0026
        L_0x004b:
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r4 = r2.f39185d
            int r4 = r4.getTotal()
            r0 = 0
            r1 = 8
            if (r4 > 0) goto L_0x007d
            o8.l r4 = r3.I
            android.widget.TextView r4 = r4.f49370i
            r4.setVisibility(r0)
            o8.l r4 = r3.I
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.f49372k
            r4.setVisibility(r1)
            o8.l r4 = r3.I
            android.widget.TextView r4 = r4.f49365d
            r0 = 0
            java.lang.String r1 = r2.g(r0)
            r4.setText(r1)
            o8.l r4 = r3.I
            android.widget.TextView r4 = r4.f49368g
            goto L_0x00b6
        L_0x007d:
            o8.l r4 = r3.I
            android.widget.TextView r4 = r4.f49370i
            r4.setVisibility(r1)
            o8.l r4 = r3.I
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.f49372k
            r4.setVisibility(r0)
            o8.l r4 = r3.I
            android.widget.TextView r4 = r4.f49365d
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r0 = r2.f39185d
            int r0 = r0.getCountInRecent7days()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r2.g(r0)
            r4.setText(r0)
            o8.l r4 = r3.I
            android.widget.TextView r4 = r4.f49368g
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r0 = r2.f39185d
            int r0 = r0.getTotal()
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L_0x00b6:
            java.lang.String r0 = r2.g(r0)
            r4.setText(r0)
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r4 = r2.f39185d
            int r4 = r4.getCountInRecent7days()
            r0 = 1
            if (r4 != r0) goto L_0x00cf
            o8.l r4 = r3.I
            android.widget.TextView r4 = r4.f49366e
            int r1 = com.tplink.apps.design.c.k.common_unit_time
            goto L_0x00d7
        L_0x00cf:
            o8.l r4 = r3.I
            android.widget.TextView r4 = r4.f49366e
            int r1 = com.tplink.apps.design.c.k.common_unit_times
        L_0x00d7:
            r4.setText(r1)
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r4 = r2.f39185d
            int r4 = r4.getTotal()
            if (r4 != r0) goto L_0x00eb
            o8.l r4 = r3.I
            android.widget.TextView r4 = r4.f49369h
            int r0 = com.tplink.apps.design.c.k.common_unit_time
            goto L_0x00f3
        L_0x00eb:
            o8.l r4 = r3.I
            android.widget.TextView r4 = r4.f49369h
            int r0 = com.tplink.apps.design.c.k.common_unit_times
        L_0x00f3:
            r4.setText(r0)
            o8.l r4 = r3.I
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.f49372k
            com.tplink.design.util.accessibility.d r4 = com.tplink.design.util.accessibility.g.g(r4)
            com.tplink.apps.feature.security.homeshield.adapter.n0 r0 = new com.tplink.apps.feature.security.homeshield.adapter.n0
            r0.<init>(r2, r3)
            r4.r(r0)
        L_0x0108:
            o8.l r4 = r3.I
            com.tplink.design.text.TPTextView r4 = r4.f49373l
            android.text.method.MovementMethod r0 = android.text.method.LinkMovementMethod.getInstance()
            r4.setMovementMethod(r0)
            boolean r4 = r2.f39183b
            if (r4 == 0) goto L_0x013c
            android.content.Context r4 = r2.f39182a
            boolean r4 = com.tplink.design.util.accessibility.g.q(r4)
            if (r4 == 0) goto L_0x013c
            o8.l r4 = r3.I
            com.tplink.design.text.TPTextView r4 = r4.f49373l
            com.tplink.design.util.accessibility.d r4 = com.tplink.design.util.accessibility.g.g(r4)
            r4.g()
            o8.l r3 = r3.I
            com.tplink.design.text.TPTextView r3 = r3.f49373l
            com.tplink.apps.feature.security.homeshield.adapter.o0 r4 = new com.tplink.apps.feature.security.homeshield.adapter.o0
            r4.<init>(r2)
            r3.setOnClickListener(r4)
        L_0x013c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.adapter.p0.onBindViewHolder(com.tplink.apps.feature.security.homeshield.adapter.p0$a, int):void");
    }

    @NonNull
    /* renamed from: l */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(l.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void m(a.c cVar) {
        this.f39186e = cVar;
    }

    public void o(boolean z10) {
        this.f39183b = z10;
        notifyDataSetChanged();
    }

    public void p(AntivirusModelDetail antivirusModelDetail) {
        this.f39185d = antivirusModelDetail;
        notifyDataSetChanged();
    }
}
