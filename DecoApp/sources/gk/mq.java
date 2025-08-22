package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class mq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83791a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f83792b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83793c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f83794d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final PAGView f83795e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ViewStub f83796f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f83797g;

    private mq(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull PAGView pAGView, @NonNull ViewStub viewStub, @NonNull TPTextView tPTextView) {
        this.f83791a = constraintLayout;
        this.f83792b = button;
        this.f83793c = textView;
        this.f83794d = imageView;
        this.f83795e = pAGView;
        this.f83796f = viewStub;
        this.f83797g = tPTextView;
    }

    @NonNull
    public static mq a(@NonNull View view) {
        int i10 = R.id.connect_button;
        Button button = (Button) d.a(view, R.id.connect_button);
        if (button != null) {
            i10 = R.id.content_tv;
            TextView textView = (TextView) d.a(view, R.id.content_tv);
            if (textView != null) {
                i10 = R.id.guide_image;
                ImageView imageView = (ImageView) d.a(view, R.id.guide_image);
                if (imageView != null) {
                    i10 = R.id.pag_view;
                    PAGView pAGView = (PAGView) d.a(view, R.id.pag_view);
                    if (pAGView != null) {
                        i10 = R.id.sync_setting_error_page;
                        ViewStub viewStub = (ViewStub) d.a(view, R.id.sync_setting_error_page);
                        if (viewStub != null) {
                            i10 = R.id.title_tv;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                            if (tPTextView != null) {
                                return new mq((ConstraintLayout) view, button, textView, imageView, pAGView, viewStub, tPTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static mq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_sync_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83791a;
    }
}
