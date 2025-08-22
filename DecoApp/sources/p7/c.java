package p7;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.design.c;
import com.tplink.design.list.TPSingleLineItemView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0011\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001f#B\u000f\u0012\u0006\u0010!\u001a\u00020\u001c¢\u0006\u0004\b1\u00102J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0010\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000eJ\u000e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u001aJ\u000e\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cR\u0014\u0010!\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010 ¨\u00063"}, d2 = {"Lp7/c;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "k", "getItemCount", "holder", "position", "Lkotlin/d1;", "h", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "list", "m", "", "selectedId", "q", "g", "profile", "l", "Lp7/c$b;", "listener", "n", "Landroid/view/View$OnLongClickListener;", "o", "", "needHide", "p", "a", "Z", "isISPProfile", "", "b", "Ljava/util/List;", "mProfileList", "c", "Ljava/lang/String;", "selectedProfileId", "d", "Lp7/c$b;", "itemListener", "e", "Landroid/view/View$OnLongClickListener;", "itemLongClickListener", "f", "isNeedHide", "<init>", "(Z)V", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class c extends RecyclerView.Adapter<com.tplink.design.list.c> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f34685g = new a((u) null);

    /* renamed from: h  reason: collision with root package name */
    private static final float f34686h = 0.4f;

    /* renamed from: i  reason: collision with root package name */
    private static final float f34687i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private static sb.c f34688j;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f34689a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<InternetMultiWanProfile> f34690b = new ArrayList();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f34691c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private b f34692d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private View.OnLongClickListener f34693e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f34694f;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lp7/c$a;", "", "", "END_ICON_ALPHA_100", "F", "END_ICON_ALPHA_40", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lp7/c$b;", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "Lkotlin/d1;", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull InternetMultiWanProfile internetMultiWanProfile);

        void b(@NotNull InternetMultiWanProfile internetMultiWanProfile);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    /* renamed from: p7.c$c  reason: collision with other inner class name */
    public static final class C0313c<T> implements Comparator {
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
            r2 = r2.getProfileId();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final int compare(T r2, T r3) {
            /*
                r1 = this;
                com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r2 = (com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile) r2
                com.tplink.apps.data.internet.wan.model.ProfileInfo r2 = r2.getProfileInfo()
                r0 = 0
                if (r2 == 0) goto L_0x0014
                java.lang.String r2 = r2.getProfileId()
                if (r2 == 0) goto L_0x0014
                int r2 = java.lang.Integer.parseInt(r2)
                goto L_0x0015
            L_0x0014:
                r2 = r0
            L_0x0015:
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r3 = (com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile) r3
                com.tplink.apps.data.internet.wan.model.ProfileInfo r3 = r3.getProfileInfo()
                if (r3 == 0) goto L_0x002b
                java.lang.String r3 = r3.getProfileId()
                if (r3 == 0) goto L_0x002b
                int r0 = java.lang.Integer.parseInt(r3)
            L_0x002b:
                java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                int r2 = kotlin.comparisons.b.g(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: p7.c.C0313c.compare(java.lang.Object, java.lang.Object):int");
        }
    }

    public c(boolean z10) {
        this.f34689a = z10;
    }

    /* access modifiers changed from: private */
    public static final void i(c cVar, InternetMultiWanProfile internetMultiWanProfile, View view) {
        if (f34688j == null) {
            f34688j = new sb.c();
        }
        if (!f34688j.b(d.b("com/tplink/apps/feature/internet/multiwan/adapter/InternetProfileAdapter", "onBindViewHolder$lambda$3$lambda$0", new Object[]{view}))) {
            f0.p(cVar, "this$0");
            f0.p(internetMultiWanProfile, "$profile");
            ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
            cVar.q(profileInfo != null ? profileInfo.getProfileId() : null);
            b bVar = cVar.f34692d;
            if (bVar != null) {
                bVar.a(internetMultiWanProfile);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void j(c cVar, InternetMultiWanProfile internetMultiWanProfile, View view) {
        if (f34688j == null) {
            f34688j = new sb.c();
        }
        if (!f34688j.b(d.b("com/tplink/apps/feature/internet/multiwan/adapter/InternetProfileAdapter", "onBindViewHolder$lambda$3$lambda$1", new Object[]{view}))) {
            f0.p(cVar, "this$0");
            f0.p(internetMultiWanProfile, "$profile");
            b bVar = cVar.f34692d;
            if (bVar != null) {
                bVar.b(internetMultiWanProfile);
            }
        }
    }

    @Nullable
    public final InternetMultiWanProfile g() {
        String str;
        InternetMultiWanProfile next;
        Iterator<InternetMultiWanProfile> it2 = this.f34690b.iterator();
        do {
            str = null;
            if (!it2.hasNext()) {
                return null;
            }
            next = it2.next();
            ProfileInfo profileInfo = next.getProfileInfo();
            if (profileInfo != null) {
                str = profileInfo.getProfileId();
            }
        } while (!f0.g(str, this.f34691c));
        return next;
    }

    public int getItemCount() {
        return this.f34690b.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull com.tplink.design.list.c cVar, int i10) {
        String str;
        float f10;
        ImageView imageView;
        f0.p(cVar, "holder");
        InternetMultiWanProfile internetMultiWanProfile = this.f34690b.get(i10);
        TPSingleLineItemView T = cVar.T();
        T.setTag(internetMultiWanProfile);
        ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
        if (profileInfo == null || (str = profileInfo.getProfileName()) == null) {
            str = "";
        }
        T.setTitleText(str);
        T.setActionMode(1);
        String str2 = this.f34691c;
        ProfileInfo profileInfo2 = internetMultiWanProfile.getProfileInfo();
        T.setActionChecked(f0.g(str2, profileInfo2 != null ? profileInfo2.getProfileId() : null));
        boolean z10 = false;
        T.getActionRadio().setClickable(false);
        if (this.f34689a) {
            T.setEndIcon(c.f.mp_svg_nav_info);
            imageView = T.getEndIcon();
            f10 = 0.4f;
        } else {
            T.setEndIcon(c.f.mp_svg_edit_highlight);
            imageView = T.getEndIcon();
            f10 = 1.0f;
        }
        imageView.setAlpha(f10);
        T.setOnClickListener(new a(this, internetMultiWanProfile));
        T.getEndIcon().setOnClickListener(new b(this, internetMultiWanProfile));
        View.OnLongClickListener onLongClickListener = this.f34693e;
        if (onLongClickListener != null) {
            T.setOnLongClickListener(onLongClickListener);
        }
        int dimensionPixelOffset = T.getContext().getResources().getDimensionPixelOffset(b.f.tpds_all_dp_16);
        ViewGroup.LayoutParams layoutParams = T.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(dimensionPixelOffset, 0, dimensionPixelOffset, i10 == getItemCount() - 1 ? dimensionPixelOffset : 0);
        T.setLayoutParams(marginLayoutParams);
        b7.a.o(cVar, i10, getItemCount(), 0);
        TPSingleLineItemView T2 = cVar.T();
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        T2.K(z10);
        r7.a.g(cVar, !this.f34694f);
    }

    @NotNull
    /* renamed from: k */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }

    public final void l(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
        f0.p(internetMultiWanProfile, Scopes.PROFILE);
        this.f34690b.remove(internetMultiWanProfile);
        notifyDataSetChanged();
    }

    public final void m(@NotNull List<InternetMultiWanProfile> list) {
        f0.p(list, "list");
        this.f34690b.clear();
        this.f34690b.addAll(list);
        List<InternetMultiWanProfile> list2 = this.f34690b;
        if (list2.size() > 1) {
            y.n0(list2, new C0313c());
        }
        notifyDataSetChanged();
    }

    public final void n(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f34692d = bVar;
    }

    public final void o(@NotNull View.OnLongClickListener onLongClickListener) {
        f0.p(onLongClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f34693e = onLongClickListener;
    }

    public final void p(boolean z10) {
        if (this.f34694f != z10) {
            this.f34694f = z10;
            notifyDataSetChanged();
        }
    }

    public final void q(@Nullable String str) {
        this.f34691c = str;
        notifyDataSetChanged();
    }
}
