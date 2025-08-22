package com.tplink.tpm5.component.more.wireless.view;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.request.h;
import com.bumptech.glide.signature.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.wireless.bean.CaptivePortalPreviewBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.glide.a;
import com.tplink.tpm5.util.glide.f;
import gk.t0;
import sb.c;
import sb.d;

public class CaptivePortalPreviewActivity extends BaseActivity {

    /* renamed from: v1  reason: collision with root package name */
    public static final String f71116v1 = "preview_bean";
    private t0 Q = null;
    private CaptivePortalPreviewBean S = null;
    private TextView W = null;
    private int X = 0;
    private int Y = 0;
    private int Z = 0;

    /* renamed from: b1  reason: collision with root package name */
    private int f71117b1 = 0;

    /* renamed from: i1  reason: collision with root package name */
    private c f71118i1;

    private void A2() {
        i2(R.drawable.mp_svg_nav_arrow_start_surface);
        k2(R.string.talkback_back);
        this.Q.f85399h.f22378b.setTitleTextColor(ContextCompat.getColor(this, R.color.tpds_color_on_primary));
        this.Q.f85396e.setOnClickListener(new o3(this));
        this.Q.f85398g.setOnClickListener(new p3(this));
        this.Q.f85397f.setOnClickListener(new q3(this));
        this.Q.f85395d.setOnClickListener(new r3(this));
        this.Q.f85393b.post(new s3(this));
        this.Q.f85394c.post(new t3(this));
        z2();
        v2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.f71118i1 == null) {
            this.f71118i1 = new c();
        }
        if (!this.f71118i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPreviewActivity", "lambda$initView$0", new Object[]{view}))) {
            u2(this.Q.f85396e, 16, 10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f71118i1 == null) {
            this.f71118i1 = new c();
        }
        if (!this.f71118i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPreviewActivity", "lambda$initView$1", new Object[]{view}))) {
            u2(this.Q.f85398g, 16, 9);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f71118i1 == null) {
            this.f71118i1 = new c();
        }
        if (!this.f71118i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPreviewActivity", "lambda$initView$2", new Object[]{view}))) {
            u2(this.Q.f85397f, 4, 3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.f71118i1 == null) {
            this.f71118i1 = new c();
        }
        if (!this.f71118i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPreviewActivity", "lambda$initView$3", new Object[]{view}))) {
            u2(this.Q.f85395d, 9, 20);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2() {
        this.X = this.Q.f85393b.getHeight();
        this.Y = this.Q.f85393b.getWidth();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2() {
        this.Z = this.Q.f85394c.getHeight();
        this.f71117b1 = this.Q.f85394c.getWidth();
    }

    private void t2(int i10, int i11) {
        int i12 = this.Y;
        int i13 = this.X;
        float f10 = (((float) i12) * 1.0f) / ((float) i13);
        float f11 = (((float) i10) * 1.0f) / ((float) i11);
        if (i10 <= i11 || f10 >= f11) {
            i12 = (int) (((float) i13) * f11);
        } else {
            i13 = (int) (((float) i12) / f11);
        }
        ViewGroup.LayoutParams layoutParams = this.Q.f85394c.getLayoutParams();
        int i14 = this.f71117b1;
        if (i12 < i14) {
            layoutParams.width = i12;
            layoutParams.height = (int) (((float) this.Z) * ((((float) i12) * 1.0f) / ((float) i14)));
        } else {
            int i15 = this.Z;
            if (i13 < i15) {
                layoutParams.width = (int) (((float) i14) * ((((float) i13) * 1.0f) / ((float) i15)));
                layoutParams.height = i13;
            } else {
                layoutParams.width = i14;
                layoutParams.height = i15;
            }
        }
        this.Q.f85394c.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.Q.f85393b.getLayoutParams();
        layoutParams2.width = i12;
        layoutParams2.height = i13;
        this.Q.f85393b.setLayoutParams(layoutParams2);
        z2();
    }

    private void u2(TextView textView, int i10, int i11) {
        TextView textView2 = this.W;
        if (textView2 != textView) {
            if (textView2 != null) {
                textView2.setSelected(false);
            }
            this.W = textView;
            textView.setSelected(true);
            t2(i10, i11);
            p.t().m0(i10, i11);
        }
    }

    private void v2() {
        g.g(this.Q.f85396e).g();
        g.g(this.Q.f85398g).g();
        g.g(this.Q.f85397f).g();
        g.g(this.Q.f85395d).g();
    }

    private void w2() {
        com.tplink.tpm5.util.glide.c<Drawable> q02;
        this.Q.f85394c.setVisibility(0);
        if (this.S.isBackgroundCustomSupported()) {
            h hVar = (h) ((h) new h().z0(Integer.MIN_VALUE)).K0(new e(this.S.getBackgroundMd5()));
            if (this.S.getBackgroundBitmap() != null) {
                q02 = a.m(this).l(this.S.getBackgroundBitmap());
            } else if (this.S.getBackgroundUrl() != null) {
                q02 = a.m(this).o(new f(this.S.getBackgroundUrl()));
            }
            q02.a(hVar).u1(this.Q.f85393b);
        } else if (this.S.getBackgroundColor() != null) {
            this.Q.f85393b.setBackgroundColor(this.S.getBackgroundColor().intValue());
        }
        if (this.S.getAllPageDetailBitmap() != null) {
            this.Q.f85394c.setImageBitmap(this.S.getAllPageDetailBitmap());
        }
    }

    private void x2() {
        this.Q.f85394c.setVisibility(8);
        if (this.S.getBackgroundBitmap() != null) {
            a.m(this).y(this.Q.f85393b);
            this.Q.f85393b.setImageBitmap(this.S.getBackgroundBitmap());
            this.Q.f85393b.setBackgroundColor(0);
        }
    }

    private void y2() {
        this.S = ((ij.a) getIntent().getExtras().getBinder(f71116v1)).d();
    }

    private void z2() {
        CaptivePortalPreviewBean captivePortalPreviewBean = this.S;
        if (captivePortalPreviewBean != null) {
            if ("background".equals(captivePortalPreviewBean.getPreviewType())) {
                x2();
            } else if (CaptivePortalPreviewBean.PreviewType.ALL_PAGE.equals(this.S.getPreviewType())) {
                w2();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        A2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        setRequestedOrientation(0);
        t0 c10 = t0.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        ExtensionsKt.f0(this);
        y2();
    }
}
