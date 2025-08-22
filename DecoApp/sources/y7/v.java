package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class v implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35470a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f35471b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f35472c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f35473d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f35474e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f35475f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f35476g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f35477h;

    private v(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f35470a = constraintLayout;
        this.f35471b = tPConstraintCardView;
        this.f35472c = tPConstraintCardView2;
        this.f35473d = tPTextField;
        this.f35474e = tPTextField2;
        this.f35475f = textView;
        this.f35476g = textView2;
        this.f35477h = textView3;
    }

    @NonNull
    public static v a(@NonNull View view) {
        int i10 = c.b.cv_external_ip;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.cv_external_port_subnet;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView2 != null) {
                i10 = c.b.tf_external_ip;
                TPTextField tPTextField = (TPTextField) d.a(view, i10);
                if (tPTextField != null) {
                    i10 = c.b.tf_external_port_subnet;
                    TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
                    if (tPTextField2 != null) {
                        i10 = c.b.tv_external_port_error;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            i10 = c.b.tv_external_port_help;
                            TextView textView2 = (TextView) d.a(view, i10);
                            if (textView2 != null) {
                                i10 = c.b.tv_external_port_separate;
                                TextView textView3 = (TextView) d.a(view, i10);
                                if (textView3 != null) {
                                    return new v((ConstraintLayout) view, tPConstraintCardView, tPConstraintCardView2, tPTextField, tPTextField2, textView, textView2, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_port_forwarding_external_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35470a;
    }
}
