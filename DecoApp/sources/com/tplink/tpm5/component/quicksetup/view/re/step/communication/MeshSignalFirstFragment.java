package com.tplink.tpm5.component.quicksetup.view.re.step.communication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import gk.fc;

public class MeshSignalFirstFragment extends BaseFragment<fc> {

    /* renamed from: l  reason: collision with root package name */
    private boolean f78296l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f78297m;

    @NonNull
    public static MeshSignalFirstFragment r1(boolean z10, boolean z11) {
        MeshSignalFirstFragment meshSignalFirstFragment = new MeshSignalFirstFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isFar", z10);
        bundle.putBoolean("isUnavailable", z11);
        meshSignalFirstFragment.setArguments(bundle);
        return meshSignalFirstFragment;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        p1();
        q1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: o1 */
    public fc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return fc.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void p1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f78296l = arguments.getBoolean("isFar", false);
            this.f78297m = arguments.getBoolean("isUnavailable", false);
        }
    }

    /* access modifiers changed from: protected */
    public void q1() {
        int i10;
        ImageView imageView;
        if (this.f78296l || this.f78297m) {
            ((fc) this.f21616j).f81881j.setText(getString(R.string.quicksetup_signal_hear_you));
            ((fc) this.f21616j).f81875d.setVisibility(8);
            ((fc) this.f21616j).f81878g.setVisibility(0);
            imageView = ((fc) this.f21616j).f81873b;
            i10 = R.mipmap.ill_add_device_too_far_away;
        } else {
            ((fc) this.f21616j).f81881j.setText(getString(R.string.quicksetup_signal_need_room));
            ((fc) this.f21616j).f81878g.setVisibility(8);
            ((fc) this.f21616j).f81875d.setVisibility(0);
            imageView = ((fc) this.f21616j).f81873b;
            i10 = R.mipmap.ill_add_device_too_close;
        }
        imageView.setImageResource(i10);
        g.g(((fc) this.f21616j).f81881j).t();
        g.b(((fc) this.f21616j).f81881j);
    }
}
