package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;

public final class ni implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f83920a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83921b;

    private ni(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f83920a = textView;
        this.f83921b = textView2;
    }

    @NonNull
    public static ni a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new ni(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ni c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ni d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_access_control_android_ios_tab, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TextView getRoot() {
        return this.f83920a;
    }
}
