package a7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import t1.c;
import t1.d;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f22366a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f22367b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f22368c;

    private b(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f22366a = linearLayout;
        this.f22367b = textView;
        this.f22368c = textView2;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i10 = c.g.dlg_chose_album;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.g.dlg_take_photo;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                return new b((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.h.mp_dialog_avatar_change, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f22366a;
    }
}
