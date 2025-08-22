package com.tplink.apps.feature.smart.management.scaffold.view;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartClientListViewModel;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartShortcutMainViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPUnderlineButton;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;
import v8.e1;

@AndroidEntryPoint
public class SmartGuideFragment extends f<e1> {
    /* access modifiers changed from: private */
    public int O2 = 0;
    /* access modifiers changed from: private */
    public boolean V2 = false;

    /* renamed from: w3  reason: collision with root package name */
    private c f40532w3;

    /* renamed from: x2  reason: collision with root package name */
    private SmartShortcutMainViewModel f40533x2;

    /* renamed from: y2  reason: collision with root package name */
    private SmartClientListViewModel f40534y2;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            return SmartGuidePageFragment.f2(i10 != 1 ? i10 != 2 ? SmartGuidePageFragment.f40538v : SmartGuidePageFragment.f40540x : SmartGuidePageFragment.f40539w);
        }

        public int getItemCount() {
            return 3;
        }
    }

    class b extends ViewPager2.OnPageChangeCallback {
        b() {
        }

        public void onPageSelected(int i10) {
            Button button;
            int i11;
            super.onPageSelected(i10);
            int unused = SmartGuideFragment.this.O2 = i10;
            int B3 = SmartGuideFragment.this.O2;
            int i12 = 8;
            if (B3 == 0 || B3 == 1) {
                ((e1) SmartGuideFragment.this.Y).f52176d.setVisibility(8);
                button = ((e1) SmartGuideFragment.this.Y).f52174b;
                i11 = c.k.common_next;
            } else if (B3 == 2) {
                TPUnderlineButton tPUnderlineButton = ((e1) SmartGuideFragment.this.Y).f52176d;
                if (!SmartGuideFragment.this.V2) {
                    i12 = 0;
                }
                tPUnderlineButton.setVisibility(i12);
                button = ((e1) SmartGuideFragment.this.Y).f52174b;
                i11 = SmartGuideFragment.this.V2 ? c.k.common_got_it : c.h.mp_iot_smart_guide_btn_add_device;
            } else {
                return;
            }
            button.setText(i11);
        }
    }

    /* access modifiers changed from: private */
    public void J3() {
        this.f40533x2.q();
        dismiss();
    }

    /* access modifiers changed from: private */
    public void K3() {
        int i10 = this.O2;
        if (i10 == 1) {
            this.O2 = 0;
            ((e1) this.Y).f52177e.setCurrentItem(0, false);
        } else if (i10 != 2) {
            J3();
        } else {
            this.O2 = 1;
            ((e1) this.Y).f52177e.setCurrentItem(1, false);
            ((e1) this.Y).f52176d.setVisibility(8);
            ((e1) this.Y).f52174b.setText(c.k.common_next);
        }
    }

    private void L3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        p2(getString(c.k.talkback_back));
        k2(Integer.valueOf(c.f.mp_svg_nav_cross));
        g2(Integer.valueOf(c.h.mp_iot_talkback_close));
        S1(Integer.valueOf(c.f.mp_iot_sheet_smart_guide));
        U1(Boolean.FALSE);
        m2(new q0(this));
        w2(new r0(this));
    }

    private void M3() {
        N3();
        ((e1) this.Y).f52174b.setOnClickListener(new s0(this));
        ((e1) this.Y).f52176d.setOnClickListener(new t0(this));
    }

    private void N3() {
        ((e1) this.Y).f52177e.setAdapter(new a(this));
        int i10 = 0;
        ((e1) this.Y).f52177e.setCurrentItem(this.O2, false);
        ((e1) this.Y).f52177e.setSaveEnabled(false);
        boolean z10 = this.V2;
        int i11 = 8;
        if (z10) {
            i10 = 8;
        }
        int i12 = z10 ? c.k.common_got_it : c.h.mp_iot_smart_guide_btn_add_device;
        TPUnderlineButton tPUnderlineButton = ((e1) this.Y).f52176d;
        if (this.O2 == 2) {
            i11 = i10;
        }
        tPUnderlineButton.setVisibility(i11);
        Button button = ((e1) this.Y).f52174b;
        if (this.O2 != 2) {
            i12 = c.k.common_next;
        }
        button.setText(i12);
        ((e1) this.Y).f52174b.setText(c.k.common_next);
        T t10 = this.Y;
        ((e1) t10).f52175c.setViewPager(((e1) t10).f52177e);
        ((e1) this.Y).f52177e.registerOnPageChangeCallback(new b());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.f40532w3 == null) {
            this.f40532w3 = new sb.c();
        }
        int i10 = 0;
        if (!this.f40532w3.b(d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            int i11 = this.O2;
            if (i11 == 0) {
                this.O2 = 1;
                ((e1) this.Y).f52177e.setCurrentItem(1, false);
            } else if (i11 == 1) {
                this.O2 = 2;
                ((e1) this.Y).f52177e.setCurrentItem(2, false);
                TPUnderlineButton tPUnderlineButton = ((e1) this.Y).f52176d;
                if (this.V2) {
                    i10 = 8;
                }
                tPUnderlineButton.setVisibility(i10);
                ((e1) this.Y).f52174b.setText(this.V2 ? c.k.common_got_it : c.h.mp_iot_smart_guide_btn_add_device);
            } else if (i11 == 2) {
                if (!this.V2) {
                    if (this.f40534y2.v()) {
                        l3(((e1) this.Y).getRoot());
                        return;
                    }
                    b3("tplink://modular.platform/feature/iotonboarding/brand_select");
                }
                J3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.f40532w3 == null) {
            this.f40532w3 = new sb.c();
        }
        if (!this.f40532w3.b(d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            J3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(List list) {
        this.V2 = list != null && !list.isEmpty();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: I3 */
    public e1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return e1.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        L3();
        super.L2(bundle);
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        K3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f40533x2 = (SmartShortcutMainViewModel) new w0(getActivity() == null ? this : getActivity()).a(SmartShortcutMainViewModel.class);
        SmartClientListViewModel smartClientListViewModel = (SmartClientListViewModel) new w0(this).a(SmartClientListViewModel.class);
        this.f40534y2 = smartClientListViewModel;
        smartClientListViewModel.D();
        this.f40534y2.s().j(this, new u0(this));
        M3();
    }
}
