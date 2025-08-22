package com.tplink.tpm5.component.more.sms.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.paging.i;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2NumBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import sb.d;

public class k extends i<SmsV2NumBean, e> {

    /* renamed from: i  reason: collision with root package name */
    private static final j.f<SmsV2NumBean> f64973i = new b((a) null);

    /* renamed from: c  reason: collision with root package name */
    private final Context f64974c;

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f64975d;

    /* renamed from: e  reason: collision with root package name */
    private final int f64976e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f64977f = false;

    /* renamed from: g  reason: collision with root package name */
    private c f64978g;

    /* renamed from: h  reason: collision with root package name */
    private sb.c f64979h;

    class a extends RecyclerView.i {
        a() {
        }

        public void onItemRangeInserted(int i10, int i11) {
            super.onItemRangeInserted(i10, i11);
            if (i10 > 0) {
                k.this.notifyItemChanged(i10 - 1);
            }
        }
    }

    private static class b extends j.f<SmsV2NumBean> {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: d */
        public boolean a(SmsV2NumBean smsV2NumBean, @NonNull SmsV2NumBean smsV2NumBean2) {
            return smsV2NumBean.getMsgInfo().getId() == smsV2NumBean2.getMsgInfo().getId() && Objects.equals(smsV2NumBean.getMsgInfo().isSending(), smsV2NumBean2.getMsgInfo().isSending());
        }

        /* renamed from: e */
        public boolean b(SmsV2NumBean smsV2NumBean, SmsV2NumBean smsV2NumBean2) {
            return Objects.equals(smsV2NumBean.getPhoneNum(), smsV2NumBean2.getPhoneNum());
        }
    }

    @FunctionalInterface
    public interface c {
        void a(View view, String str);
    }

    public k(Context context) {
        super(f64973i);
        this.f64974c = context;
        this.f64975d = new ArrayList();
        this.f64976e = View.generateViewId();
        registerAdapterDataObserver(new a());
    }

    private void m(e eVar) {
        if (eVar.T().findViewById(this.f64976e) == null) {
            ImageView imageView = new ImageView(this.f64974c);
            imageView.setImageResource(R.mipmap.ic_circle_small_error);
            imageView.setId(this.f64976e);
            ConstraintLayout.b bVar = new ConstraintLayout.b(this.f64974c.getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_8), this.f64974c.getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_8));
            bVar.f7597i = R.id.title;
            bVar.f7603l = R.id.title;
            bVar.f7621u = R.id.title;
            bVar.rightMargin = this.f64974c.getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_4);
            eVar.T().addView(imageView, bVar);
        }
    }

    private void n(boolean z10, e eVar) {
        ImageView imageView = (ImageView) eVar.T().findViewById(this.f64976e);
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q(e eVar) {
        ImageView imageView = (ImageView) eVar.T().findViewById(this.f64976e);
        String s10 = g.s(eVar.T().getTitle().getText().toString(), eVar.T().getTag().getText().toString(), eVar.T().getContent().getText().toString());
        if (imageView == null || imageView.getVisibility() != 0) {
            return s10;
        }
        return g.s(this.f64974c.getString(R.string.sms_new_message), s10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(e eVar, SmsV2NumBean smsV2NumBean, View view) {
        if (this.f64979h == null) {
            this.f64979h = new sb.c();
        }
        if (!this.f64979h.b(d.b("com/tplink/tpm5/component/more/sms/adapter/SmsV2ListPagingAdapter", "lambda$setClick$1", new Object[]{view}))) {
            if (this.f64977f) {
                eVar.T().getActionCheckbox().toggle();
                if (eVar.T().I()) {
                    this.f64975d.add(smsV2NumBean.getPhoneNum());
                } else {
                    w(smsV2NumBean.getPhoneNum());
                }
            }
            if (this.f64978g != null) {
                if (smsV2NumBean.isHasUnreadMsg()) {
                    n(false, eVar);
                }
                this.f64978g.a(view, smsV2NumBean.getPhoneNum());
            }
        }
    }

    private void w(String str) {
        Iterator<String> it2 = this.f64975d.iterator();
        while (it2.hasNext()) {
            if (it2.next().equals(str)) {
                it2.remove();
            }
        }
    }

    private void y(e eVar, SmsV2NumBean smsV2NumBean) {
        eVar.f13134a.setOnClickListener(new i(this, eVar, smsV2NumBean));
    }

    public void A() {
        this.f64975d.clear();
        notifyDataSetChanged();
    }

    public List<String> o() {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            SmsV2NumBean smsV2NumBean = (SmsV2NumBean) it2.next();
            if (smsV2NumBean.isHasUnreadMsg()) {
                arrayList.add(smsV2NumBean.getPhoneNum());
            }
        }
        return arrayList;
    }

    public List<String> p() {
        return this.f64975d;
    }

    public void s() {
        if (e() != null) {
            Iterator it2 = e().iterator();
            while (it2.hasNext()) {
                ((SmsV2NumBean) it2.next()).setHasUnreadMsg(false);
            }
        }
        notifyDataSetChanged();
    }

    /* renamed from: t */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        TPTwoLineItemView tPTwoLineItemView;
        int i11;
        SmsV2NumBean smsV2NumBean = (SmsV2NumBean) f(i10);
        if (smsV2NumBean != null) {
            TPTwoLineItemView T = eVar.T();
            boolean z10 = true;
            if (i10 == getItemCount() - 1) {
                z10 = false;
            }
            T.K(z10);
            eVar.T().getActionCheckbox().setClickable(false);
            eVar.T().setActionMode(2);
            eVar.T().getContent().setMaxLines(2);
            eVar.T().getContent().setEllipsize(TextUtils.TruncateAt.END);
            eVar.T().getStartIcon().setVisibility(8);
            m(eVar);
            if (smsV2NumBean.getMsgInfo().isSending() == null) {
                eVar.T().setTagText(jk.a.n0(this.f64974c, smsV2NumBean.getMsgInfo().getTime()));
                eVar.T().setContentText(smsV2NumBean.getMsgInfo().getContent());
            } else {
                if (Boolean.TRUE.equals(smsV2NumBean.getMsgInfo().isSending())) {
                    eVar.T().setTagText((String) null);
                    tPTwoLineItemView = eVar.T();
                    i11 = R.string.sms_sending_message;
                } else {
                    eVar.T().setTagText(jk.a.n0(this.f64974c, smsV2NumBean.getMsgInfo().getTime()));
                    tPTwoLineItemView = eVar.T();
                    i11 = R.string.sms_sending_message_failed;
                }
                tPTwoLineItemView.setContentText(i11);
            }
            eVar.T().setTitleText(smsV2NumBean.getPhoneNum());
            if (this.f64977f) {
                eVar.T().getActionCheckbox().setVisibility(0);
            } else {
                eVar.T().getActionCheckbox().setVisibility(8);
            }
            n(smsV2NumBean.isHasUnreadMsg(), eVar);
            eVar.T().setActionChecked(this.f64975d.contains(smsV2NumBean.getPhoneNum()));
            eVar.f13134a.setTag(smsV2NumBean);
            y(eVar, smsV2NumBean);
            g.g(eVar.T()).r(new j(this, eVar));
        }
    }

    @NonNull
    /* renamed from: u */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void v(boolean z10) {
        this.f64977f = z10;
        if (!z10) {
            this.f64975d.clear();
        }
        notifyDataSetChanged();
    }

    public void x() {
        if (e() != null) {
            if (!e().isEmpty()) {
                this.f64975d.clear();
            }
            Iterator it2 = e().iterator();
            while (it2.hasNext()) {
                this.f64975d.add(((SmsV2NumBean) it2.next()).getPhoneNum());
            }
            notifyDataSetChanged();
        }
    }

    public void z(c cVar) {
        this.f64978g = cVar;
    }
}
