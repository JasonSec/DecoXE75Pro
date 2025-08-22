package com.tplink.tpm5.component.more.sms.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.paging.i;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.d1;
import sb.d;

public class e extends i<SmsBean, com.tplink.design.list.e> {

    /* renamed from: j  reason: collision with root package name */
    private static final j.f<SmsBean> f64946j = new b((a) null);

    /* renamed from: c  reason: collision with root package name */
    private final Context f64947c;

    /* renamed from: d  reason: collision with root package name */
    private final List<Integer> f64948d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final String f64949e;

    /* renamed from: f  reason: collision with root package name */
    private final int f64950f = View.generateViewId();

    /* renamed from: g  reason: collision with root package name */
    private boolean f64951g;

    /* renamed from: h  reason: collision with root package name */
    private c f64952h;

    /* renamed from: i  reason: collision with root package name */
    private sb.c f64953i;

    class a extends RecyclerView.i {
        a() {
        }

        public void onItemRangeInserted(int i10, int i11) {
            super.onItemRangeInserted(i10, i11);
            if (i10 > 0) {
                e.this.notifyItemChanged(i10 - 1);
            }
        }
    }

    private static class b extends j.f<SmsBean> {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: d */
        public boolean a(SmsBean smsBean, @NonNull SmsBean smsBean2) {
            return smsBean.equals(smsBean2);
        }

        /* renamed from: e */
        public boolean b(SmsBean smsBean, SmsBean smsBean2) {
            return smsBean.getId() == smsBean2.getId();
        }
    }

    public interface c {
        void a(View view, int i10);

        void onClick(View view);
    }

    public e(Context context, String str) {
        super(f64946j);
        this.f64947c = context;
        this.f64949e = str;
        registerAdapterDataObserver(new a());
    }

    private void o(com.tplink.design.list.e eVar) {
        if (eVar.T().findViewById(this.f64950f) == null) {
            ImageView imageView = new ImageView(this.f64947c);
            imageView.setImageResource(R.mipmap.ic_circle_small_error);
            imageView.setId(this.f64950f);
            ConstraintLayout.b bVar = new ConstraintLayout.b(this.f64947c.getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_8), this.f64947c.getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_8));
            bVar.f7597i = R.id.title;
            bVar.f7603l = R.id.title;
            bVar.f7621u = R.id.title;
            bVar.rightMargin = this.f64947c.getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_4);
            eVar.T().addView(imageView, bVar);
        }
    }

    private void p(boolean z10, com.tplink.design.list.e eVar) {
        ImageView imageView = (ImageView) eVar.T().findViewById(this.f64950f);
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(com.tplink.design.list.e eVar, SmsBean smsBean, View view) {
        if (this.f64953i == null) {
            this.f64953i = new sb.c();
        }
        if (!this.f64953i.b(d.b("com/tplink/tpm5/component/more/sms/adapter/SmsPagingAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            if (this.f64951g) {
                eVar.T().getActionCheckbox().toggle();
                if (eVar.T().I()) {
                    this.f64948d.add(Integer.valueOf(smsBean.getId()));
                } else {
                    y(Integer.valueOf(smsBean.getId()));
                }
            }
            if (this.f64952h != null) {
                if (smsBean.getUnread()) {
                    p(false, eVar);
                }
                this.f64952h.onClick(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean s(SmsBean smsBean, View view) {
        c cVar;
        if (this.f64951g || (cVar = this.f64952h) == null) {
            return false;
        }
        cVar.a(view, smsBean.getId());
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String t(com.tplink.design.list.e eVar) {
        ImageView imageView = (ImageView) eVar.T().findViewById(this.f64950f);
        String s10 = g.s(eVar.T().getTitle().getText().toString(), eVar.T().getTag().getText().toString(), eVar.T().getContent().getText().toString());
        if (imageView == null || imageView.getVisibility() != 0) {
            return s10;
        }
        return g.s(this.f64947c.getString(R.string.sms_new_message), s10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 u(com.tplink.design.list.e eVar, SmsBean smsBean) {
        c cVar;
        if (this.f64951g || (cVar = this.f64952h) == null) {
            return null;
        }
        cVar.a(eVar.T(), smsBean.getId());
        return null;
    }

    private void y(Integer num) {
        Iterator<Integer> it2 = this.f64948d.iterator();
        while (it2.hasNext()) {
            if (it2.next().equals(num)) {
                it2.remove();
            }
        }
    }

    public void A(c cVar) {
        this.f64952h = cVar;
    }

    public void B() {
        this.f64948d.clear();
        notifyDataSetChanged();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public List<Integer> q() {
        return this.f64948d;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x00ac, code lost:
        if (com.tplink.tpm5.component.more.sms.repository.bo.BoxType.OUT_BOX.equals(r7.f64949e) != false) goto L_0x008e;
     */
    /* renamed from: v */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.design.list.e r8, int r9) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f(r9)
            com.tplink.tpm5.component.more.sms.repository.bo.SmsBean r0 = (com.tplink.tpm5.component.more.sms.repository.bo.SmsBean) r0
            if (r0 == 0) goto L_0x0105
            com.tplink.design.list.TPTwoLineItemView r1 = r8.T()
            int r2 = r7.getItemCount()
            r3 = 1
            int r2 = r2 - r3
            r4 = 0
            if (r9 == r2) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            r3 = r4
        L_0x0017:
            r1.K(r3)
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            com.tplink.design.checkbox.TPCheckbox r9 = r9.getActionCheckbox()
            r9.setClickable(r4)
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            r1 = 2
            r9.setActionMode(r1)
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            android.widget.ImageView r9 = r9.getStartIcon()
            r1 = 8
            r9.setVisibility(r1)
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            java.lang.String r2 = r0.getContent()
            r9.setContentText((java.lang.String) r2)
            r7.o(r8)
            java.lang.String r9 = "inbox"
            java.lang.String r2 = r7.f64949e
            boolean r9 = r9.equals(r2)
            if (r9 == 0) goto L_0x005f
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            android.widget.TextView r9 = r9.getTitle()
            java.lang.String r2 = r0.getFrom()
            goto L_0x006b
        L_0x005f:
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            android.widget.TextView r9 = r9.getTitle()
            java.lang.String r2 = r0.getTo()
        L_0x006b:
            r9.setText(r2)
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            android.content.Context r2 = r7.f64947c
            long r5 = r0.getTime()
            java.lang.String r2 = jk.a.n0(r2, r5)
            r9.setTagText((java.lang.String) r2)
            boolean r9 = r7.f64951g
            if (r9 == 0) goto L_0x0092
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            com.tplink.design.checkbox.TPCheckbox r9 = r9.getActionCheckbox()
            r9.setVisibility(r4)
        L_0x008e:
            r7.p(r4, r8)
            goto L_0x00af
        L_0x0092:
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            com.tplink.design.checkbox.TPCheckbox r9 = r9.getActionCheckbox()
            r9.setVisibility(r1)
            boolean r9 = r0.getUnread()
            r7.p(r9, r8)
            java.lang.String r9 = "outbox"
            java.lang.String r1 = r7.f64949e
            boolean r9 = r9.equals(r1)
            if (r9 == 0) goto L_0x00af
            goto L_0x008e
        L_0x00af:
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            java.util.List<java.lang.Integer> r1 = r7.f64948d
            int r2 = r0.getId()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r1 = r1.contains(r2)
            r9.setActionChecked(r1)
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            r9.setTag(r0)
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            com.tplink.tpm5.component.more.sms.adapter.a r1 = new com.tplink.tpm5.component.more.sms.adapter.a
            r1.<init>(r7, r8, r0)
            r9.setOnClickListener(r1)
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            com.tplink.tpm5.component.more.sms.adapter.b r1 = new com.tplink.tpm5.component.more.sms.adapter.b
            r1.<init>(r7, r0)
            r9.setOnLongClickListener(r1)
            com.tplink.design.list.TPTwoLineItemView r9 = r8.T()
            com.tplink.design.util.accessibility.d r9 = com.tplink.design.util.accessibility.g.g(r9)
            com.tplink.tpm5.component.more.sms.adapter.c r1 = new com.tplink.tpm5.component.more.sms.adapter.c
            r1.<init>(r7, r8)
            com.tplink.design.util.accessibility.d r9 = r9.r(r1)
            android.content.Context r1 = r7.f64947c
            r2 = 2131953237(0x7f130655, float:1.954294E38)
            java.lang.String r1 = r1.getString(r2)
            com.tplink.tpm5.component.more.sms.adapter.d r3 = new com.tplink.tpm5.component.more.sms.adapter.d
            r3.<init>(r7, r8, r0)
            r9.q(r2, r1, r3)
        L_0x0105:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.sms.adapter.e.onBindViewHolder(com.tplink.design.list.e, int):void");
    }

    @NonNull
    /* renamed from: w */
    public com.tplink.design.list.e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.e.S(viewGroup);
    }

    public void x(boolean z10) {
        this.f64951g = z10;
        if (!z10) {
            this.f64948d.clear();
        }
        notifyDataSetChanged();
    }

    public void z() {
        if (e() != null) {
            if (!e().isEmpty()) {
                this.f64948d.clear();
            }
            Iterator it2 = e().iterator();
            while (it2.hasNext()) {
                this.f64948d.add(Integer.valueOf(((SmsBean) it2.next()).getId()));
            }
            notifyDataSetChanged();
        }
    }
}
