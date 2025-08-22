package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class x2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86329a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86330b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final jj f86331c;

    private x2(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull jj jjVar) {
        this.f86329a = constraintLayout;
        this.f86330b = button;
        this.f86331c = jjVar;
    }

    @NonNull
    public static x2 a(@NonNull View view) {
        int i10 = R.id.firewall_delete_btn;
        Button button = (Button) d.a(view, R.id.firewall_delete_btn);
        if (button != null) {
            i10 = R.id.firewall_rule_setting_layout;
            View a10 = d.a(view, R.id.firewall_rule_setting_layout);
            if (a10 != null) {
                return new x2((ConstraintLayout) view, button, jj.a(a10));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_firewall_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86329a;
    }
}
