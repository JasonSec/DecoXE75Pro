package u7;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.design.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0011\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001e\"B\u000f\u0012\u0006\u0010 \u001a\u00020\u001b¢\u0006\u0004\b0\u00101J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0010\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u0013\u001a\u00020\u000bJ\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0019J\u000e\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001bR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010\u001f¨\u00062"}, d2 = {"Lu7/d;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "l", "getItemCount", "holder", "position", "Lkotlin/d1;", "i", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "list", "n", "profile", "r", "g", "h", "m", "Lu7/d$b;", "listener", "o", "Landroid/view/View$OnLongClickListener;", "p", "", "needHide", "q", "a", "Z", "isISPProfile", "", "b", "Ljava/util/List;", "mData", "c", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "selectedProfile", "d", "Lu7/d$b;", "itemListener", "e", "Landroid/view/View$OnLongClickListener;", "itemLongClickListener", "f", "isNeedHide", "<init>", "(Z)V", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class d extends RecyclerView.Adapter<c> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f35097g = new a((u) null);

    /* renamed from: h  reason: collision with root package name */
    private static final float f35098h = 0.4f;

    /* renamed from: i  reason: collision with root package name */
    private static final float f35099i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private static sb.c f35100j;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f35101a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<InternetMultiWanProfile> f35102b = new ArrayList();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private InternetMultiWanProfile f35103c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private b f35104d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private View.OnLongClickListener f35105e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f35106f;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lu7/d$a;", "", "", "END_ICON_ALPHA_100", "F", "END_ICON_ALPHA_40", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lu7/d$b;", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "Lkotlin/d1;", "a", "b", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull InternetMultiWanProfile internetMultiWanProfile);

        void b(@NotNull InternetMultiWanProfile internetMultiWanProfile);
    }

    public d(boolean z10) {
        this.f35101a = z10;
    }

    /* access modifiers changed from: private */
    public static final void j(d dVar, InternetMultiWanProfile internetMultiWanProfile, View view) {
        if (f35100j == null) {
            f35100j = new sb.c();
        }
        if (!f35100j.b(sb.d.b("com/tplink/apps/feature/iptv/multiwan/adapter/IPTVProfileAdapter", "onBindViewHolder$lambda$3$lambda$0", new Object[]{view}))) {
            f0.p(dVar, "this$0");
            f0.p(internetMultiWanProfile, "$profile");
            dVar.r(internetMultiWanProfile);
            b bVar = dVar.f35104d;
            if (bVar != null) {
                bVar.a(internetMultiWanProfile);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void k(d dVar, InternetMultiWanProfile internetMultiWanProfile, View view) {
        if (f35100j == null) {
            f35100j = new sb.c();
        }
        if (!f35100j.b(sb.d.b("com/tplink/apps/feature/iptv/multiwan/adapter/IPTVProfileAdapter", "onBindViewHolder$lambda$3$lambda$1", new Object[]{view}))) {
            f0.p(dVar, "this$0");
            f0.p(internetMultiWanProfile, "$profile");
            b bVar = dVar.f35104d;
            if (bVar != null) {
                bVar.b(internetMultiWanProfile);
            }
        }
    }

    public final void g() {
        this.f35103c = null;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f35102b.size();
    }

    @Nullable
    public final InternetMultiWanProfile h() {
        return this.f35103c;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        String str;
        boolean z10;
        float f10;
        ImageView imageView;
        String str2;
        ProfileInfo profileInfo;
        ProfileInfo profileInfo2;
        ProfileInfo profileInfo3;
        f0.p(cVar, "holder");
        InternetMultiWanProfile internetMultiWanProfile = this.f35102b.get(i10);
        TPSingleLineItemView T = cVar.T();
        T.setTag(internetMultiWanProfile);
        ProfileInfo profileInfo4 = internetMultiWanProfile.getProfileInfo();
        if (profileInfo4 == null || (str = profileInfo4.getProfileName()) == null) {
            str = "";
        }
        T.setTitleText(str);
        T.setActionMode(1);
        InternetMultiWanProfile internetMultiWanProfile2 = this.f35103c;
        String str3 = null;
        boolean z11 = false;
        if ((internetMultiWanProfile2 != null ? internetMultiWanProfile2.getProfileInfo() : null) == null) {
            z10 = false;
        } else {
            InternetMultiWanProfile internetMultiWanProfile3 = this.f35103c;
            if (f0.g((internetMultiWanProfile3 == null || (profileInfo3 = internetMultiWanProfile3.getProfileInfo()) == null) ? null : profileInfo3.getIspType(), "app_preset")) {
                InternetMultiWanProfile internetMultiWanProfile4 = this.f35103c;
                str2 = (internetMultiWanProfile4 == null || (profileInfo2 = internetMultiWanProfile4.getProfileInfo()) == null) ? null : profileInfo2.getProfileName();
                ProfileInfo profileInfo5 = internetMultiWanProfile.getProfileInfo();
                if (profileInfo5 != null) {
                    str3 = profileInfo5.getProfileName();
                }
            } else {
                InternetMultiWanProfile internetMultiWanProfile5 = this.f35103c;
                str2 = (internetMultiWanProfile5 == null || (profileInfo = internetMultiWanProfile5.getProfileInfo()) == null) ? null : profileInfo.getProfileId();
                ProfileInfo profileInfo6 = internetMultiWanProfile.getProfileInfo();
                if (profileInfo6 != null) {
                    str3 = profileInfo6.getProfileId();
                }
            }
            z10 = f0.g(str2, str3);
        }
        T.setActionChecked(z10);
        T.getActionRadio().setClickable(false);
        if (this.f35101a) {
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
        View.OnLongClickListener onLongClickListener = this.f35105e;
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
            z11 = true;
        }
        T2.K(z11);
        r7.a.g(cVar, !this.f35106f);
    }

    @NotNull
    /* renamed from: l */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000f, code lost:
        r0 = r0.getProfileInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m(@org.jetbrains.annotations.NotNull com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r3) {
        /*
            r2 = this;
            java.lang.String r0 = "profile"
            kotlin.jvm.internal.f0.p(r3, r0)
            java.util.List<com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile> r0 = r2.f35102b
            r0.remove(r3)
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r2.f35103c
            r1 = 0
            if (r0 == 0) goto L_0x001a
            com.tplink.apps.data.internet.wan.model.ProfileInfo r0 = r0.getProfileInfo()
            if (r0 == 0) goto L_0x001a
            java.lang.String r0 = r0.getProfileId()
            goto L_0x001b
        L_0x001a:
            r0 = r1
        L_0x001b:
            com.tplink.apps.data.internet.wan.model.ProfileInfo r3 = r3.getProfileInfo()
            if (r3 == 0) goto L_0x0026
            java.lang.String r3 = r3.getProfileId()
            goto L_0x0027
        L_0x0026:
            r3 = r1
        L_0x0027:
            boolean r3 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r3 == 0) goto L_0x002f
            r2.f35103c = r1
        L_0x002f:
            r2.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u7.d.m(com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile):void");
    }

    public final void n(@NotNull List<InternetMultiWanProfile> list) {
        f0.p(list, "list");
        this.f35102b.clear();
        this.f35102b.addAll(list);
        notifyDataSetChanged();
    }

    public final void o(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f35104d = bVar;
    }

    public final void p(@NotNull View.OnLongClickListener onLongClickListener) {
        f0.p(onLongClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f35105e = onLongClickListener;
    }

    public final void q(boolean z10) {
        if (this.f35106f != z10) {
            this.f35106f = z10;
            notifyDataSetChanged();
        }
    }

    public final void r(@Nullable InternetMultiWanProfile internetMultiWanProfile) {
        this.f35103c = internetMultiWanProfile;
        notifyDataSetChanged();
    }
}
