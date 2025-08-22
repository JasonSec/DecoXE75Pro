package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class rn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85050a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85051b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f85052c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final wl f85053d;

    private rn(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull wl wlVar) {
        this.f85050a = constraintLayout;
        this.f85051b = tPConstraintCardView;
        this.f85052c = tPTwoLineItemView;
        this.f85053d = wlVar;
    }

    @NonNull
    public static rn a(@NonNull View view) {
        int i10 = R.id.internet_connection_type_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.internet_connection_type_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.internet_connection_type_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.internet_connection_type_item);
            if (tPTwoLineItemView != null) {
                i10 = R.id.static_ip_layout;
                View a10 = d.a(view, R.id.static_ip_layout);
                if (a10 != null) {
                    return new rn((ConstraintLayout) view, tPConstraintCardView, tPTwoLineItemView, wl.a(a10));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static rn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_config_backup_wan_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85050a;
    }
}
