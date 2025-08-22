package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class ic implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82651a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82652b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f82653c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final PAGView f82654d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82655e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82656f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f82657g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f82658h;

    private ic(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Button button2, @NonNull PAGView pAGView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f82651a = constraintLayout;
        this.f82652b = button;
        this.f82653c = button2;
        this.f82654d = pAGView;
        this.f82655e = textView;
        this.f82656f = textView2;
        this.f82657g = tPTextView;
        this.f82658h = gVar;
    }

    @NonNull
    public static ic a(@NonNull View view) {
        int i10 = R.id.btn_add_another;
        Button button = (Button) d.a(view, R.id.btn_add_another);
        if (button != null) {
            i10 = R.id.btn_done;
            Button button2 = (Button) d.a(view, R.id.btn_done);
            if (button2 != null) {
                i10 = R.id.pag_view;
                PAGView pAGView = (PAGView) d.a(view, R.id.pag_view);
                if (pAGView != null) {
                    i10 = R.id.successful_backup_restore_content;
                    TextView textView = (TextView) d.a(view, R.id.successful_backup_restore_content);
                    if (textView != null) {
                        i10 = R.id.successful_content;
                        TextView textView2 = (TextView) d.a(view, R.id.successful_content);
                        if (textView2 != null) {
                            i10 = R.id.successful_title;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.successful_title);
                            if (tPTextView != null) {
                                i10 = R.id.toolbar;
                                View a10 = d.a(view, R.id.toolbar);
                                if (a10 != null) {
                                    return new ic((ConstraintLayout) view, button, button2, pAGView, textView, textView2, tPTextView, g.a(a10));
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
    public static ic c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ic d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_successful_setup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82651a;
    }
}
