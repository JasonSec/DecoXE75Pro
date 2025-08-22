package com.tplink.tpm5.component.more.voip.voicemail.view;

import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.toast.TPToast;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceFileBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailSettingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailModifyParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailRemoveParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceMailListResult;
import com.tplink.tpm5.component.more.voip.voicemail.adapter.l;
import com.tplink.tpm5.component.more.voip.voicemail.viewmodel.s;
import com.tplink.tpm5.util.media.a;
import dj.b;
import gk.x6;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.d1;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class VoiceMailActivity extends BaseActivity {
    private final a Q = a.c();
    private x6 S;
    private s W;
    private l X;
    private String Y = null;
    private c Z;

    private void C2() {
        l2(R.string.voip_voice_mail);
        if (this.W.y()) {
            this.S.f86368b.getRoot().setVisibility(0);
        }
        this.S.f86369c.setOnClickListener(new b(this));
        l lVar = new l((List<b>) null);
        this.X = lVar;
        lVar.x(new c(this));
        this.X.y(new d(this));
        this.X.A(new e(this));
        this.X.z(new f(this));
        this.S.f86373g.setAdapter(this.X);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/view/VoiceMailActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.W.y()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                K1(VoiceMailSettingActivity.class);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/view/VoiceMailActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.W.y()) {
                onPageReadOnly(this.S.getRoot());
                return;
            }
            b bVar = (b) view.getTag();
            if (bVar != null) {
                boolean i10 = bVar.i();
                if (this.Q.f()) {
                    this.X.E(false);
                    this.Q.g();
                }
                bVar.p(true ^ i10);
                if (bVar.i()) {
                    this.W.o(false, bVar.c(), bVar.d());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean F2(View view) {
        if (this.W.y()) {
            onPageReadOnly(this.S.getRoot());
            return false;
        }
        T2(view);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        b bVar;
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/view/VoiceMailActivity", "lambda$initView$3", new Object[]{view})) && (bVar = (b) view.getTag()) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(bVar.c());
            this.W.N(new VoiceMailRemoveParams(arrayList));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        b bVar;
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/view/VoiceMailActivity", "lambda$initView$4", new Object[]{view})) && (bVar = (b) view.getTag()) != null) {
            VoiceMailModifyParams.VoiceMailModifyBean voiceMailModifyBean = new VoiceMailModifyParams.VoiceMailModifyBean(bVar.c());
            String str = this.W.B(bVar.c()) ? "read" : VoiceMailBean.MailStatus.UNREAD;
            voiceMailModifyBean.setStatus(str);
            this.X.u(bVar.c(), str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(voiceMailModifyBean);
            this.W.M(new VoiceMailModifyParams(arrayList));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(DialogInterface dialogInterface, int i10) {
        this.W.m();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(List list, VoiceMailModifyParams.VoiceMailModifyBean voiceMailModifyBean, b bVar, AdapterView adapterView, View view, int i10, long j10) {
        if (i10 == 0) {
            String str = ((TPSimplePopupMenuItem) list.get(i10)).m() == R.string.message_have_read ? "read" : VoiceMailBean.MailStatus.UNREAD;
            voiceMailModifyBean.setStatus(str);
            this.X.u(bVar.c(), str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(voiceMailModifyBean);
            this.W.M(new VoiceMailModifyParams(arrayList));
        } else if (i10 == 1) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bVar.c());
            this.W.N(new VoiceMailRemoveParams(arrayList2));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 K2(TPToast.a aVar) {
        aVar.o(Integer.valueOf(R.string.telephony_voice_mail_failed_download_tips));
        aVar.q(0);
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(VoiceFileBean voiceFileBean) {
        if (voiceFileBean != null) {
            if (voiceFileBean.getErrorCode() == -1) {
                this.X.D(voiceFileBean.getAudioId());
                TPToast.l(this, new g());
                return;
            }
            String audioId = voiceFileBean.getAudioId();
            String voiceFilePath = voiceFileBean.getVoiceFilePath();
            if (voiceFilePath == null) {
                this.X.C(audioId, false);
                return;
            }
            this.X.C(audioId, true);
            String str = this.Y;
            if (str == null) {
                this.Q.e(voiceFilePath);
            } else {
                this.Q.h(voiceFilePath, str);
            }
            this.W.O(audioId);
            this.Y = voiceFilePath;
            if (this.W.B(audioId)) {
                VoiceMailModifyParams.VoiceMailModifyBean voiceMailModifyBean = new VoiceMailModifyParams.VoiceMailModifyBean(audioId, "read");
                ArrayList arrayList = new ArrayList();
                arrayList.add(voiceMailModifyBean);
                this.W.M(new VoiceMailModifyParams(arrayList));
                this.X.u(audioId, "read");
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(Map map) {
        this.X.F(map);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(MediaPlayer mediaPlayer) {
        this.X.E(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(k kVar) {
        VoiceMailListResult voiceMailListResult = kVar != null ? (VoiceMailListResult) kVar.c() : null;
        if (voiceMailListResult == null) {
            return;
        }
        if (voiceMailListResult.getAmount() == 0 || voiceMailListResult.getVoiceMailList() == null || voiceMailListResult.getVoiceMailList().isEmpty()) {
            this.S.f86373g.setVisibility(8);
            if (this.W.A()) {
                this.S.f86372f.setVisibility(0);
            } else {
                this.S.f86372f.setVisibility(8);
            }
        } else {
            if (this.W.A()) {
                this.S.f86373g.setVisibility(0);
            } else {
                this.S.f86373g.setVisibility(8);
            }
            this.S.f86372f.setVisibility(8);
            this.X.B(voiceMailListResult.getVoiceMailList());
            this.Q.k(new n(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(k kVar) {
        View view;
        VoiceMailSettingBean voiceMailSettingBean = kVar != null ? (VoiceMailSettingBean) kVar.c() : null;
        if (voiceMailSettingBean != null) {
            boolean isEnable = voiceMailSettingBean.isEnable();
            this.S.f86369c.getContent().setText(isEnable ? R.string.common_on : R.string.common_off);
            if (isEnable) {
                this.S.f86374h.setVisibility(0);
                if (this.W.z()) {
                    this.S.f86372f.setVisibility(0);
                    view = this.S.f86373g;
                } else {
                    this.S.f86372f.setVisibility(8);
                    this.S.f86373g.setVisibility(0);
                    return;
                }
            } else {
                this.S.f86374h.setVisibility(8);
                this.S.f86373g.setVisibility(8);
                view = this.S.f86372f;
            }
            view.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(String str) {
        this.X.G(str, this.Q.d());
        if (this.Q.d() == 0) {
            this.W.n();
        }
    }

    private void R2() {
        k f10 = this.W.u().f();
        VoiceMailListResult voiceMailListResult = f10 != null ? (VoiceMailListResult) f10.c() : null;
        if (voiceMailListResult != null && voiceMailListResult.getVoiceMailList() != null && !voiceMailListResult.getVoiceMailList().isEmpty()) {
            new x2.b(this).m(R.string.message_delete_all_msg_text).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_clear_all, new o(this)).O();
        }
    }

    /* access modifiers changed from: private */
    public void S2(Boolean bool) {
        if (bool == null) {
            this.Q.l();
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
            return;
        }
        boolean booleanValue = bool.booleanValue();
        com.tplink.design.dialog.b.d();
        if (!booleanValue) {
            nk.b.D(getString(R.string.device_unbind_device_failed), this.S.getRoot());
        }
    }

    private void T2(View view) {
        b bVar = (b) view.getTag();
        if (bVar != null) {
            VoiceMailModifyParams.VoiceMailModifyBean voiceMailModifyBean = new VoiceMailModifyParams.VoiceMailModifyBean(bVar.c());
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.W.B(bVar.c()) ? new TPSimplePopupMenuItem((int) R.string.message_have_read, 0) : new TPSimplePopupMenuItem((int) R.string.telephony_voice_mail_mark_as_unread, 0));
            arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_remove, 0));
            new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new a(this, arrayList, voiceMailModifyBean, bVar)).l(d0.f9815c).s();
        }
    }

    private void U2() {
        this.W.u().j(this, new h(this));
        this.W.w().j(this, new i(this));
        this.W.q().j(this, new j(this));
        this.W.s().j(this, new k(this));
        this.W.r().j(this, new l(this));
        this.W.p().j(this, new m(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        TextView textView;
        int i10;
        s sVar = (s) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(s.class);
        this.W = sVar;
        sVar.t(0);
        this.W.v();
        if (this.W.x()) {
            textView = this.S.f86371e;
            i10 = R.string.telephony_voice_mail_illusion;
        } else {
            textView = this.S.f86371e;
            i10 = R.string.telephony_voice_mail_illusion_phone_only;
        }
        textView.setText(i10);
        U2();
        C2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_clear, menu);
        menu.findItem(R.id.common_clear).setEnabled(true);
        return super.onCreateOptionsMenu(menu);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        this.Q.i();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_clear) {
            if (this.W.y()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                R2();
                return true;
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        l lVar = this.X;
        if (lVar != null) {
            lVar.E(true);
        }
        this.Q.l();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        x6 c10 = x6.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
    }
}
