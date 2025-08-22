package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;

public final class gl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f82192a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82193b;

    private gl(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f82192a = textView;
        this.f82193b = textView2;
    }

    @NonNull
    public static gl a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new gl(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static gl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_smart_light_tab, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TextView getRoot() {
        return this.f82192a;
    }
}
