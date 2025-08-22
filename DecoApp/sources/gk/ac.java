package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ac implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80489a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f80490b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f80491c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f80492d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f80493e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageButton f80494f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f80495g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f80496h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RelativeLayout f80497i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f80498j;

    private ac(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull ImageButton imageButton, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull RelativeLayout relativeLayout, @NonNull g gVar) {
        this.f80489a = constraintLayout;
        this.f80490b = imageView;
        this.f80491c = tPConstraintCardView;
        this.f80492d = textView;
        this.f80493e = imageView2;
        this.f80494f = imageButton;
        this.f80495g = textView2;
        this.f80496h = tPTextView;
        this.f80497i = relativeLayout;
        this.f80498j = gVar;
    }

    @NonNull
    public static ac a(@NonNull View view) {
        int i10 = R.id.decrease_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.decrease_iv);
        if (imageView != null) {
            i10 = R.id.floor_change_sv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.floor_change_sv);
            if (tPConstraintCardView != null) {
                i10 = R.id.floor_tv;
                TextView textView = (TextView) d.a(view, R.id.floor_tv);
                if (textView != null) {
                    i10 = R.id.increase_iv;
                    ImageView imageView2 = (ImageView) d.a(view, R.id.increase_iv);
                    if (imageView2 != null) {
                        i10 = R.id.next_button;
                        ImageButton imageButton = (ImageButton) d.a(view, R.id.next_button);
                        if (imageButton != null) {
                            i10 = R.id.place_spot_content;
                            TextView textView2 = (TextView) d.a(view, R.id.place_spot_content);
                            if (textView2 != null) {
                                i10 = R.id.place_spot_title;
                                TPTextView tPTextView = (TPTextView) d.a(view, R.id.place_spot_title);
                                if (tPTextView != null) {
                                    i10 = R.id.test_pag_view;
                                    RelativeLayout relativeLayout = (RelativeLayout) d.a(view, R.id.test_pag_view);
                                    if (relativeLayout != null) {
                                        i10 = R.id.toolbar;
                                        View a10 = d.a(view, R.id.toolbar);
                                        if (a10 != null) {
                                            return new ac((ConstraintLayout) view, imageView, tPConstraintCardView, textView, imageView2, imageButton, textView2, tPTextView, relativeLayout, g.a(a10));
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
    public static ac c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ac d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_re_onboarding_place_spot, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80489a;
    }
}
