package com.tplink.tpm5.component.more.wan.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wan.viewmodel.b;
import gk.z9;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class CellularWanHomeFragment extends BaseMvvmFragment<z9> {

    /* renamed from: j  reason: collision with root package name */
    private b f70512j;

    /* renamed from: k  reason: collision with root package name */
    private String f70513k = CellularHomeFragment.f70504q;

    /* renamed from: l  reason: collision with root package name */
    private boolean f70514l = false;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            return CellularHomeFragment.D1(i10 != 1 ? CellularHomeFragment.f70504q : CellularHomeFragment.f70505r);
        }

        public int getItemCount() {
            return 2;
        }
    }

    private void r1() {
        s1();
        ((z9) this.f28066b).f86867e.setVisibility(0);
        T t10 = this.f28066b;
        new d(((z9) t10).f86867e, ((z9) t10).f86864b, new f()).a();
    }

    private void s1() {
        ((z9) this.f28066b).f86864b.setAdapter(new a(this));
        ((z9) this.f28066b).f86864b.setCurrentItem(0, true);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void t1(TabLayout.g gVar, int i10) {
        gVar.C(i10 != 1 ? R.string.cpe_ethernet_wan_title : R.string.cpe_cellular_wan_title);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0044, code lost:
        if (com.tplink.tpm5.component.more.wan.repository.bo.result.CellularWanResult.CellularWanStatus.STAND_BY.equals(r5.getWanStatus()) != false) goto L_0x002c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u1(com.tplink.tpm5.component.more.wan.repository.bo.CellularWanBean r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x0060
            boolean r0 = r4.f70514l
            if (r0 == 0) goto L_0x0007
            goto L_0x0060
        L_0x0007:
            com.tplink.tpm5.component.more.wan.repository.bo.result.CellularWanResult r0 = r5.getEthernetWan()
            com.tplink.tpm5.component.more.wan.repository.bo.result.CellularWanResult r5 = r5.getCellularWan()
            java.lang.String r1 = r0.getWanStatus()
            java.lang.String r2 = "enabled"
            boolean r1 = r2.equals(r1)
            java.lang.String r3 = "wan_type_ethernet"
            if (r1 == 0) goto L_0x0020
        L_0x001d:
            r4.f70513k = r3
            goto L_0x0047
        L_0x0020:
            java.lang.String r1 = r5.getWanStatus()
            boolean r1 = r2.equals(r1)
            java.lang.String r2 = "wan_type_cellular"
            if (r1 == 0) goto L_0x002f
        L_0x002c:
            r4.f70513k = r2
            goto L_0x0047
        L_0x002f:
            java.lang.String r0 = r0.getWanStatus()
            java.lang.String r1 = "stand_by"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x003c
            goto L_0x001d
        L_0x003c:
            java.lang.String r5 = r5.getWanStatus()
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x0047
            goto L_0x002c
        L_0x0047:
            r5 = 1
            r4.f70514l = r5
            boolean r0 = r4.S0()
            if (r0 != 0) goto L_0x0060
            T r0 = r4.f28066b
            gk.z9 r0 = (gk.z9) r0
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f86864b
            java.lang.String r1 = r4.f70513k
            boolean r1 = java.util.Objects.equals(r1, r3)
            r1 = r1 ^ r5
            r0.setCurrentItem(r1, r5)
        L_0x0060:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.CellularWanHomeFragment.u1(com.tplink.tpm5.component.more.wan.repository.bo.CellularWanBean):void");
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        if (this.f70514l) {
            ((z9) this.f28066b).f86864b.setCurrentItem(Objects.equals(this.f70513k, CellularHomeFragment.f70504q) ^ true ? 1 : 0, true);
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        b bVar = (b) new w0((a1) this, (w0.b) new i((Fragment) this)).a(b.class);
        this.f70512j = bVar;
        bVar.j().j(getViewLifecycleOwner(), new g(this));
        this.f70512j.H();
        r1();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: q1 */
    public z9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return z9.d(layoutInflater, viewGroup, false);
    }
}
