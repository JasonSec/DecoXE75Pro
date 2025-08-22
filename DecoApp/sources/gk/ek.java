package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;

public final class ek implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f81671a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81672b;

    private ek(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f81671a = textView;
        this.f81672b = textView2;
    }

    @NonNull
    public static ek a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new ek(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ek c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ek d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_manage_page_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TextView getRoot() {
        return this.f81671a;
    }
}
