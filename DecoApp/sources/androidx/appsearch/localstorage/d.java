package androidx.appsearch.localstorage;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appsearch.localstorage.stats.InitializeStats;
import androidx.appsearch.localstorage.stats.RemoveStats;
import androidx.appsearch.localstorage.stats.SearchStats;
import androidx.appsearch.localstorage.stats.a;
import androidx.appsearch.localstorage.stats.b;
import androidx.appsearch.localstorage.stats.d;
import androidx.core.util.r;
import com.google.android.icing.proto.DeleteStatsProto;
import com.google.android.icing.proto.InitializeStatsProto;
import com.google.android.icing.proto.e;
import com.google.android.icing.proto.e1;
import com.google.android.icing.proto.f2;
import com.google.android.icing.proto.i1;
import com.google.android.icing.proto.v0;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d {
    private d() {
    }

    static void a(@NonNull e eVar, @NonNull RemoveStats.a aVar) {
        r.l(eVar);
        r.l(aVar);
        aVar.d(eVar.j()).b(DeleteStatsProto.DeleteType.Code.DEPRECATED_QUERY.getNumber()).c(eVar.Z0());
    }

    static void b(@NonNull DeleteStatsProto deleteStatsProto, @NonNull RemoveStats.a aVar) {
        r.l(deleteStatsProto);
        r.l(aVar);
        aVar.d(deleteStatsProto.j()).b(deleteStatsProto.p8().getNumber()).c(deleteStatsProto.Z0());
    }

    static void c(@NonNull InitializeStatsProto initializeStatsProto, @NonNull InitializeStats.a aVar) {
        r.l(initializeStatsProto);
        r.l(aVar);
        aVar.j(initializeStatsProto.j()).d(initializeStatsProto.X7().getNumber()).h(initializeStatsProto.G5().getNumber()).n(initializeStatsProto.i6().getNumber()).e(initializeStatsProto.q7()).i(initializeStatsProto.l0()).o(initializeStatsProto.i7()).c(initializeStatsProto.d2().getNumber()).b(initializeStatsProto.e6()).p(initializeStatsProto.M());
    }

    static void d(@NonNull v0 v0Var, @NonNull a.C0018a aVar) {
        r.l(v0Var);
        r.l(aVar);
        aVar.f(v0Var.j()).c(v0Var.J3()).e(v0Var.l0()).g(v0Var.A6()).b(v0Var.c1()).d(v0Var.I()).j(v0Var.t6()).i(v0Var.O6()).k(v0Var.P());
    }

    static void e(@NonNull e1 e1Var, @NonNull b.a aVar) {
        r.l(e1Var);
        r.l(aVar);
        aVar.g(e1Var.j()).d(e1Var.G6()).e(e1Var.d8()).f(e1Var.X2()).c(e1Var.U3()).h(e1Var.y6().T2());
    }

    static void f(@NonNull i1 i1Var, @NonNull SearchStats.a aVar) {
        r.l(i1Var);
        r.l(aVar);
        aVar.h(i1Var.j()).t(i1Var.g0()).j(i1Var.G0()).e(i1Var.T0()).f(i1Var.e1()).m(i1Var.u8()).b(i1Var.B4()).g(i1Var.r3()).i(i1Var.A0()).l(i1Var.x7().getNumber()).q(i1Var.p5()).r(i1Var.A5()).k(i1Var.J7()).n(i1Var.N2()).d(i1Var.x4());
    }

    static void g(@NonNull f2 f2Var, @NonNull d.a aVar) {
        r.l(f2Var);
        r.l(aVar);
        aVar.f(f2Var.o5()).d(f2Var.X4()).c(f2Var.e8()).e(f2Var.r2()).b(f2Var.f3());
    }
}
