package bd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import yc.b;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53597a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f53598b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f53599c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f53600d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f53601e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f53602f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f53603g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f53604h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f53605i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f53606j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f53607k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f53608l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f53609m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ConstraintLayout f53610n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Button f53611o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f53612p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f53613q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ConstraintLayout f53614r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final EditText f53615s;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView2, @NonNull RecyclerView recyclerView, @NonNull TextView textView3, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ImageView imageView5, @NonNull ImageView imageView6, @NonNull ConstraintLayout constraintLayout4, @NonNull Button button, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull ConstraintLayout constraintLayout5, @NonNull EditText editText) {
        this.f53597a = constraintLayout;
        this.f53598b = textView;
        this.f53599c = imageView;
        this.f53600d = constraintLayout2;
        this.f53601e = constraintLayout3;
        this.f53602f = textView2;
        this.f53603g = recyclerView;
        this.f53604h = textView3;
        this.f53605i = imageView2;
        this.f53606j = imageView3;
        this.f53607k = imageView4;
        this.f53608l = imageView5;
        this.f53609m = imageView6;
        this.f53610n = constraintLayout4;
        this.f53611o = button;
        this.f53612p = textView4;
        this.f53613q = textView5;
        this.f53614r = constraintLayout5;
        this.f53615s = editText;
    }

    @NonNull
    public static c a(@NonNull View view) {
        View view2 = view;
        int i10 = b.h.error_text;
        TextView textView = (TextView) view2.findViewById(i10);
        if (textView != null) {
            i10 = b.h.rate_close_btn;
            ImageView imageView = (ImageView) view2.findViewById(i10);
            if (imageView != null) {
                i10 = b.h.rate_description_card;
                ConstraintLayout constraintLayout = (ConstraintLayout) view2.findViewById(i10);
                if (constraintLayout != null) {
                    i10 = b.h.rate_detail_card;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view2.findViewById(i10);
                    if (constraintLayout2 != null) {
                        i10 = b.h.rate_dissatisfied;
                        TextView textView2 = (TextView) view2.findViewById(i10);
                        if (textView2 != null) {
                            i10 = b.h.rate_parts_rv;
                            RecyclerView recyclerView = (RecyclerView) view2.findViewById(i10);
                            if (recyclerView != null) {
                                i10 = b.h.rate_satisfied;
                                TextView textView3 = (TextView) view2.findViewById(i10);
                                if (textView3 != null) {
                                    i10 = b.h.rate_star_1;
                                    ImageView imageView2 = (ImageView) view2.findViewById(i10);
                                    if (imageView2 != null) {
                                        i10 = b.h.rate_star_2;
                                        ImageView imageView3 = (ImageView) view2.findViewById(i10);
                                        if (imageView3 != null) {
                                            i10 = b.h.rate_star_3;
                                            ImageView imageView4 = (ImageView) view2.findViewById(i10);
                                            if (imageView4 != null) {
                                                i10 = b.h.rate_star_4;
                                                ImageView imageView5 = (ImageView) view2.findViewById(i10);
                                                if (imageView5 != null) {
                                                    i10 = b.h.rate_star_5;
                                                    ImageView imageView6 = (ImageView) view2.findViewById(i10);
                                                    if (imageView6 != null) {
                                                        i10 = b.h.rate_star_card;
                                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) view2.findViewById(i10);
                                                        if (constraintLayout3 != null) {
                                                            i10 = b.h.rate_submit_btn;
                                                            Button button = (Button) view2.findViewById(i10);
                                                            if (button != null) {
                                                                i10 = b.h.rate_subtitle_text;
                                                                TextView textView4 = (TextView) view2.findViewById(i10);
                                                                if (textView4 != null) {
                                                                    i10 = b.h.rate_title_text;
                                                                    TextView textView5 = (TextView) view2.findViewById(i10);
                                                                    if (textView5 != null) {
                                                                        i10 = b.h.suggestions_card;
                                                                        ConstraintLayout constraintLayout4 = (ConstraintLayout) view2.findViewById(i10);
                                                                        if (constraintLayout4 != null) {
                                                                            i10 = b.h.suggestions_text;
                                                                            EditText editText = (EditText) view2.findViewById(i10);
                                                                            if (editText != null) {
                                                                                return new c((ConstraintLayout) view2, textView, imageView, constraintLayout, constraintLayout2, textView2, recyclerView, textView3, imageView2, imageView3, imageView4, imageView5, imageView6, constraintLayout3, button, textView4, textView5, constraintLayout4, editText);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(b.k.iac_layout_function_rate, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53597a;
    }
}
