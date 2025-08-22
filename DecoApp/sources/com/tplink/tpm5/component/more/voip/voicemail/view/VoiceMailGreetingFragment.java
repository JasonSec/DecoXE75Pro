package com.tplink.tpm5.component.more.voip.voicemail.view;

import android.app.Dialog;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.toast.TPToast;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceFileBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailSettingBean;
import com.tplink.tpm5.component.more.voip.voicemail.adapter.c;
import com.tplink.tpm5.component.more.voip.voicemail.viewmodel.h;
import com.tplink.tpm5.util.media.a;
import gk.gt;
import java.util.List;
import kotlin.d1;
import nk.b;
import org.jetbrains.annotations.NotNull;
import sb.d;

public class VoiceMailGreetingFragment extends BaseMvvmModalSheet<gt> {
    private final a V1 = a.c();

    /* renamed from: b2  reason: collision with root package name */
    private h f69173b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f69174i2 = null;

    /* renamed from: v2  reason: collision with root package name */
    private String f69175v2 = null;

    /* renamed from: w2  reason: collision with root package name */
    private TPTopBar f69176w2;

    /* renamed from: x2  reason: collision with root package name */
    private String f69177x2;

    /* renamed from: y2  reason: collision with root package name */
    private sb.c f69178y2;

    private void D3() {
        int i10;
        TextView textView;
        if (this.f69173b2.o()) {
            textView = ((gt) this.Y).f82232d;
            i10 = R.string.telephony_voice_mail_setting_greeting_illusion;
        } else {
            textView = ((gt) this.Y).f82232d;
            i10 = R.string.telephony_voice_mail_setting_greeting_illusion_phone_only;
        }
        textView.setText(i10);
        this.f69174i2 = new c((List<dj.a>) null);
        this.V1.k(new u(this));
        this.f69174i2.o(new v(this));
        this.f69174i2.p(new w(this));
        ((gt) this.Y).f82230b.setAdapter(this.f69174i2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 E3(TPToast.a aVar) {
        aVar.q(1);
        aVar.o(Integer.valueOf(R.string.telephony_voice_mail_no_record_tips));
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3() {
        if (TextUtils.isEmpty(this.f69174i2.h().b())) {
            TPToast.n(requireContext(), new t());
            return;
        }
        this.f69173b2.w(this.f69174i2.h().a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(MediaPlayer mediaPlayer) {
        this.f69174i2.s();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 H3(TPToast.a aVar) {
        aVar.q(1);
        aVar.o(Integer.valueOf(R.string.telephony_voice_mail_no_record_tips));
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        dj.a aVar;
        if (this.f69178y2 == null) {
            this.f69178y2 = new sb.c();
        }
        if (this.f69178y2.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/view/VoiceMailGreetingFragment", "lambda$initView$4", new Object[]{view})) || (aVar = (dj.a) view.getTag()) == null) {
            return;
        }
        if (TextUtils.isEmpty(aVar.b())) {
            TPToast.n(requireContext(), new p());
            return;
        }
        boolean e10 = aVar.e();
        if (this.V1.f()) {
            this.f69174i2.s();
            this.V1.g();
        }
        aVar.j(true ^ e10);
        if (aVar.e()) {
            this.f69173b2.h(false, aVar.a(), aVar.b());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(View view) {
        if (this.f69178y2 == null) {
            this.f69178y2 = new sb.c();
        }
        if (!this.f69178y2.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/view/VoiceMailGreetingFragment", "lambda$initView$5", new Object[]{view}))) {
            h2(Boolean.valueOf(!this.f69177x2.equals(((dj.a) view.getTag()).a())));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(k kVar) {
        VoiceMailSettingBean voiceMailSettingBean = kVar != null ? (VoiceMailSettingBean) kVar.c() : null;
        if (voiceMailSettingBean != null) {
            this.f69177x2 = voiceMailSettingBean.getDefaultGreeting();
        }
        Q3(voiceMailSettingBean);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 L3(TPToast.a aVar) {
        aVar.q(1);
        aVar.o(Integer.valueOf(R.string.telephony_voice_mail_failed_download_tips));
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(VoiceFileBean voiceFileBean) {
        if (voiceFileBean != null) {
            if (voiceFileBean.getErrorCode() == -1) {
                this.f69174i2.r(voiceFileBean.getAudioId());
                TPToast.l(requireContext(), new y());
                return;
            }
            String audioId = voiceFileBean.getAudioId();
            String voiceFilePath = voiceFileBean.getVoiceFilePath();
            if (voiceFilePath == null) {
                this.f69174i2.q(audioId, false);
                return;
            }
            this.f69174i2.q(audioId, true);
            String str = this.f69175v2;
            if (str == null) {
                this.V1.e(voiceFilePath);
            } else {
                this.V1.h(voiceFilePath, str);
            }
            this.f69175v2 = voiceFilePath;
        }
    }

    public static VoiceMailGreetingFragment N3() {
        return new VoiceMailGreetingFragment();
    }

    /* access modifiers changed from: private */
    public void O3(Boolean bool) {
        int i10 = 0;
        this.f69176w2.setEndOptionLoadingIndicatorVisible(bool == null);
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            dismiss();
            return;
        }
        Dialog dialog = getDialog();
        String string = getString(R.string.common_save_failed);
        if (W0() != null) {
            i10 = W0().getMeasuredHeight();
        }
        b.B(dialog, string, i10);
    }

    private void P3() {
        this.f69173b2.n().j(getViewLifecycleOwner(), new q(this));
        this.f69173b2.j().j(getViewLifecycleOwner(), new r(this));
        this.f69173b2.l().j(getViewLifecycleOwner(), new s(this));
    }

    private void Q3(VoiceMailSettingBean voiceMailSettingBean) {
        if (voiceMailSettingBean != null) {
            this.f69174i2.m(voiceMailSettingBean.getGreetingList());
            this.f69174i2.n(voiceMailSettingBean.getDefaultGreeting());
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: C3 */
    public gt G2(@NonNull View view, @Nullable Bundle bundle) {
        return gt.a(view);
    }

    public void L1(@NotNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f69176w2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        C2(Integer.valueOf(R.string.telephony_voice_mail_setting_greeting));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(bool);
        m2(new x(this));
        S1(Integer.valueOf(R.layout.sheet_voice_mail_greeting));
    }

    public void onDestroy() {
        super.onDestroy();
        a aVar = this.V1;
        if (aVar != null) {
            aVar.i();
        }
    }

    public void onStop() {
        super.onStop();
        c cVar = this.f69174i2;
        if (cVar != null) {
            cVar.s();
        }
        this.V1.g();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f69173b2 = (h) new w0((a1) this, (w0.b) new i((Fragment) this)).a(h.class);
        D3();
        P3();
    }
}
