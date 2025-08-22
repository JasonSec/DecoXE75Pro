package com.tplink.libtpnetwork.cloud.nbu.repository;

import androidx.lifecycle.LiveData;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.apps.network.cloud.nbu.repo.backup.NbuConfigBackupIntegratedRepository;
import com.tplink.libtpnetwork.cloud.CloudDataStore;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import gm.l;
import io.reactivex.z;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u001b\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/nbu/repository/NbuConfigurationBackupRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/backup/NbuConfigBackupIntegratedRepository;", "Landroidx/lifecycle/LiveData;", "", "Y4", "Lio/reactivex/z;", "", "Lcom/tplink/apps/network/cloud/nbu/model/backup/ConfigBackupBean;", "V4", "", "configFile", "w4", "v4", "Lcom/tplink/libtpnetwork/utils/livedata/SingleLiveEvent;", "q", "Lcom/tplink/libtpnetwork/utils/livedata/SingleLiveEvent;", "mConfigBackupCloudFetchEvent", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "r", "a", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class NbuConfigurationBackupRepository extends NbuConfigBackupIntegratedRepository {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f56091r = new a((u) null);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final String f56092s = "5904ba3b";

    /* renamed from: t  reason: collision with root package name */
    public static final int f56093t = 4;

    /* renamed from: u  reason: collision with root package name */
    public static final int f56094u = 16;

    /* renamed from: v  reason: collision with root package name */
    public static final int f56095v = 144;

    /* renamed from: w  reason: collision with root package name */
    public static final int f56096w = 4;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public final SingleLiveEvent<Boolean> f56097q;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/nbu/repository/NbuConfigurationBackupRepository$a;", "", "", "CONFIG_APP_WORK_MODE_START_POS", "I", "CONFIG_DEVICE_WORK_MODE_START_POS", "", "MAGIC_NUMBER_DEVICE", "Ljava/lang/String;", "MAGIC_NUMBER_LENGTH", "WORK_MODE_LENGTH", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NbuConfigurationBackupRepository(@NotNull d dVar) {
        this(dVar, (com.tplink.apps.network.cloud.basic.repo.a) null, 2, (u) null);
        f0.p(dVar, "accountContext");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NbuConfigurationBackupRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "cloudCacheStore");
        this.f56097q = new SingleLiveEvent<>();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NbuConfigurationBackupRepository(d dVar, com.tplink.apps.network.cloud.basic.repo.a aVar, int i10, u uVar) {
        this(dVar, (i10 & 2) != 0 ? new CloudDataStore(dVar) : aVar);
    }

    /* access modifiers changed from: private */
    public static final void W4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X4(NbuConfigurationBackupRepository nbuConfigurationBackupRepository) {
        f0.p(nbuConfigurationBackupRepository, "this$0");
        nbuConfigurationBackupRepository.f56097q.n(Boolean.TRUE);
    }

    @NotNull
    public final z<List<ConfigBackupBean>> V4() {
        z<List<ConfigBackupBean>> doFinally = K1().doOnSubscribe(new c(new NbuConfigurationBackupRepository$checkCloudBackupConfigInfo$1(this))).doFinally(new d(this));
        f0.o(doFinally, "fun checkCloudBackupConf…t.postValue(true) }\n    }");
        return doFinally;
    }

    @NotNull
    public final LiveData<Boolean> Y4() {
        return this.f56097q;
    }

    @NotNull
    public String v4(@NotNull String str) {
        f0.p(str, "configFile");
        byte[] bArr = new byte[16];
        System.arraycopy(xd.a.c(str), w4(str) ? 144 : 4, bArr, 0, 16);
        return new String(bArr, kotlin.text.d.f92868b);
    }

    public boolean w4(@NotNull String str) {
        f0.p(str, "configFile");
        byte[] bArr = new byte[4];
        System.arraycopy(xd.a.c(str), 0, bArr, 0, 4);
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 4; i10++) {
            byte b10 = bArr[i10];
            s0 s0Var = s0.f92571a;
            String format = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
            f0.o(format, "format(format, *args)");
            sb2.append(format);
        }
        String sb3 = sb2.toString();
        f0.o(sb3, "hex.toString()");
        return u.K1("5904ba3b", sb3, true);
    }
}
