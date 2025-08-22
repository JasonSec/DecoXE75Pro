package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86279a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86280b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86281c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f86282d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f86283e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f86284f;

    private wr(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView) {
        this.f86279a = constraintLayout;
        this.f86280b = button;
        this.f86281c = textView;
        this.f86282d = tPBlankView;
        this.f86283e = tPConstraintCardView;
        this.f86284f = recyclerView;
    }

    @NonNull
    public static wr a(@NonNull View view) {
        int i10 = R.id.add_client_bt;
        Button button = (Button) d.a(view, R.id.add_client_bt);
        if (button != null) {
            i10 = R.id.avira_loaded_priority_devices_tv;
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
                            return new wr((ConstraintLayout) view, button, textView, tPBlankView, tPConstraintCardView, recyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static wr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_qos_client_select_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86279a;
    }
}
