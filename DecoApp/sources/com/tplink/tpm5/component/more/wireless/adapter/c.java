package com.tplink.tpm5.component.more.wireless.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.util.spannable.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import nk.b;

public class c extends RecyclerView.Adapter<e> {

    /* renamed from: m  reason: collision with root package name */
    public static final int f70912m = 1;

    /* renamed from: n  reason: collision with root package name */
    public static final int f70913n = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f70914a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f70915b;

    /* renamed from: c  reason: collision with root package name */
    private final List<Integer> f70916c;

    /* renamed from: d  reason: collision with root package name */
    private Integer f70917d;

    /* renamed from: e  reason: collision with root package name */
    private final Integer f70918e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f70919f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f70920g;

    /* renamed from: h  reason: collision with root package name */
    private final List<Integer> f70921h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private final List<Integer> f70922i;

    /* renamed from: j  reason: collision with root package name */
    private View.OnClickListener f70923j = null;

    /* renamed from: k  reason: collision with root package name */
    private a f70924k = null;

    /* renamed from: l  reason: collision with root package name */
    private sb.c f70925l;

    public interface a {
        void a(String str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c(android.content.Context r2, int r3, java.util.List<java.lang.Integer> r4, java.lang.Integer r5, java.lang.Integer r6, java.util.List<java.lang.Integer> r7, boolean r8, boolean r9) {
        /*
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f70921h = r0
            r0 = 0
            r1.f70923j = r0
            r1.f70924k = r0
            r1.f70915b = r2
            r1.f70914a = r3
            java.util.ArrayList r2 = new java.util.ArrayList
            if (r4 != 0) goto L_0x001b
            r2.<init>()
            goto L_0x001e
        L_0x001b:
            r2.<init>(r4)
        L_0x001e:
            r1.f70916c = r2
            if (r5 != 0) goto L_0x0030
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L_0x0030
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            r5 = r2
            java.lang.Integer r5 = (java.lang.Integer) r5
        L_0x0030:
            r1.f70917d = r5
            r1.f70918e = r6
            java.util.ArrayList r2 = new java.util.ArrayList
            if (r7 != 0) goto L_0x003c
            r2.<init>()
            goto L_0x003f
        L_0x003c:
            r2.<init>(r7)
        L_0x003f:
            r1.f70922i = r2
            r1.f70919f = r8
            r1.f70920g = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.adapter.c.<init>(android.content.Context, int, java.util.List, java.lang.Integer, java.lang.Integer, java.util.List, boolean, boolean):void");
    }

    @NonNull
    private String g(Integer num) {
        if (!this.f70922i.contains(num)) {
            return String.valueOf(num);
        }
        Locale locale = Locale.getDefault();
        Context context = this.f70915b;
        return String.format(locale, "%d %s", new Object[]{num, context.getString(R.string.common_str_with_parenthesis, new Object[]{context.getString(R.string.mp_ad_afc_title)})});
    }

    private SpannableString h(String str) {
        Context context = this.f70915b;
        String string = context.getString(R.string.common_str_with_parenthesis, new Object[]{context.getString(R.string.common_recommended)});
        String str2 = str + " %s";
        d H = d.H();
        int d10 = e7.c.d(this.f70915b, 14);
        Context context2 = this.f70915b;
        return H.s(str2, string, "sans-serif", d10, ContextCompat.getColor(context2, b.q(context2)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        if (this.f70925l == null) {
            this.f70925l = new sb.c();
        }
        if (!this.f70925l.b(sb.d.b("com/tplink/tpm5/component/more/wireless/adapter/ChannelWidthAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f70917d = (Integer) view.getTag();
            View.OnClickListener onClickListener = this.f70923j;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k(e eVar) {
        String str;
        if (eVar.T().getContent().getVisibility() == 0) {
            str = g.s(eVar.T().getTitle().getText().toString(), eVar.T().getContent().getText().toString());
        } else {
            str = eVar.T().getTitle().getText().toString();
        }
        return q7.s(this.f70915b, str);
    }

    private void q(@NonNull e eVar, Integer num) {
        TPTwoLineItemView T;
        int i10;
        if (this.f70920g || !this.f70919f) {
            eVar.T().getContent().setVisibility(8);
            return;
        }
        eVar.T().getContent().setSingleLine(false);
        if (num.intValue() == 80) {
            T = eVar.T();
            i10 = R.string.channel_width_onz_80_mhz_tip;
        } else if (num.intValue() == 160) {
            T = eVar.T();
            i10 = R.string.channel_width_onz_160_mhz_tip;
        } else if (num.intValue() == 240) {
            T = eVar.T();
            i10 = R.string.channel_width_onz_240_mhz_tip;
        } else {
            return;
        }
        T.setContentText(i10);
    }

    public int getItemCount() {
        List<Integer> list = this.f70916c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public Integer i() {
        return this.f70917d;
    }

    /* renamed from: l */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        a aVar;
        Integer num = this.f70916c.get(i10);
        eVar.T().setActionMode(1);
        eVar.T().getActionRadio().setClickable(false);
        eVar.T().K(i10 != this.f70916c.size() - 1);
        eVar.T().setTag(num);
        boolean equals = Objects.equals(num, this.f70917d);
        eVar.T().setActionChecked(equals);
        if (equals && (aVar = this.f70924k) != null) {
            aVar.a(String.valueOf(num));
        }
        if (this.f70914a != 1) {
            eVar.T().setTitleText(g(num));
        } else if (Objects.equals(num, Integer.MAX_VALUE)) {
            eVar.T().setTitleText(this.f70915b.getString(R.string.advanced_ipv6_address_type_auto));
        } else {
            String string = this.f70915b.getString(R.string.common_unit_mhz, new Object[]{num});
            q(eVar, num);
            if (!Objects.equals(num, this.f70918e) || this.f70920g) {
                eVar.T().setTitleText(string);
            } else {
                eVar.T().setTitleText((CharSequence) h(string));
            }
            boolean contains = this.f70921h.contains(num);
            eVar.T().setEnabled(!contains);
            eVar.T().getTitle().setEnabled(!contains);
            eVar.T().getActionRadio().setEnabled(!contains);
            eVar.T().setOnClickListener(new a(this));
            g.g(eVar.T()).r(new b(this, eVar));
        }
        eVar.T().getContent().setVisibility(8);
        eVar.T().setOnClickListener(new a(this));
        g.g(eVar.T()).r(new b(this, eVar));
    }

    @NonNull
    /* renamed from: m */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void n(List<Integer> list) {
        if (list != null) {
            this.f70921h.clear();
            this.f70921h.addAll(list);
        }
    }

    public void o(View.OnClickListener onClickListener) {
        this.f70923j = onClickListener;
    }

    public void p(a aVar) {
        this.f70924k = aVar;
    }

    public void r(List<Integer> list) {
        if (list != null && !list.isEmpty()) {
            this.f70916c.clear();
            this.f70916c.addAll(list);
            notifyDataSetChanged();
        }
    }
}
