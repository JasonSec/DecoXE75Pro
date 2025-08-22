package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class v implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f85819a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f85820b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f85821c;

    private v(@NonNull LinearLayout linearLayout, @NonNull ek ekVar, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f85819a = linearLayout;
        this.f85820b = ekVar;
        this.f85821c = tPSingleLineItemView;
    }

    @NonNull
    public static v a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.upnp_status_item);
            if (tPSingleLineItemView != null) {
                return new v((LinearLayout) view, a11, tPSingleLineItemView);
            }
            i10 = R.id.upnp_status_item;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_advanced_upnp_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f85819a;
    }
}
