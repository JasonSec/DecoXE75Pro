package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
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

public final class en implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81685a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f81686b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f81687c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f81688d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageButton f81689e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81690f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f81691g;

    private en(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull ImageButton imageButton, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2) {
        this.f81685a = constraintLayout;
        this.f81686b = tPBlankView;
        this.f81687c = materialCardView;
        this.f81688d = recyclerView;
        this.f81689e = imageButton;
        this.f81690f = textView;
        this.f81691g = constraintLayout2;
    }

    @NonNull
    public static en a(@NonNull View view) {
        int i10 = R.id.client_empty_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.client_empty_view);
        if (tPBlankView != null) {
            i10 = R.id.client_list_device_card;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.client_list_device_card);
            if (materialCardView != null) {
                i10 = R.id.client_list_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.client_list_rv);
                if (recyclerView != null) {
                    i10 = R.id.random_mac_address_cancel;
                    ImageButton imageButton = (ImageButton) d.a(view, R.id.random_mac_address_cancel);
                    if (imageButton != null) {
                        i10 = R.id.random_mac_address_tip;
                        TextView textView = (TextView) d.a(view, R.id.random_mac_address_tip);
                        if (textView != null) {
                            i10 = R.id.random_mac_address_tip_cl;
                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.random_mac_address_tip_cl);
                            if (constraintLayout != null) {
                                return new en((ConstraintLayout) view, tPBlankView, materialCardView, recyclerView, imageButton, textView, constraintLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static en c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static en d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_block_list_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81685a;
    }
}
