package com.tplink.tpm5.component.more.routestatic.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;
import gk.yg;
import java.util.ArrayList;
import java.util.List;

public class b extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<RouteStaticBean> f64626a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f64627b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnLongClickListener f64628c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f64629d = true;

    public static class a extends RecyclerView.a0 {
        yg I;

        public a(@NonNull View view) {
            super(view);
            this.I = yg.a(view);
        }
    }

    private String f(TextView textView) {
        String str;
        String charSequence = textView.getText().toString();
        StringBuilder sb2 = new StringBuilder();
        if (charSequence.isEmpty()) {
            return "";
        }
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (i10 > 0) {
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            if (charSequence.charAt(i10) == '.') {
                str = textView.getContext().getString(R.string.account_about_point);
            } else {
                str = String.format("%c", new Object[]{Character.valueOf(charSequence.charAt(i10))});
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g(a aVar) {
        return g.s(aVar.I.f86709c.getTitle().getText().toString(), f(aVar.I.f86709c.getContent()), aVar.I.f86713g.getTitle().getText().toString(), f(aVar.I.f86713g.getContent()), aVar.I.f86710d.getTitle().getText().toString(), f(aVar.I.f86710d.getContent()), aVar.I.f86711e.getTitle().getText().toString(), aVar.I.f86711e.getContent().getText().toString());
    }

    public int getItemCount() {
        return this.f64626a.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        RouteStaticBean routeStaticBean = this.f64626a.get(i10);
        aVar.I.f86712f.setText(routeStaticBean.getName());
        View view = aVar.f13134a;
        if (g.q(view.getContext())) {
            view = aVar.I.f86712f;
        }
        if (this.f64629d) {
            view.setClickable(true);
            view.setTag(routeStaticBean);
            view.setOnClickListener(this.f64627b);
            view.setOnLongClickListener(this.f64628c);
        } else {
            view.setClickable(false);
        }
        aVar.I.f86709c.setContentText(routeStaticBean.getIp());
        aVar.I.f86713g.setContentText(routeStaticBean.getMask());
        if (TextUtils.isEmpty(routeStaticBean.getGateway())) {
            aVar.I.f86710d.setContentText((int) R.string.route_static_empty_gateway);
        } else {
            aVar.I.f86710d.setContentText(routeStaticBean.getGateway());
        }
        aVar.I.f86711e.setContentText(di.a.a(routeStaticBean.getInterfaceType()));
        g.g(aVar.I.f86712f).g();
        g.g(aVar.I.f86708b).r(new a(this, aVar));
    }

    @NonNull
    /* renamed from: i */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_route_static_details, viewGroup, false));
    }

    public void j(boolean z10) {
        this.f64629d = z10;
        notifyDataSetChanged();
    }

    public void k(List<RouteStaticBean> list) {
        this.f64626a.clear();
        this.f64626a.addAll(list);
        notifyDataSetChanged();
    }

    public void l(View.OnClickListener onClickListener) {
        this.f64627b = onClickListener;
    }

    public void m(View.OnLongClickListener onLongClickListener) {
        this.f64628c = onLongClickListener;
    }
}
