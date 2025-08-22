package androidx.window.embedding;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.util.Pair;
import android.view.WindowMetrics;
import androidx.window.core.ExperimentalWindowApi;
import androidx.window.extensions.embedding.ActivityRule;
import androidx.window.extensions.embedding.ActivityStack;
import androidx.window.extensions.embedding.EmbeddingRule;
import androidx.window.extensions.embedding.SplitInfo;
import androidx.window.extensions.embedding.SplitPairRule;
import androidx.window.extensions.embedding.SplitPlaceholderRule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J,\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u0007*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ,\u0010\u000b\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u0007*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fJ(\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\b0\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007J(\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00150\b0\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0007J\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000fH\u0007J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000fH\u0007J\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000f¨\u0006%"}, d2 = {"Landroidx/window/embedding/i;", "", "Landroidx/window/extensions/embedding/SplitInfo;", "splitInfo", "Landroidx/window/embedding/t;", "h", "F", "S", "Landroid/util/Pair;", "f", "(Landroid/util/Pair;)Ljava/lang/Object;", "g", "", "splitInfoList", "i", "", "Landroidx/window/embedding/u;", "splitPairFilters", "Ljava/util/function/Predicate;", "Landroid/app/Activity;", "m", "Landroid/content/Intent;", "k", "Landroidx/window/embedding/SplitRule;", "splitRule", "Landroid/view/WindowMetrics;", "s", "Landroidx/window/embedding/a;", "activityFilters", "o", "q", "Landroidx/window/embedding/m;", "rules", "Landroidx/window/extensions/embedding/EmbeddingRule;", "j", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
@ExperimentalWindowApi
public final class i {
    private final <F, S> F f(Pair<F, S> pair) {
        f0.p(pair, "<this>");
        return pair.first;
    }

    private final <F, S> S g(Pair<F, S> pair) {
        f0.p(pair, "<this>");
        return pair.second;
    }

    private final t h(SplitInfo splitInfo) {
        boolean z10;
        ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
        f0.o(primaryActivityStack, "splitInfo.primaryActivityStack");
        boolean z11 = false;
        try {
            z10 = primaryActivityStack.isEmpty();
        } catch (NoSuchMethodError unused) {
            z10 = false;
        }
        List activities = primaryActivityStack.getActivities();
        f0.o(activities, "primaryActivityStack.activities");
        c cVar = new c(activities, z10);
        ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
        f0.o(secondaryActivityStack, "splitInfo.secondaryActivityStack");
        try {
            z11 = secondaryActivityStack.isEmpty();
        } catch (NoSuchMethodError unused2) {
        }
        List activities2 = secondaryActivityStack.getActivities();
        f0.o(activities2, "secondaryActivityStack.activities");
        return new t(cVar, new c(activities2, z11), splitInfo.getSplitRatio());
    }

    /* access modifiers changed from: private */
    public static final boolean l(i iVar, Set set, Pair pair) {
        f0.p(iVar, "this$0");
        f0.p(set, "$splitPairFilters");
        f0.o(pair, "(first, second)");
        Activity activity = (Activity) iVar.f(pair);
        Intent intent = (Intent) iVar.g(pair);
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (((u) it2.next()).d(activity, intent)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final boolean n(i iVar, Set set, Pair pair) {
        f0.p(iVar, "this$0");
        f0.p(set, "$splitPairFilters");
        f0.o(pair, "(first, second)");
        Activity activity = (Activity) iVar.f(pair);
        Activity activity2 = (Activity) iVar.g(pair);
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (((u) it2.next()).e(activity, activity2)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final boolean p(Set set, Activity activity) {
        f0.p(set, "$activityFilters");
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            f0.o(activity, "activity");
            if (((a) it2.next()).c(activity)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final boolean r(Set set, Intent intent) {
        f0.p(set, "$activityFilters");
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            f0.o(intent, "intent");
            if (((a) it2.next()).d(intent)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final boolean t(SplitRule splitRule, WindowMetrics windowMetrics) {
        f0.p(splitRule, "$splitRule");
        f0.o(windowMetrics, "windowMetrics");
        return splitRule.a(windowMetrics);
    }

    @NotNull
    public final List<t> i(@NotNull List<? extends SplitInfo> list) {
        f0.p(list, "splitInfoList");
        Iterable<SplitInfo> iterable = list;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (SplitInfo h10 : iterable) {
            arrayList.add(h(h10));
        }
        return arrayList;
    }

    @NotNull
    public final Set<EmbeddingRule> j(@NotNull Set<? extends m> set) {
        SplitPairRule build;
        String str;
        f0.p(set, "rules");
        ArrayList arrayList = new ArrayList(v.Z(set, 10));
        for (m mVar : set) {
            if (mVar instanceof v) {
                v vVar = (v) mVar;
                build = new SplitPairRule.Builder(m(vVar.g()), k(vVar.g()), s((SplitRule) mVar)).setSplitRatio(vVar.e()).setLayoutDirection(vVar.b()).setShouldFinishPrimaryWithSecondary(vVar.h()).setShouldFinishSecondaryWithPrimary(vVar.i()).setShouldClearTop(vVar.f()).build();
                str = "SplitPairRuleBuilder(\n  …                 .build()";
            } else if (mVar instanceof w) {
                w wVar = (w) mVar;
                build = new SplitPlaceholderRule.Builder(wVar.g(), o(wVar.f()), q(wVar.f()), s((SplitRule) mVar)).setSplitRatio(wVar.e()).setLayoutDirection(wVar.b()).build();
                str = "SplitPlaceholderRuleBuil…                 .build()";
            } else if (mVar instanceof b) {
                b bVar = (b) mVar;
                build = new ActivityRule.Builder(o(bVar.b()), q(bVar.b())).setShouldAlwaysExpand(bVar.a()).build();
                str = "ActivityRuleBuilder(\n   …                 .build()";
            } else {
                throw new IllegalArgumentException("Unsupported rule type");
            }
            f0.o(build, str);
            arrayList.add((EmbeddingRule) build);
        }
        return CollectionsKt___CollectionsKt.V5(arrayList);
    }

    @NotNull
    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    public final Predicate<Pair<Activity, Intent>> k(@NotNull Set<u> set) {
        f0.p(set, "splitPairFilters");
        return new d(this, set);
    }

    @NotNull
    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    public final Predicate<Pair<Activity, Activity>> m(@NotNull Set<u> set) {
        f0.p(set, "splitPairFilters");
        return new h(this, set);
    }

    @NotNull
    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    public final Predicate<Activity> o(@NotNull Set<a> set) {
        f0.p(set, "activityFilters");
        return new e(set);
    }

    @NotNull
    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    public final Predicate<Intent> q(@NotNull Set<a> set) {
        f0.p(set, "activityFilters");
        return new g(set);
    }

    @NotNull
    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    public final Predicate<WindowMetrics> s(@NotNull SplitRule splitRule) {
        f0.p(splitRule, "splitRule");
        return new f(splitRule);
    }
}
