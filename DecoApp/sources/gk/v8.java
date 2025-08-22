package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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

public final class v8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85873a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85874b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f85875c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f85876d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f85877e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f85878f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f85879g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f85880h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f85881i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPBlankView f85882j;

    private v8(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2, @NonNull TextView textView2, @NonNull TPBlankView tPBlankView) {
        this.f85873a = constraintLayout;
        this.f85874b = imageView;
        this.f85875c = constraintLayout2;
        this.f85876d = imageView2;
        this.f85877e = tPConstraintCardView;
        this.f85878f = textView;
        this.f85879g = recyclerView;
        this.f85880h = recyclerView2;
        this.f85881i = textView2;
        this.f85882j = tPBlankView;
    }

    @NonNull
    public static v8 a(@NonNull View view) {
        int i10 = R.id.client_list_arrow_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.client_list_arrow_iv);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = R.id.client_main_online_iv;
            ImageView imageView2 = (ImageView) d.a(view, R.id.client_main_online_iv);
            if (imageView2 != null) {
                i10 = R.id.client_main_online_title_ccv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.client_main_online_title_ccv);
                if (tPConstraintCardView != null) {
                    i10 = R.id.client_main_online_tv;
                    TextView textView = (TextView) d.a(view, R.id.client_main_online_tv);
                    if (textView != null) {
                        i10 = R.id.client_networks_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.client_networks_rv);
                        if (recyclerView != null) {
                            i10 = R.id.client_online_rv;
                            RecyclerView recyclerView2 = (RecyclerView) d.a(view, R.id.client_online_rv);
                            if (recyclerView2 != null) {
                                i10 = R.id.connected_client_title_tv;
                                TextView textView2 = (TextView) d.a(view, R.id.connected_client_title_tv);
                                if (textView2 != null) {
                                    i10 = R.id.online_client_empty_iv;
                                    TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.online_client_empty_iv);
                                    if (tPBlankView != null) {
                                        return new v8(constraintLayout, imageView, constraintLayout, imageView2, tPConstraintCardView, textView, recyclerView, recyclerView2, textView2, tPBlankView);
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
    public static v8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_client_list_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85873a;
    }
}
