package v9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.tss.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import t1.d;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52615a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52616b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52617c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52618d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f52619e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f52620f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f52621g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f52622h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f52623i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f52624j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f52625k;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull Button button, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f52615a = constraintLayout;
        this.f52616b = imageView;
        this.f52617c = textView;
        this.f52618d = textView2;
        this.f52619e = tPUnderlineButton;
        this.f52620f = tPConstraintCardView;
        this.f52621g = recyclerView;
        this.f52622h = button;
        this.f52623i = constraintLayout2;
        this.f52624j = textView3;
        this.f52625k = textView4;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i10 = c.C0367c.device_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0367c.device_mac;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0367c.device_model;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0367c.dont_show_again_tv;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                    if (tPUnderlineButton != null) {
                        i10 = c.C0367c.multi_device_cv;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                        if (tPConstraintCardView != null) {
                            i10 = c.C0367c.multi_device_rv;
                            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                            if (recyclerView != null) {
                                i10 = c.C0367c.setup_btn;
                                Button button = (Button) d.a(view, i10);
                                if (button != null) {
                                    i10 = c.C0367c.single_device_cv;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
                                    if (constraintLayout != null) {
                                        i10 = c.C0367c.tss_content;
                                        TextView textView3 = (TextView) d.a(view, i10);
                                        if (textView3 != null) {
                                            i10 = c.C0367c.tss_title;
                                            TextView textView4 = (TextView) d.a(view, i10);
                                            if (textView4 != null) {
                                                return new c((ConstraintLayout) view, imageView, textView, textView2, tPUnderlineButton, tPConstraintCardView, recyclerView, button, constraintLayout, textView3, textView4);
                                            }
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
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_tss_sheet_found_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52615a;
    }
}
