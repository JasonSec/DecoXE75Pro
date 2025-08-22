package com.tplink.tpm5.component.more.report.avira.di;

import ae.g;
import android.content.Context;
import com.tplink.apps.data.report.repository.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.report.avira.repository.TopoReportRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/data/report/repository/k;", "a", "()Lcom/tplink/apps/data/report/repository/k;"}, k = 3, mv = {1, 7, 1})
final class ReportModule$providerReportRepository$1 extends Lambda implements a<k> {
    final /* synthetic */ Context $context;
    final /* synthetic */ g $homeCareApi;
    final /* synthetic */ c $meshNetworkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ReportModule$providerReportRepository$1(Context context, c cVar, g gVar) {
        super(0);
        this.$context = context;
        this.$meshNetworkContext = cVar;
        this.$homeCareApi = gVar;
    }

    @NotNull
    /* renamed from: a */
    public final k invoke() {
        return new TopoReportRepository(this.$context, this.$meshNetworkContext, this.$homeCareApi);
    }
}
