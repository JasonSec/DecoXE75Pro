package com.tplink.tpm5.component.more.location.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.cpe.repository.bo.InternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkType;
import gk.og;
import gk.yh;
import java.util.ArrayList;
import java.util.List;

public class d extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f63712a;

    /* renamed from: b  reason: collision with root package name */
    private b f63713b;

    /* renamed from: c  reason: collision with root package name */
    private final List<InternetInfoBean> f63714c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private sb.c f63715d;

    private interface a {

        /* renamed from: a  reason: collision with root package name */
        public static final int f63716a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f63717b = 1;
    }

    public interface b {
        void onClick(View view);

        void onLongClick(View view);
    }

    static class c extends RecyclerView.a0 {
        og I;

        public c(@NonNull View view) {
            super(view);
            this.I = og.a(view);
        }
    }

    /* renamed from: com.tplink.tpm5.component.more.location.adapter.d$d  reason: collision with other inner class name */
    static class C0481d extends RecyclerView.a0 {
        yh I;

        public C0481d(@NonNull yh yhVar) {
            super(yhVar.getRoot());
            this.I = yhVar;
        }
    }

    public d(Context context) {
        this.f63712a = context;
    }

    @NonNull
    private String g(int i10, Integer num) {
        if (num == null) {
            return this.f63712a.getString(R.string.common_no_info);
        }
        return this.f63712a.getString(i10, new Object[]{num});
    }

    @NonNull
    private String h(String str) {
        Context context;
        int i10;
        if (NetworkType.GSM.equals(str)) {
            context = this.f63712a;
            i10 = R.string.internet_network_type_gsm;
        } else if (NetworkType.WCDMA.equals(str)) {
            context = this.f63712a;
            i10 = R.string.internet_network_type_wcdma;
        } else if ("lte".equals(str)) {
            context = this.f63712a;
            i10 = R.string.internet_network_type_lte;
        } else if (NetworkType.LTE_PLUS.equals(str)) {
            context = this.f63712a;
            i10 = R.string.internet_network_type_lte_plus;
        } else if ("nr".equals(str)) {
            context = this.f63712a;
            i10 = R.string.internet_network_type_nr;
        } else {
            context = this.f63712a;
            i10 = R.string.wireless_encryption_none;
        }
        return context.getString(i10);
    }

    private int i(int i10) {
        return i10 != -1 ? i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? R.drawable.svg_network_signal_strong : R.drawable.svg_network_signal_medium_strong : R.drawable.svg_network_signal_medium : R.drawable.svg_network_signal_weak_medium : R.drawable.svg_network_signal_weak : R.drawable.svg_network_signal_error;
    }

    private void j(c cVar, int i10) {
        CharSequence charSequence;
        TextView textView;
        TextView textView2;
        String string;
        InternetInfoBean internetInfoBean = this.f63714c.get(i10);
        if (!(internetInfoBean == null || this.f63712a == null)) {
            if (internetInfoBean.getTestTime() != null) {
                cVar.I.f84201d.setText(jk.a.h(this.f63712a, internetInfoBean.getTestTime().longValue()));
            }
            if (internetInfoBean.getLocation() != null) {
                textView = cVar.I.f84202e;
                charSequence = internetInfoBean.getLocation();
            } else {
                textView = cVar.I.f84202e;
                charSequence = this.f63712a.getText(R.string.common_no_info);
            }
            textView.setText(charSequence);
            cVar.I.f84203f.setText(h(internetInfoBean.getNetworkType()));
            cVar.I.f84209l.setText(g(R.string.common_unit_dbm, internetInfoBean.getRsrp()));
            if (internetInfoBean.getOperator() != null) {
                textView2 = cVar.I.f84200c;
                string = internetInfoBean.getOperator().getAlphaShort();
            } else if (internetInfoBean.getCpeProfile() != null) {
                textView2 = cVar.I.f84200c;
                string = internetInfoBean.getCpeProfile().getName();
            } else {
                textView2 = cVar.I.f84200c;
                string = this.f63712a.getString(R.string.common_no_info);
            }
            textView2.setText(string);
            if (internetInfoBean.getSignalStrength() != null) {
                cVar.I.f84207j.setImageResource(i((internetInfoBean.getSignalStrength().intValue() - 1) / 20));
            }
        }
        cVar.I.getRoot().setTag(internetInfoBean);
        cVar.I.getRoot().setOnClickListener(new b(this));
        cVar.I.getRoot().setOnLongClickListener(new c(this));
    }

    private void k(C0481d dVar, int i10) {
        InternetInfoBean internetInfoBean = this.f63714c.get(i10);
        if (internetInfoBean != null && this.f63712a != null) {
            dVar.I.f86715b.setText(this.f63712a.getString(R.string.advanced_data_setting_usage_alert_phone_number) + kl.a.f87086c + internetInfoBean.getTitleNumber());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        b bVar;
        if (this.f63715d == null) {
            this.f63715d = new sb.c();
        }
        if (!this.f63715d.b(sb.d.b("com/tplink/tpm5/component/more/location/adapter/PlaceResultAdapter", "lambda$handleLocationViewHolder$0", new Object[]{view})) && (bVar = this.f63713b) != null) {
            bVar.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean m(View view) {
        b bVar = this.f63713b;
        if (bVar == null) {
            return true;
        }
        bVar.onLongClick(view);
        return true;
    }

    public int getItemCount() {
        return this.f63714c.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        return (this.f63714c.isEmpty() || this.f63714c.get(i10).getTitleNumber() == null) ? 1 : 0;
    }

    public void n(b bVar) {
        this.f63713b = bVar;
    }

    public void o(List<InternetInfoBean> list) {
        if (list != null) {
            this.f63714c.clear();
            this.f63714c.addAll(list);
            notifyDataSetChanged();
        }
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 0) {
            k((C0481d) a0Var, i10);
        } else if (itemViewType == 1) {
            j((c) a0Var, i10);
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 1 ? new c(og.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot()) : new C0481d(yh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }
}
