package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class yb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f86656a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextView f86657b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f86658c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86659d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final PAGView f86660e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LinearLayout f86661f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f86662g;

    private yb(@NonNull LinearLayout linearLayout, @NonNull TPTextView tPTextView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull PAGView pAGView, @NonNull LinearLayout linearLayout2, @NonNull g gVar) {
        this.f86656a = linearLayout;
        this.f86657b = tPTextView;
        this.f86658c = imageView;
        this.f86659d = textView;
        this.f86660e = pAGView;
        this.f86661f = linearLayout2;
        this.f86662g = gVar;
    }

    @NonNull
    public static yb a(@NonNull View view) {
        int i10 = R.id.bottom_tip;
        TPTextView tPTextView = (TPTextView) d.a(view, R.id.bottom_tip);
        if (tPTextView != null) {
            i10 = R.id.device_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.device_iv);
            if (imageView != null) {
                i10 = R.id.more_tip;
                TextView textView = (TextView) d.a(view, R.id.more_tip);
                if (textView != null) {
                    i10 = R.id.pag_view;
                    PAGView pAGView = (PAGView) d.a(view, R.id.pag_view);
                    if (pAGView != null) {
                        i10 = R.id.replace_success_view;
                        LinearLayout linearLayout = (LinearLayout) d.a(view, R.id.replace_success_view);
                        if (linearLayout != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new yb((LinearLayout) view, tPTextView, imageView, textView, pAGView, linearLayout, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static yb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static yb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_re_onboarding_discover, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f86656a;
    }
}
