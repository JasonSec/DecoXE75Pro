package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.core.util.n;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.design.media.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import com.tplink.tpm5.widget.ColorPresetView;
import com.tplink.tpm5.widget.seekbar.ColorSeekBar;
import gk.wm;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

public class CaptivePortalLoginPageSettingFragment extends TPModalBottomSheet {
    public static final String V1 = "background_zoom";

    /* renamed from: b2  reason: collision with root package name */
    public static final String f71096b2 = "login_page_setting_mode";

    /* renamed from: i2  reason: collision with root package name */
    public static final String f71097i2 = "login_page_bean";
    private String X = "title";
    private ColorPresetView Y = null;
    private int Z;

    /* renamed from: b1  reason: collision with root package name */
    private String f71098b1 = null;

    /* renamed from: i1  reason: collision with root package name */
    private g<Intent> f71099i1;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public wm f71100v1 = null;

    /* renamed from: x1  reason: collision with root package name */
    private a0 f71101x1;

    /* renamed from: y1  reason: collision with root package name */
    private sb.c f71102y1;

    class a implements ColorSeekBar.a {
        a() {
        }

        public void a(String str) {
            CaptivePortalLoginPageSettingFragment.this.b3();
        }

        public void b(String str) {
            CaptivePortalLoginPageSettingFragment.this.b3();
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            if (editable.toString().length() < 1 || editable.toString().length() > 32) {
                CaptivePortalLoginPageSettingFragment.this.f71100v1.f86235r.setError((CharSequence) CaptivePortalLoginPageSettingFragment.this.getString(R.string.common_input_length_limit, 1, 32));
                return;
            }
            CaptivePortalLoginPageSettingFragment.this.f71100v1.f86235r.setError((CharSequence) "");
            CaptivePortalLoginPageSettingFragment.this.b3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class c implements TextWatcher {
        c() {
        }

        public void afterTextChanged(Editable editable) {
            if (editable.toString().length() < 1 || editable.toString().length() > 16) {
                CaptivePortalLoginPageSettingFragment.this.f71100v1.f86233p.setError((CharSequence) CaptivePortalLoginPageSettingFragment.this.getString(R.string.common_input_length_limit, 1, 16));
                return;
            }
            CaptivePortalLoginPageSettingFragment.this.f71100v1.f86233p.setError((CharSequence) "");
            CaptivePortalLoginPageSettingFragment.this.b3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$7", new Object[]{view}))) {
            f3(this.f71100v1.f86225h);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$8", new Object[]{view}))) {
            f3(this.f71100v1.f86222e);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$9", new Object[]{view}))) {
            f3(this.f71100v1.f86229l);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null && b10.getExtras() != null) {
            ij.a aVar = (ij.a) b10.getExtras().getBinder(CaptivePortalPictureZoomActivity.V1);
            h3(aVar.a(), aVar.b());
        }
    }

    public static CaptivePortalLoginPageSettingFragment F3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f71096b2, str);
        CaptivePortalLoginPageSettingFragment captivePortalLoginPageSettingFragment = new CaptivePortalLoginPageSettingFragment();
        captivePortalLoginPageSettingFragment.setArguments(bundle);
        return captivePortalLoginPageSettingFragment;
    }

    /* access modifiers changed from: private */
    public void G3() {
        if (getView() != null) {
            int height = getView().getHeight();
            this.Z = height;
            a0 a0Var = this.f71101x1;
            if (a0Var != null) {
                a0Var.g0(new n(this.X, Integer.valueOf(height)));
            }
        }
    }

    private void H3() {
        new c.a(requireActivity()).f(new h2(this)).a();
    }

    /* access modifiers changed from: private */
    public void I3(CaptivePortalBean.LoginPageBean loginPageBean) {
        if (W0() != null) {
            W0().getTitleView().setClickable(false);
        }
        String str = this.X;
        str.hashCode();
        if (str.equals(a0.B)) {
            j3(loginPageBean);
        } else if (!str.equals("background")) {
            n3(loginPageBean);
        } else {
            i3(loginPageBean);
        }
    }

    /* access modifiers changed from: private */
    public void b3() {
        String V = this.f71101x1.V(this.f71100v1.f86220c.getCurrentColor());
        String str = this.X;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1377687758:
                if (str.equals(a0.B)) {
                    c10 = 0;
                    break;
                }
                break;
            case -1332194002:
                if (str.equals("background")) {
                    c10 = 1;
                    break;
                }
                break;
            case 110371416:
                if (str.equals("title")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.f71101x1.Z(V, this.f71100v1.f86233p.getText());
                return;
            case 1:
                this.f71101x1.a0(V);
                return;
            case 2:
                this.f71101x1.j0(V, this.f71100v1.f86235r.getText());
                return;
            default:
                return;
        }
    }

    private int c3() {
        int i10;
        TypedValue typedValue = new TypedValue();
        requireContext().getTheme().resolveAttribute(16843499, typedValue, true);
        int complexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        View inflate = View.inflate(requireContext(), R.layout.sheet_captive_portal_setting, (ViewGroup) null);
        if (a0.B.equals(this.X)) {
            i10 = R.id.login_page_login_btn_setting_cv;
        } else if ("title".equals(this.X)) {
            i10 = R.id.login_page_logo_content_setting_cv;
        } else {
            if ("background".equals(this.X)) {
                inflate.findViewById(R.id.color_picker_seekbar).setVisibility(8);
                i10 = R.id.background_picture_btn;
            }
            inflate.measure(0, 0);
            return inflate.getMeasuredHeight() + complexToDimensionPixelSize;
        }
        inflate.findViewById(i10).setVisibility(0);
        inflate.measure(0, 0);
        return inflate.getMeasuredHeight() + complexToDimensionPixelSize;
    }

    private void d3() {
        CaptivePortalCustomColorSettingFragment captivePortalCustomColorSettingFragment = new CaptivePortalCustomColorSettingFragment();
        if (this.f71098b1 != null) {
            Bundle bundle = new Bundle();
            bundle.putString("color", this.f71098b1);
            captivePortalCustomColorSettingFragment.setArguments(bundle);
        }
        captivePortalCustomColorSettingFragment.P2(new j2(this));
        captivePortalCustomColorSettingFragment.show(getChildFragmentManager(), CaptivePortalCustomColorSettingFragment.class.getName());
    }

    private void e3() {
        H3();
    }

    private void f3(ColorPresetView colorPresetView) {
        ColorPresetView colorPresetView2 = this.Y;
        if (colorPresetView2 != colorPresetView) {
            if (colorPresetView2 != null) {
                colorPresetView2.setColorSelect(false);
            }
            this.Y = colorPresetView;
            colorPresetView.setColorSelect(true);
            if (!(this.Y == this.f71100v1.f86223f && this.f71098b1 == null)) {
                this.f71100v1.f86220c.setColor(this.f71101x1.p(Integer.valueOf(colorPresetView.getColor())));
                b3();
            }
        }
        if (this.Y == this.f71100v1.f86223f) {
            d3();
        } else if (com.tplink.tpm5.util.talkback.b.a(requireContext())) {
            ColorPresetView colorPresetView3 = this.Y;
            colorPresetView3.announceForAccessibility(colorPresetView3.getContentDescription());
        }
    }

    /* access modifiers changed from: private */
    public void g3(Uri uri) {
        if (uri != null) {
            try {
                ParcelFileDescriptor openFileDescriptor = requireContext().getContentResolver().openFileDescriptor(uri, "r");
                long statSize = openFileDescriptor.getStatSize();
                openFileDescriptor.close();
                if (statSize > 10485760) {
                    nk.b.D(getString(R.string.captive_portal_scale_size_limit, getString(R.string.homecare_report_mb_num, String.valueOf(10))), this.f71100v1.getRoot());
                    return;
                }
                Intent intent = new Intent(requireContext(), CaptivePortalPictureZoomActivity.class);
                intent.putExtra(CaptivePortalPictureZoomActivity.f71107b2, uri.toString());
                intent.putExtra(CaptivePortalPictureZoomActivity.f71108i2, V1);
                this.f71099i1.b(intent);
            } catch (IOException e10) {
                td.a.g("captive portal open background image size error:", e10.getMessage());
                nk.b.D(getString(R.string.captive_portal_scale_size_limit, getString(R.string.homecare_report_mb_num, String.valueOf(10))), this.f71100v1.getRoot());
            }
        }
    }

    private void h3(String str, String str2) {
        h2(Boolean.FALSE);
        this.f71101x1.c0(str, str2);
        dismiss();
    }

    private void i3(CaptivePortalBean.LoginPageBean loginPageBean) {
        if (loginPageBean != null && loginPageBean.isBackgroundImageSupport()) {
            this.f71100v1.f86219b.setVisibility(0);
        }
        if (!(loginPageBean == null || loginPageBean.getBackground() == null || !"color".equals(loginPageBean.getBackground().getType()) || loginPageBean.getBackground().getBgColor() == null)) {
            String o10 = this.f71101x1.o(loginPageBean.getBackground().getBgColor());
            k3(o10);
            this.f71100v1.f86220c.setColor(o10);
        }
        this.f71100v1.f86220c.setVisibility(8);
    }

    private void j3(CaptivePortalBean.LoginPageBean loginPageBean) {
        String str;
        TPTextField tPTextField;
        this.f71100v1.f86234q.setVisibility(0);
        if (loginPageBean == null || loginPageBean.getButton() == null || loginPageBean.getButton().getText() == null) {
            tPTextField = this.f71100v1.f86233p;
            str = getString(R.string.common_combine_login);
        } else {
            tPTextField = this.f71100v1.f86233p;
            str = loginPageBean.getButton().getText();
        }
        tPTextField.setText(str);
        if (!(loginPageBean == null || loginPageBean.getButton() == null || loginPageBean.getButton().getBgColor() == null)) {
            String o10 = this.f71101x1.o(loginPageBean.getButton().getBgColor());
            k3(o10);
            this.f71100v1.f86220c.setColor(o10);
        }
        if (this.f71100v1.f86233p.getEditText() != null) {
            this.f71100v1.f86233p.getEditText().setSelection(this.f71100v1.f86233p.getEditText().getText().length());
        }
        this.f71100v1.f86233p.addTextChangedListener(new c());
    }

    private void k3(String str) {
        ColorPresetView colorPresetView;
        String substring = str.substring(2);
        if (substring.equalsIgnoreCase(Integer.toHexString(this.f71100v1.f86230m.getColor()).substring(2))) {
            colorPresetView = this.f71100v1.f86230m;
        } else if (substring.equalsIgnoreCase(Integer.toHexString(this.f71100v1.f86228k.getColor()).substring(2))) {
            colorPresetView = this.f71100v1.f86228k;
        } else if (substring.equalsIgnoreCase(Integer.toHexString(this.f71100v1.f86232o.getColor()).substring(2))) {
            colorPresetView = this.f71100v1.f86232o;
        } else if (substring.equalsIgnoreCase(Integer.toHexString(this.f71100v1.f86224g.getColor()).substring(2))) {
            colorPresetView = this.f71100v1.f86224g;
        } else if (substring.equalsIgnoreCase(Integer.toHexString(this.f71100v1.f86226i.getColor()).substring(2))) {
            colorPresetView = this.f71100v1.f86226i;
        } else if (substring.equalsIgnoreCase(Integer.toHexString(this.f71100v1.f86225h.getColor()).substring(2))) {
            colorPresetView = this.f71100v1.f86225h;
        } else if (substring.equalsIgnoreCase(Integer.toHexString(this.f71100v1.f86222e.getColor()).substring(2))) {
            colorPresetView = this.f71100v1.f86222e;
        } else if (substring.equalsIgnoreCase(Integer.toHexString(this.f71100v1.f86229l.getColor()).substring(2))) {
            colorPresetView = this.f71100v1.f86229l;
        } else if (substring.equalsIgnoreCase(Integer.toHexString(this.f71100v1.f86227j.getColor()).substring(2))) {
            colorPresetView = this.f71100v1.f86227j;
        } else if (substring.equalsIgnoreCase(Integer.toHexString(this.f71100v1.f86231n.getColor()).substring(2))) {
            colorPresetView = this.f71100v1.f86231n;
        } else if (substring.equalsIgnoreCase(Integer.toHexString(this.f71100v1.f86221d.getColor()).substring(2))) {
            colorPresetView = this.f71100v1.f86221d;
        } else {
            ColorPresetView colorPresetView2 = this.f71100v1.f86223f;
            this.Y = colorPresetView2;
            this.f71098b1 = str;
            colorPresetView2.setColorSelect(true);
            this.f71100v1.f86223f.setBackground((Drawable) null);
            ColorPresetView colorPresetView3 = this.f71100v1.f86223f;
            colorPresetView3.setColor(Color.parseColor("#" + this.f71098b1));
            this.f71100v1.f86223f.postInvalidate();
            return;
        }
        this.Y = colorPresetView;
        colorPresetView.setColorSelect(true);
    }

    private void l3() {
        this.f71100v1.f86220c.setOnStateChangeListener(new a());
        this.f71100v1.f86230m.setOnClickListener(new k2(this));
        this.f71100v1.f86228k.setOnClickListener(new o2(this));
        this.f71100v1.f86232o.setOnClickListener(new p2(this));
        this.f71100v1.f86224g.setOnClickListener(new q2(this));
        this.f71100v1.f86226i.setOnClickListener(new r2(this));
        this.f71100v1.f86225h.setOnClickListener(new a2(this));
        this.f71100v1.f86222e.setOnClickListener(new b2(this));
        this.f71100v1.f86229l.setOnClickListener(new c2(this));
        this.f71100v1.f86227j.setOnClickListener(new d2(this));
        this.f71100v1.f86231n.setOnClickListener(new e2(this));
        this.f71100v1.f86221d.setOnClickListener(new l2(this));
        this.f71100v1.f86223f.setOnClickListener(new m2(this));
        this.f71100v1.f86219b.setOnClickListener(new n2(this));
    }

    private void m3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.X = arguments.getString(f71096b2, "title");
        }
        int i10 = a0.B.equals(this.X) ? R.string.common_button : "background".equals(this.X) ? R.string.common_background : R.string.common_title;
        int c32 = c3();
        C2(Integer.valueOf(i10));
        W1(Integer.valueOf(c32));
        Z1(2132017976);
        U1(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.common_close));
        V1(new i2(this));
        S1(Integer.valueOf(R.layout.sheet_captive_portal_setting));
    }

    private void n3(CaptivePortalBean.LoginPageBean loginPageBean) {
        String str;
        TPTextField tPTextField;
        this.f71100v1.f86236s.setVisibility(0);
        if (loginPageBean == null || loginPageBean.getTitle() == null || loginPageBean.getTitle().getText() == null) {
            tPTextField = this.f71100v1.f86235r;
            str = getString(R.string.common_welcome);
        } else {
            tPTextField = this.f71100v1.f86235r;
            str = loginPageBean.getTitle().getText();
        }
        tPTextField.setText(str);
        if (!(loginPageBean == null || loginPageBean.getTitle() == null || loginPageBean.getTitle().getColor() == null)) {
            String o10 = this.f71101x1.o(loginPageBean.getTitle().getColor());
            k3(o10);
            this.f71100v1.f86220c.setColor(o10);
        }
        if (this.f71100v1.f86235r.getEditText() != null) {
            this.f71100v1.f86235r.getEditText().setSelection(this.f71100v1.f86235r.getEditText().getText().length());
        }
        this.f71100v1.f86235r.addTextChangedListener(new b());
    }

    private void o3() {
        this.f71099i1 = registerForActivityResult(new b.n(), new f2(this));
        l3();
        View view = getView();
        if (view != null) {
            view.post(new g2(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(String str) {
        this.f71098b1 = str;
        this.f71100v1.f86223f.setBackground((Drawable) null);
        this.f71100v1.f86220c.setColor(str);
        ColorPresetView colorPresetView = this.f71100v1.f86223f;
        colorPresetView.setColor(Color.parseColor("#" + this.f71098b1));
        this.f71100v1.f86223f.postInvalidate();
        b3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$10", new Object[]{view}))) {
            f3(this.f71100v1.f86227j);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$11", new Object[]{view}))) {
            f3(this.f71100v1.f86231n);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$12", new Object[]{view}))) {
            f3(this.f71100v1.f86221d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$13", new Object[]{view}))) {
            f3(this.f71100v1.f86223f);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$14", new Object[]{view}))) {
            e3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$2", new Object[]{view}))) {
            f3(this.f71100v1.f86230m);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$3", new Object[]{view}))) {
            f3(this.f71100v1.f86228k);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$4", new Object[]{view}))) {
            f3(this.f71100v1.f86232o);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$5", new Object[]{view}))) {
            f3(this.f71100v1.f86224g);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        if (this.f71102y1 == null) {
            this.f71102y1 = new sb.c();
        }
        if (!this.f71102y1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageSettingFragment", "lambda$initColorPickerView$6", new Object[]{view}))) {
            f3(this.f71100v1.f86226i);
        }
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f71100v1 = wm.a(view);
        a0 a0Var = (a0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(a0.class);
        this.f71101x1 = a0Var;
        a0Var.s().j(getViewLifecycleOwner(), new z1(this));
        o3();
    }

    public void onCreate(@androidx.annotation.Nullable Bundle bundle) {
        m3();
        super.onCreate(bundle);
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        this.f71099i1.d();
        a0 a0Var = this.f71101x1;
        if (a0Var != null) {
            a0Var.g0(new n(this.X, Integer.valueOf(-this.Z)));
        }
        super.onDismiss(dialogInterface);
    }
}
