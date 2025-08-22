package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49418a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f49419b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f49420c;

    private q(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TextView textView) {
        this.f49418a = constraintLayout;
        this.f49419b = tPTextField;
        this.f49420c = textView;
    }

    @NonNull
    public static q a(@NonNull View view) {
        int i10 = c.C0341c.mac_address_tf;
        TPTextField tPTextField = (TPTextField) d.a(view, i10);
        if (tPTextField != null) {
            i10 = c.C0341c.note_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                return new q((ConstraintLayout) view, tPTextField, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_allow_list_add_by_mac_address, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49418a;
    }
}
