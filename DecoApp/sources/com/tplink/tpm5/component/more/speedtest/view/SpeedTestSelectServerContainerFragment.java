package com.tplink.tpm5.component.more.speedtest.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult;
import gk.qs;

public class SpeedTestSelectServerContainerFragment extends BaseMvvmModalSheet<qs> {

    /* renamed from: v2  reason: collision with root package name */
    private static final String f65297v2 = "select_service";
    private com.tplink.tpm5.component.more.speedtest.viewmodel.b V1;

    /* renamed from: b2  reason: collision with root package name */
    private int f65298b2 = 0;

    /* renamed from: i2  reason: collision with root package name */
    private b f65299i2;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NonNull
        public Fragment g(int i10) {
            return i10 != 1 ? new SpeedTestSelectModeFragment() : new SpeedTestServerListFragment();
        }

        public int getItemCount() {
            return 2;
        }
    }

    public interface b {
        void a(SpeedTestServerResult speedTestServerResult);
    }

    private void B3() {
        Boolean bool;
        int i10 = this.f65298b2;
        Integer valueOf = Integer.valueOf(R.string.speed_test_select_test_server);
        if (i10 == 0) {
            s2(Boolean.TRUE);
            bool = Boolean.FALSE;
        } else if (i10 == 1) {
            Boolean bool2 = Boolean.FALSE;
            s2(bool2);
            if (this.V1.g()) {
                u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
                q2(Integer.valueOf(R.string.talkback_back));
                bool = Boolean.TRUE;
            } else {
                u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
                q2(Integer.valueOf(R.string.talkback_close));
                i2(bool2);
                C2(Integer.valueOf(R.string.speed_test_test_server));
                return;
            }
        } else {
            return;
        }
        i2(bool);
        C2(valueOf);
    }

    /* access modifiers changed from: private */
    public void C3(Integer num) {
        if (num.intValue() == -1) {
            dismiss();
            return;
        }
        this.f65298b2 = num.intValue();
        ((qs) this.Y).f84843b.setCurrentItem(num.intValue(), true);
        ((qs) this.Y).f84843b.requestTransform();
        B3();
    }

    private void w3() {
        SpeedTestServerResult speedTestServerResult = getArguments() != null ? (SpeedTestServerResult) getArguments().getSerializable(f65297v2) : null;
        if (speedTestServerResult != null) {
            this.V1.j((SpeedTestServerResult) com.tplink.libtputility.serialize.a.a(speedTestServerResult));
        } else {
            this.V1.j(new SpeedTestServerResult());
        }
        this.f65298b2 = this.V1.g() ^ true ? 1 : 0;
        this.V1.c();
        ((qs) this.Y).f84843b.setAdapter(new a(this));
        ((qs) this.Y).f84843b.setCurrentItem(this.f65298b2, false);
        ((qs) this.Y).f84843b.setUserInputEnabled(false);
        ((qs) this.Y).f84843b.setSaveEnabled(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(TPModalBottomSheet tPModalBottomSheet) {
        if (this.f65298b2 != 1) {
            return;
        }
        if (this.V1.g()) {
            this.V1.k();
            this.V1.i(0);
            return;
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(TPModalBottomSheet tPModalBottomSheet) {
        if ((this.f65298b2 == 0 && this.V1.g()) || (this.f65298b2 == 1 && !this.V1.g())) {
            if (!(this.f65299i2 == null || this.V1.e() == null)) {
                this.f65299i2.a(this.V1.e());
            }
            dismiss();
        }
    }

    public static SpeedTestSelectServerContainerFragment z3(SpeedTestServerResult speedTestServerResult) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f65297v2, speedTestServerResult);
        SpeedTestSelectServerContainerFragment speedTestSelectServerContainerFragment = new SpeedTestSelectServerContainerFragment();
        speedTestSelectServerContainerFragment.setArguments(bundle);
        return speedTestSelectServerContainerFragment;
    }

    public void A3(b bVar) {
        this.f65299i2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        S1(Integer.valueOf(R.layout.sheet_speed_test_select_server_container));
        o2(Integer.valueOf(R.string.common_done));
        U1(Boolean.FALSE);
        b2(new o0(this));
        V1(new p0(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (com.tplink.tpm5.component.more.speedtest.viewmodel.b) new w0((a1) this, (w0.b) new i((Fragment) this)).a(com.tplink.tpm5.component.more.speedtest.viewmodel.b.class);
        w3();
        B3();
        this.V1.d().j(getViewLifecycleOwner(), new q0(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public qs G2(@NonNull View view, @Nullable Bundle bundle) {
        return qs.a(view);
    }
}
