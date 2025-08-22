package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import t1.c;

public final class r0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f47556a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47557b;

    private r0(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f47556a = textView;
        this.f47557b = textView2;
    }

    @NonNull
    public static r0 a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new r0(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static r0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_text_tips, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TextView getRoot() {
        return this.f47556a;
    }
}
