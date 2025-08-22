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
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.searchview.TPSearchBar;
import t1.c;
import t1.d;

public final class o1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47476a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f47477b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSearchBar f47478c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f47479d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f47480e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageButton f47481f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f47482g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f47483h;

    private o1(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull TPSearchBar tPSearchBar, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull ImageButton imageButton, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2) {
        this.f47476a = constraintLayout;
        this.f47477b = view;
        this.f47478c = tPSearchBar;
        this.f47479d = tPBlankView;
        this.f47480e = recyclerView;
        this.f47481f = imageButton;
        this.f47482g = textView;
        this.f47483h = constraintLayout2;
    }

    @NonNull
    public static o1 a(@NonNull View view) {
        int i10 = c.d.anchor_view;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            i10 = c.d.client_search_bar;
            TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, i10);
            if (tPSearchBar != null) {
                i10 = c.d.device_blank_view;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
                if (tPBlankView != null) {
                    i10 = c.d.device_list_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                    if (recyclerView != null) {
                        i10 = c.d.random_mac_address_cancel;
                        ImageButton imageButton = (ImageButton) d.a(view, i10);
                        if (imageButton != null) {
                            i10 = c.d.random_mac_address_tip;
                            TextView textView = (TextView) d.a(view, i10);
                            if (textView != null) {
                                i10 = c.d.random_mac_address_tip_cl;
                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
                                if (constraintLayout != null) {
                                    return new o1((ConstraintLayout) view, a10, tPSearchBar, tPBlankView, recyclerView, imageButton, textView, constraintLayout);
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
    public static o1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_client_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47476a;
    }
}
