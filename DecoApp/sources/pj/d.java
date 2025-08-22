package pj;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceFileBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailModifyParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceMailUnreadListResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.k1;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import com.tplink.tpm5.component.more.voip.voicemail.viewmodel.e;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.io.File;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class d extends h {

    /* renamed from: k  reason: collision with root package name */
    private static final String f87277k = "/VoiceMailFile/";

    /* renamed from: e  reason: collision with root package name */
    private final String f87278e = (getApplication().getApplicationContext().getCacheDir().getAbsolutePath() + f87277k + this.f60585c.z() + File.separator);

    /* renamed from: f  reason: collision with root package name */
    private final k1 f87279f = ((k1) t.a(this.f60585c, k1.class));

    /* renamed from: g  reason: collision with root package name */
    private final v0 f87280g = ((v0) t.a(this.f60585c, v0.class));

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<VoiceFileBean> f87281h = new SingleLiveEvent<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<String> f87282i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private b f87283j = null;

    public d(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(String str, String str2, b bVar) throws Exception {
        if (str == null || str.isEmpty()) {
            this.f87281h.n(null);
        } else {
            this.f87281h.n(new VoiceFileBean(str2, (String) null));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(Throwable th2) throws Exception {
        this.f87281h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(String str, Long l10) throws Exception {
        this.f87282i.n(str);
    }

    public void f() {
        b bVar = this.f87283j;
        if (bVar != null) {
            bVar.dispose();
            this.f87283j = null;
        }
    }

    public void g(boolean z10, String str, String str2) {
        z<VoiceFileBean> doOnSubscribe = this.f87279f.y(z10, str, str2, this.f87278e).doOnSubscribe(new b(this, str2, str));
        SingleLiveEvent<VoiceFileBean> singleLiveEvent = this.f87281h;
        Objects.requireNonNull(singleLiveEvent);
        doOnSubscribe.subscribe(new e(singleLiveEvent), new c(this));
    }

    public LiveData<k<ContactInfoResult>> h() {
        return this.f87280g.R();
    }

    public LiveData<String> i() {
        return this.f87282i;
    }

    public LiveData<VoiceFileBean> j() {
        return this.f87281h;
    }

    public void k() {
        if (this.f60585c.q8()) {
            this.f87279f.C(10).subscribe();
        }
    }

    public LiveData<k<VoiceMailUnreadListResult>> l() {
        return this.f87279f.J();
    }

    public boolean m(String str) {
        VoiceMailUnreadListResult K = this.f87279f.K();
        if (K == null || K.getVoiceMailList() == null) {
            return false;
        }
        for (VoiceMailBean next : K.getVoiceMailList()) {
            if (str.equals(next.getId()) && VoiceMailBean.MailStatus.UNREAD.equals(next.getStatus())) {
                return true;
            }
        }
        return false;
    }

    public void q(VoiceMailModifyParams voiceMailModifyParams) {
        this.f87279f.Z(voiceMailModifyParams).J0();
    }

    public void r(String str) {
        f();
        this.f87283j = z.interval(0, 100, TimeUnit.MILLISECONDS, io.reactivex.schedulers.b.d()).subscribe(new a(this, str));
    }
}
