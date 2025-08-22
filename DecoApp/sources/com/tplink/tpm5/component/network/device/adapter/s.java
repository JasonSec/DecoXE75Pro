package com.tplink.tpm5.component.network.device.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.tpm5.component.network.client.view.ClientConnectUnknownFragment;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.kf;
import java.util.Objects;
import sb.c;
import sb.d;

public class s extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private String f73259a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f73260b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f73261c;

    /* renamed from: d  reason: collision with root package name */
    private final FragmentActivity f73262d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f73263e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f73264f = false;

    /* renamed from: g  reason: collision with root package name */
    private c f73265g;

    static class a extends RecyclerView.a0 {
        kf I;

        a(kf kfVar) {
            super(kfVar.getRoot());
            this.I = kfVar;
        }
    }

    public s(FragmentActivity fragmentActivity, boolean z10, boolean z11) {
        this.f73262d = fragmentActivity;
        this.f73263e = z10;
        this.f73260b = z11;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        if (this.f73265g == null) {
            this.f73265g = new c();
        }
        if (!this.f73265g.b(d.b("com/tplink/tpm5/component/network/device/adapter/DeviceSectionAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            l();
        }
    }

    private void l() {
        FragmentManager B0 = this.f73262d.B0();
        ClientConnectUnknownFragment clientConnectUnknownFragment = new ClientConnectUnknownFragment();
        clientConnectUnknownFragment.setCancelable(false);
        clientConnectUnknownFragment.show(B0, ClientConnectUnknownFragment.class.getName());
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        ExtensionsKt.g0(aVar, !this.f73260b);
        int i11 = 0;
        aVar.I.getRoot().setVisibility(this.f73261c ? 4 : 0);
        aVar.I.f83214c.setVisibility(this.f73263e ? 0 : 8);
        aVar.I.f83214c.setOnClickListener(new r(this));
        TPLoadingIndicator tPLoadingIndicator = aVar.I.f83215d;
        if (!this.f73264f) {
            i11 = 8;
        }
        tPLoadingIndicator.setVisibility(i11);
        aVar.I.f83213b.setText(this.f73259a);
    }

    public int getItemCount() {
        return 1;
    }

    @NonNull
    /* renamed from: h */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(kf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void i(String str, boolean z10) {
        if (!Objects.equals(this.f73259a, str)) {
            this.f73259a = str;
            this.f73264f = z10;
            notifyItemChanged(0);
        }
    }

    public void j(boolean z10) {
        if (this.f73260b != z10) {
            this.f73260b = z10;
            notifyItemChanged(0);
        }
    }

    public void k(boolean z10) {
        this.f73261c = z10;
        notifyItemChanged(0);
    }
}
