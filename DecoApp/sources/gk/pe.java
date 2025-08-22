package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pe implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f84442a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84443b;

    private pe(@NonNull FrameLayout frameLayout, @NonNull TextView textView) {
        this.f84442a = frameLayout;
        this.f84443b = textView;
    }

    @NonNull
    public static pe a(@NonNull View view) {
        TextView textView = (TextView) d.a(view, R.id.content_tv);
        if (textView != null) {
            return new pe((FrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.content_tv)));
    }

    @NonNull
    public static pe c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pe d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_avs_example_content, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f84442a;
    }
}
