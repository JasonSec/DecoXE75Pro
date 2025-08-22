package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class y9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86631a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f86632b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f86633c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f86634d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final NestedScrollView f86635e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86636f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86637g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f86638h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f86639i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f86640j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final RecyclerView f86641k;

    private y9(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull ConstraintLayout constraintLayout2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView) {
        this.f86631a = constraintLayout;
        this.f86632b = tPIndeterminateProgressButton;
        this.f86633c = constraintLayout2;
        this.f86634d = tPConstraintCardView;
        this.f86635e = nestedScrollView;
        this.f86636f = textView;
        this.f86637g = textView2;
        this.f86638h = textView3;
        this.f86639i = imageView;
        this.f86640j = tPConstraintCardView2;
        this.f86641k = recyclerView;
    }

    @NonNull
    public static y9 a(@NonNull View view) {
        int i10 = R.id.change_btn;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.change_btn);
        if (tPIndeterminateProgressButton != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = R.id.device_port_illustration_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.device_port_illustration_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.device_port_nv;
                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.device_port_nv);
                if (nestedScrollView != null) {
                    i10 = R.id.enable_note_tv;
                    TextView textView = (TextView) d.a(view, R.id.enable_note_tv);
                    if (textView != null) {
                        i10 = R.id.fixed_wan_port_disable_hint;
                        TextView textView2 = (TextView) d.a(view, R.id.fixed_wan_port_disable_hint);
                        if (textView2 != null) {
                            i10 = R.id.note_tv;
                            TextView textView3 = (TextView) d.a(view, R.id.note_tv);
                            if (textView3 != null) {
                                i10 = R.id.port_iv;
                                ImageView imageView = (ImageView) d.a(view, R.id.port_iv);
                                if (imageView != null) {
                                    i10 = R.id.port_list_card;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.port_list_card);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = R.id.port_list_rv;
                                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.port_list_rv);
                                        if (recyclerView != null) {
                                            return new y9(constraintLayout, tPIndeterminateProgressButton, constraintLayout, tPConstraintCardView, nestedScrollView, textView, textView2, textView3, imageView, tPConstraintCardView2, recyclerView);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_fixed_wan_port, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86631a;
    }
}
