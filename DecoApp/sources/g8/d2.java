package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.blank.TPBlankView;
import t1.c;
import t1.d;

public final class d2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47222a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageButton f47223b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f47224c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f47225d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f47226e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPBlankView f47227f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f47228g;

    private d2(@NonNull ConstraintLayout constraintLayout, @NonNull ImageButton imageButton, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialCardView materialCardView, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f47222a = constraintLayout;
        this.f47223b = imageButton;
        this.f47224c = textView;
        this.f47225d = constraintLayout2;
        this.f47226e = materialCardView;
        this.f47227f = tPBlankView;
        this.f47228g = recyclerView;
    }

    @NonNull
    public static d2 a(@NonNull View view) {
        int i10 = c.d.random_mac_address_cancel;
        ImageButton imageButton = (ImageButton) d.a(view, i10);
        if (imageButton != null) {
            i10 = c.d.random_mac_address_tip;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.random_mac_address_tip_cl;
                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
                if (constraintLayout != null) {
                    i10 = c.d.select_device_cv;
                    MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
                    if (materialCardView != null) {
                        i10 = c.d.select_device_empty_view;
                        TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
                        if (tPBlankView != null) {
                            i10 = c.d.selected_device_rv;
                            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                            if (recyclerView != null) {
                                return new d2((ConstraintLayout) view, imageButton, textView, constraintLayout, materialCardView, tPBlankView, recyclerView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.viewstub_parent_control_client_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47222a;
    }
}
