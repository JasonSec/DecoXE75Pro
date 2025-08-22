package com.tplink.apps.network.cloud.nbu.repo.cvm;

import com.tplink.nbu.bean.cert.CertificateResult;
import com.tplink.nbu.bean.cert.NocCertificateResult;
import com.tplink.nbu.exception.NbuCloudException;
import ee.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/cert/CertificateResult;", "Lcom/tplink/nbu/bean/cert/NocCertificateResult;", "kotlin.jvm.PlatformType", "it", "Lee/a;", "a", "(Lcom/tplink/nbu/bean/cert/CertificateResult;)Lee/a;"}, k = 3, mv = {1, 7, 1})
final class NbuCvmIntegratedRepository$fetchAppNocCertificate$5 extends Lambda implements l<CertificateResult<NocCertificateResult>, a> {
    final /* synthetic */ a $nocMetadata;
    final /* synthetic */ NbuCvmIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuCvmIntegratedRepository$fetchAppNocCertificate$5(a aVar, NbuCvmIntegratedRepository nbuCvmIntegratedRepository) {
        super(1);
        this.$nocMetadata = aVar;
        this.this$0 = nbuCvmIntegratedRepository;
    }

    /* renamed from: a */
    public final a invoke(@NotNull CertificateResult<NocCertificateResult> certificateResult) {
        f0.p(certificateResult, "it");
        if (certificateResult.getCode() == 0) {
            this.$nocMetadata.m(certificateResult.getResult());
            this.this$0.k3(this.$nocMetadata);
            this.this$0.f43951g.set(this.$nocMetadata);
            return this.$nocMetadata;
        }
        throw new NbuCloudException(certificateResult.getCode(), certificateResult.getMessage());
    }
}
