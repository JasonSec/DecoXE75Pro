package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class l1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f83339a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f83340b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f83341c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f83342d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f83343e;

    private l1(@NonNull LinearLayout linearLayout, @NonNull TPBlankView tPBlankView, @NonNull MaterialCardView materialCardView, @NonNull Button button, @NonNull RecyclerView recyclerView) {
        this.f83339a = linearLayout;
        this.f83340b = tPBlankView;
        this.f83341c = materialCardView;
        this.f83342d = button;
        this.f83343e = recyclerView;
    }

    @NonNull
    public static l1 a(@NonNull View view) {
        int i10 = R.id.blank_client_owner;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.blank_client_owner);
        if (tPBlankView != null) {
            i10 = R.id.card_client_owner;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.card_client_owner);
            if (materialCardView != null) {
                i10 = R.id.client_create_profile_btn;
                Button button = (Button) d.a(view, R.id.client_create_profile_btn);
                if (button != null) {
                    i10 = R.id.recycle_client_owner;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.recycle_client_owner);
                    if (recyclerView != null) {
                        return new l1((LinearLayout) view, tPBlankView, materialCardView, button, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_owner, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f83339a;
    }
}
