package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.camerasecurity.view.BlockTimeView;
import com.tplink.tpm5.component.more.camerasecurity.view.CameraTopologyView;
import t1.c;
import t1.d;

public final class o0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84005a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84006b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Layer f84007c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Layer f84008d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f84009e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f84010f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f84011g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final BlockTimeView f84012h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final CameraTopologyView f84013i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f84014j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f84015k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f84016l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f84017m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f84018n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f84019o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPLoadingIndicator f84020p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Button f84021q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPConstraintCardView f84022r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f84023s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final ImageView f84024t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f84025u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPIndeterminateProgressButton f84026v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f84027w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final CameraTopologyView f84028x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPRefreshLayout f84029y;

    private o0(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Layer layer, @NonNull Layer layer2, @NonNull Button button, @NonNull Button button2, @NonNull TPTextView tPTextView, @NonNull BlockTimeView blockTimeView, @NonNull CameraTopologyView cameraTopologyView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull Button button3, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView5, @NonNull ImageView imageView2, @NonNull TextView textView6, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView7, @NonNull CameraTopologyView cameraTopologyView2, @NonNull TPRefreshLayout tPRefreshLayout) {
        this.f84005a = constraintLayout;
        this.f84006b = tPConstraintCardView;
        this.f84007c = layer;
        this.f84008d = layer2;
        this.f84009e = button;
        this.f84010f = button2;
        this.f84011g = tPTextView;
        this.f84012h = blockTimeView;
        this.f84013i = cameraTopologyView;
        this.f84014j = tPConstraintCardView2;
        this.f84015k = textView;
        this.f84016l = imageView;
        this.f84017m = textView2;
        this.f84018n = textView3;
        this.f84019o = textView4;
        this.f84020p = tPLoadingIndicator;
        this.f84021q = button3;
        this.f84022r = tPConstraintCardView3;
        this.f84023s = textView5;
        this.f84024t = imageView2;
        this.f84025u = textView6;
        this.f84026v = tPIndeterminateProgressButton;
        this.f84027w = textView7;
        this.f84028x = cameraTopologyView2;
        this.f84029y = tPRefreshLayout;
    }

    @NonNull
    public static o0 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.block_period_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.block_period_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.cl_home_mode;
            Layer layer = (Layer) d.a(view2, R.id.cl_home_mode);
            if (layer != null) {
                i10 = R.id.cl_local_only;
                Layer layer2 = (Layer) d.a(view2, R.id.cl_local_only);
                if (layer2 != null) {
                    i10 = R.id.home_mode_add_camera_btn;
                    Button button = (Button) d.a(view2, R.id.home_mode_add_camera_btn);
                    if (button != null) {
                        i10 = R.id.home_mode_block_schedule_btn;
                        Button button2 = (Button) d.a(view2, R.id.home_mode_block_schedule_btn);
                        if (button2 != null) {
                            i10 = R.id.home_mode_blocked;
                            TPTextView tPTextView = (TPTextView) d.a(view2, R.id.home_mode_blocked);
                            if (tPTextView != null) {
                                i10 = R.id.home_mode_blocked_time_view;
                                BlockTimeView blockTimeView = (BlockTimeView) d.a(view2, R.id.home_mode_blocked_time_view);
                                if (blockTimeView != null) {
                                    i10 = R.id.home_mode_camera_topology;
                                    CameraTopologyView cameraTopologyView = (CameraTopologyView) d.a(view2, R.id.home_mode_camera_topology);
                                    if (cameraTopologyView != null) {
                                        i10 = R.id.home_mode_cv;
                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.home_mode_cv);
                                        if (tPConstraintCardView2 != null) {
                                            i10 = R.id.home_mode_description;
                                            TextView textView = (TextView) d.a(view2, R.id.home_mode_description);
                                            if (textView != null) {
                                                i10 = R.id.home_mode_iv;
                                                ImageView imageView = (ImageView) d.a(view2, R.id.home_mode_iv);
                                                if (imageView != null) {
                                                    i10 = R.id.home_mode_secondary_title;
                                                    TextView textView2 = (TextView) d.a(view2, R.id.home_mode_secondary_title);
                                                    if (textView2 != null) {
                                                        i10 = R.id.home_mode_title;
                                                        TextView textView3 = (TextView) d.a(view2, R.id.home_mode_title);
                                                        if (textView3 != null) {
                                                            i10 = R.id.home_mode_unblocked;
                                                            TextView textView4 = (TextView) d.a(view2, R.id.home_mode_unblocked);
                                                            if (textView4 != null) {
                                                                i10 = R.id.loading_indicator;
                                                                TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, R.id.loading_indicator);
                                                                if (tPLoadingIndicator != null) {
                                                                    i10 = R.id.local_add_camera_btn;
                                                                    Button button3 = (Button) d.a(view2, R.id.local_add_camera_btn);
                                                                    if (button3 != null) {
                                                                        i10 = R.id.local_only_cv;
                                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.local_only_cv);
                                                                        if (tPConstraintCardView3 != null) {
                                                                            i10 = R.id.local_only_description;
                                                                            TextView textView5 = (TextView) d.a(view2, R.id.local_only_description);
                                                                            if (textView5 != null) {
                                                                                i10 = R.id.local_only_iv;
                                                                                ImageView imageView2 = (ImageView) d.a(view2, R.id.local_only_iv);
                                                                                if (imageView2 != null) {
                                                                                    i10 = R.id.local_only_secondary_title;
                                                                                    TextView textView6 = (TextView) d.a(view2, R.id.local_only_secondary_title);
                                                                                    if (textView6 != null) {
                                                                                        i10 = R.id.local_only_switch_btn;
                                                                                        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, R.id.local_only_switch_btn);
                                                                                        if (tPIndeterminateProgressButton != null) {
                                                                                            i10 = R.id.local_only_title;
                                                                                            TextView textView7 = (TextView) d.a(view2, R.id.local_only_title);
                                                                                            if (textView7 != null) {
                                                                                                i10 = R.id.local_only_topology;
                                                                                                CameraTopologyView cameraTopologyView2 = (CameraTopologyView) d.a(view2, R.id.local_only_topology);
                                                                                                if (cameraTopologyView2 != null) {
                                                                                                    i10 = R.id.refresh_layout;
                                                                                                    TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view2, R.id.refresh_layout);
                                                                                                    if (tPRefreshLayout != null) {
                                                                                                        return new o0((ConstraintLayout) view2, tPConstraintCardView, layer, layer2, button, button2, tPTextView, blockTimeView, cameraTopologyView, tPConstraintCardView2, textView, imageView, textView2, textView3, textView4, tPLoadingIndicator, button3, tPConstraintCardView3, textView5, imageView2, textView6, tPIndeterminateProgressButton, textView7, cameraTopologyView2, tPRefreshLayout);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_camera_security, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84005a;
    }
}
