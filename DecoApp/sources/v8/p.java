package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.management.c;
import t1.c;
import t1.d;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f52418a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f52419b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f52420c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52421d;

    private p(@NonNull MaterialCardView materialCardView, @NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f52418a = materialCardView;
        this.f52419b = constraintLayout;
        this.f52420c = recyclerView;
        this.f52421d = textView;
    }

    @NonNull
    public static p a(@NonNull View view) {
        int i10 = c.e.iot_client_list_cl;
        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
        if (constraintLayout != null) {
            i10 = c.e.smart_device_list_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.e.smart_device_title_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    return new p((MaterialCardView) view, constraintLayout, recyclerView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_smart_client_list_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public MaterialCardView getRoot() {
        return this.f52418a;
    }
}
