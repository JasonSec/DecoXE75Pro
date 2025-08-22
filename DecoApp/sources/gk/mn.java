package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class mn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83775a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f83776b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f83777c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f83778d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83779e;

    private mn(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f83775a = constraintLayout;
        this.f83776b = tPBlankView;
        this.f83777c = materialCardView;
        this.f83778d = recyclerView;
        this.f83779e = textView;
    }

    @NonNull
    public static mn a(@NonNull View view) {
        int i10 = R.id.client_empty_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.client_empty_view);
        if (tPBlankView != null) {
            i10 = R.id.client_list_device_card;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.client_list_device_card);
            if (materialCardView != null) {
                i10 = R.id.client_list_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.client_list_rv);
                if (recyclerView != null) {
                    i10 = R.id.select_all_tv;
                    TextView textView = (TextView) d.a(view, R.id.select_all_tv);
                    if (textView != null) {
                        return new mn((ConstraintLayout) view, tPBlankView, materialCardView, recyclerView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static mn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_white_list_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83775a;
    }
}
