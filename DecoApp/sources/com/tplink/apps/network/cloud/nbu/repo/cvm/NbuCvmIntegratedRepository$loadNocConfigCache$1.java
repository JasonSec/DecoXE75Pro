package com.tplink.apps.network.cloud.nbu.repo.cvm;

import androidx.camera.view.o;
import com.tplink.nbu.bean.cert.NocCertificateParams;
import com.tplink.nbu.bean.cert.NocCertificateResult;
import ee.a;
import gm.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "privateKey", "publicKey", "Lcom/tplink/nbu/bean/cert/NocCertificateParams;", "nocCertificateParams", "Lcom/tplink/nbu/bean/cert/NocCertificateResult;", "nocCertificateResult", "Lee/a;", "a", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/nbu/bean/cert/NocCertificateParams;Lcom/tplink/nbu/bean/cert/NocCertificateResult;)Lee/a;"}, k = 3, mv = {1, 7, 1})
final class NbuCvmIntegratedRepository$loadNocConfigCache$1 extends Lambda implements r<String, String, NocCertificateParams, NocCertificateResult, a> {
    final /* synthetic */ NbuCvmIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuCvmIntegratedRepository$loadNocConfigCache$1(NbuCvmIntegratedRepository nbuCvmIntegratedRepository) {
        super(4);
        this.this$0 = nbuCvmIntegratedRepository;
    }

    @NotNull
    /* renamed from: a */
    public final a invoke(@NotNull String str, @NotNull String str2, @NotNull NocCertificateParams nocCertificateParams, @NotNull NocCertificateResult nocCertificateResult) {
        f0.p(str, "privateKey");
        f0.p(str2, "publicKey");
        f0.p(nocCertificateParams, "nocCertificateParams");
        f0.p(nocCertificateResult, "nocCertificateResult");
        a a10 = a.a();
        a10.n(str);
        a10.o(str2);
        a10.l(nocCertificateParams);
        a10.m(nocCertificateResult);
        this.this$0.j3(a10);
        o.a(this.this$0.f43951g, (Object) null, a10);
        return a10;
    }
}
