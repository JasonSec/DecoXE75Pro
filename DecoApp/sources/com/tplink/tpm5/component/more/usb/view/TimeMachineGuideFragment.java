package com.tplink.tpm5.component.more.usb.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.at;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class TimeMachineGuideFragment extends BaseMvvmModalSheet<at> {
    private int V1 = 0;

    /* renamed from: b2  reason: collision with root package name */
    private c f65674b2;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            return i10 != 1 ? i10 != 2 ? TimeMachinePageFragment.A1(0) : TimeMachinePageFragment.A1(2) : TimeMachinePageFragment.A1(1);
        }

        public int getItemCount() {
            return 3;
        }
    }

    private void v3() {
        ((at) this.Y).f80598b.setAdapter(new a(this));
        ((at) this.Y).f80598b.setOffscreenPageLimit(3);
        ((at) this.Y).f80598b.setCurrentItem(this.V1);
        ((at) this.Y).f80598b.setUserInputEnabled(false);
    }

    private void w3() {
        v3();
        ((at) this.Y).f80600d.setOnClickListener(new p(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(TPModalBottomSheet tPModalBottomSheet) {
        int i10 = this.V1;
        if (i10 == 1) {
            this.V1 = 0;
            ((at) this.Y).f80598b.setCurrentItem(0);
        } else if (i10 != 2) {
            tPModalBottomSheet.dismiss();
        } else {
            this.V1 = 1;
            ((at) this.Y).f80600d.setText(R.string.common_next);
            ((at) this.Y).f80598b.setCurrentItem(this.V1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.f65674b2 == null) {
            this.f65674b2 = new c();
        }
        if (!this.f65674b2.b(d.b("com/tplink/tpm5/component/more/usb/view/TimeMachineGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            int i10 = this.V1;
            if (i10 == 0) {
                u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
                q2(Integer.valueOf(R.string.talkback_back));
                this.V1 = 1;
                ((at) this.Y).f80598b.setCurrentItem(1);
            } else if (i10 == 1) {
                u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
                q2(Integer.valueOf(R.string.talkback_back));
                this.V1 = 2;
                ((at) this.Y).f80598b.setCurrentItem(2);
                ((at) this.Y).f80600d.setText(R.string.common_done);
            } else if (i10 == 2) {
                dismiss();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_time_machine_guide));
        U1(Boolean.FALSE);
        b2(new o(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        w3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: u3 */
    public at G2(@NonNull View view, @Nullable Bundle bundle) {
        return at.a(view);
    }
}
