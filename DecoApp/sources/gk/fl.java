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

public final class fl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f81908a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81909b;

    private fl(@NonNull FrameLayout frameLayout, @NonNull TextView textView) {
        this.f81908a = frameLayout;
        this.f81909b = textView;
    }

    @NonNull
    public static fl a(@NonNull View view) {
        TextView textView = (TextView) d.a(view, R.id.message_tv);
        if (textView != null) {
            return new fl((FrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.message_tv)));
    }

    @NonNull
    public static fl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_security_message, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f81908a;
    }
}
