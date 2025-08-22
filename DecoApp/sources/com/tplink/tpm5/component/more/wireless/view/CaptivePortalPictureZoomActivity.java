package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.bean.CaptivePortalImageBean;
import com.tplink.tpm5.component.more.wireless.bean.CaptivePortalPreviewBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.widget.CropImageView;
import gk.s0;
import sb.c;
import sb.d;

public class CaptivePortalPictureZoomActivity extends BaseActivity {
    public static final String V1 = "picture_zoom_base64_data";

    /* renamed from: b2  reason: collision with root package name */
    public static final String f71107b2 = "picture_pick_uri";

    /* renamed from: i2  reason: collision with root package name */
    public static final String f71108i2 = "zoom_mode";
    private String Q = null;
    private String S = null;
    /* access modifiers changed from: private */
    public TextView W = null;
    private int X = 0;
    private int Y = 0;
    private Bitmap Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private MenuItem f71109b1 = null;

    /* renamed from: i1  reason: collision with root package name */
    private int f71110i1 = 1;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public s0 f71111v1 = null;

    /* renamed from: x1  reason: collision with root package name */
    private a0 f71112x1;

    /* renamed from: y1  reason: collision with root package name */
    private c f71113y1;

    class a implements View.OnLayoutChangeListener {
        a() {
        }

        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (CaptivePortalPictureZoomActivity.this.f71111v1.f85158j.getVisibility() == 0) {
                CaptivePortalPictureZoomActivity.this.Q2();
                if (CaptivePortalPictureZoomActivity.this.W != null) {
                    String[] split = CaptivePortalPictureZoomActivity.this.W.getText().toString().split(":");
                    CaptivePortalPictureZoomActivity.this.K2(Integer.parseInt(split[0]), Integer.parseInt(split[1]));
                }
            }
            CaptivePortalPictureZoomActivity.this.f71111v1.f85162n.removeOnLayoutChangeListener(this);
        }
    }

    class b implements CropImageView.a {
        b() {
        }

        public void a() {
            CaptivePortalPictureZoomActivity.this.f71111v1.getRoot().announceForAccessibility(CaptivePortalPictureZoomActivity.this.getString(R.string.captive_portal_crop_zoom_reach_edge_bottom));
        }

        public void b() {
            CaptivePortalPictureZoomActivity.this.f71111v1.getRoot().announceForAccessibility(CaptivePortalPictureZoomActivity.this.getString(R.string.captive_portal_crop_zoom_reach_edge_right));
        }

        public void c() {
            CaptivePortalPictureZoomActivity.this.f71111v1.getRoot().announceForAccessibility(CaptivePortalPictureZoomActivity.this.getString(R.string.captive_portal_crop_zoom_minsize_tip));
        }

        public void d() {
            CaptivePortalPictureZoomActivity.this.f71111v1.getRoot().announceForAccessibility(CaptivePortalPictureZoomActivity.this.getString(R.string.captive_portal_crop_zoom_reach_edge_top));
        }

        public void e() {
            CaptivePortalPictureZoomActivity.this.f71111v1.getRoot().announceForAccessibility(CaptivePortalPictureZoomActivity.this.getString(R.string.captive_portal_crop_zoom_reach_edge_left));
        }
    }

    private void I2(String str, String str2) {
        ij.a aVar = new ij.a();
        aVar.f(str);
        aVar.g(str2);
        Bundle bundle = new Bundle();
        bundle.putBinder(V1, aVar);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        setResult(-1, intent);
        finish();
    }

    private void J2() {
        if (this.Z != null) {
            CaptivePortalPreviewBean captivePortalPreviewBean = new CaptivePortalPreviewBean();
            captivePortalPreviewBean.setPreviewType("background");
            captivePortalPreviewBean.setBackgroundBitmap(this.Z);
            ij.a aVar = new ij.a();
            aVar.i(captivePortalPreviewBean);
            Bundle bundle = new Bundle();
            bundle.putBinder(CaptivePortalPreviewActivity.f71116v1, aVar);
            Intent intent = new Intent(this, CaptivePortalPreviewActivity.class);
            intent.putExtras(bundle);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public void K2(int i10, int i11) {
        int i12 = this.Y;
        int i13 = this.X;
        float f10 = (((float) i12) * 1.0f) / ((float) i13);
        float f11 = (((float) i10) * 1.0f) / ((float) i11);
        if (i10 <= i11 || f10 >= f11) {
            i12 = (int) (((float) i13) * f11);
        } else {
            i13 = (int) (((float) i12) / f11);
        }
        ViewGroup.LayoutParams layoutParams = this.f71111v1.f85158j.getLayoutParams();
        layoutParams.width = i12;
        layoutParams.height = i13;
        this.f71111v1.f85158j.setLayoutParams(layoutParams);
        this.f71111v1.f85158j.setImageBitmap(this.Z);
    }

    private void L2(TextView textView, int i10, int i11) {
        TextView textView2 = this.W;
        if (textView2 != textView) {
            if (textView2 != null) {
                textView2.setSelected(false);
            }
            this.W = textView;
            textView.setSelected(true);
            K2(i10, i11);
        }
    }

    /* access modifiers changed from: private */
    public void M2(CaptivePortalImageBean captivePortalImageBean) {
        String string;
        if (captivePortalImageBean == null) {
            com.tplink.design.dialog.b.m(this, (Integer) null);
        } else if (captivePortalImageBean.getSize() == null) {
            com.tplink.design.dialog.b.d();
            nk.b.D(getString(R.string.common_failed), this.f71111v1.getRoot());
        } else {
            td.a.g("logo_zoom captive portal image size:", String.valueOf(captivePortalImageBean.getSize()));
            com.tplink.design.dialog.b.d();
            if (CaptivePortalLoginPageLogoSettingFragment.f71094i1.equals(this.S)) {
                if (captivePortalImageBean.getSize().longValue() > a0.f71683v) {
                    string = getString(R.string.captive_portal_scale_size_limit, new Object[]{getString(R.string.homecare_report_kb_num, new Object[]{String.valueOf(500)})});
                }
                I2(captivePortalImageBean.getBase64Data(), captivePortalImageBean.getImageMd5());
                return;
            }
            if (CaptivePortalLoginPageSettingFragment.V1.equals(this.S) && captivePortalImageBean.getSize().longValue() > 2097152) {
                string = getString(R.string.captive_portal_scale_size_limit, new Object[]{getString(R.string.homecare_report_mb_num, new Object[]{String.valueOf(2)})});
            }
            I2(captivePortalImageBean.getBase64Data(), captivePortalImageBean.getImageMd5());
            return;
            nk.b.D(string, this.f71111v1.getRoot());
        }
    }

    private void N2() {
        g.g(this.f71111v1.f85159k).g().f(new z2(this));
        g.g(this.f71111v1.f85161m).g().f(new a3(this));
        g.g(this.f71111v1.f85160l).g().f(new b3(this));
        g.g(this.f71111v1.f85156h).g().f(new c3(this));
        g.g(this.f71111v1.f85164p).r(new d3(this)).h(new e3(this));
        this.f71111v1.f85164p.setCropZoomListener(new b());
    }

    private void O2(int i10, int i11) {
        String str = this.Q;
        if (str != null) {
            this.f71111v1.f85164p.s(Uri.parse(str), i10, i11);
        }
    }

    private void P2() {
        Intent intent = getIntent();
        if (intent != null) {
            this.Q = intent.getStringExtra(f71107b2);
            this.S = intent.getStringExtra(f71108i2);
        }
    }

    /* access modifiers changed from: private */
    public void Q2() {
        this.X = this.f71111v1.f85162n.getHeight();
        this.Y = this.f71111v1.f85162n.getWidth();
        ViewGroup.LayoutParams layoutParams = this.f71111v1.f85158j.getLayoutParams();
        layoutParams.width = this.Y;
        layoutParams.height = this.X;
        this.f71111v1.f85158j.setLayoutParams(layoutParams);
    }

    private void R2() {
        int i10;
        l2(R.string.captive_portal_picture_move_zoom);
        this.f71110i1 = getResources().getConfiguration().orientation;
        i2(R.drawable.mp_svg_nav_arrow_start_surface);
        k2(R.string.talkback_back);
        int i11 = 9;
        if (CaptivePortalLoginPageLogoSettingFragment.f71094i1.equals(this.S)) {
            this.f71111v1.f85163o.setVisibility(8);
            this.f71111v1.f85155g.setVisibility(8);
            this.f71111v1.f85151c.setVisibility(8);
            i11 = 16;
            i10 = 9;
        } else if (CaptivePortalLoginPageSettingFragment.V1.equals(this.S)) {
            this.f71111v1.f85163o.setVisibility(0);
            this.f71111v1.f85155g.setVisibility(0);
            this.f71111v1.f85151c.setVisibility(0);
            i10 = 20;
        } else {
            i11 = 5;
            i10 = 5;
        }
        O2(i11, i10);
        this.f71111v1.f85153e.setSelected(true);
        this.f71111v1.f85153e.setOnClickListener(new f3(this));
        this.f71111v1.f85152d.setOnClickListener(new g3(this));
        this.f71111v1.f85150b.setOnClickListener(new h3(this));
        this.f71111v1.f85154f.setOnClickListener(new i3(this));
        this.f71111v1.f85163o.setSelected(true);
        this.f71111v1.f85163o.setOnClickListener(new j3(this));
        this.f71111v1.f85155g.setOnClickListener(new k3(this));
        this.f71111v1.f85159k.setOnClickListener(new l3(this));
        this.f71111v1.f85161m.setOnClickListener(new m3(this));
        this.f71111v1.f85160l.setOnClickListener(new n3(this));
        this.f71111v1.f85156h.setOnClickListener(new y2(this));
        N2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean S2() {
        return Boolean.valueOf(this.f71111v1.f85159k.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean T2() {
        return Boolean.valueOf(this.f71111v1.f85161m.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean U2() {
        return Boolean.valueOf(this.f71111v1.f85160l.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean V2() {
        return Boolean.valueOf(this.f71111v1.f85156h.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W2() {
        return getString(R.string.captive_portal_crop_zoom_label);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String X2() {
        return getString(R.string.captive_portal_crop_zoom_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        if (this.f71113y1 == null) {
            this.f71113y1 = new c();
        }
        if (!this.f71113y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPictureZoomActivity", "lambda$initView$0", new Object[]{view})) && !this.f71111v1.f85153e.isSelected()) {
            this.f71111v1.f85153e.setSelected(true);
            this.f71111v1.f85152d.setSelected(false);
            O2(9, 20);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        if (this.f71113y1 == null) {
            this.f71113y1 = new c();
        }
        if (!this.f71113y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPictureZoomActivity", "lambda$initView$1", new Object[]{view})) && !this.f71111v1.f85152d.isSelected()) {
            this.f71111v1.f85152d.setSelected(true);
            this.f71111v1.f85153e.setSelected(false);
            O2(4, 3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.f71113y1 == null) {
            this.f71113y1 = new c();
        }
        if (!this.f71113y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPictureZoomActivity", "lambda$initView$2", new Object[]{view}))) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.f71113y1 == null) {
            this.f71113y1 = new c();
        }
        if (!this.f71113y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPictureZoomActivity", "lambda$initView$3", new Object[]{view}))) {
            i3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        if (this.f71113y1 == null) {
            this.f71113y1 = new c();
        }
        if (!this.f71113y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPictureZoomActivity", "lambda$initView$4", new Object[]{view})) && !this.f71111v1.f85163o.isSelected()) {
            l2(R.string.captive_portal_picture_move_zoom);
            this.f71111v1.f85163o.setSelected(true);
            this.f71111v1.f85155g.setSelected(false);
            TextView textView = this.W;
            if (textView != null) {
                textView.setSelected(false);
                this.W = null;
            }
            this.f71111v1.f85164p.setVisibility(0);
            this.f71111v1.f85158j.setVisibility(4);
            this.f71111v1.f85151c.setVisibility(0);
            MenuItem menuItem = this.f71109b1;
            if (menuItem != null) {
                menuItem.setVisible(false);
            }
            this.f71111v1.f85157i.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(View view) {
        if (this.f71113y1 == null) {
            this.f71113y1 = new c();
        }
        if (!this.f71113y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPictureZoomActivity", "lambda$initView$5", new Object[]{view})) && !this.f71111v1.f85155g.isSelected()) {
            l2(R.string.captive_portal_picture_preview);
            this.f71111v1.f85155g.setSelected(true);
            this.f71111v1.f85163o.setSelected(false);
            Bitmap clipRectImage = this.f71111v1.f85164p.getClipRectImage();
            this.Z = clipRectImage;
            this.f71111v1.f85158j.setImageBitmap(clipRectImage);
            this.f71111v1.f85164p.setVisibility(4);
            this.f71111v1.f85158j.setVisibility(0);
            MenuItem menuItem = this.f71109b1;
            if (menuItem != null) {
                menuItem.setVisible(true);
            }
            this.f71111v1.f85157i.setVisibility(0);
            this.f71111v1.f85151c.setVisibility(8);
            Q2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view) {
        if (this.f71113y1 == null) {
            this.f71113y1 = new c();
        }
        if (!this.f71113y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPictureZoomActivity", "lambda$initView$6", new Object[]{view}))) {
            L2(this.f71111v1.f85159k, 9, 20);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(View view) {
        if (this.f71113y1 == null) {
            this.f71113y1 = new c();
        }
        if (!this.f71113y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPictureZoomActivity", "lambda$initView$7", new Object[]{view}))) {
            L2(this.f71111v1.f85161m, 4, 3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        if (this.f71113y1 == null) {
            this.f71113y1 = new c();
        }
        if (!this.f71113y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPictureZoomActivity", "lambda$initView$8", new Object[]{view}))) {
            L2(this.f71111v1.f85160l, 16, 9);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        if (this.f71113y1 == null) {
            this.f71113y1 = new c();
        }
        if (!this.f71113y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalPictureZoomActivity", "lambda$initView$9", new Object[]{view}))) {
            L2(this.f71111v1.f85156h, 16, 10);
        }
    }

    private void i3() {
        Bitmap clipRectImage = this.f71111v1.f85164p.getClipRectImage();
        this.Z = clipRectImage;
        if (clipRectImage != null) {
            this.f71112x1.W(clipRectImage, this.S);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        a0 a0Var = (a0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(a0.class);
        this.f71112x1 = a0Var;
        a0Var.B().j(this, new x2(this));
        R2();
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i10 = configuration.orientation;
        if (i10 != this.f71110i1) {
            this.f71110i1 = i10;
            this.f71111v1.f85162n.addOnLayoutChangeListener(new a());
            this.f71111v1.f85162n.invalidate();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_landspace_preview, menu);
        MenuItem item = menu.getItem(0);
        this.f71109b1 = item;
        item.setVisible(false);
        return true;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.Z;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.Z.recycle();
            this.Z = null;
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        } else if (menuItem.getItemId() != R.id.common_preview) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            J2();
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        s0 c10 = s0.c(getLayoutInflater());
        this.f71111v1 = c10;
        setContentView((View) c10.getRoot());
        ExtensionsKt.f0(this);
        P2();
    }
}
