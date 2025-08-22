package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;

public final class dg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f81334a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81335b;

    private dg(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f81334a = textView;
        this.f81335b = textView2;
    }

    @NonNull
    public static dg a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new dg(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static dg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_more_search_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TextView getRoot() {
        return this.f81334a;
    }
}
