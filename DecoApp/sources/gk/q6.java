package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class q6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84646a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f84647b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84648c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NestedScrollView f84649d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f84650e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84651f;

    private q6(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f84646a = constraintLayout;
        this.f84647b = tPBlankView;
        this.f84648c = tPConstraintCardView;
        this.f84649d = nestedScrollView;
        this.f84650e = recyclerView;
        this.f84651f = textView;
    }

    @NonNull
    public static q6 a(@NonNull View view) {
        int i10 = R.id.trusted_devices_bv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.trusted_devices_bv);
        if (tPBlankView != null) {
            i10 = R.id.trusted_devices_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.trusted_devices_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.trusted_devices_nv;
                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.trusted_devices_nv);
                if (nestedScrollView != null) {
                    i10 = R.id.trusted_devices_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.trusted_devices_rv);
                    if (recyclerView != null) {
                        i10 = R.id.trusted_devices_tv;
                        TextView textView = (TextView) d.a(view, R.id.trusted_devices_tv);
                        if (textView != null) {
                            return new q6((ConstraintLayout) view, tPBlankView, tPConstraintCardView, nestedScrollView, recyclerView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_trusted_devices, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84646a;
    }
}
