package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86481a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final jj f86482b;

    private xo(@NonNull NestedScrollView nestedScrollView, @NonNull jj jjVar) {
        this.f86481a = nestedScrollView;
        this.f86482b = jjVar;
    }

    @NonNull
    public static xo a(@NonNull View view) {
        View a10 = d.a(view, R.id.firewall_rule_setting_layout);
        if (a10 != null) {
            return new xo((NestedScrollView) view, jj.a(a10));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.firewall_rule_setting_layout)));
    }

    @NonNull
    public static xo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_firewall_rule_add, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86481a;
    }
}
