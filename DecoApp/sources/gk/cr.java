package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class cr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81117a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f81118b;

    private cr(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField) {
        this.f81117a = constraintLayout;
        this.f81118b = tPTextField;
    }

    @NonNull
    public static cr a(@NonNull View view) {
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.content_tf);
        if (tPTextField != null) {
            return new cr((ConstraintLayout) view, tPTextField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.content_tf)));
    }

    @NonNull
    public static cr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_parent_control_add_block_content, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81117a;
    }
}
