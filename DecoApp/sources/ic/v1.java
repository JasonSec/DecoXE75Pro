package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class v1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66878a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f66879b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66880c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66881d;

    private v1(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f66878a = constraintLayout;
        this.f66879b = button;
        this.f66880c = textView;
        this.f66881d = textView2;
    }

    @NonNull
    public static v1 a(@NonNull View view) {
        int i10 = c.i.confirm_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.i.privacy_policy_update_content;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.i.privacy_policy_update_title;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    return new v1((ConstraintLayout) view, button, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_pp_bottom_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66878a;
    }
}
