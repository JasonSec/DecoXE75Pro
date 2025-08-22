package com.tplink.tpm5.component.more.voip.callforwarding.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.RuleBean;
import gk.of;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;

public class e extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f68591a;

    /* renamed from: b  reason: collision with root package name */
    private List<RuleBean> f68592b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f68593c;

    /* renamed from: d  reason: collision with root package name */
    private a f68594d;

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f68595e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnClickListener f68596f;

    /* renamed from: g  reason: collision with root package name */
    private c f68597g;

    public interface a extends View.OnClickListener, View.OnLongClickListener, com.tplink.design.extentions.b {
    }

    static class b extends RecyclerView.a0 {
        of I;

        b(of ofVar) {
            super(ofVar.getRoot());
            this.I = ofVar;
        }
    }

    public e(Context context, List<RuleBean> list, boolean z10) {
        this.f68591a = context;
        this.f68592b = list;
        this.f68593c = z10;
    }

    private String i(String str) {
        Context context;
        int i10;
        Context context2;
        int i11;
        if (RuleBean.ForwardingType.TO_THE_NUMBER.equals(str)) {
            context = this.f68591a;
            i10 = R.string.call_forwarding_call_to_numbers;
        } else if (RuleBean.ForwardingType.TO_THE_DEVICE.equals(str)) {
            if (this.f68593c) {
                context2 = this.f68591a;
                i11 = R.string.call_forwarding_call_to_phone_and_detect;
            } else {
                context2 = this.f68591a;
                i11 = R.string.call_forwarding_call_to_phone;
            }
            return context2.getString(i11);
        } else if (RuleBean.ForwardingType.FROM_THE_PERSON_NUMBER.equals(str)) {
            context = this.f68591a;
            i10 = R.string.call_forwarding_call_from_book_number;
        } else {
            context = this.f68591a;
            i10 = R.string.call_forwarding_all_incoming_calls;
        }
        return context.getString(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(CompoundButton compoundButton, boolean z10, boolean z11) {
        a aVar = this.f68594d;
        if (aVar != null) {
            aVar.j(compoundButton, z10, z11);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(b bVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f68597g == null) {
            this.f68597g = new c();
        }
        if (!this.f68597g.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/adapter/CallForwardingAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f68595e) != null) {
            onClickListener.onClick(bVar.f13134a);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 l(b bVar) {
        View.OnClickListener onClickListener = this.f68596f;
        if (onClickListener == null) {
            return null;
        }
        onClickListener.onClick(bVar.f13134a);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean m(View view) {
        a aVar = this.f68594d;
        if (aVar == null) {
            return true;
        }
        aVar.onLongClick(view);
        return true;
    }

    public int getItemCount() {
        List<RuleBean> list = this.f68592b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        RuleBean ruleBean = this.f68592b.get(i10);
        bVar.I.f84196b.getTitle().setText(i(ruleBean.getType()));
        bVar.I.f84196b.setContentText(this.f68591a.getString(R.string.call_forwarding_forward_to, new Object[]{ruleBean.getForwardToNumber()}));
        bVar.I.f84197c.getActionSwitch().setChecked(ruleBean.isEnable());
        bVar.f13134a.setTag(ruleBean);
        bVar.I.f84197c.getActionSwitch().setTag(ruleBean);
        bVar.I.f84197c.getActionSwitch().setOnUserCheckedChangeListener(new a(this));
        if (g.q(this.f68591a)) {
            bVar.I.f84196b.setOnClickListener(new b(this, bVar));
            g.g(bVar.I.f84196b).q(R.string.common_delete, this.f68591a.getString(R.string.common_delete), new c(this, bVar));
            return;
        }
        bVar.f13134a.setOnClickListener(this.f68594d);
        bVar.f13134a.setOnLongClickListener(new d(this));
    }

    @NonNull
    /* renamed from: o */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(of.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void p(View.OnClickListener onClickListener) {
        this.f68595e = onClickListener;
    }

    public void q(a aVar) {
        this.f68594d = aVar;
    }

    public void r(View.OnClickListener onClickListener) {
        this.f68596f = onClickListener;
    }

    public void s(List<RuleBean> list) {
        this.f68592b = list;
        notifyDataSetChanged();
    }
}
