package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class jn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83012a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f83013b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83014c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f83015d;

    private jn(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TextView textView, @NonNull RecyclerView recyclerView) {
        this.f83012a = constraintLayout;
        this.f83013b = tPBlankView;
        this.f83014c = textView;
        this.f83015d = recyclerView;
    }

    @NonNull
    public static jn a(@NonNull View view) {
        int i10 = R.id.speed_limit_bv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.speed_limit_bv);
        if (tPBlankView != null) {
            i10 = R.id.speed_limit_clients_note;
            TextView textView = (TextView) d.a(view, R.id.speed_limit_clients_note);
            if (textView != null) {
                i10 = R.id.speed_limit_clients_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.speed_limit_clients_rv);
                if (recyclerView != null) {
                    return new jn((ConstraintLayout) view, tPBlankView, textView, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static jn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_speed_limit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83012a;
    }
}
