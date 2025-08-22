package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ta implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85464a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextView f85465b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85466c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85467d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f85468e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f85469f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f85470g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f85471h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f85472i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f85473j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f85474k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f85475l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f85476m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final g f85477n;

    private ta(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull ImageView imageView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView3, @NonNull TextView textView5, @NonNull ImageView imageView4, @NonNull g gVar) {
        this.f85464a = constraintLayout;
        this.f85465b = tPTextView;
        this.f85466c = tPConstraintCardView;
        this.f85467d = textView;
        this.f85468e = imageView;
        this.f85469f = textView2;
        this.f85470g = imageView2;
        this.f85471h = tPConstraintCardView2;
        this.f85472i = textView3;
        this.f85473j = textView4;
        this.f85474k = imageView3;
        this.f85475l = textView5;
        this.f85476m = imageView4;
        this.f85477n = gVar;
    }

    @NonNull
    public static ta a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.backup_title;
        TPTextView tPTextView = (TPTextView) d.a(view2, R.id.backup_title);
        if (tPTextView != null) {
            i10 = R.id.create_cl;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.create_cl);
            if (tPConstraintCardView != null) {
                i10 = R.id.create_content;
                TextView textView = (TextView) d.a(view2, R.id.create_content);
                if (textView != null) {
                    i10 = R.id.create_iv;
                    ImageView imageView = (ImageView) d.a(view2, R.id.create_iv);
                    if (imageView != null) {
                        i10 = R.id.create_title;
                        TextView textView2 = (TextView) d.a(view2, R.id.create_title);
                        if (textView2 != null) {
                            i10 = R.id.create_title_iv;
                            ImageView imageView2 = (ImageView) d.a(view2, R.id.create_title_iv);
                            if (imageView2 != null) {
                                i10 = R.id.restore_cl;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.restore_cl);
                                if (tPConstraintCardView2 != null) {
                                    i10 = R.id.restore_content1;
                                    TextView textView3 = (TextView) d.a(view2, R.id.restore_content1);
                                    if (textView3 != null) {
                                        i10 = R.id.restore_content2;
                                        TextView textView4 = (TextView) d.a(view2, R.id.restore_content2);
                                        if (textView4 != null) {
                                            i10 = R.id.restore_iv;
                                            ImageView imageView3 = (ImageView) d.a(view2, R.id.restore_iv);
                                            if (imageView3 != null) {
                                                i10 = R.id.restore_title;
                                                TextView textView5 = (TextView) d.a(view2, R.id.restore_title);
                                                if (textView5 != null) {
                                                    i10 = R.id.restore_title_iv;
                                                    ImageView imageView4 = (ImageView) d.a(view2, R.id.restore_title_iv);
                                                    if (imageView4 != null) {
                                                        i10 = R.id.toolbar;
                                                        View a10 = d.a(view2, R.id.toolbar);
                                                        if (a10 != null) {
                                                            return new ta((ConstraintLayout) view2, tPTextView, tPConstraintCardView, textView, imageView, textView2, imageView2, tPConstraintCardView2, textView3, textView4, imageView3, textView5, imageView4, g.a(a10));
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
    public static ta c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ta d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_config_backup_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85464a;
    }
}
