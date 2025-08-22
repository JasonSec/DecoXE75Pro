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

public final class f8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f81840a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f81841b;

    private f8(@NonNull LinearLayout linearLayout, @NonNull TPTextField tPTextField) {
        this.f81840a = linearLayout;
        this.f81841b = tPTextField;
    }

    @NonNull
    public static f8 a(@NonNull View view) {
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.password_et);
        if (tPTextField != null) {
            return new f8((LinearLayout) view, tPTextField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.password_et)));
    }

    @NonNull
    public static f8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.dialog_account_nickname_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f81840a;
    }
}
