package com.tplink.apps.data.report.repository;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.report.model.DpiAppBlockBean;
import com.tplink.apps.data.report.model.DpiMonthlyReportResult;
import com.tplink.apps.data.report.model.MonthlyReportResult;
import io.reactivex.z;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&J\b\u0010\r\u001a\u00020\fH&J\b\u0010\u000e\u001a\u00020\fH&J\b\u0010\u000f\u001a\u00020\fH&J\b\u0010\u0010\u001a\u00020\fH&J\b\u0010\u0011\u001a\u00020\fH&J\b\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0002H&J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0002H&J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0002H&J\b\u0010\u0018\u001a\u00020\fH&J\b\u0010\u0019\u001a\u00020\fH&J\u0010\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH&J\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH&J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH&J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u0002H&J\u0012\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u0002H&J\u0010\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\fH&J\b\u0010'\u001a\u00020%H&J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0(H&J\b\u0010*\u001a\u00020\fH&J\u0018\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001f2\u0006\u0010\u0015\u001a\u00020\u0002H&J\u0018\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001f2\u0006\u0010\u0015\u001a\u00020\u0002H&J\b\u0010-\u001a\u00020\u001aH&J\b\u0010.\u001a\u00020\u001aH&J\u0018\u00100\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0002H&J\u0018\u00101\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0002H&J\u0018\u00102\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0002H&J\u0018\u00103\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0002H&J\u0010\u00104\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0002H&J\b\u00105\u001a\u00020%H&J\b\u00106\u001a\u00020%H&¨\u00067À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/report/repository/k;", "", "", "rangeOfDate", "Lio/reactivex/z;", "Lcom/tplink/apps/data/report/model/MonthlyReportResult;", "u", "startDate", "endDate", "periodType", "Lcom/tplink/apps/data/report/model/DpiMonthlyReportResult;", "G", "", "x", "M", "b", "q", "L", "i", "h", "c", "ownerId", "k", "l", "e", "g", "", "id", "p", "", "m", "", "Lcom/tplink/apps/data/report/model/DpiAppBlockBean;", "o", "r", "K", "enable", "Lio/reactivex/a;", "s", "E", "Landroidx/lifecycle/LiveData;", "H", "n", "C", "t", "z", "J", "website", "B", "A", "y", "w", "v", "I", "j", "report_release"}, k = 1, mv = {1, 7, 1})
public interface k {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@NotNull k kVar) {
            return k.super.h();
        }

        @Deprecated
        public static boolean b(@NotNull k kVar) {
            return k.super.i();
        }
    }

    @NotNull
    io.reactivex.a A(@NotNull String str, @NotNull String str2);

    @NotNull
    io.reactivex.a B(@NotNull String str, @NotNull String str2);

    @Nullable
    List<String> C(@NotNull String str);

    @NotNull
    io.reactivex.a E();

    @NotNull
    z<DpiMonthlyReportResult> G(@NotNull String str, @NotNull String str2, @NotNull String str3);

    @NotNull
    LiveData<Boolean> H();

    @NotNull
    io.reactivex.a I();

    int J();

    @Nullable
    String K(@NotNull String str);

    boolean L();

    boolean M();

    boolean b();

    @Nullable
    String c();

    boolean e();

    boolean g();

    boolean h() {
        return false;
    }

    boolean i() {
        return false;
    }

    @NotNull
    io.reactivex.a j();

    @Nullable
    String k(@NotNull String str);

    @Nullable
    String l(@NotNull String str);

    @NotNull
    Map<String, String> m(int i10);

    boolean n();

    @NotNull
    List<DpiAppBlockBean> o();

    @NotNull
    String p(int i10);

    boolean q();

    @Nullable
    String r(@NotNull String str);

    @NotNull
    io.reactivex.a s(boolean z10);

    @Nullable
    List<String> t(@NotNull String str);

    @NotNull
    z<MonthlyReportResult> u(@NotNull String str);

    boolean v(@NotNull String str);

    @NotNull
    io.reactivex.a w(@NotNull String str, @NotNull String str2);

    boolean x();

    @NotNull
    io.reactivex.a y(@NotNull String str, @NotNull String str2);

    int z();
}
