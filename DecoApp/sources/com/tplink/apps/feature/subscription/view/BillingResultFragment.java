package com.tplink.apps.feature.subscription.view;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.util.n;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.android.billingclient.api.Purchase;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.subscription.bean.BillingErrorInfo;
import com.tplink.apps.feature.subscription.bean.analysis.SubscriptionAnalysis;
import com.tplink.apps.feature.subscription.c;
import com.tplink.apps.feature.subscription.viewmodel.BillingViewModel;
import com.tplink.design.util.accessibility.g;
import com.tplink.nbu.bean.billing.SubscriptionGroup;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r9.d;

@AndroidEntryPoint
public class BillingResultFragment extends l0<d> {
    private static final int A = 60;
    private static final int B = 30;
    private static final int C = 2;
    private static final int D = 3;
    private static final long E = 5000;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public Runnable f43024o;

    /* renamed from: p  reason: collision with root package name */
    private ValueAnimator f43025p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public BillingViewModel f43026q;

    /* renamed from: r  reason: collision with root package name */
    private int f43027r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f43028s = false;

    /* renamed from: t  reason: collision with root package name */
    private boolean f43029t = false;

    /* renamed from: u  reason: collision with root package name */
    private boolean f43030u = false;

    /* renamed from: v  reason: collision with root package name */
    private boolean f43031v = false;

    /* renamed from: w  reason: collision with root package name */
    private boolean f43032w = false;

    /* renamed from: x  reason: collision with root package name */
    private boolean f43033x = false;

    /* renamed from: y  reason: collision with root package name */
    private long f43034y;

    /* renamed from: z  reason: collision with root package name */
    private sb.c f43035z;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NonNull
        public Fragment g(int i10) {
            int i11;
            int i12;
            int i13;
            if (i10 == 1) {
                i11 = c.C0361c.svg_security_intrusion_prevention_nor;
                i12 = c.g.home_care_antivirus_intrusion_prevention;
                i13 = c.g.security_scan_intrusion_prevention_detail;
            } else if (i10 == 2) {
                i11 = c.C0361c.svg_security_ddos_prevention_nor;
                i12 = c.g.homecare_guide_item_iot_protection_title;
                i13 = c.g.security_scan_iot_protection_detail;
            } else if (i10 != 3) {
                i11 = c.C0361c.svg_antivirus_malicious_content;
                i12 = c.g.security_scan_web_protection_title;
                i13 = c.g.security_scan_web_protection_detail;
            } else {
                i11 = c.C0361c.svg_notification_new_device;
                i12 = c.g.subscribe_success_benefits_device_vulnerability_scan;
                i13 = c.g.subscribe_success_benefits_device_vulnerability_scan_description;
            }
            return BillingResultIntroduceFragment.q1(i11, i12, i13);
        }

        public int getItemCount() {
            return BillingResultFragment.this.f43026q.x0() ? 4 : 3;
        }
    }

    class b extends FragmentStateAdapter {
        b(Fragment fragment) {
            super(fragment);
        }

        @NonNull
        public Fragment g(int i10) {
            int i11;
            int i12;
            int i13;
            if (i10 == 1) {
                i11 = c.C0361c.svg_parental_ctrl_powerful_content_filtering;
                i12 = c.g.parent_control_guide_filter_title;
                i13 = c.g.parent_control_guide_filter_content;
            } else if (i10 != 2) {
                i11 = c.C0361c.svg_parental_ctrl_flexible_time_control;
                i12 = c.g.parent_control_guide_time_title;
                i13 = c.g.parent_control_guide_time_tip;
            } else {
                i11 = c.C0361c.svg_parental_ctrl_online_usage_analysis;
                i12 = c.g.parent_control_guide_analysis_title;
                i13 = c.g.parent_control_guide_analysis_content;
            }
            return BillingResultIntroduceFragment.q1(i11, i12, i13);
        }

        public int getItemCount() {
            return 3;
        }
    }

    class c extends ViewPager2.OnPageChangeCallback {
        c() {
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            BillingResultFragment.this.J0().removeCallbacks(BillingResultFragment.this.f43024o);
            BillingResultFragment.this.J0().postDelayed(BillingResultFragment.this.f43024o, 5000);
        }
    }

    private void H1() {
        this.f43026q.o0();
    }

    private void I1(boolean z10) {
        Bundle bundle = new Bundle();
        if (this.f43033x) {
            bundle.putBoolean("subscription_norton_success", this.f43027r == 2);
        }
        bundle.putBoolean("subscription_connect_result", z10);
        if (z10) {
            bundle.putString("subscription_device_id", this.f43026q.P());
            bundle.putString("subscription_product_group", this.f43026q.Q());
        }
        V0("tplink://modular.platform/feature/dashboard", bundle, 67108864);
    }

    private void J1() {
        String str;
        td.a.e("xccEventTrack", "handleAction: " + this.f43027r);
        int i10 = this.f43027r;
        if (i10 != -3) {
            if (i10 == -2) {
                ((d) this.f28066b).f51855b.setInProgress(true);
                this.f43026q.A();
                if (!this.f43029t) {
                    this.f43029t = true;
                    return;
                }
                return;
            } else if (i10 != -1 && i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 4) {
                            return;
                        }
                    } else if (this.f43033x) {
                        I1(false);
                        return;
                    } else if (!TextUtils.isEmpty(this.f43026q.a0())) {
                        this.f43026q.a1();
                        return;
                    } else {
                        H1();
                        return;
                    }
                }
                d2();
                this.f43026q.a1();
                if (!this.f43030u) {
                    this.f43030u = true;
                    return;
                }
                return;
            } else if (this.f43028s) {
                str = BillingErrorInfo.ErrorPage.VERIFY_RECEIPT;
            } else {
                ((d) this.f28066b).f51855b.setInProgress(true);
                this.f43026q.c1();
                this.f43028s = true;
                return;
            }
        } else if (this.f43031v) {
            str = BillingErrorInfo.ErrorPage.ACKNOWLEDGEMENT_ERROR;
        } else {
            ((d) this.f28066b).f51855b.setInProgress(true);
            this.f43026q.b1();
            this.f43031v = true;
            return;
        }
        b2(str);
        ((d) this.f28066b).f51855b.setInProgress(false);
    }

    @NonNull
    private n<Integer, Integer> K1(boolean z10) {
        int i10 = (!this.f43026q.x0() || this.f43026q.F0()) ? 2 : 3;
        int currentItem = z10 ? ((d) this.f28066b).f51861h.getCurrentItem() >= i10 ? 0 : ((d) this.f28066b).f51861h.getCurrentItem() + 1 : ((d) this.f28066b).f51861h.getCurrentItem() <= 0 ? i10 : ((d) this.f28066b).f51861h.getCurrentItem() - 1;
        ((d) this.f28066b).f51861h.setCurrentItem(currentItem);
        return n.a(Integer.valueOf(currentItem + 1), Integer.valueOf(i10 + 1));
    }

    private void L1(boolean z10) {
        n<Integer, Integer> K1 = K1(z10);
        J0().removeCallbacks(this.f43024o);
        J0().postDelayed(this.f43024o, 5000);
        ((d) this.f28066b).f51859f.announceForAccessibility(g.s(getString(c.g.mp_billing_ada_page_control), getString(c.g.mp_billing_ada_pager_index, K1.f9452a, K1.f9453b)));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00a4, code lost:
        r9 = r1;
        r1 = com.tplink.apps.feature.subscription.bean.analysis.SubscriptionAnalysis.ACTION_IAP_CONNECT_DEVICE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x01a9, code lost:
        r1 = r9;
        r9 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x01ac, code lost:
        if (r1 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01ae, code lost:
        if (r9 != null) goto L_0x01c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01b0, code lost:
        r9 = java.lang.String.format(java.util.Locale.US, com.tplink.apps.feature.subscription.bean.analysis.SubscriptionAnalysis.LABEL_IAP_PURCHASE_CODE, new java.lang.Object[]{java.lang.Integer.valueOf(r8.f43026q.b0())});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x01c6, code lost:
        Y0(com.tplink.apps.feature.subscription.bean.analysis.SubscriptionAnalysis.CATEGORY_IAP_V2_SUBSCRIPTION, r1, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void M1(java.lang.Integer r9) {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "handleSubscriptionState: "
            r0.append(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "xccEventTrack"
            td.a.e(r1, r0)
            if (r9 != 0) goto L_0x0019
            return
        L_0x0019:
            int r0 = r9.intValue()
            r8.f43027r = r0
            boolean r1 = r8.f43033x
            if (r1 == 0) goto L_0x0033
            r1 = 2
            if (r0 != r1) goto L_0x0033
            com.tplink.apps.feature.subscription.viewmodel.BillingViewModel r0 = r8.f43026q
            java.lang.String r0 = r0.L()
            java.lang.String r1 = "IAPStatistics"
            java.lang.String r2 = "show_result"
            r8.Y0(r1, r2, r0)
        L_0x0033:
            r8.c2()
            int r0 = r9.intValue()
            r1 = 0
            java.lang.String r2 = "connectDevice"
            r3 = 1
            r4 = 0
            switch(r0) {
                case -3: goto L_0x019d;
                case -2: goto L_0x0190;
                case -1: goto L_0x0183;
                case 0: goto L_0x0183;
                case 1: goto L_0x00a8;
                case 2: goto L_0x00a8;
                case 3: goto L_0x009f;
                case 4: goto L_0x0065;
                case 5: goto L_0x0054;
                case 6: goto L_0x0054;
                case 7: goto L_0x0045;
                default: goto L_0x0042;
            }
        L_0x0042:
            r9 = r1
            goto L_0x01ac
        L_0x0045:
            r9 = 32768(0x8000, float:4.5918E-41)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.String r0 = "tplink://modular.platform/feature/account/login"
            r8.V0(r0, r1, r9)
            java.lang.String r1 = "deviceAuthFailed"
            goto L_0x00a4
        L_0x0054:
            int r9 = r9.intValue()
            r0 = 6
            if (r9 != r0) goto L_0x005e
            java.lang.String r9 = "deviceEmpty"
            goto L_0x0060
        L_0x005e:
            java.lang.String r9 = "deviceNotFound"
        L_0x0060:
            r1 = r9
            r8.I1(r4)
            goto L_0x00a4
        L_0x0065:
            T r9 = r8.f28066b
            r9.d r9 = (r9.d) r9
            com.tplink.design.text.TPTextView r9 = r9.f51868o
            r0 = 8
            r9.setVisibility(r0)
            T r9 = r8.f28066b
            r9.d r9 = (r9.d) r9
            android.widget.ImageView r9 = r9.f51862i
            int r0 = com.tplink.apps.feature.subscription.c.C0361c.svg_subscription_fail
            r9.setImageResource(r0)
            T r9 = r8.f28066b
            r9.d r9 = (r9.d) r9
            android.widget.TextView r9 = r9.f51857d
            int r0 = com.tplink.apps.feature.subscription.c.g.billing_login_fail_tip
            r9.setText(r0)
            T r9 = r8.f28066b
            r9.d r9 = (r9.d) r9
            com.tplink.design.button.TPIndeterminateProgressButton r9 = r9.f51855b
            int r0 = com.tplink.apps.feature.subscription.c.g.common_try_again
            java.lang.String r0 = r8.getString(r0)
            r9.setDefaultText((java.lang.CharSequence) r0)
            boolean r9 = r8.f43030u
            if (r9 == 0) goto L_0x009c
            r8.I1(r4)
        L_0x009c:
            java.lang.String r1 = "deviceConnectFailed"
            goto L_0x00a4
        L_0x009f:
            r8.I1(r3)
            java.lang.String r1 = "deviceConnectSucceed"
        L_0x00a4:
            r9 = r1
            r1 = r2
            goto L_0x01ac
        L_0x00a8:
            int r9 = r9.intValue()
            if (r9 != r3) goto L_0x00b1
            java.lang.String r9 = "success"
            goto L_0x00b2
        L_0x00b1:
            r9 = r1
        L_0x00b2:
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            com.tplink.design.text.TPTextView r0 = r0.f51868o
            int r2 = com.tplink.apps.feature.subscription.c.g.subscribe_success_title
            r0.setText(r2)
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            com.tplink.design.text.TPTextView r0 = r0.f51868o
            r0.setVisibility(r4)
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            android.widget.ImageView r0 = r0.f51862i
            int r2 = com.tplink.apps.feature.subscription.c.C0361c.svg_subscription_success
            r0.setImageResource(r2)
            com.tplink.apps.feature.subscription.viewmodel.BillingViewModel r0 = r8.f43026q
            boolean r0 = r0.C0()
            if (r0 == 0) goto L_0x00f5
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            android.widget.TextView r0 = r0.f51857d
            int r2 = com.tplink.apps.feature.subscription.c.g.billing_avira_prime_success_tip
            r0.setText(r2)
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f51855b
            int r2 = com.tplink.apps.feature.subscription.c.g.billing_sounds_good
        L_0x00ec:
            java.lang.String r2 = r8.getString(r2)
            r0.setDefaultText((java.lang.CharSequence) r2)
            goto L_0x01a9
        L_0x00f5:
            com.tplink.apps.feature.subscription.viewmodel.BillingViewModel r0 = r8.f43026q
            boolean r0 = r0.F0()
            if (r0 == 0) goto L_0x011f
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            android.widget.TextView r0 = r0.f51857d
            int r2 = com.tplink.apps.feature.subscription.c.g.subscribe_success_security_description
            java.lang.Object[] r5 = new java.lang.Object[r3]
            int r6 = com.tplink.apps.feature.subscription.c.g.subscribe_success_option_parent_control
            java.lang.String r6 = r8.getString(r6)
            r5[r4] = r6
            java.lang.String r2 = r8.getString(r2, r5)
        L_0x0113:
            r0.setText(r2)
        L_0x0116:
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f51855b
            int r2 = com.tplink.apps.feature.subscription.c.g.billing_enjoy_now
            goto L_0x00ec
        L_0x011f:
            com.tplink.apps.feature.subscription.viewmodel.BillingViewModel r0 = r8.f43026q
            boolean r0 = r0.G0()
            if (r0 == 0) goto L_0x013e
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            android.widget.TextView r0 = r0.f51857d
            int r2 = com.tplink.apps.feature.subscription.c.g.subscribe_success_security_description
            java.lang.Object[] r5 = new java.lang.Object[r3]
            int r6 = com.tplink.apps.feature.subscription.c.g.subscribe_success_option_security
            java.lang.String r6 = r8.getString(r6)
            r5[r4] = r6
            java.lang.String r2 = r8.getString(r2, r5)
            goto L_0x0113
        L_0x013e:
            com.tplink.apps.feature.subscription.viewmodel.BillingViewModel r0 = r8.f43026q
            boolean r0 = r0.D0()
            if (r0 == 0) goto L_0x0152
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            android.widget.TextView r0 = r0.f51857d
            int r2 = com.tplink.apps.feature.subscription.c.g.billing_success_tip
        L_0x014e:
            r0.setText(r2)
            goto L_0x0116
        L_0x0152:
            com.tplink.apps.feature.subscription.viewmodel.BillingViewModel r0 = r8.f43026q
            boolean r0 = r0.E0()
            if (r0 == 0) goto L_0x017a
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            com.tplink.design.text.TPTextView r0 = r0.f51868o
            int r2 = com.tplink.apps.feature.subscription.c.g.billing_success_norton_title
            r0.setText(r2)
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            android.widget.TextView r0 = r0.f51857d
            int r2 = com.tplink.apps.feature.subscription.c.g.billing_success_norton_tip_new
            r0.setText(r2)
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f51855b
            int r2 = com.tplink.apps.feature.subscription.c.g.billing_enjoy_now_norton
            goto L_0x00ec
        L_0x017a:
            T r0 = r8.f28066b
            r9.d r0 = (r9.d) r0
            android.widget.TextView r0 = r0.f51857d
            int r2 = com.tplink.apps.feature.subscription.c.g.billing_success_tip_new
            goto L_0x014e
        L_0x0183:
            boolean r9 = r8.f43028s
            if (r9 == 0) goto L_0x018a
            java.lang.String r9 = "failed(retryVerify)"
            goto L_0x018c
        L_0x018a:
            java.lang.String r9 = "failed(verify)"
        L_0x018c:
            r8.e2()
            goto L_0x01a9
        L_0x0190:
            boolean r9 = r8.f43029t
            if (r9 == 0) goto L_0x0197
            java.lang.String r9 = "failed(retryActivateDevice)"
            goto L_0x0199
        L_0x0197:
            java.lang.String r9 = "failed(activateDevice)"
        L_0x0199:
            r8.a2()
            goto L_0x01a9
        L_0x019d:
            boolean r9 = r8.f43028s
            if (r9 == 0) goto L_0x01a4
            java.lang.String r9 = "failed(retryAcknowledge)"
            goto L_0x01a6
        L_0x01a4:
            java.lang.String r9 = "failed(acknowledge)"
        L_0x01a6:
            r8.Z1()
        L_0x01a9:
            r7 = r1
            r1 = r9
            r9 = r7
        L_0x01ac:
            if (r1 == 0) goto L_0x01cb
            if (r9 != 0) goto L_0x01c6
            java.util.Locale r9 = java.util.Locale.US
            java.lang.Object[] r0 = new java.lang.Object[r3]
            com.tplink.apps.feature.subscription.viewmodel.BillingViewModel r2 = r8.f43026q
            int r2 = r2.b0()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0[r4] = r2
            java.lang.String r2 = "code:%d"
            java.lang.String r9 = java.lang.String.format(r9, r2, r0)
        L_0x01c6:
            java.lang.String r0 = "CategoryIAPV2Subscription"
            r8.Y0(r0, r1, r9)
        L_0x01cb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.subscription.view.BillingResultFragment.M1(java.lang.Integer):void");
    }

    private void N1() {
        g.g(((d) this.f28066b).f51869p).g();
        g.g(((d) this.f28066b).f51868o).t();
        g.g(((d) this.f28066b).f51859f).r(new z(this)).j(new a0(this)).c(new b0(this)).s();
    }

    private void O1() {
        ((d) this.f28066b).f51856c.setOnClickListener(new c0(this));
        ((d) this.f28066b).f51855b.setOnClickListener(new d0(this));
        ((d) this.f28066b).f51869p.setOnClickListener(new e0(this));
        if (this.f43033x) {
            ((d) this.f28066b).f51861h.setVisibility(8);
            ((d) this.f28066b).f51859f.setVisibility(8);
            return;
        }
        RecyclerView.Adapter aVar = new a(this);
        RecyclerView.Adapter bVar = new b(this);
        this.f43024o = new f0(this);
        ViewPager2 viewPager2 = ((d) this.f28066b).f51861h;
        if (this.f43026q.F0()) {
            aVar = bVar;
        }
        viewPager2.setAdapter(aVar);
        ((d) this.f28066b).f51861h.setOffscreenPageLimit(2);
        ((d) this.f28066b).f51861h.registerOnPageChangeCallback(new c());
        T t10 = this.f28066b;
        ((d) t10).f51859f.setViewPager(((d) t10).f51861h);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String P1() {
        return getString(c.g.mp_billing_ada_page_control);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 Q1() {
        L1(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 R1() {
        L1(false);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f43035z == null) {
            this.f43035z = new sb.c();
        }
        if (!this.f43035z.b(sb.d.b("com/tplink/apps/feature/subscription/view/BillingResultFragment", "lambda$initView$0", new Object[]{view}))) {
            I1(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view) {
        if (this.f43035z == null) {
            this.f43035z = new sb.c();
        }
        if (!this.f43035z.b(sb.d.b("com/tplink/apps/feature/subscription/view/BillingResultFragment", "lambda$initView$1", new Object[]{view}))) {
            J1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        if (this.f43035z == null) {
            this.f43035z = new sb.c();
        }
        if (!this.f43035z.b(sb.d.b("com/tplink/apps/feature/subscription/view/BillingResultFragment", "lambda$initView$2", new Object[]{view}))) {
            b2(BillingErrorInfo.ErrorPage.UPDATE_SUBSCRIPTION);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1() {
        K1(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W1(String str) {
        return g.s(getString(c.g.mp_billing_ada_progress), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((d) this.f28066b).f51866m.setProgress(floatValue);
        String string = getString(c.k.common_percent_format, Integer.valueOf(Math.round(floatValue)));
        g.g(((d) this.f28066b).f51865l).r(new y(this, string));
        ((d) this.f28066b).f51865l.setText(string);
    }

    public static BillingResultFragment Y1(boolean z10, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_from_promotions_page", z10);
        bundle.putBoolean("is_norton_360", z11);
        BillingResultFragment billingResultFragment = new BillingResultFragment();
        billingResultFragment.setArguments(bundle);
        return billingResultFragment;
    }

    private void Z1() {
        int i10 = 0;
        ((d) this.f28066b).f51868o.setVisibility(0);
        ((d) this.f28066b).f51868o.setText(c.g.billing_acknowledgement_error);
        ((d) this.f28066b).f51862i.setImageResource(c.C0361c.svg_subscription_fail);
        ((d) this.f28066b).f51857d.setText(c.g.billing_acknowledgement_error_tips);
        if (this.f43031v) {
            ((d) this.f28066b).f51855b.setDefaultText((CharSequence) getString(c.k.common_send_feedback));
            ImageView imageView = ((d) this.f28066b).f51856c;
            if (this.f43032w) {
                i10 = 8;
            }
            imageView.setVisibility(i10);
            return;
        }
        ((d) this.f28066b).f51855b.setDefaultText((CharSequence) getString(c.g.common_try_again));
    }

    private void a2() {
        int i10 = 0;
        ((d) this.f28066b).f51868o.setVisibility(0);
        ((d) this.f28066b).f51868o.setText(c.g.home_care_subscription_not_activated_new);
        ((d) this.f28066b).f51862i.setImageResource(c.C0361c.svg_subscription_fail);
        ((d) this.f28066b).f51857d.setText(c.g.home_care_subscription_not_activated_content);
        ((d) this.f28066b).f51855b.setDefaultText((CharSequence) getString(c.g.common_try_again));
        if (this.f43029t) {
            ((d) this.f28066b).f51869p.setVisibility(0);
            ImageView imageView = ((d) this.f28066b).f51856c;
            if (this.f43032w) {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    private void b2(String str) {
        BillingErrorInfo billingErrorInfo = new BillingErrorInfo(str, this.f43026q.c0(), String.valueOf(this.f43026q.b0()));
        Bundle bundle = new Bundle();
        bundle.putInt(FeedBackWebActivity.f58425x2, 3);
        bundle.putString(FeedBackWebActivity.f58426y2, billingErrorInfo.toString());
        U0("tplink://modular.platform/feature/account/feedback", bundle);
    }

    private void c2() {
        ((d) this.f28066b).f51855b.O();
        ((d) this.f28066b).f51855b.setVisibility(0);
        ((d) this.f28066b).f51862i.setVisibility(0);
        ((d) this.f28066b).f51857d.setVisibility(0);
        ((d) this.f28066b).f51864k.setVisibility(8);
        ((d) this.f28066b).f51856c.setVisibility(8);
        ((d) this.f28066b).f51869p.setVisibility(8);
        ValueAnimator valueAnimator = this.f43025p;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f43025p.end();
        }
    }

    private void d2() {
        ((d) this.f28066b).f51855b.setVisibility(8);
        ((d) this.f28066b).f51868o.setVisibility(8);
        ((d) this.f28066b).f51862i.setVisibility(8);
        ((d) this.f28066b).f51857d.setVisibility(8);
        ((d) this.f28066b).f51864k.setVisibility(0);
        ((d) this.f28066b).f51863j.setText(this.f43026q.F0() ? getString(c.g.billing_home_care_loading_new, getString(c.g.subscribe_success_option_parent_control)) : this.f43026q.G0() ? getString(c.g.billing_home_care_loading_new, getString(c.g.subscribe_success_option_security)) : this.f43026q.D0() ? getString(c.g.billing_home_care_loading) : getString(c.g.billing_home_care_loading_new, getString(c.g.subscribe_service_title)));
        ValueAnimator valueAnimator = this.f43025p;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f43025p.end();
        } else if (this.f43025p == null) {
            this.f43025p = ValueAnimator.ofFloat(new float[]{0.0f, 99.0f});
            this.f43025p.setDuration(((long) (SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS.equals(this.f43026q.Q()) ? 30 : 60)) * 1000);
            this.f43025p.setInterpolator(new LinearInterpolator());
            this.f43025p.addUpdateListener(new g0(this));
        }
        this.f43025p.start();
        this.f43034y = System.currentTimeMillis();
    }

    private void e2() {
        int i10 = 0;
        ((d) this.f28066b).f51868o.setVisibility(0);
        ((d) this.f28066b).f51868o.setText(c.g.billing_subscription_incomplete);
        ((d) this.f28066b).f51862i.setImageResource(c.C0361c.svg_subscription_fail);
        ((d) this.f28066b).f51857d.setText(c.g.billing_subscription_incomplete_tip);
        if (this.f43028s) {
            ((d) this.f28066b).f51855b.setDefaultText((CharSequence) getString(c.k.common_send_feedback));
            ImageView imageView = ((d) this.f28066b).f51856c;
            if (this.f43032w) {
                i10 = 8;
            }
            imageView.setVisibility(i10);
            return;
        }
        ((d) this.f28066b).f51855b.setDefaultText((CharSequence) getString(c.g.common_try_again));
    }

    private void f2() {
        this.f43026q.k0().j(getViewLifecycleOwner(), new h0(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: G1 */
    public d q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable @androidx.annotation.Nullable ViewGroup viewGroup, @Nullable @androidx.annotation.Nullable Bundle bundle) {
        return d.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f43026q = (BillingViewModel) (getParentFragment() != null ? new w0(getParentFragment()) : new w0(requireActivity())).a(BillingViewModel.class);
        if (getArguments() != null) {
            this.f43032w = getArguments().getBoolean("is_from_promotions_page", false);
            this.f43033x = getArguments().getBoolean("is_norton_360", false);
        }
        O1();
        N1();
        f2();
    }

    public boolean m() {
        return !this.f43032w && this.f43027r != -1;
    }

    public void onDestroyView() {
        if (this.f43027r == -1) {
            Purchase Z = this.f43026q.Z();
            String T = this.f43026q.T();
            if (!(Z == null || T == null)) {
                Y0(SubscriptionAnalysis.CATEGORY_IAP_MISSING_ORDER, T, Z.c());
            }
        }
        ValueAnimator valueAnimator = this.f43025p;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f43025p.end();
        }
        Y0(SubscriptionAnalysis.CATEGORY_IAP_V2_APPLYING, SubscriptionAnalysis.ACTION_APPLYING, this.f43026q.I(this.f43034y, this.f43027r >= 0));
        super.onDestroyView();
    }
}
