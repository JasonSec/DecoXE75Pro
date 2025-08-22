package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f52851a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52852b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f52853c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f52854d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52855e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPIndeterminateProgressButton f52856f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f52857g;

    private f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TextView textView, @NonNull MaterialCardView materialCardView, @NonNull TPTextField tPTextField, @NonNull TextView textView2, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f52851a = coordinatorLayout;
        this.f52852b = textView;
        this.f52853c = materialCardView;
        this.f52854d = tPTextField;
        this.f52855e = textView2;
        this.f52856f = tPIndeterminateProgressButton;
        this.f52857g = tPUnderlineButton;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i10 = c.d.add_mac_tip;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.custom_mac_card;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
            if (materialCardView != null) {
                i10 = c.d.custom_mac_tv;
                TPTextField tPTextField = (TPTextField) d.a(view, i10);
                if (tPTextField != null) {
                    i10 = c.d.error_text;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.d.next_btn;
                        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
                        if (tPIndeterminateProgressButton != null) {
                            i10 = c.d.skip_select_tv;
                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                            if (tPUnderlineButton != null) {
                                return new f((CoordinatorLayout) view, textView, materialCardView, tPTextField, textView2, tPIndeterminateProgressButton, tPUnderlineButton);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_iot_white_list_add, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f52851a;
    }
}
