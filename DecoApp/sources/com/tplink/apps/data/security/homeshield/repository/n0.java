package com.tplink.apps.data.security.homeshield.repository;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.security.homeshield.model.o;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0010\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H&J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\t\u001a\u00020\u0003H&J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH&J\b\u0010\u0010\u001a\u00020\u000fH&J\u0016\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\b\u0010\u0013\u001a\u00020\u000fH&J\b\u0010\u0015\u001a\u00020\u0014H\u0016¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/repository/n0;", "", "", "", "f", "h", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/security/homeshield/model/o;", "b", "scanType", "Lio/reactivex/z;", "j", "", "delay", "i", "Lio/reactivex/a;", "g", "clientsMac", "e", "c", "", "a", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public interface n0 {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@NotNull n0 n0Var) {
            return n0.super.a();
        }
    }

    boolean a() {
        return false;
    }

    @NotNull
    LiveData<o> b();

    @NotNull
    io.reactivex.a c();

    @NotNull
    io.reactivex.a e(@NotNull List<String> list);

    @NotNull
    List<String> f();

    @NotNull
    io.reactivex.a g();

    @NotNull
    List<String> h();

    @NotNull
    z<o> i(@NotNull String str, long j10);

    @NotNull
    z<o> j(@NotNull String str);
}
