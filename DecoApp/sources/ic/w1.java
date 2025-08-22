package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class w1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f66890a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f66891b;

    private w1(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView) {
        this.f66890a = relativeLayout;
        this.f66891b = textView;
    }

    @NonNull
    public static w1 a(@NonNull View view) {
        int i10 = c.i.message;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            return new w1((RelativeLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_transient_notification, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f66890a;
    }
}
