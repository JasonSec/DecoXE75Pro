package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.util.accessibility.g;
import g8.w1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ParentControlGuidePageFragment extends BaseMvvmFragment<w1> {

    /* renamed from: k  reason: collision with root package name */
    public static final String f36223k = "page_state";

    /* renamed from: l  reason: collision with root package name */
    public static final int f36224l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f36225m = 1;

    /* renamed from: n  reason: collision with root package name */
    public static final int f36226n = 2;

    /* renamed from: o  reason: collision with root package name */
    public static final int f36227o = 3;

    /* renamed from: j  reason: collision with root package name */
    private int f36228j = 0;

    private void p1() {
        if (getArguments() != null && getArguments().containsKey("page_state")) {
            this.f36228j = getArguments().getInt("page_state");
        }
    }

    private void q1() {
        TextView textView;
        int i10;
        g.g(((w1) this.f28066b).f47705d).t();
        int i11 = this.f36228j;
        if (i11 == 1) {
            ((w1) this.f28066b).f47703b.setImageResource(c.g.ill_parent_filter_content);
            ((w1) this.f28066b).f47705d.setText(c.h.parent_control_guide_filter_title);
            textView = ((w1) this.f28066b).f47704c;
            i10 = c.h.parent_control_guide_filter_content;
        } else if (i11 == 2) {
            ((w1) this.f28066b).f47703b.setImageResource(c.g.ill_parent_online_analysis);
            ((w1) this.f28066b).f47705d.setText(c.h.parent_control_guide_analysis_title);
            textView = ((w1) this.f28066b).f47704c;
            i10 = c.h.parent_control_guide_analysis_content;
        } else if (i11 != 3) {
            ((w1) this.f28066b).f47703b.setImageResource(c.g.ill_parent_time_control);
            ((w1) this.f28066b).f47705d.setText(c.h.parent_control_guide_time_title);
            textView = ((w1) this.f28066b).f47704c;
            i10 = c.h.parent_control_guide_time_tip;
        } else {
            ((w1) this.f28066b).f47703b.setImageResource(c.g.ill_parent_create_profile);
            ((w1) this.f28066b).f47705d.setText(c.h.parent_control_guide_create_title);
            textView = ((w1) this.f28066b).f47704c;
            i10 = c.h.parent_control_guide_create_content;
        }
        textView.setText(i10);
    }

    public static ParentControlGuidePageFragment r1(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("page_state", i10);
        ParentControlGuidePageFragment parentControlGuidePageFragment = new ParentControlGuidePageFragment();
        parentControlGuidePageFragment.setArguments(bundle);
        return parentControlGuidePageFragment;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        p1();
        q1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: o1 */
    public w1 q0(@NotNull @NonNull LayoutInflater layoutInflater, @androidx.annotation.Nullable ViewGroup viewGroup, @androidx.annotation.Nullable Bundle bundle) {
        return w1.d(layoutInflater, viewGroup, false);
    }
}
