package com.tplink.apps.data.security.homeshield.repository;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelist;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH&J\"\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u001e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&J\u001e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H&J\b\u0010\u001b\u001a\u00020\u0004H&J\u0014\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00130\u000bH&J\u0014\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00130\u000eH&J\u0016\u0010\u001f\u001a\u00020\u00172\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H&¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/repository/m0;", "", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSecurityType;", "type", "", "j", "f", "", "throwable", "", "b", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusWhitelist;", "g", "Lio/reactivex/z;", "i", "", "", "selectedMacList", "", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusWhitelistClient;", "l", "addList", "Lio/reactivex/a;", "a", "macList", "h", "c", "e", "k", "urls", "d", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public interface m0 {
    @NotNull
    a a(@NotNull AntivirusSecurityType antivirusSecurityType, @NotNull List<AntivirusWhitelistClient> list);

    boolean b(@NotNull Throwable th2);

    int c();

    @NotNull
    a d(@NotNull List<String> list);

    @NotNull
    LiveData<List<String>> e();

    int f(@Nullable AntivirusSecurityType antivirusSecurityType);

    @NotNull
    LiveData<AntivirusWhitelist> g();

    @NotNull
    a h(@NotNull AntivirusSecurityType antivirusSecurityType, @NotNull List<String> list);

    @NotNull
    z<AntivirusWhitelist> i();

    int j(@Nullable AntivirusSecurityType antivirusSecurityType);

    @NotNull
    z<List<String>> k();

    @NotNull
    z<List<AntivirusWhitelistClient>> l(@NotNull Set<String> set);
}
