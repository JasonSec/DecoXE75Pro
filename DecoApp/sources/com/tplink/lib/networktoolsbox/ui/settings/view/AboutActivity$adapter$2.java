package com.tplink.lib.networktoolsbox.ui.settings.view;

import com.tplink.lib.networktoolsbox.b;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.settings.AboutAdapter;
import com.tplink.lib.networktoolsbox.ui.settings.model.AboutItem;
import ec.a;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import sk.c;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/AboutAdapter;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/settings/AboutAdapter;"}, k = 3, mv = {1, 7, 1})
final class AboutActivity$adapter$2 extends Lambda implements a<AboutAdapter> {
    final /* synthetic */ AboutActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AboutActivity$adapter$2(AboutActivity aboutActivity) {
        super(0);
        this.this$0 = aboutActivity;
    }

    @NotNull
    /* renamed from: a */
    public final AboutAdapter invoke() {
        final AboutActivity aboutActivity = this.this$0;
        return new AboutAdapter(new l<AboutItem, d1>() {

            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            /* renamed from: com.tplink.lib.networktoolsbox.ui.settings.view.AboutActivity$adapter$2$1$a */
            public /* synthetic */ class a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f54607a;

                /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
                /* JADX WARNING: Failed to process nested try/catch */
                /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
                /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
                static {
                    /*
                        com.tplink.lib.networktoolsbox.ui.settings.model.AboutItemType[] r0 = com.tplink.lib.networktoolsbox.ui.settings.model.AboutItemType.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        com.tplink.lib.networktoolsbox.ui.settings.model.AboutItemType r1 = com.tplink.lib.networktoolsbox.ui.settings.model.AboutItemType.TERM_OF_US     // Catch:{ NoSuchFieldError -> 0x0010 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                        r2 = 1
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                    L_0x0010:
                        com.tplink.lib.networktoolsbox.ui.settings.model.AboutItemType r1 = com.tplink.lib.networktoolsbox.ui.settings.model.AboutItemType.PRIVACY_POLICY     // Catch:{ NoSuchFieldError -> 0x0019 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                        r2 = 2
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                    L_0x0019:
                        com.tplink.lib.networktoolsbox.ui.settings.model.AboutItemType r1 = com.tplink.lib.networktoolsbox.ui.settings.model.AboutItemType.LICENSES     // Catch:{ NoSuchFieldError -> 0x0022 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                        r2 = 3
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                    L_0x0022:
                        f54607a = r0
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.settings.view.AboutActivity$adapter$2.AnonymousClass1.a.<clinit>():void");
                }
            }

            public final void a(@NotNull AboutItem aboutItem) {
                c cVar;
                String str;
                f0.p(aboutItem, "it");
                int i10 = a.f54607a[aboutItem.getType().ordinal()];
                if (i10 == 1) {
                    com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.About.PAGER_COMMON_WEB).withString("toolbar_title", aboutActivity.getString(c.r.tools_terms_of_use)).withString("url", b.f53821g).navigation();
                    cVar = sk.c.k();
                    str = a.C0487a.f65973o;
                } else if (i10 == 2) {
                    com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.About.PAGER_COMMON_WEB).withString("toolbar_title", aboutActivity.getString(c.r.tools_privacy_policy)).withString("url", b.f53820f).navigation();
                    cVar = sk.c.k();
                    str = a.C0487a.f65971n;
                } else if (i10 == 3) {
                    com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.About.PAGER_LICENSE_LIST).navigation();
                    cVar = sk.c.k();
                    str = a.C0487a.f65962i0;
                } else {
                    return;
                }
                cVar.u(a.b.f66010p, str);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((AboutItem) obj);
                return d1.f92397a;
            }
        });
    }
}
