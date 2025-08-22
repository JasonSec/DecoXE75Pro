package com.tplink.base.module;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.f0;
import com.tplink.base.entity.roaming.RoamingParameter;
import com.tplink.base.entity.wireless.roaming.PingData;
import com.tplink.base.entity.wireless.roaming.RoamingInfo;
import com.tplink.base.util.wireless.l;
import java.util.List;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private f0<Integer> f45186a = new f0<>();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public f0<List<RoamingInfo>> f45187b = new f0<>();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public f0<RoamingInfo> f45188c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private f0<Long> f45189d = new f0<>();

    /* renamed from: e  reason: collision with root package name */
    private f0<PingData> f45190e = new f0<>();

    class a implements l.d {
        a() {
        }

        public void a(List<RoamingInfo> list) {
            f.this.f45187b.n(list);
        }

        public void b(RoamingInfo roamingInfo) {
            f.this.f45188c.n(roamingInfo);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(List list, List list2) {
        this.f45190e.n(new PingData(list, list2));
    }

    public f0<Integer> d() {
        return this.f45186a;
    }

    public f0<PingData> e() {
        return this.f45190e;
    }

    public f0<List<RoamingInfo>> f() {
        return this.f45187b;
    }

    public f0<RoamingInfo> g() {
        return this.f45188c;
    }

    public f0<Long> h() {
        return this.f45189d;
    }

    @RequiresApi(api = 21)
    public void j(Context context, RoamingParameter roamingParameter) {
        f0<Integer> f0Var;
        int i10;
        if (roamingParameter == null || TextUtils.isEmpty(roamingParameter.getAddress()) || TextUtils.isEmpty(roamingParameter.getPackageSize()) || roamingParameter.getInterval().intValue() <= 0) {
            f0Var = this.f45186a;
            i10 = -1006;
        } else {
            l.m(context).r(roamingParameter, new e(this), new a());
            f0Var = this.f45186a;
            i10 = 0;
        }
        f0Var.n(Integer.valueOf(i10));
    }

    public void k(Context context) {
        l.m(context).u();
        this.f45189d.n(Long.valueOf(l.m(context).n()));
    }
}
