package z9;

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
import com.tplink.design.list.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0011\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001f#B\u000f\u0012\u0006\u0010!\u001a\u00020\u001c¢\u0006\u0004\b1\u00102J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0010\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000eJ\u000e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u001aJ\u000e\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cR\u0014\u0010!\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010 ¨\u00063"}, d2 = {"Lz9/d;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "k", "getItemCount", "holder", "position", "Lkotlin/d1;", "h", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "list", "m", "", "selectedId", "q", "g", "profile", "l", "Lz9/d$b;", "listener", "n", "Landroid/view/View$OnLongClickListener;", "o", "", "needHide", "p", "a", "Z", "isISPProfile", "", "b", "Ljava/util/List;", "mProfileList", "c", "Ljava/lang/String;", "selectedProfileId", "d", "Lz9/d$b;", "itemListener", "e", "Landroid/view/View$OnLongClickListener;", "itemLongClickListener", "f", "isNeedHide", "<init>", "(Z)V", "voip_release"}, k = 1, mv = {1, 7, 1})
public final class d extends RecyclerView.Adapter<c> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f53376g = new a((u) null);

    /* renamed from: h  reason: collision with root package name */
    private static final float f53377h = 0.4f;

    /* renamed from: i  reason: collision with root package name */
    private static final float f53378i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private static sb.c f53379j;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f53380a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<InternetMultiWanProfile> f53381b = new ArrayList();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f53382c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private b f53383d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private View.OnLongClickListener f53384e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f53385f;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lz9/d$a;", "", "", "END_ICON_ALPHA_100", "F", "END_ICON_ALPHA_40", "<init>", "()V", "voip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lz9/d$b;", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "Lkotlin/d1;", "a", "b", "voip_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull InternetMultiWanProfile internetMultiWanProfile);

        void b(@NotNull InternetMultiWanProfile internetMultiWanProfile);
    }

    public d(boolean z10) {
        this.f53380a = z10;
    }

    /* access modifiers changed from: private */
    public static final void i(d dVar, InternetMultiWanProfile internetMultiWanProfile, View view) {
        if (f53379j == null) {
            f53379j = new sb.c();
        }
        if (!f53379j.b(sb.d.b("com/tplink/apps/feature/voip/adapter/VoIPProfileAdapter", "onBindViewHolder$lambda$3$lambda$0", new Object[]{view}))) {
            f0.p(dVar, "this$0");
            f0.p(internetMultiWanProfile, "$profile");
            ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
            dVar.q(profileInfo != null ? profileInfo.getProfileId() : null);
            b bVar = dVar.f53383d;
            if (bVar != null) {
                bVar.a(internetMultiWanProfile);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void j(d dVar, InternetMultiWanProfile internetMultiWanProfile, View view) {
        if (f53379j == null) {
            f53379j = new sb.c();
        }
        if (!f53379j.b(sb.d.b("com/tplink/apps/feature/voip/adapter/VoIPProfileAdapter", "onBindViewHolder$lambda$3$lambda$1", new Object[]{view}))) {
            f0.p(dVar, "this$0");
            f0.p(internetMultiWanProfile, "$profile");
            b bVar = dVar.f53383d;
            if (bVar != null) {
                bVar.b(internetMultiWanProfile);
            }
        }
    }

    @Nullable
    public final InternetMultiWanProfile g() {
        String str;
        InternetMultiWanProfile next;
        Iterator<InternetMultiWanProfile> it2 = this.f53381b.iterator();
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
        } while (!f0.g(str, this.f53382c));
        return next;
    }

    public int getItemCount() {
        return this.f53381b.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        String str;
        float f10;
        ImageView imageView;
        f0.p(cVar, "holder");
        InternetMultiWanProfile internetMultiWanProfile = this.f53381b.get(i10);
        TPSingleLineItemView T = cVar.T();
        T.setTag(internetMultiWanProfile);
        ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
        if (profileInfo == null || (str = profileInfo.getProfileName()) == null) {
            str = "";
        }
        T.setTitleText(str);
        T.setActionMode(1);
        String str2 = this.f53382c;
        ProfileInfo profileInfo2 = internetMultiWanProfile.getProfileInfo();
        T.setActionChecked(f0.g(str2, profileInfo2 != null ? profileInfo2.getProfileId() : null));
        boolean z10 = false;
        T.getActionRadio().setClickable(false);
        if (this.f53380a) {
            T.setEndIcon(c.f.mp_svg_nav_info);
            imageView = T.getEndIcon();
            f10 = 0.4f;
        } else {
            T.setEndIcon(c.f.mp_svg_edit_highlight);
            imageView = T.getEndIcon();
            f10 = 1.0f;
        }
        imageView.setAlpha(f10);
        T.setOnClickListener(new b(this, internetMultiWanProfile));
        T.getEndIcon().setOnClickListener(new c(this, internetMultiWanProfile));
        View.OnLongClickListener onLongClickListener = this.f53384e;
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
        r7.a.g(cVar, !this.f53385f);
    }

    @NotNull
    /* renamed from: k */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }

    public final void l(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
        f0.p(internetMultiWanProfile, Scopes.PROFILE);
        this.f53381b.remove(internetMultiWanProfile);
        notifyDataSetChanged();
    }

    public final void m(@NotNull List<InternetMultiWanProfile> list) {
        f0.p(list, "list");
        this.f53381b.clear();
        this.f53381b.addAll(list);
        notifyDataSetChanged();
    }

    public final void n(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f53383d = bVar;
    }

    public final void o(@NotNull View.OnLongClickListener onLongClickListener) {
        f0.p(onLongClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f53384e = onLongClickListener;
    }

    public final void p(boolean z10) {
        if (this.f53385f != z10) {
            this.f53385f = z10;
            notifyDataSetChanged();
        }
    }

    public final void q(@Nullable String str) {
        this.f53382c = str;
        notifyDataSetChanged();
    }
}
