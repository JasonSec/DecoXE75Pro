package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.more.camerasecurity.adapter.i;
import com.tplink.tpm5.component.more.camerasecurity.adapter.j;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import gk.rm;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import x2.b;

public class CameraClientAddFragment extends BaseFragment<rm> {

    /* renamed from: l  reason: collision with root package name */
    private y f61555l;

    /* renamed from: m  reason: collision with root package name */
    private i f61556m;

    /* renamed from: n  reason: collision with root package name */
    private j f61557n;

    /* renamed from: o  reason: collision with root package name */
    private com.tplink.tpm5.component.more.camerasecurity.adapter.a f61558o;

    /* renamed from: p  reason: collision with root package name */
    private a f61559p;

    /* renamed from: q  reason: collision with root package name */
    private int f61560q;

    /* renamed from: r  reason: collision with root package name */
    private List<String> f61561r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private c f61562s;

    public interface a {
        void a(List<String> list);
    }

    private void s1() {
        this.f61560q = 32;
        this.f61556m = new i(requireContext(), false);
        j jVar = new j();
        this.f61557n = jVar;
        jVar.h(getString(R.string.camera_security_devices, 0));
        com.tplink.tpm5.component.more.camerasecurity.adapter.a aVar = new com.tplink.tpm5.component.more.camerasecurity.adapter.a();
        this.f61558o = aVar;
        aVar.g(false);
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        concatAdapter.f(this.f61557n);
        concatAdapter.f(this.f61558o);
        concatAdapter.f(this.f61556m);
        ((rm) this.f21616j).f85049b.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((rm) this.f21616j).f85049b.setAdapter(concatAdapter);
        this.f61556m.n(new k1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t1(View view) {
        if (this.f61562s == null) {
            this.f61562s = new c();
        }
        if (!this.f61562s.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/CameraClientAddFragment", "lambda$initView$1", new Object[]{view}))) {
            ig.a aVar = (ig.a) view.getTag();
            if (this.f61561r.contains(aVar.e())) {
                this.f61561r.remove(aVar.e());
            } else if (this.f61561r.size() >= this.f61560q) {
                w1();
            } else {
                this.f61561r.add(aVar.e());
            }
            this.f61556m.o(this.f61561r);
            this.f61555l.N0(this.f61561r);
            a aVar2 = this.f61559p;
            if (aVar2 != null) {
                aVar2.a(this.f61561r);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(k kVar) {
        if (kVar != null && kVar.c() != null && ((CameraSecurityBean) kVar.c()).getHomeModeCameraMaxCount() != null) {
            this.f61560q = ((CameraSecurityBean) kVar.c()).getHomeModeCameraMaxCount().intValue();
        }
    }

    private void w1() {
        new b(requireActivity()).B(R.string.common_ok, (DialogInterface.OnClickListener) null).n(getString(R.string.camera_security_limit_reached_v2, Integer.valueOf(this.f61560q))).O();
    }

    /* access modifiers changed from: private */
    public void x1(List<ig.a> list) {
        if (list != null) {
            this.f61557n.h(getString(R.string.camera_security_devices, Integer.valueOf(list.size())));
            this.f61558o.g(true ^ list.isEmpty());
            this.f61556m.q(list, new ArrayList());
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f61555l = (y) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.i(requireActivity())).a(y.class);
        s1();
        this.f61555l.H().j(getViewLifecycleOwner(), new l1(this));
        this.f61555l.V().j(getViewLifecycleOwner(), new m1(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: r1 */
    public rm q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return rm.d(layoutInflater, viewGroup, false);
    }

    public void v1(a aVar) {
        this.f61559p = aVar;
    }
}
