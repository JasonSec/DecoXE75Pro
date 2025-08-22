package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f84731a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f84732b;

    private qd(@NonNull LinearLayout linearLayout, @NonNull TPTextField tPTextField) {
        this.f84731a = linearLayout;
        this.f84732b = tPTextField;
    }

    @NonNull
    public static qd a(@NonNull View view) {
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.add_website_et);
        if (tPTextField != null) {
            return new qd((LinearLayout) view, tPTextField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.add_website_et)));
    }

    @NonNull
    public static qd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_security_whitelist_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f84731a;
    }
}
