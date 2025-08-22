package com.tplink.apps.data.security.norton.repository;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.security.norton.model.NortonSecurityScanInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityTip;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\b\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0007H&J\b\u0010\u000b\u001a\u00020\nH&J\b\u0010\r\u001a\u00020\fH&J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH&J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH&J\b\u0010\u0012\u001a\u00020\u0007H&J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0007H&J\b\u0010\u0016\u001a\u00020\fH&J\b\u0010\u0017\u001a\u00020\u0013H&J\b\u0010\u0018\u001a\u00020\u0013H&J\b\u0010\u0019\u001a\u00020\nH&J\b\u0010\u001a\u001a\u00020\u0007H&J\b\u0010\u001b\u001a\u00020\fH&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/security/norton/repository/c;", "", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;", "e", "Lio/reactivex/z;", "g", "", "a", "i", "", "r", "Lkotlin/d1;", "f", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityTip;", "type", "d", "p", "k", "", "o", "j", "c", "m", "l", "b", "q", "h", "norton_release"}, k = 1, mv = {1, 7, 1})
public interface c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f29224a = a.f29226a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f29225b = "tplink://modular.platform/feature/more/wireless_guest/transfer";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/data/security/norton/repository/c$a;", "", "", "b", "Ljava/lang/String;", "GUEST_NETWORK_PAGE_URL", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f29226a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f29227b = "tplink://modular.platform/feature/more/wireless_guest/transfer";

        private a() {
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class b {
        @NotNull
        @Deprecated
        public static String a(@NotNull c cVar) {
            return c.super.o();
        }
    }

    boolean a();

    int b();

    void c();

    boolean d(@NotNull NortonSecurityTip nortonSecurityTip);

    @NotNull
    LiveData<NortonSecurityScanInfo> e();

    void f();

    @NotNull
    z<NortonSecurityScanInfo> g();

    void h();

    boolean i();

    boolean j();

    boolean k();

    @NotNull
    String l();

    @NotNull
    String m();

    @NotNull
    String o() {
        return "tplink://modular.platform/feature/more/wireless_guest/transfer";
    }

    void p(@NotNull NortonSecurityTip nortonSecurityTip);

    boolean q();

    int r();
}
