package com.tplink.tpm5.component.antivirus.tm.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.bh;
import sb.c;
import sb.d;

public class j extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f59886a;

    /* renamed from: b  reason: collision with root package name */
    private b f59887b;

    /* renamed from: c  reason: collision with root package name */
    boolean f59888c;

    /* renamed from: d  reason: collision with root package name */
    boolean f59889d;

    /* renamed from: e  reason: collision with root package name */
    boolean f59890e;

    /* renamed from: f  reason: collision with root package name */
    private c f59891f;

    static class a extends RecyclerView.a0 {
        bh I;

        a(bh bhVar) {
            super(bhVar.getRoot());
            this.I = bhVar;
        }
    }

    public interface b {
        void a();

        void b(int i10);
    }

    public j(Context context) {
        this.f59886a = context;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        b bVar;
        if (this.f59891f == null) {
            this.f59891f = new c();
        }
        if (!this.f59891f.b(d.b("com/tplink/tpm5/component/antivirus/tm/adapter/SecurityCardAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (bVar = this.f59887b) != null) {
            bVar.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(View view) {
        b bVar;
        if (this.f59891f == null) {
            this.f59891f = new c();
        }
        if (!this.f59891f.b(d.b("com/tplink/tpm5/component/antivirus/tm/adapter/SecurityCardAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (bVar = this.f59887b) != null) {
            bVar.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(View view) {
        b bVar;
        if (this.f59891f == null) {
            this.f59891f = new c();
        }
        if (!this.f59891f.b(d.b("com/tplink/tpm5/component/antivirus/tm/adapter/SecurityCardAdapter", "lambda$onBindViewHolder$2", new Object[]{view})) && (bVar = this.f59887b) != null) {
            bVar.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(View view) {
        b bVar;
        if (this.f59891f == null) {
            this.f59891f = new c();
        }
        if (!this.f59891f.b(d.b("com/tplink/tpm5/component/antivirus/tm/adapter/SecurityCardAdapter", "lambda$onBindViewHolder$3", new Object[]{view})) && (bVar = this.f59887b) != null) {
            bVar.b(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(View view) {
        b bVar;
        if (this.f59891f == null) {
            this.f59891f = new c();
        }
        if (!this.f59891f.b(d.b("com/tplink/tpm5/component/antivirus/tm/adapter/SecurityCardAdapter", "lambda$onBindViewHolder$4", new Object[]{view})) && (bVar = this.f59887b) != null) {
            bVar.b(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(View view) {
        b bVar;
        if (this.f59891f == null) {
            this.f59891f = new c();
        }
        if (!this.f59891f.b(d.b("com/tplink/tpm5/component/antivirus/tm/adapter/SecurityCardAdapter", "lambda$onBindViewHolder$5", new Object[]{view})) && (bVar = this.f59887b) != null) {
            bVar.b(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String t() {
        return this.f59886a.getString(R.string.common_learn_more);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String u() {
        return this.f59886a.getString(R.string.common_learn_more);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String v() {
        return this.f59886a.getString(R.string.common_learn_more);
    }

    public int getItemCount() {
        return 1;
    }

    /* renamed from: w */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        aVar.I.f80780d.getTitle().setEnabled(this.f59888c);
        aVar.I.f80780d.getContent().setEnabled(this.f59888c);
        TextView content = aVar.I.f80780d.getContent();
        boolean z10 = this.f59888c;
        int i11 = R.string.common_enabled;
        content.setText(z10 ? R.string.common_enabled : R.string.common_disabled);
        aVar.I.f80780d.getStartIcon().setVisibility(0);
        aVar.I.f80780d.getStartIcon().setImageResource(this.f59888c ? R.drawable.svg_security_malicious_content_nor : R.drawable.svg_security_malicious_content_dis);
        aVar.I.f80779c.getTitle().setEnabled(this.f59889d);
        aVar.I.f80779c.getContent().setEnabled(this.f59889d);
        aVar.I.f80779c.getContent().setText(this.f59889d ? R.string.common_enabled : R.string.common_disabled);
        aVar.I.f80779c.getStartIcon().setVisibility(0);
        aVar.I.f80779c.getStartIcon().setImageResource(this.f59889d ? R.drawable.svg_security_intrusion_prevention_nor : R.drawable.svg_security_intrusion_prevention_dis);
        aVar.I.f80778b.getTitle().setEnabled(this.f59890e);
        aVar.I.f80778b.getContent().setEnabled(this.f59890e);
        TextView content2 = aVar.I.f80778b.getContent();
        if (!this.f59890e) {
            i11 = R.string.common_disabled;
        }
        content2.setText(i11);
        aVar.I.f80778b.getStartIcon().setVisibility(0);
        aVar.I.f80778b.getStartIcon().setImageResource(this.f59890e ? R.drawable.svg_security_infected_devices_nor : R.drawable.svg_security_infected_devices_dis);
        aVar.I.f80780d.setOnClickListener(new a(this));
        aVar.I.f80779c.setOnClickListener(new b(this));
        aVar.I.f80778b.setOnClickListener(new c(this));
        aVar.I.f80780d.getEndIcon().setOnClickListener(new d(this));
        aVar.I.f80779c.getEndIcon().setOnClickListener(new e(this));
        aVar.I.f80778b.getEndIcon().setOnClickListener(new f(this));
        g.g(aVar.I.f80780d.getEndIcon()).g().r(new g(this));
        g.g(aVar.I.f80779c.getEndIcon()).g().r(new h(this));
        g.g(aVar.I.f80778b.getEndIcon()).g().r(new i(this));
    }

    @NonNull
    /* renamed from: x */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(bh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void y(b bVar) {
        this.f59887b = bVar;
    }

    public void z(boolean z10, boolean z11, boolean z12) {
        this.f59888c = z10;
        this.f59889d = z11;
        this.f59890e = z12;
        notifyDataSetChanged();
    }
}
