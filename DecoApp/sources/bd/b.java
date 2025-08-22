package bd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import t1.c;
import yc.b;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f53579a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f53580b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f53581c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53582d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f53583e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f53584f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f53585g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f53586h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f53587i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f53588j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f53589k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final MaterialCardView f53590l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f53591m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f53592n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final NestedScrollView f53593o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ImageView f53594p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ConstraintLayout f53595q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final EditText f53596r;

    private b(@NonNull FrameLayout frameLayout, @NonNull MaterialCardView materialCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull Button button, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull MaterialCardView materialCardView2, @NonNull ImageView imageView3, @NonNull TextView textView5, @NonNull NestedScrollView nestedScrollView, @NonNull ImageView imageView4, @NonNull ConstraintLayout constraintLayout2, @NonNull EditText editText) {
        this.f53579a = frameLayout;
        this.f53580b = materialCardView;
        this.f53581c = imageView;
        this.f53582d = textView;
        this.f53583e = imageView2;
        this.f53584f = textView2;
        this.f53585g = constraintLayout;
        this.f53586h = recyclerView;
        this.f53587i = button;
        this.f53588j = textView3;
        this.f53589k = textView4;
        this.f53590l = materialCardView2;
        this.f53591m = imageView3;
        this.f53592n = textView5;
        this.f53593o = nestedScrollView;
        this.f53594p = imageView4;
        this.f53595q = constraintLayout2;
        this.f53596r = editText;
    }

    @NonNull
    public static b a(@NonNull View view) {
        View view2 = view;
        int i10 = b.h.dissatisfied_card;
        MaterialCardView materialCardView = (MaterialCardView) view2.findViewById(i10);
        if (materialCardView != null) {
            i10 = b.h.dissatisfied_iv;
            ImageView imageView = (ImageView) view2.findViewById(i10);
            if (imageView != null) {
                i10 = b.h.dissatisfied_title;
                TextView textView = (TextView) view2.findViewById(i10);
                if (textView != null) {
                    i10 = b.h.end_iv;
                    ImageView imageView2 = (ImageView) view2.findViewById(i10);
                    if (imageView2 != null) {
                        i10 = b.h.error_text;
                        TextView textView2 = (TextView) view2.findViewById(i10);
                        if (textView2 != null) {
                            i10 = b.h.rate_detail_card;
                            ConstraintLayout constraintLayout = (ConstraintLayout) view2.findViewById(i10);
                            if (constraintLayout != null) {
                                i10 = b.h.rate_parts_rv;
                                RecyclerView recyclerView = (RecyclerView) view2.findViewById(i10);
                                if (recyclerView != null) {
                                    i10 = b.h.rate_submit_btn;
                                    Button button = (Button) view2.findViewById(i10);
                                    if (button != null) {
                                        i10 = b.h.rate_subtitle_text;
                                        TextView textView3 = (TextView) view2.findViewById(i10);
                                        if (textView3 != null) {
                                            i10 = b.h.rating_title;
                                            TextView textView4 = (TextView) view2.findViewById(i10);
                                            if (textView4 != null) {
                                                i10 = b.h.satisfied_card;
                                                MaterialCardView materialCardView2 = (MaterialCardView) view2.findViewById(i10);
                                                if (materialCardView2 != null) {
                                                    i10 = b.h.satisfied_iv;
                                                    ImageView imageView3 = (ImageView) view2.findViewById(i10);
                                                    if (imageView3 != null) {
                                                        i10 = b.h.satisfied_title;
                                                        TextView textView5 = (TextView) view2.findViewById(i10);
                                                        if (textView5 != null) {
                                                            i10 = b.h.scroll_view;
                                                            NestedScrollView nestedScrollView = (NestedScrollView) view2.findViewById(i10);
                                                            if (nestedScrollView != null) {
                                                                i10 = b.h.start_iv;
                                                                ImageView imageView4 = (ImageView) view2.findViewById(i10);
                                                                if (imageView4 != null) {
                                                                    i10 = b.h.suggestions_card;
                                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view2.findViewById(i10);
                                                                    if (constraintLayout2 != null) {
                                                                        i10 = b.h.suggestions_text;
                                                                        EditText editText = (EditText) view2.findViewById(i10);
                                                                        if (editText != null) {
                                                                            return new b((FrameLayout) view2, materialCardView, imageView, textView, imageView2, textView2, constraintLayout, recyclerView, button, textView3, textView4, materialCardView2, imageView3, textView5, nestedScrollView, imageView4, constraintLayout2, editText);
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
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(b.k.iac_layout_bottomsheet_rate_card_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f53579a;
    }
}
