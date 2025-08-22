package com.tplink.tpm5.component.network.message.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.zyyoona7.wheel.WheelView;
import gk.to;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class ExtraTimeFragment extends BaseMvvmModalSheet<to> {

    /* renamed from: v2  reason: collision with root package name */
    private static final String f74157v2 = "owner_name";
    private to V1;

    /* renamed from: b2  reason: collision with root package name */
    private a f74158b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f74159i2;

    public interface a {
        void a(int i10);
    }

    @NonNull
    public static ExtraTimeFragment A3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("owner_name", str);
        ExtraTimeFragment extraTimeFragment = new ExtraTimeFragment();
        extraTimeFragment.setArguments(bundle);
        return extraTimeFragment;
    }

    @NonNull
    private List<String> v3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R.string.family_care_hour_plural, String.valueOf(0.5d)));
        arrayList.add(getString(R.string.thermostat_fan_time_hour, 1));
        arrayList.add(getString(R.string.thermostat_fan_time_hours, 2));
        arrayList.add(getString(R.string.parent_control_insights_no_limit_for_today));
        return arrayList;
    }

    private int w3(int i10) {
        if (i10 == 0) {
            return 30;
        }
        if (i10 != 1) {
            return i10 != 2 ? -1 : 120;
        }
        return 60;
    }

    private void x3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("owner_name");
            this.V1.f85542d.setText(getString(R.string.reward_time_tips, string));
        }
        this.V1.f85541c.setData(v3());
        this.V1.f85541c.setSelectedPosition(0);
        this.V1.f85541c.setFocusable(true);
        this.V1.f85541c.setContentDescription(v3().get(0));
        this.V1.f85541c.setOnItemSelectedListener(new a(this));
        this.V1.f85540b.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        this.V1.f85541c.setContentDescription(v3().get(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        if (this.f74159i2 == null) {
            this.f74159i2 = new c();
        }
        if (!this.f74159i2.b(d.b("com/tplink/tpm5/component/network/message/view/ExtraTimeFragment", "lambda$initView$1", new Object[]{view}))) {
            this.f74158b2.a(w3(this.V1.f85541c.getSelectedPosition()));
            dismiss();
        }
    }

    public void B3(a aVar) {
        this.f74158b2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.svg_parental_controls));
        r2(Boolean.FALSE);
        C2(Integer.valueOf(R.string.m6_setting_setting_parent_control));
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_extra_time));
    }

    /* access modifiers changed from: protected */
    public void q3(@org.jetbrains.annotations.Nullable Bundle bundle) {
        x3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: u3 */
    public to G2(@NotNull View view, @Nullable Bundle bundle) {
        to a10 = to.a(view);
        this.V1 = a10;
        return a10;
    }
}
