package com.tplink.apps.data.parentalcontrols.athome.repository;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppUsages;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.athome.model.f;
import io.reactivex.z;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H&J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&J!\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u0004H&J\b\u0010\u000f\u001a\u00020\u0004H&J\b\u0010\u0010\u001a\u00020\u0004H&J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0006\u0010\b\u001a\u00020\u0007H&J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0006\u0010\b\u001a\u00020\u0007H&J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0006\u0010\b\u001a\u00020\u0007H&J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H&J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0018H&J&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0018H&J&\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0018H&J9\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00112\u0006\u0010\b\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\u0006\u0010\u001b\u001a\u00020\u0018H&¢\u0006\u0004\b%\u0010&JA\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00112\u0006\u0010\b\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0018H&¢\u0006\u0004\b'\u0010(JA\u0010)\u001a\b\u0012\u0004\u0012\u00020$0\u00112\u0006\u0010\b\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0018H&¢\u0006\u0004\b)\u0010(J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0018H&J&\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0018H&J&\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0018H&J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010/\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¨\u00060À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/repository/f0;", "Lcom/tplink/apps/data/parentalcontrols/athome/repository/g0;", "Landroidx/lifecycle/LiveData;", "Lkotlin/Pair;", "", "", "M", "", "ownerId", "Lkotlin/d1;", "l", "timestamp", "u0", "(Ljava/lang/String;Ljava/lang/Long;)V", "z1", "n", "N0", "Lio/reactivex/z;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/f;", "Z0", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "b1", "m", "h1", "Ljava/util/Date;", "selectDate", "t", "date", "u", "startDate", "endDate", "o", "m1", "", "appId", "categoryId", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppUsages;", "a0", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;)Lio/reactivex/z;", "v1", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;)Lio/reactivex/z;", "V0", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientUsages;", "r", "E", "Y0", "o1", "g1", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public interface f0 extends g0 {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @NotNull
        @Deprecated
        public static z<Boolean> a(@NotNull f0 f0Var) {
            return f0.super.k1();
        }

        @NotNull
        @Deprecated
        public static z<Integer> b(@NotNull f0 f0Var) {
            return f0.super.f0();
        }

        @Deprecated
        public static void c(@NotNull f0 f0Var) {
            f0.super.b0();
        }

        @Deprecated
        public static void d(@NotNull f0 f0Var, int i10) {
            f0.super.U0(i10);
        }

        @NotNull
        @Deprecated
        public static String e(@NotNull f0 f0Var) {
            return f0.super.G();
        }

        @NotNull
        @Deprecated
        public static String f(@NotNull f0 f0Var) {
            return f0.super.j();
        }

        @Deprecated
        public static boolean g(@NotNull f0 f0Var) {
            return f0.super.q();
        }

        @Deprecated
        public static boolean h(@NotNull f0 f0Var) {
            return f0.super.A0();
        }

        @Deprecated
        public static boolean i(@NotNull f0 f0Var) {
            return f0.super.B();
        }

        @Deprecated
        public static boolean j(@NotNull f0 f0Var) {
            return f0.super.d1();
        }

        @Deprecated
        public static boolean k(@NotNull f0 f0Var) {
            return f0.super.C1();
        }

        @Deprecated
        public static boolean l(@NotNull f0 f0Var) {
            return f0.super.c1();
        }

        @Deprecated
        public static boolean m(@NotNull f0 f0Var) {
            return f0.super.p0();
        }

        @Deprecated
        public static boolean n(@NotNull f0 f0Var) {
            return f0.super.x1();
        }
    }

    @NotNull
    z<ProfileDpiClientUsages> E(@NotNull String str, @NotNull Date date, @NotNull Date date2);

    @NotNull
    LiveData<Pair<Boolean, Long>> M();

    boolean N0();

    @NotNull
    z<ProfileDpiAppUsages> V0(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull Date date, @NotNull Date date2);

    @NotNull
    z<ProfileDpiClientUsages> Y0(@NotNull String str, @NotNull Date date, @NotNull Date date2);

    @NotNull
    z<f> Z0();

    @NotNull
    z<ProfileDpiAppUsages> a0(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull Date date);

    @NotNull
    z<ProfileInsights> b1(@NotNull String str);

    void g1(@NotNull String str);

    @NotNull
    z<ProfileInsights> h1(@NotNull String str);

    void l(@Nullable String str);

    @NotNull
    z<ProfileInsights> m(@NotNull String str);

    @NotNull
    z<ProfileInsights> m1(@NotNull String str, @NotNull Date date, @NotNull Date date2);

    boolean n();

    @NotNull
    z<ProfileInsights> o(@NotNull String str, @NotNull Date date, @NotNull Date date2);

    @NotNull
    z<Boolean> o1(@NotNull String str);

    @NotNull
    z<ProfileDpiClientUsages> r(@NotNull String str, @NotNull Date date);

    @NotNull
    z<ProfileInsights> t(@NotNull String str, @NotNull Date date);

    @NotNull
    z<ProfileInsights> u(@NotNull String str, @NotNull Date date);

    void u0(@NotNull String str, @Nullable Long l10);

    @NotNull
    z<ProfileDpiAppUsages> v1(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull Date date, @NotNull Date date2);

    boolean z1();
}
