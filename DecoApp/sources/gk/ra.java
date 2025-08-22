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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ra implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84963a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextView f84964b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84965c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f84966d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84967e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84968f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f84969g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f84970h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPIndeterminateProgressButton f84971i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f84972j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f84973k;

    private ra(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextView tPTextView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull g gVar) {
        this.f84963a = constraintLayout;
        this.f84964b = tPTextView;
        this.f84965c = textView;
        this.f84966d = imageView;
        this.f84967e = textView2;
        this.f84968f = textView3;
        this.f84969g = tPConstraintCardView;
        this.f84970h = recyclerView;
        this.f84971i = tPIndeterminateProgressButton;
        this.f84972j = tPConstraintCardView2;
        this.f84973k = gVar;
    }

    @NonNull
    public static ra a(@NonNull View view) {
        int i10 = R.id.backup_setting_title;
        TPTextView tPTextView = (TPTextView) d.a(view, R.id.backup_setting_title);
        if (tPTextView != null) {
            i10 = R.id.device_backup_time;
            TextView textView = (TextView) d.a(view, R.id.device_backup_time);
            if (textView != null) {
                i10 = R.id.device_modal_iv;
                ImageView imageView = (ImageView) d.a(view, R.id.device_modal_iv);
                if (imageView != null) {
                    i10 = R.id.device_network_mac;
                    TextView textView2 = (TextView) d.a(view, R.id.device_network_mac);
                    if (textView2 != null) {
                        i10 = R.id.device_network_name_title;
                        TextView textView3 = (TextView) d.a(view, R.id.device_network_name_title);
                        if (textView3 != null) {
                            i10 = R.id.more_device_cl;
                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.more_device_cl);
                            if (tPConstraintCardView != null) {
                                i10 = R.id.more_device_rv;
                                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.more_device_rv);
                                if (recyclerView != null) {
                                    i10 = R.id.next_button;
                                    TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.next_button);
                                    if (tPIndeterminateProgressButton != null) {
                                        i10 = R.id.one_device_cl;
                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.one_device_cl);
                                        if (tPConstraintCardView2 != null) {
                                            i10 = R.id.toolbar;
                                            View a10 = d.a(view, R.id.toolbar);
                                            if (a10 != null) {
                                                return new ra((ConstraintLayout) view, tPTextView, textView, imageView, textView2, textView3, tPConstraintCardView, recyclerView, tPIndeterminateProgressButton, tPConstraintCardView2, g.a(a10));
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
    public static ra c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ra d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_config_backup_confirm, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84963a;
    }
}
