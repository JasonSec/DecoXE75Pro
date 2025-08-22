package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.tabs.TabLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class l7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f83421a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TabLayout f83422b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ol f83423c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ol f83424d;

    private l7(@NonNull LinearLayout linearLayout, @NonNull TabLayout tabLayout, @NonNull ol olVar, @NonNull ol olVar2) {
        this.f83421a = linearLayout;
        this.f83422b = tabLayout;
        this.f83423c = olVar;
        this.f83424d = olVar2;
    }

    @NonNull
    public static l7 a(@NonNull View view) {
        int i10 = R.id.wan_ip_tab_layout;
        TabLayout tabLayout = (TabLayout) d.a(view, R.id.wan_ip_tab_layout);
        if (tabLayout != null) {
            i10 = R.id.wan_ipv4_layout;
            View a10 = d.a(view, R.id.wan_ipv4_layout);
            if (a10 != null) {
                ol a11 = ol.a(a10);
                View a12 = d.a(view, R.id.wan_ipv6_layout);
                if (a12 != null) {
                    return new l7((LinearLayout) view, tabLayout, a11, ol.a(a12));
                }
                i10 = R.id.wan_ipv6_layout;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wan_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f83421a;
    }
}
