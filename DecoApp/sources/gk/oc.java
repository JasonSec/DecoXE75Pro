package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class oc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84177a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84178b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f84179c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f84180d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final PAGView f84181e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageButton f84182f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f84183g;

    private oc(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPTextView tPTextView, @NonNull PAGView pAGView, @NonNull ImageButton imageButton, @NonNull g gVar) {
        this.f84177a = constraintLayout;
        this.f84178b = textView;
        this.f84179c = tPUnderlineButton;
        this.f84180d = tPTextView;
        this.f84181e = pAGView;
        this.f84182f = imageButton;
        this.f84183g = gVar;
    }

    @NonNull
    public static oc a(@NonNull View view) {
        int i10 = R.id.guide_description;
        TextView textView = (TextView) d.a(view, R.id.guide_description);
        if (textView != null) {
            i10 = R.id.guide_description_2;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.guide_description_2);
            if (tPUnderlineButton != null) {
                i10 = R.id.guide_title;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.guide_title);
                if (tPTextView != null) {
                    i10 = R.id.pag_view;
                    PAGView pAGView = (PAGView) d.a(view, R.id.pag_view);
                    if (pAGView != null) {
                        i10 = R.id.primary_button;
                        ImageButton imageButton = (ImageButton) d.a(view, R.id.primary_button);
                        if (imageButton != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new oc((ConstraintLayout) view, textView, tPUnderlineButton, tPTextView, pAGView, imageButton, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static oc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static oc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_unplug_outdoor_suit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84177a;
    }
}
