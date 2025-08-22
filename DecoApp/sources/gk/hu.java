package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class hu implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82532a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f82533b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82534c;

    private hu(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f82532a = constraintLayout;
        this.f82533b = imageView;
        this.f82534c = textView;
    }

    @NonNull
    public static hu a(@NonNull View view) {
        int i10 = R.id.replace_deco_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.replace_deco_iv);
        if (imageView != null) {
            i10 = R.id.replace_tv;
            TextView textView = (TextView) d.a(view, R.id.replace_tv);
            if (textView != null) {
                return new hu((ConstraintLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static hu c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hu d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.view_stub_fast_switch_guide_content, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82532a;
    }
}
