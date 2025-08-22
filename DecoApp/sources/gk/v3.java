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

public final class v3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f85834a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85835b;

    private v3(@NonNull LinearLayout linearLayout, @NonNull TextView textView) {
        this.f85834a = linearLayout;
        this.f85835b = textView;
    }

    @NonNull
    public static v3 a(@NonNull View view) {
        TextView textView = (TextView) d.a(view, R.id.license_item_content);
        if (textView != null) {
            return new v3((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.license_item_content)));
    }

    @NonNull
    public static v3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_license_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f85834a;
    }
}
