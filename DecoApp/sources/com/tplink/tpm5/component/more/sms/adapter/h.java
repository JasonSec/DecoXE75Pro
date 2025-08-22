package com.tplink.tpm5.component.more.sms.adapter;

import android.content.Context;
import android.text.format.DateUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.i;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2Bean;
import gk.gh;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class h extends i<SmsV2Bean, d> {

    /* renamed from: h  reason: collision with root package name */
    private static final j.f<SmsV2Bean> f64960h = new b((a) null);

    /* renamed from: i  reason: collision with root package name */
    private static final String f64961i = "inbox";

    /* renamed from: c  reason: collision with root package name */
    private final Context f64962c;

    /* renamed from: d  reason: collision with root package name */
    private final List<Integer> f64963d;

    /* renamed from: e  reason: collision with root package name */
    private c f64964e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f64965f = false;

    /* renamed from: g  reason: collision with root package name */
    private sb.c f64966g;

    class a extends RecyclerView.i {
        a() {
        }

        public void onItemRangeInserted(int i10, int i11) {
            super.onItemRangeInserted(i10, i11);
            if (i10 > 0) {
                h.this.notifyItemChanged(i10 - 1);
            }
        }
    }

    private static class b extends j.f<SmsV2Bean> {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: d */
        public boolean a(@NonNull SmsV2Bean smsV2Bean, @NonNull SmsV2Bean smsV2Bean2) {
            return Objects.equals(smsV2Bean.isSending(), smsV2Bean2.isSending());
        }

        /* renamed from: e */
        public boolean b(@NonNull SmsV2Bean smsV2Bean, @NonNull SmsV2Bean smsV2Bean2) {
            return smsV2Bean.getId() == smsV2Bean2.getId();
        }
    }

    public interface c {
        void a();

        void b(int i10);

        void c();

        void d(SmsV2Bean smsV2Bean);

        void e();
    }

    public static class d extends RecyclerView.a0 {
        public gh I;

        public d(@NonNull gh ghVar) {
            super(ghVar.getRoot());
            this.I = ghVar;
        }
    }

    public h(Context context) {
        super(f64960h);
        this.f64962c = context;
        this.f64963d = new ArrayList();
        registerAdapterDataObserver(new a());
    }

    private void A(d dVar, SmsV2Bean smsV2Bean) {
        dVar.f13134a.setOnClickListener(new g(this, smsV2Bean, dVar));
    }

    private void B(d dVar, SmsV2Bean smsV2Bean) {
        dVar.I.f82170n.setOnClickListener(new f(this, smsV2Bean));
    }

    private boolean m(int i10) {
        int i11 = i10 + 1;
        if (i11 >= getItemCount()) {
            return true;
        }
        SmsV2Bean smsV2Bean = (SmsV2Bean) f(i10);
        Objects.requireNonNull(smsV2Bean);
        Date date = new Date(smsV2Bean.getTime() * 1000);
        SmsV2Bean smsV2Bean2 = (SmsV2Bean) f(i11);
        Objects.requireNonNull(smsV2Bean2);
        return !pd.a.w(date, new Date(smsV2Bean2.getTime() * 1000));
    }

    private String n(long j10) {
        long j11 = j10 * 1000;
        Date date = new Date(j11);
        return pd.a.z(date) ? this.f64962c.getString(R.string.common_today) : pd.a.B(date) ? this.f64962c.getString(R.string.common_yesterday) : jk.a.e(this.f64962c, j11);
    }

    private String p(long j10) {
        return DateUtils.formatDateTime(this.f64962c, j10 * 1000, 1);
    }

    private void q(gh ghVar, SmsV2Bean smsV2Bean) {
        ghVar.f82168l.setVisibility(8);
        ghVar.f82165i.setVisibility(8);
        int i10 = 0;
        ghVar.f82163g.setVisibility(0);
        TPCheckbox tPCheckbox = ghVar.f82160d;
        if (!this.f64965f) {
            i10 = 8;
        }
        tPCheckbox.setVisibility(i10);
        ghVar.f82161e.setText(com.tplink.tpm5.util.spannable.d.H().G(this.f64962c, smsV2Bean.getContent(), nk.b.s(this.f64962c), nk.b.v(this.f64962c)));
        ghVar.f82161e.setTextIsSelectable(!this.f64965f);
        ghVar.f82161e.setMovementMethod(this.f64965f ? null : LinkMovementMethod.getInstance());
        ghVar.f82164h.setText(p(smsV2Bean.getTime()));
        ghVar.f82160d.setChecked(this.f64963d.contains(Integer.valueOf(smsV2Bean.getId())));
        ghVar.f82170n.setVisibility(8);
    }

    private void r(gh ghVar, SmsV2Bean smsV2Bean) {
        int i10;
        TextView textView;
        ghVar.f82163g.setVisibility(8);
        ghVar.f82160d.setVisibility(8);
        ghVar.f82168l.setVisibility(0);
        ghVar.f82165i.setVisibility(this.f64965f ? 0 : 8);
        ghVar.f82166j.setText(com.tplink.tpm5.util.spannable.d.H().G(this.f64962c, smsV2Bean.getContent(), nk.b.s(this.f64962c), nk.b.v(this.f64962c)));
        ghVar.f82166j.setTextIsSelectable(!this.f64965f);
        ghVar.f82166j.setMovementMethod(this.f64965f ? null : LinkMovementMethod.getInstance());
        if (smsV2Bean.isSending() == null || Boolean.FALSE.equals(smsV2Bean.isSending())) {
            ghVar.f82169m.setText(p(smsV2Bean.getTime()));
            if (Boolean.FALSE.equals(smsV2Bean.isSending())) {
                ghVar.f82170n.setVisibility(0);
                textView = ghVar.f82169m;
                i10 = R.string.sms_sending_message_failed;
            } else {
                ghVar.f82170n.setVisibility(8);
                ghVar.f82165i.setChecked(this.f64963d.contains(Integer.valueOf(smsV2Bean.getId())));
            }
        } else {
            ghVar.f82170n.setVisibility(8);
            textView = ghVar.f82169m;
            i10 = R.string.sms_sending_message;
        }
        textView.setText(i10);
        ghVar.f82165i.setChecked(this.f64963d.contains(Integer.valueOf(smsV2Bean.getId())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(SmsV2Bean smsV2Bean, d dVar, View view) {
        if (this.f64966g == null) {
            this.f64966g = new sb.c();
        }
        if (!this.f64966g.b(sb.d.b("com/tplink/tpm5/component/more/sms/adapter/SmsV2DetailPagingAdapter", "lambda$setItemViewClick$0", new Object[]{view}))) {
            if (this.f64965f) {
                if (this.f64963d.contains(Integer.valueOf(smsV2Bean.getId()))) {
                    x(smsV2Bean.getId());
                    dVar.I.f82160d.setChecked(false);
                    dVar.I.f82165i.setChecked(false);
                } else {
                    this.f64963d.add(Integer.valueOf(smsV2Bean.getId()));
                    dVar.I.f82160d.setChecked(true);
                    dVar.I.f82165i.setChecked(true);
                }
            }
            c cVar = this.f64964e;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(SmsV2Bean smsV2Bean, View view) {
        c cVar;
        if (this.f64966g == null) {
            this.f64966g = new sb.c();
        }
        if (!this.f64966g.b(sb.d.b("com/tplink/tpm5/component/more/sms/adapter/SmsV2DetailPagingAdapter", "lambda$setSendErrorClick$1", new Object[]{view})) && (cVar = this.f64964e) != null) {
            cVar.d(smsV2Bean);
        }
    }

    private void x(int i10) {
        Iterator<Integer> it2 = this.f64963d.iterator();
        while (it2.hasNext()) {
            if (it2.next().intValue() == i10) {
                it2.remove();
            }
        }
    }

    private void z(d dVar, SmsV2Bean smsV2Bean) {
        A(dVar, smsV2Bean);
        B(dVar, smsV2Bean);
        dVar.I.f82160d.setClickable(false);
        dVar.I.f82165i.setClickable(false);
    }

    public void C(c cVar) {
        this.f64964e = cVar;
    }

    public void D() {
        this.f64963d.clear();
        notifyDataSetChanged();
    }

    public void h(@Nullable androidx.paging.h<SmsV2Bean> hVar, @Nullable androidx.paging.h<SmsV2Bean> hVar2) {
        super.h(hVar, hVar2);
        if (hVar == null || hVar.isEmpty()) {
            c cVar = this.f64964e;
            if (cVar != null) {
                cVar.e();
            }
        } else if (hVar2 != null && !hVar2.isEmpty() && !Objects.equals(Integer.valueOf(hVar2.get(0).getId()), Integer.valueOf(hVar.get(0).getId()))) {
            this.f64964e.c();
        }
    }

    public List<Integer> o() {
        SmsV2Bean smsV2Bean;
        if (getItemCount() == 1 && (smsV2Bean = (SmsV2Bean) f(0)) != null) {
            this.f64963d.clear();
            this.f64963d.add(Integer.valueOf(smsV2Bean.getId()));
        }
        return this.f64963d;
    }

    /* renamed from: u */
    public void onBindViewHolder(@NonNull d dVar, int i10) {
        c cVar;
        gh a10 = gh.a(dVar.f13134a);
        SmsV2Bean smsV2Bean = (SmsV2Bean) f(i10);
        if (smsV2Bean != null) {
            if (i10 == getItemCount() - 1 || m(i10)) {
                a10.f82159c.setVisibility(0);
                a10.f82159c.setText(n(smsV2Bean.getTime()));
            } else {
                a10.f82159c.setVisibility(8);
            }
            if (smsV2Bean.getBox().equals("inbox")) {
                q(a10, smsV2Bean);
            } else {
                r(a10, smsV2Bean);
            }
            z(dVar, smsV2Bean);
        }
        if (i10 == getItemCount() - 1 && (cVar = this.f64964e) != null) {
            cVar.b(getItemCount());
        }
    }

    @NonNull
    /* renamed from: v */
    public d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new d(gh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void w(boolean z10) {
        this.f64965f = z10;
        if (!z10) {
            this.f64963d.clear();
        }
        notifyDataSetChanged();
    }

    public void y() {
        if (e() != null) {
            if (!e().isEmpty()) {
                this.f64963d.clear();
            }
            Iterator it2 = e().iterator();
            while (it2.hasNext()) {
                this.f64963d.add(Integer.valueOf(((SmsV2Bean) it2.next()).getId()));
            }
            notifyDataSetChanged();
        }
    }
}
