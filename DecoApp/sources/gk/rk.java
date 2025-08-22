package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class rk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f85035a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85036b;

    private rk(@NonNull LinearLayout linearLayout, @NonNull TextView textView) {
        this.f85035a = linearLayout;
        this.f85036b = textView;
    }

    @NonNull
    public static rk a(@NonNull View view) {
        TextView textView = (TextView) d.a(view, R.id.text);
        if (textView != null) {
            return new rk((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.text)));
    }

    @NonNull
    public static rk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_message_auto_infinite_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f85035a;
    }
}
