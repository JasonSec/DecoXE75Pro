package androidx.navigation.ui;

import android.annotation.SuppressLint;
import android.view.Menu;
import androidx.customview.widget.c;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavGraph;
import java.util.HashSet;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\nB+\b\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\n\u0010\u0011R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00138G¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0014¨\u0006\u0018"}, d2 = {"Landroidx/navigation/ui/d;", "", "", "", "a", "Ljava/util/Set;", "d", "()Ljava/util/Set;", "topLevelDestinations", "Landroidx/customview/widget/c;", "b", "Landroidx/customview/widget/c;", "c", "()Landroidx/customview/widget/c;", "openableLayout", "Landroidx/navigation/ui/d$b;", "Landroidx/navigation/ui/d$b;", "()Landroidx/navigation/ui/d$b;", "fallbackOnNavigateUpListener", "Landroidx/drawerlayout/widget/DrawerLayout;", "()Landroidx/drawerlayout/widget/DrawerLayout;", "drawerLayout", "<init>", "(Ljava/util/Set;Landroidx/customview/widget/c;Landroidx/navigation/ui/d$b;)V", "navigation-ui_release"}, k = 1, mv = {1, 6, 0})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Set<Integer> f12753a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final c f12754b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final b f12755c;

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0015\u0010\u0019B\u0015\b\u0016\u0012\n\u0010\u001b\u001a\u00020\u001a\"\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u001cB\u0017\b\u0016\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d¢\u0006\u0004\b\u0015\u0010\u001eJ\u0012\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bJ\b\u0010\f\u001a\u00020\u000bH\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u001f"}, d2 = {"Landroidx/navigation/ui/d$a;", "", "Landroidx/drawerlayout/widget/DrawerLayout;", "drawerLayout", "b", "Landroidx/customview/widget/c;", "openableLayout", "d", "Landroidx/navigation/ui/d$b;", "fallbackOnNavigateUpListener", "c", "Landroidx/navigation/ui/d;", "a", "", "", "Ljava/util/Set;", "topLevelDestinations", "Landroidx/customview/widget/c;", "Landroidx/navigation/ui/d$b;", "Landroidx/navigation/NavGraph;", "navGraph", "<init>", "(Landroidx/navigation/NavGraph;)V", "Landroid/view/Menu;", "topLevelMenu", "(Landroid/view/Menu;)V", "", "topLevelDestinationIds", "([I)V", "", "(Ljava/util/Set;)V", "navigation-ui_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Set<Integer> f12756a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private c f12757b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private b f12758c;

        public a(@NotNull Menu menu) {
            f0.p(menu, "topLevelMenu");
            this.f12756a = new HashSet();
            int size = menu.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f12756a.add(Integer.valueOf(menu.getItem(i10).getItemId()));
            }
        }

        public a(@NotNull NavGraph navGraph) {
            f0.p(navGraph, "navGraph");
            HashSet hashSet = new HashSet();
            this.f12756a = hashSet;
            hashSet.add(Integer.valueOf(NavGraph.f12568p.a(navGraph).w()));
        }

        public a(@NotNull Set<Integer> set) {
            f0.p(set, "topLevelDestinationIds");
            HashSet hashSet = new HashSet();
            this.f12756a = hashSet;
            hashSet.addAll(set);
        }

        public a(@NotNull int... iArr) {
            f0.p(iArr, "topLevelDestinationIds");
            this.f12756a = new HashSet();
            for (int valueOf : iArr) {
                this.f12756a.add(Integer.valueOf(valueOf));
            }
        }

        @NotNull
        @SuppressLint({"SyntheticAccessor"})
        public final d a() {
            return new d(this.f12756a, this.f12757b, this.f12758c, (u) null);
        }

        @NotNull
        @Deprecated(message = "Use {@link #setOpenableLayout(Openable)}.")
        public final a b(@Nullable DrawerLayout drawerLayout) {
            this.f12757b = drawerLayout;
            return this;
        }

        @NotNull
        public final a c(@Nullable b bVar) {
            this.f12758c = bVar;
            return this;
        }

        @NotNull
        public final a d(@Nullable c cVar) {
            this.f12757b = cVar;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Landroidx/navigation/ui/d$b;", "", "", "b", "navigation-ui_release"}, k = 1, mv = {1, 6, 0})
    public interface b {
        boolean b();
    }

    private d(Set<Integer> set, c cVar, b bVar) {
        this.f12753a = set;
        this.f12754b = cVar;
        this.f12755c = bVar;
    }

    public /* synthetic */ d(Set set, c cVar, b bVar, u uVar) {
        this(set, cVar, bVar);
    }

    @Deprecated(message = "Use {@link #getOpenableLayout()}.")
    @Nullable
    public final DrawerLayout a() {
        c cVar = this.f12754b;
        if (cVar instanceof DrawerLayout) {
            return (DrawerLayout) cVar;
        }
        return null;
    }

    @Nullable
    public final b b() {
        return this.f12755c;
    }

    @Nullable
    public final c c() {
        return this.f12754b;
    }

    @NotNull
    public final Set<Integer> d() {
        return this.f12753a;
    }
}
