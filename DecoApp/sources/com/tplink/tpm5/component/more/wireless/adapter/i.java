package com.tplink.tpm5.component.more.wireless.adapter;

import android.content.Context;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.wireless.bean.WirelessBandCardBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import gk.ki;
import java.util.List;
import sb.c;
import sb.d;

public class i extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final List<WirelessBandCardBean> f70937a;

    /* renamed from: b  reason: collision with root package name */
    private a f70938b;

    /* renamed from: c  reason: collision with root package name */
    private c f70939c;

    public interface a {
        void a(WirelessBandCardBean wirelessBandCardBean);

        void b(WirelessBandCardBean wirelessBandCardBean);
    }

    static class b extends RecyclerView.a0 {
        ki I;

        public b(@NonNull View view) {
            super(view);
            this.I = ki.a(view);
        }
    }

    public i(List<WirelessBandCardBean> list) {
        this.f70937a = list;
    }

    private void j(Context context, boolean z10, TPTwoLineItemView tPTwoLineItemView) {
        g.g(tPTwoLineItemView).h(new f(z10, context)).r(new g(z10, context, tPTwoLineItemView));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String k(boolean z10, Context context) {
        return context.getString(z10 ? R.string.wireless_network_password_hide_hint : R.string.wireless_network_password_show_hint);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String l(boolean z10, Context context, TPTwoLineItemView tPTwoLineItemView) {
        if (z10) {
            return g.s(context.getString(R.string.common_password), tPTwoLineItemView.getContent().getText().toString());
        }
        return g.s(context.getString(R.string.common_password), context.getString(R.string.wireless_hidden_network_new));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(WirelessBandCardBean wirelessBandCardBean, View view) {
        a aVar;
        if (this.f70939c == null) {
            this.f70939c = new c();
        }
        if (!this.f70939c.b(d.b("com/tplink/tpm5/component/more/wireless/adapter/WirelessBandAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (aVar = this.f70938b) != null) {
            aVar.a(wirelessBandCardBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(WirelessBandCardBean wirelessBandCardBean, View view) {
        a aVar;
        if (this.f70939c == null) {
            this.f70939c = new c();
        }
        if (!this.f70939c.b(d.b("com/tplink/tpm5/component/more/wireless/adapter/WirelessBandAdapter", "lambda$updateBandView$1", new Object[]{view})) && (aVar = this.f70938b) != null) {
            aVar.b(wirelessBandCardBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(b bVar, View view) {
        if (this.f70939c == null) {
            this.f70939c = new c();
        }
        if (!this.f70939c.b(d.b("com/tplink/tpm5/component/more/wireless/adapter/WirelessBandAdapter", "lambda$updateBandView$2", new Object[]{view}))) {
            boolean z10 = !((Boolean) bVar.I.f83225e.getTitle().getTag()).booleanValue();
            bVar.I.f83225e.getTitle().setTag(Boolean.valueOf(z10));
            r(bVar.I.getRoot().getContext(), z10, bVar.I.f83225e);
        }
    }

    private void r(Context context, boolean z10, TPTwoLineItemView tPTwoLineItemView) {
        TransformationMethod transformationMethod;
        TextView textView;
        if (z10) {
            tPTwoLineItemView.setEndIcon((int) R.drawable.svg_design_ic_visibility);
            textView = tPTwoLineItemView.getContent();
            transformationMethod = HideReturnsTransformationMethod.getInstance();
        } else {
            tPTwoLineItemView.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
            textView = tPTwoLineItemView.getContent();
            transformationMethod = PasswordTransformationMethod.getInstance();
        }
        textView.setTransformationMethod(transformationMethod);
    }

    private void t(b bVar, WirelessBandCardBean wirelessBandCardBean) {
        View view;
        Context context = bVar.I.getRoot().getContext();
        WirelessHostBean hostBean = wirelessBandCardBean.getHostBean();
        List<Integer> bands = wirelessBandCardBean.getBands();
        bVar.I.f83229i.setTitleText(wirelessBandCardBean.getTitle());
        bVar.I.f83229i.setStartIcon(bands.size() == 1 ? R.drawable.svg_wireless : R.drawable.svg_mesh);
        if (Boolean.TRUE.equals(hostBean.getEnable())) {
            bVar.I.f83223c.setVisibility(0);
            bVar.I.f83224d.setVisibility(8);
            bVar.I.f83227g.setContentText(hostBean.getSsid());
            bVar.I.f83225e.setContentText(hostBean.getPassword());
            bVar.I.f83226f.setOnClickListener(new d(this, wirelessBandCardBean));
            bVar.I.f83225e.getTitle().setTag(Boolean.FALSE);
            r(bVar.I.getRoot().getContext(), false, bVar.I.f83225e);
            bVar.I.f83225e.setOnClickListener(new e(this, bVar));
            j(context, ((Boolean) bVar.I.f83225e.getTitle().getTag()).booleanValue(), bVar.I.f83225e);
            if (bands.contains(4) || bands.contains(5)) {
                view = bVar.I.f83228h;
            } else {
                bVar.I.f83228h.setVisibility(8);
                return;
            }
        } else {
            bVar.I.f83223c.setVisibility(8);
            view = bVar.I.f83224d;
        }
        view.setVisibility(0);
    }

    public int getItemCount() {
        List<WirelessBandCardBean> list = this.f70937a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: p */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        WirelessBandCardBean wirelessBandCardBean = this.f70937a.get(i10);
        t(bVar, wirelessBandCardBean);
        bVar.f13134a.setOnClickListener(new h(this, wirelessBandCardBean));
    }

    @NonNull
    /* renamed from: q */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_wireless_band, viewGroup, false));
    }

    public void s(a aVar) {
        this.f70938b = aVar;
    }
}
