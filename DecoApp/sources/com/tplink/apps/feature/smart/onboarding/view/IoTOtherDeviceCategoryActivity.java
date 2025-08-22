package com.tplink.apps.feature.smart.onboarding.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.feature.smart.onboarding.adapter.i0;
import com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTProductBrandSelectViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import y8.j;

@AndroidEntryPoint
public class IoTOtherDeviceCategoryActivity extends d<j> {
    private IoTProductBrandSelectViewModel S;
    private i0 W;
    private final List<String> X = new ArrayList();
    private final g<Intent> Y = o2();
    private c Z;

    private g<Intent> o2() {
        return registerForActivityResult(new b.n(), new f0(this));
    }

    private void p2(String str) {
        Intent intent = new Intent(this, IoTOtherDeviceTypeListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(IoTOtherDeviceTypeListActivity.f40995b1, "Other");
        bundle.putString(IoTOtherDeviceTypeListActivity.f40996i1, str);
        intent.putExtras(bundle);
        this.Y.b(intent);
    }

    private void q2() {
        com.tplink.design.util.accessibility.g.g(((j) this.J).f52979c).m(true);
        i0 i0Var = new i0(this, this.X);
        this.W = i0Var;
        ((j) this.J).f52978b.setAdapter(i0Var);
        this.W.i(new h0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        int i10 = IoTOnboardingActivity.f40987b2;
        if (c10 == i10) {
            setResult(i10);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        String str;
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTOtherDeviceCategoryActivity", "lambda$initView$1", new Object[]{view})) && (str = (String) view.getTag()) != null) {
            p2(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(List list) {
        this.X.clear();
        this.X.addAll(list);
        this.W.notifyDataSetChanged();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (IoTProductBrandSelectViewModel) new w0(this).a(IoTProductBrandSelectViewModel.class);
        q2();
        this.S.q().j(this, new g0(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: n2 */
    public j t1(@Nullable Bundle bundle) {
        return j.c(getLayoutInflater());
    }
}
