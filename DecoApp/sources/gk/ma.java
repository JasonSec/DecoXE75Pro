package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ma implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f83674a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final gk f83675b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final qk f83676c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final hk f83677d;

    private ma(@NonNull LinearLayout linearLayout, @NonNull gk gkVar, @NonNull qk qkVar, @NonNull hk hkVar) {
        this.f83674a = linearLayout;
        this.f83675b = gkVar;
        this.f83676c = qkVar;
        this.f83677d = hkVar;
    }

    @NonNull
    public static ma a(@NonNull View view) {
        int i10 = R.id.dsl_mode_layout;
        View a10 = d.a(view, R.id.dsl_mode_layout);
        if (a10 != null) {
            gk a11 = gk.a(a10);
            View a12 = d.a(view, R.id.dsl_wan_setting_layout);
            if (a12 != null) {
                qk a13 = qk.a(a12);
                View a14 = d.a(view, R.id.region_choose_layout);
                if (a14 != null) {
                    return new ma((LinearLayout) view, a11, a13, hk.a(a14));
                }
                i10 = R.id.region_choose_layout;
            } else {
                i10 = R.id.dsl_wan_setting_layout;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ma c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ma d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_ap_onboarding_wan_setting_dsl, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f83674a;
    }
}
