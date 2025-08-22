package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class th implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85502a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85503b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85504c;

    private th(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f85502a = constraintLayout;
        this.f85503b = textView;
        this.f85504c = textView2;
    }

    @NonNull
    public static th a(@NonNull View view) {
        int i10 = R.id.server_config_tv;
        TextView textView = (TextView) d.a(view, R.id.server_config_tv);
        if (textView != null) {
            i10 = R.id.server_function_tv;
            TextView textView2 = (TextView) d.a(view, R.id.server_function_tv);
            if (textView2 != null) {
                return new th((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static th c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static th d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_third_party_search_common_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85502a;
    }
}
