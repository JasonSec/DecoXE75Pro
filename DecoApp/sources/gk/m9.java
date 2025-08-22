package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class m9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83671a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83672b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f83673c;

    private m9(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f83671a = constraintLayout;
        this.f83672b = textView;
        this.f83673c = tPUnderlineButton;
    }

    @NonNull
    public static m9 a(@NonNull View view) {
        int i10 = R.id.easy_mesh_agent_mode;
        TextView textView = (TextView) d.a(view, R.id.easy_mesh_agent_mode);
        if (textView != null) {
            i10 = R.id.easy_mesh_agent_more;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.easy_mesh_agent_more);
            if (tPUnderlineButton != null) {
                return new m9((ConstraintLayout) view, textView, tPUnderlineButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_easy_mesh_agent_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83671a;
    }
}
