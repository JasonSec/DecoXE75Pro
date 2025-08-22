package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f86026a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86027b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f86028c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f86029d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f86030e;

    private vr(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView) {
        this.f86026a = linearLayout;
        this.f86027b = textView;
        this.f86028c = tPBlankView;
        this.f86029d = tPConstraintCardView;
        this.f86030e = recyclerView;
    }

    @NonNull
    public static vr a(@NonNull View view) {
        int i10 = R.id.avira_loaded_priority_devices_tv;
        TextView textView = (TextView) d.a(view, R.id.avira_loaded_priority_devices_tv);
        if (textView != null) {
            i10 = R.id.blank_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.blank_view);
            if (tPBlankView != null) {
                i10 = R.id.connected_client_ccv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.connected_client_ccv);
                if (tPConstraintCardView != null) {
                    i10 = R.id.connected_client_list;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.connected_client_list);
                    if (recyclerView != null) {
                        return new vr((LinearLayout) view, textView, tPBlankView, tPConstraintCardView, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static vr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_qos_client_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f86026a;
    }
}
