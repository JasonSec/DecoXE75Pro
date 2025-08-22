package com.tplink.tpm5.component.more.firmware.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.security.homeshield.view.FSecurePrivacyPolicyFragment;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.indicator.TPWaveBallProgressIndicator;
import com.tplink.design.indicator.TPWaveBallProgressView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.UpdateProgressBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.UpdateTimeBean;
import com.tplink.tpm5.component.more.firmware.viewmodel.e0;
import com.tplink.tpm5.component.more.firmware.viewmodel.i;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.SpanUtils;
import com.tplink.tpm5.util.spannable.d;
import dagger.hilt.android.AndroidEntryPoint;
import gk.x9;
import java.util.List;
import sb.c;
import x2.b;

@AndroidEntryPoint
public class FirmwareFragment extends s0<x9> {
    private static final String B = "FirmwareFragment";
    private static final String C = "pag/firmware/firmware_check.pag";
    public static final int D = 20;
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 3;
    public static final int H = 4;
    public static final int I = 5;
    public static final int J = 6;
    public static final int K = 7;
    public static final int L = 8;
    public static final int M = 9;
    private c A;

    /* renamed from: q  reason: collision with root package name */
    private int f62916q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f62917r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f62918s = true;

    /* renamed from: t  reason: collision with root package name */
    private int f62919t = 1;

    /* renamed from: u  reason: collision with root package name */
    private boolean f62920u = false;

    /* renamed from: v  reason: collision with root package name */
    private e0 f62921v;

    /* renamed from: w  reason: collision with root package name */
    private i f62922w;

    /* renamed from: x  reason: collision with root package name */
    private x9 f62923x;

    /* renamed from: y  reason: collision with root package name */
    private a f62924y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f62925z;

    public interface a {
        void a(boolean z10);
    }

    private void A2() {
        this.f62921v.F().k(new l0(this));
        this.f62921v.M().j(getViewLifecycleOwner(), new m0(this));
        this.f62921v.C().j(getViewLifecycleOwner(), new n0(this));
        this.f62921v.T().j(getViewLifecycleOwner(), new o0(this));
        this.f62921v.U().j(getViewLifecycleOwner(), new p0(this));
        this.f62921v.G().j(getViewLifecycleOwner(), new s(this));
        this.f62921v.H().j(getViewLifecycleOwner(), new t(this));
        this.f62921v.D().j(getViewLifecycleOwner(), new u(this));
    }

    private void B2() {
        if (isAdded()) {
            String name = FirmwareAutoUpgradeContainerFragment.class.getName();
            Fragment s02 = getChildFragmentManager().s0(name);
            if (s02 == null || !s02.isAdded()) {
                new FirmwareAutoUpgradeContainerFragment().show(getChildFragmentManager(), name);
            }
        }
    }

    private void C2() {
        new b(requireContext()).m(R.string.firmware_download_notice).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_download, new v(this)).O();
    }

    private void D2() {
        y2(true);
        this.f62923x.f86390e.f85033d.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.svg_cross_circle_error_40_40, 0, 0);
        this.f62923x.f86390e.f85033d.setText(R.string.firmware_download_fail);
        this.f62923x.f86390e.f85031b.setVisibility(0);
        this.f62923x.f86390e.f85032c.setVisibility(8);
        if (!this.f62920u) {
            this.f62923x.f86390e.f85034e.setVisibility(8);
        }
    }

    private void E2() {
        td.a.e(B, "latestFirmObserver download");
        this.f62923x.f86389d.f83929h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.svg_info_circle, 0, 0);
        if (this.f62920u) {
            this.f62923x.f86389d.f83929h.setText(R.string.firmware_update_available);
            this.f62923x.f86389d.f83925d.setText(this.f62921v.h0() ? R.string.common_install : R.string.download_firmware);
        } else {
            this.f62923x.f86389d.f83929h.setText(R.string.firmware_update_tip);
            this.f62923x.f86389d.f83925d.setOnClickListener(new w(this));
        }
        this.f62923x.f86389d.f83924c.setVisibility((!this.f62921v.g0() || (this.f62922w.o() && this.f62920u)) ? 8 : 0);
        this.f62923x.f86389d.f83924c.setText(this.f62922w.o() ? R.string.firmware_auto_update_guide_tip : R.string.firmware_auto_update_enable_tip);
        this.f62923x.f86389d.f83923b.setVisibility(this.f62922w.o() ? 0 : 8);
        if (this.f62921v.y()) {
            this.f62923x.f86389d.f83925d.setVisibility(8);
            this.f62923x.f86389d.f83927f.setVisibility(0);
        } else {
            this.f62923x.f86389d.f83925d.setVisibility(0);
            this.f62923x.f86389d.f83927f.setVisibility(8);
        }
        S1(4);
    }

    private void F2() {
        td.a.e(B, "latestFirmObserver downloaded");
        this.f62917r = true;
        this.f62923x.f86389d.f83929h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.svg_info_circle, 0, 0);
        this.f62923x.f86389d.f83924c.setVisibility(8);
        this.f62923x.f86389d.f83923b.setVisibility(8);
        if (this.f62920u) {
            this.f62923x.f86389d.f83929h.setText(R.string.firmware_downloaded_available);
            this.f62923x.f86389d.f83925d.setText(R.string.common_install);
        } else {
            this.f62923x.f86389d.f83929h.setText(R.string.firmware_update_tip);
            this.f62923x.f86389d.f83925d.setOnClickListener(new k0(this));
        }
        if (this.f62921v.y()) {
            this.f62923x.f86389d.f83925d.setVisibility(8);
            this.f62923x.f86389d.f83927f.setVisibility(0);
        } else {
            this.f62923x.f86389d.f83925d.setVisibility(0);
            this.f62923x.f86389d.f83927f.setVisibility(8);
        }
        S1(5);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x003c, code lost:
        S1(r5);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void G2(java.lang.Integer r5) {
        /*
            r4 = this;
            java.lang.String r0 = B
            java.lang.String r1 = "latestFirmObserver onChanged"
            td.a.e(r0, r1)
            r1 = 2
            java.lang.String r2 = "latestFirmObserver fail"
            if (r5 == 0) goto L_0x004c
            java.lang.String r3 = "latestFirmObserver success"
            td.a.e(r0, r3)
            int r5 = r5.intValue()
            switch(r5) {
                case 2: goto L_0x004c;
                case 3: goto L_0x0048;
                case 4: goto L_0x0044;
                case 5: goto L_0x0040;
                case 6: goto L_0x0036;
                case 7: goto L_0x002f;
                case 8: goto L_0x0020;
                case 9: goto L_0x0019;
                default: goto L_0x0018;
            }
        L_0x0018:
            goto L_0x0052
        L_0x0019:
            r4.M2()
            r4.B2()
            goto L_0x0052
        L_0x0020:
            r4.N2()
            sk.c r5 = sk.c.k()
            java.lang.String r0 = "CategoryFirmware"
            java.lang.String r1 = "ActionCheckFailed"
            r5.u(r0, r1)
            goto L_0x0052
        L_0x002f:
            java.lang.String r5 = "latestFirmObserver install"
            td.a.e(r0, r5)
            r5 = 7
            goto L_0x003c
        L_0x0036:
            java.lang.String r5 = "latestFirmObserver downloading"
            td.a.e(r0, r5)
            r5 = 6
        L_0x003c:
            r4.S1(r5)
            goto L_0x0052
        L_0x0040:
            r4.F2()
            goto L_0x0052
        L_0x0044:
            r4.E2()
            goto L_0x0052
        L_0x0048:
            r4.M2()
            goto L_0x0052
        L_0x004c:
            td.a.e(r0, r2)
            r4.S1(r1)
        L_0x0052:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.firmware.view.FirmwareFragment.G2(java.lang.Integer):void");
    }

    private void H2() {
        FSecurePrivacyPolicyFragment H3 = FSecurePrivacyPolicyFragment.H3(false, "ActionUpdateFirmware");
        H3.show(getChildFragmentManager(), "showFsecurePpSheet");
        H3.I3(new i0(this));
    }

    private void I2() {
        new b(requireContext()).m(R.string.firmware_install_notice).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_install, new c0(this)).O();
    }

    private void J2() {
        y2(true);
        this.f62923x.f86392g.f84466f.setAnimation("lottie/firmware/firmware_install_fail.json");
        this.f62923x.f86392g.f84466f.A();
        this.f62923x.f86392g.f84463c.setVisibility(8);
        this.f62923x.f86392g.f84464d.setVisibility(4);
        this.f62923x.f86392g.f84470j.setText(R.string.firmware_update_fail_download);
        this.f62923x.f86392g.f84462b.setVisibility(0);
    }

    private void K2() {
        y2(true);
        this.f62923x.f86392g.f84466f.setAnimation("lottie/firmware/firmware_install_success.json");
        this.f62923x.f86392g.f84466f.A();
        this.f62923x.f86392g.f84463c.setVisibility(8);
        this.f62923x.f86392g.f84464d.setVisibility(4);
    }

    private void L2(UpdateTimeBean updateTimeBean) {
        this.f62923x.f86392g.f84470j.setText(R.string.firmware_installing);
        this.f62923x.f86392g.f84463c.setVisibility(8);
        int i10 = 0;
        this.f62923x.f86392g.f84464d.setVisibility(0);
        this.f62923x.f86392g.f84466f.setImageDrawable((Drawable) null);
        this.f62923x.f86392g.f84462b.setVisibility(8);
        int upgradeTime = updateTimeBean.getUpgradeTime();
        this.f62916q = this.f62921v.d0() ? updateTimeBean.getRebootTime() + 20 : updateTimeBean.getRebootTime();
        int syncTime = updateTimeBean.getSyncTime();
        boolean z10 = this.f62921v.i0() && syncTime > 0;
        int i11 = this.f62916q + upgradeTime;
        if (z10) {
            i10 = syncTime;
        }
        int i12 = i11 + i10;
        this.f62923x.f86392g.f84465e.setMax(i12);
        this.f62921v.F0(i12, upgradeTime, this.f62916q);
        if (z10) {
            td.a.e(B, "startInstall getFwSync");
            this.f62921v.K();
        }
    }

    private void M2() {
        int i10;
        TextView textView;
        td.a.e(B, "latestFirmObserver no update");
        K2();
        S1(3);
        this.f62923x.f86389d.f83927f.setVisibility(8);
        this.f62923x.f86389d.f83929h.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.svg_hook_circle_highlight, 0, 0);
        this.f62923x.f86389d.f83924c.setVisibility(8);
        this.f62923x.f86389d.f83923b.setVisibility(8);
        if (this.f62920u) {
            this.f62923x.f86389d.f83925d.setVisibility(8);
            textView = this.f62923x.f86389d.f83929h;
            i10 = R.string.firmware_update_up_to_date;
        } else {
            this.f62923x.f86389d.f83925d.setVisibility(0);
            this.f62923x.f86389d.f83925d.setText(R.string.biometric_complete);
            this.f62923x.f86389d.f83925d.setOnClickListener(new j0(this));
            textView = this.f62923x.f86389d.f83929h;
            i10 = R.string.firmware_update_success_tip;
        }
        textView.setText(i10);
    }

    private void N2() {
        td.a.e(B, "showSyncFail fail list");
        y2(true);
        S1(8);
    }

    private void O2(boolean z10) {
        int i10 = 0;
        this.f62923x.f86387b.f85506b.setVisibility(z10 ? 8 : 0);
        if ((this.f62921v.F().f() != null ? this.f62921v.F().f().intValue() : 1) == 4) {
            this.f62923x.f86389d.f83924c.setVisibility((z10 || !this.f62920u) ? 0 : 8);
            TPCheckbox tPCheckbox = this.f62923x.f86389d.f83923b;
            if (z10) {
                i10 = 8;
            }
            tPCheckbox.setVisibility(i10);
            return;
        }
        this.f62923x.f86389d.f83924c.setVisibility(8);
        this.f62923x.f86389d.f83923b.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void P2(AutoUpdateBean autoUpdateBean) {
        if (autoUpdateBean != null && autoUpdateBean.getEnableAutoUpdate() != null) {
            boolean equals = Boolean.TRUE.equals(autoUpdateBean.getEnableAutoUpdate());
            this.f62923x.f86387b.f85508d.getContent().setText(equals ? R.string.common_enabled : R.string.common_disabled);
            O2(equals);
        }
    }

    /* access modifiers changed from: private */
    public void Q2(List<gh.a> list) {
        View view;
        if (list == null || list.isEmpty()) {
            td.a.e(B, "fw list empty");
            this.f62923x.f86389d.f83928g.setVisibility(8);
            view = this.f62923x.f86388c.f84759g;
        } else {
            td.a.e(B, "fw list");
            this.f62923x.f86389d.f83928g.setVisibility(0);
            this.f62923x.f86389d.f83928g.setAdapter(new com.tplink.tpm5.component.more.firmware.adapter.a(list, this.f62920u));
            this.f62923x.f86388c.f84759g.setVisibility(0);
            if (this.f62920u) {
                this.f62923x.f86388c.f84759g.setAdapter(new com.tplink.tpm5.component.more.firmware.adapter.a(list, false));
                this.f62923x.f86392g.f84469i.setText(this.f62921v.L());
            }
            this.f62923x.f86389d.f83925d.setText(list.size() > 1 ? R.string.firmware_update_all : R.string.update_now_tip);
            this.f62923x.f86388c.f84759g.setAdapter(new com.tplink.tpm5.component.more.firmware.adapter.b(this.f62921v.R(), list, new x(this)));
            view = this.f62923x.f86388c.f84760h;
        }
        view.setVisibility(8);
        this.f62923x.f86392g.f84469i.setText(this.f62921v.L());
    }

    /* access modifiers changed from: private */
    public void R2(Integer num) {
        if (num != null) {
            if (num.intValue() <= this.f62916q) {
                this.f62923x.f86392g.f84470j.setText(R.string.firmware_update_rebooting);
            }
            this.f62923x.f86392g.f84468h.setText(W1(num.intValue()));
            this.f62923x.f86392g.f84465e.setProgress(num.intValue());
            this.f62923x.f86392g.f84467g.setContentDescription(g.s(getString(R.string.firmware_upgrade_remain_time), W1(num.intValue())));
        }
    }

    private void S1(int i10) {
        ConstraintLayout constraintLayout;
        if (this.f62919t != i10) {
            this.f62919t = i10;
            this.f62923x.f86391f.getRoot().setVisibility(8);
            this.f62923x.f86391f.f84214b.stop();
            this.f62923x.f86394i.getRoot().setVisibility(8);
            this.f62923x.f86389d.getRoot().setVisibility(8);
            this.f62923x.f86390e.getRoot().setVisibility(8);
            this.f62923x.f86392g.getRoot().setVisibility(8);
            this.f62923x.f86388c.getRoot().setVisibility(8);
            this.f62923x.f86387b.getRoot().setVisibility(8);
            this.f62921v.C0(i10 == 6 || i10 == 7);
            switch (i10) {
                case 1:
                    this.f62923x.f86391f.getRoot().setVisibility(0);
                    this.f62923x.f86391f.f84214b.play();
                    return;
                case 2:
                    constraintLayout = this.f62923x.f86394i.getRoot();
                    break;
                case 3:
                case 4:
                case 5:
                    this.f62923x.f86389d.getRoot().setVisibility(0);
                    this.f62923x.f86389d.getRoot().scrollTo(0, 0);
                    if (!this.f62921v.g0() || !this.f62920u) {
                        return;
                    }
                case 6:
                    this.f62923x.f86390e.getRoot().setVisibility(0);
                    if (!this.f62921v.g0() || !this.f62920u) {
                        return;
                    }
                case 7:
                    constraintLayout = this.f62923x.f86392g.getRoot();
                    break;
                case 8:
                    constraintLayout = this.f62923x.f86388c.getRoot();
                    break;
                default:
                    return;
            }
            constraintLayout = this.f62923x.f86387b.getRoot();
            constraintLayout.setVisibility(0);
        }
    }

    private void T1() {
        if (this.f62921v.e0() && !this.f62925z) {
            H2();
        } else if (this.f62917r || this.f62921v.h0()) {
            if (this.f62920u) {
                I2();
            } else {
                x2();
            }
        } else if (this.f62920u) {
            C2();
        } else {
            w2();
        }
    }

    private SpannableString U1() {
        return d.H().p(requireContext(), R.string.firmware_upgrade_fail_tip_3_auto_new, getString(R.string.firmware_auto_update), true, nk.b.r(requireActivity()), nk.b.u(requireActivity()), new r(this));
    }

    private static String V1(int i10) {
        if (i10 >= 10) {
            return Integer.toString(i10);
        }
        return "0" + i10;
    }

    private static String W1(int i10) {
        int i11 = i10 / 3600;
        return V1(i11) + ":" + V1((i10 - (i11 * 3600)) / 60) + ":" + V1(i10 % 60);
    }

    private SpannableString X1(boolean z10) {
        return d.H().p(requireContext(), z10 ? R.string.firmware_upgrade_fail_tip_4 : R.string.firmware_upgrade_fail_faq_tip_3, getString(R.string.network_unreachable_faq), true, nk.b.r(requireActivity()), nk.b.u(requireActivity()), new z(this));
    }

    /* access modifiers changed from: private */
    public void Y1(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
            return;
        }
        boolean booleanValue = bool.booleanValue();
        y2(true);
        com.tplink.design.dialog.b.d();
        if (!booleanValue) {
            if (this.f62924y == null) {
                requireActivity().finish();
                return;
            }
            this.f62923x.f86388c.f84761i.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.svg_cross_circle_error_40_40, 0, 0);
            this.f62923x.f86388c.f84761i.setText(R.string.firmware_update_common_fail_tip);
            this.f62923x.f86388c.f84760h.setVisibility(8);
            this.f62923x.f86388c.f84759g.setVisibility(8);
            G2(8);
        }
    }

    private void Z1() {
        this.f62923x.f86393h.getRoot().setVisibility(this.f62921v.b0() ? 0 : 8);
        this.f62920u = requireActivity() instanceof FirmwareActivity;
        SpanUtils.i(this.f62923x.f86389d.f83927f, String.format("%1$s\n%2$s", new Object[]{getString(R.string.firmware_update_via_web_ui_tip), getString(R.string.firmware_update_via_web_ui_guide_tip)}), getString(R.string.firmware_update_how_to_tip), nk.b.t(this), new a0(this));
        this.f62923x.f86394i.f83746b.setOnClickListener(new b0(this));
        this.f62923x.f86388c.f84754b.setOnClickListener(new d0(this));
        this.f62923x.f86389d.f83925d.setOnClickListener(new e0(this));
        this.f62923x.f86387b.f85508d.setOnClickListener(new f0(this));
        this.f62923x.f86390e.f85031b.setOnClickListener(new g0(this));
        this.f62923x.f86392g.f84462b.setOnClickListener(new h0(this));
        this.f62923x.f86392g.f84465e.setIndicatorColor(ik.b.c(getContext(), nk.b.i(requireContext())));
        this.f62923x.f86391f.f84214b.setComposition(ExtensionsKt.R(requireContext(), C));
        this.f62923x.f86391f.f84214b.setRepeatCount(0);
        v2();
        this.f62923x.f86391f.f84214b.play();
        S1(1);
        if (this.f62921v.g0()) {
            this.f62923x.f86394i.f83750f.setText(U1());
            this.f62923x.f86394i.f83750f.setMovementMethod(d.H().I());
        } else {
            this.f62923x.f86394i.f83750f.setText(R.string.firmware_upgrade_fail_tip_3_new);
        }
        this.f62923x.f86394i.f83751g.setText(X1(true));
        this.f62923x.f86388c.f84758f.setText(X1(false));
        this.f62923x.f86394i.f83751g.setMovementMethod(d.H().I());
        this.f62923x.f86388c.f84758f.setMovementMethod(d.H().I());
        this.f62923x.f86389d.f83923b.setChecked(!this.f62921v.j0());
        if (!this.f62920u) {
            this.f62923x.f86389d.f83926e.setCardBackgroundColor(e.a.a(requireContext(), R.color.transparent));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(View view) {
        O0(FirmwareAutoUpdateActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(View view) {
        Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
        intent.putExtra("url", "https://www.tp-link.com/support/faq/2301/?app=deco");
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2() {
        Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
        intent.putExtra("url", "https://www.tp-link.com/support/faq/1599/?app=deco");
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(View view) {
        if (this.A == null) {
            this.A = new c();
        }
        if (!this.A.b(sb.d.b("com/tplink/tpm5/component/more/firmware/view/FirmwareFragment", "lambda$initView$1", new Object[]{view}))) {
            u2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(View view) {
        if (this.A == null) {
            this.A = new c();
        }
        if (!this.A.b(sb.d.b("com/tplink/tpm5/component/more/firmware/view/FirmwareFragment", "lambda$initView$2", new Object[]{view}))) {
            u2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(View view) {
        if (this.A == null) {
            this.A = new c();
        }
        if (!this.A.b(sb.d.b("com/tplink/tpm5/component/more/firmware/view/FirmwareFragment", "lambda$initView$3", new Object[]{view}))) {
            if (this.f62921v.b0()) {
                e1(this.f62923x.getRoot());
                return;
            }
            T1();
            if (this.f62922w.o()) {
                p.t().c0(this.f62923x.f86389d.f83923b.isChecked());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(View view) {
        if (this.A == null) {
            this.A = new c();
        }
        if (!this.A.b(sb.d.b("com/tplink/tpm5/component/more/firmware/view/FirmwareFragment", "lambda$initView$4", new Object[]{view}))) {
            if (this.f62921v.b0()) {
                e1(this.f62923x.getRoot());
            } else {
                O0(FirmwareAutoUpdateActivity.class);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(View view) {
        if (this.A == null) {
            this.A = new c();
        }
        if (!this.A.b(sb.d.b("com/tplink/tpm5/component/more/firmware/view/FirmwareFragment", "lambda$initView$5", new Object[]{view}))) {
            td.a.e(B, "retry download");
            if (this.f62921v.b0()) {
                e1(this.f62923x.getRoot());
            } else {
                w2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(View view) {
        if (this.A == null) {
            this.A = new c();
        }
        if (!this.A.b(sb.d.b("com/tplink/tpm5/component/more/firmware/view/FirmwareFragment", "lambda$initView$6", new Object[]{view}))) {
            td.a.e(B, "retry install");
            if (this.f62921v.b0()) {
                e1(this.f62923x.getRoot());
            } else {
                x2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(UpdateProgressBean updateProgressBean, float f10) {
        if (f10 >= ((float) updateProgressBean.getDownloadProgress()) && this.f62920u) {
            this.f62921v.D0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(Boolean bool) {
        if (Boolean.TRUE.equals(bool) && !this.f62920u) {
            this.f62917r = true;
            x2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(UpdateTimeBean updateTimeBean) {
        if (updateTimeBean != null) {
            td.a.e(B, "updateTimeObserver success");
            L2(updateTimeBean);
            return;
        }
        td.a.e(B, "updateTimeObserver fail");
        J2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(DialogInterface dialogInterface, int i10) {
        w2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(View view) {
        if (this.A == null) {
            this.A = new c();
        }
        if (!this.A.b(sb.d.b("com/tplink/tpm5/component/more/firmware/view/FirmwareFragment", "lambda$showFirmwareDownloadUpdateView$14", new Object[]{view}))) {
            if (this.f62921v.b0()) {
                e1(this.f62923x.getRoot());
            } else {
                T1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(View view) {
        if (this.A == null) {
            this.A = new c();
        }
        if (!this.A.b(sb.d.b("com/tplink/tpm5/component/more/firmware/view/FirmwareFragment", "lambda$showFirmwareInstallUpdateView$15", new Object[]{view}))) {
            if (this.f62921v.b0()) {
                e1(this.f62923x.getRoot());
            } else {
                T1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(boolean z10) {
        this.f62925z = z10;
        if (z10) {
            T1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(DialogInterface dialogInterface, int i10) {
        x2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(View view) {
        if (this.A == null) {
            this.A = new c();
        }
        if (!this.A.b(sb.d.b("com/tplink/tpm5/component/more/firmware/view/FirmwareFragment", "lambda$showNoUpdateView$13", new Object[]{view}))) {
            this.f62924y.a(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(int i10, int i11) {
        if (i10 == 0) {
            this.f62923x.f86388c.f84761i.setText(getString(R.string.firmware_update_full_fail_tip, Integer.valueOf(i11)));
        } else {
            this.f62923x.f86388c.f84761i.setText(getString(R.string.firmware_update_fail_tip, Integer.valueOf(i11), Integer.valueOf(i10 + i11)));
        }
        this.f62923x.f86388c.f84761i.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.svg_cross_circle_error_40_40, 0, 0);
    }

    /* access modifiers changed from: private */
    public void t2(UpdateProgressBean updateProgressBean) {
        int i10;
        TPWaveBallProgressView tPWaveBallProgressView;
        String str = B;
        td.a.e(str, "updateProgressObserver onChanged");
        if (updateProgressBean != null) {
            String status = updateProgressBean.getStatus();
            status.hashCode();
            char c10 = 65535;
            switch (status.hashCode()) {
                case -1211129254:
                    if (status.equals(UpdateProgressBean.UpdateStatus.DOWNLOADING)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1011416060:
                    if (status.equals(UpdateProgressBean.UpdateStatus.PREPARING)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 3135262:
                    if (status.equals("fail")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 1182441433:
                    if (status.equals(UpdateProgressBean.UpdateStatus.UPGRADING)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 2039141159:
                    if (status.equals(UpdateProgressBean.UpdateStatus.DOWNLOADED)) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    td.a.g(str, "STATUS_DOWNLOADING now");
                    i10 = updateProgressBean.getDownloadProgress();
                    this.f62923x.f86390e.f85032c.setOnProgressListener((TPWaveBallProgressIndicator.a) null);
                    this.f62923x.f86390e.f85032c.getProgressView().setProgressAnimatorDuration(1000);
                    tPWaveBallProgressView = this.f62923x.f86390e.f85032c.getProgressView();
                    break;
                case 1:
                    td.a.g(str, "STATUS_PREPARING");
                    this.f62923x.f86390e.f85032c.setOnProgressListener((TPWaveBallProgressIndicator.a) null);
                    this.f62923x.f86390e.f85032c.getProgressView().setProgress(0.0f);
                    return;
                case 2:
                    td.a.g(str, "STATUS_FAIL");
                    D2();
                    return;
                case 3:
                    UpdateTimeBean updateTimeBean = new UpdateTimeBean();
                    updateTimeBean.setUpgradeTime(updateProgressBean.getUpgradeTime());
                    updateTimeBean.setRebootTime(updateProgressBean.getRebootTime());
                    L2(updateTimeBean);
                    return;
                case 4:
                    this.f62923x.f86390e.f85032c.setOnProgressListener(new y(this, updateProgressBean));
                    if (this.f62923x.f86390e.getRoot().getVisibility() == 0) {
                        td.a.g(str, "STATUS_DOWNLOADED now");
                        this.f62923x.f86390e.f85032c.getProgressView().setProgressAnimatorDuration(1000);
                        tPWaveBallProgressView = this.f62923x.f86390e.f85032c.getProgressView();
                        i10 = updateProgressBean.getDownloadProgress();
                        break;
                    } else {
                        return;
                    }
                default:
                    return;
            }
            tPWaveBallProgressView.setProgress((float) i10);
        }
    }

    private void u2() {
        td.a.e(B, "refresh");
        v2();
        S1(1);
        this.f62921v.J();
    }

    private void v2() {
        int i10;
        Button button;
        this.f62917r = false;
        this.f62918s = true;
        this.f62916q = 0;
        if (this.f62920u) {
            this.f62923x.f86389d.f83929h.setText(R.string.firmware_update_available);
            button = this.f62923x.f86389d.f83925d;
            i10 = R.string.download_firmware;
        } else {
            this.f62923x.f86389d.f83929h.setText(R.string.firmware_update_tip);
            button = this.f62923x.f86389d.f83925d;
            i10 = R.string.update_now_tip;
        }
        button.setText(i10);
        this.f62923x.f86390e.f85033d.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        this.f62923x.f86390e.f85031b.setVisibility(8);
        this.f62923x.f86392g.f84470j.setText(R.string.firmware_installing);
        this.f62923x.f86392g.f84464d.setVisibility(4);
        this.f62923x.f86392g.f84466f.setImageDrawable((Drawable) null);
        this.f62923x.f86392g.f84463c.setVisibility(0);
    }

    private void w2() {
        td.a.e(B, "sendDownload");
        S1(6);
        this.f62923x.f86390e.f85034e.setVisibility(0);
        this.f62923x.f86390e.f85032c.setVisibility(0);
        this.f62923x.f86390e.f85032c.getProgressView().setProgress(0.0f);
        this.f62923x.f86390e.f85031b.setVisibility(8);
        this.f62923x.f86390e.f85033d.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        this.f62923x.f86390e.f85033d.setText(R.string.firmware_downloading);
        this.f62921v.x();
        if (this.f62922w.o() && this.f62923x.f86389d.f83923b.isChecked()) {
            this.f62922w.y();
        }
    }

    private void x2() {
        y2(false);
        td.a.e(B, "sendInstall");
        S1(7);
        this.f62923x.f86392g.f84464d.setVisibility(4);
        this.f62923x.f86392g.f84466f.setImageDrawable((Drawable) null);
        this.f62923x.f86392g.f84463c.setVisibility(0);
        this.f62923x.f86392g.f84462b.setVisibility(8);
        this.f62923x.f86392g.f84470j.setText(R.string.firmware_installing);
        this.f62921v.G0();
        if (this.f62922w.o() && this.f62921v.h0() && this.f62923x.f86389d.f83923b.isChecked()) {
            this.f62922w.y();
        }
    }

    private void y2(boolean z10) {
        this.f62918s = z10;
        this.f62921v.E0(z10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: R1 */
    public x9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        x9 d10 = x9.d(layoutInflater, viewGroup, false);
        this.f62923x = d10;
        return d10;
    }

    public boolean b1(Intent intent) {
        int i10 = this.f62919t;
        if (!(i10 == 6 || i10 == 7)) {
            Z1();
            this.f62921v.J();
        }
        return super.b1(intent);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f62921v = (e0) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.i(requireActivity())).a(e0.class);
        this.f62922w = (i) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(i.class);
        Z1();
        A2();
        this.f62921v.J();
    }

    public boolean m() {
        if (this.f62918s) {
            return super.m();
        }
        return true;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332 || !this.f62918s || getActivity() == null) {
            return super.onOptionsItemSelected(menuItem);
        }
        getActivity().finish();
        return true;
    }

    public void z2(a aVar) {
        this.f62924y = aVar;
    }
}
