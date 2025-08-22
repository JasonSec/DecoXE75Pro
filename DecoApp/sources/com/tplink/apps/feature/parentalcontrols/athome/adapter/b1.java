package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import g8.d0;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class b1 extends RecyclerView.Adapter<a> {

    /* renamed from: i  reason: collision with root package name */
    private static final int f35727i = 6;

    /* renamed from: a  reason: collision with root package name */
    protected List<String> f35728a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f35729b;

    /* renamed from: c  reason: collision with root package name */
    protected String f35730c = "default";

    /* renamed from: d  reason: collision with root package name */
    private Uri f35731d;

    /* renamed from: e  reason: collision with root package name */
    private File f35732e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f35733f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f35734g = false;

    /* renamed from: h  reason: collision with root package name */
    private c f35735h;

    static class a extends RecyclerView.a0 {
        d0 I;

        public a(@NonNull View view) {
            super(view);
            this.I = d0.a(view);
        }
    }

    public b1() {
        j();
    }

    private String g(Context context, String str) {
        int i10;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1838436441:
                if (str.equals("teenageBoy")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1349088399:
                if (str.equals("custom")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1156811743:
                if (str.equals("teenageGirl")) {
                    c10 = 2;
                    break;
                }
                break;
            case 97740:
                if (str.equals("boy")) {
                    c10 = 3;
                    break;
                }
                break;
            case 107866:
                if (str.equals("man")) {
                    c10 = 4;
                    break;
                }
                break;
            case 3173020:
                if (str.equals("girl")) {
                    c10 = 5;
                    break;
                }
                break;
            case 113313666:
                if (str.equals("woman")) {
                    c10 = 6;
                    break;
                }
                break;
            case 1544803905:
                if (str.equals("default")) {
                    c10 = 7;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                i10 = c.h.mp_hs_parent_control_profile_avatar_teen_boy;
                break;
            case 1:
                i10 = c.h.mp_hs_parent_control_profile_avatar_custom_upload;
                break;
            case 2:
                i10 = c.h.mp_hs_parent_control_profile_avatar_teen_girl;
                break;
            case 3:
                i10 = c.h.mp_hs_parent_control_profile_avatar_child_boy;
                break;
            case 4:
                i10 = c.h.mp_hs_parent_control_profile_avatar_adult_male;
                break;
            case 5:
                i10 = c.h.mp_hs_parent_control_profile_avatar_child_girl;
                break;
            case 6:
                i10 = c.h.mp_hs_parent_control_profile_avatar_adult_female;
                break;
            case 7:
                i10 = c.h.mp_hs_parent_control_profile_avatar_custom;
                break;
            default:
                return str;
        }
        return context.getString(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        if (this.f35735h == null) {
            this.f35735h = new sb.c();
        }
        if (!this.f35735h.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlAvatarAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f35729b.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean l(String str) {
        return Boolean.valueOf(this.f35730c.equals(str));
    }

    public int getItemCount() {
        List<String> list = this.f35728a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* access modifiers changed from: protected */
    public int h(String str) {
        return com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(str);
    }

    public String i() {
        boolean z10 = (this.f35731d == null && this.f35733f == null && this.f35732e == null) ? false : true;
        String str = TextUtils.isEmpty(this.f35730c) ? "default" : this.f35730c;
        return (!z10 || !"default".equals(str)) ? str : "custom";
    }

    /* access modifiers changed from: protected */
    public void j() {
        ArrayList arrayList = new ArrayList();
        this.f35728a = arrayList;
        arrayList.add("girl");
        this.f35728a.add("boy");
        this.f35728a.add("teenageGirl");
        this.f35728a.add("teenageBoy");
        this.f35728a.add("woman");
        this.f35728a.add("man");
        this.f35728a.add("default");
        this.f35728a.add("custom");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00e6  */
    /* renamed from: m */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.apps.feature.parentalcontrols.athome.adapter.b1.a r8, int r9) {
        /*
            r7 = this;
            java.util.List<java.lang.String> r0 = r7.f35728a
            java.lang.Object r0 = r0.get(r9)
            java.lang.String r0 = (java.lang.String) r0
            android.view.View r1 = r8.f13134a
            android.content.Context r1 = r1.getContext()
            java.lang.String r2 = r7.g(r1, r0)
            g8.d0 r3 = r8.I
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.getRoot()
            r3.setContentDescription(r2)
            com.bumptech.glide.l r2 = com.bumptech.glide.c.E(r1)
            r3 = 0
            r4 = 1113587712(0x42600000, float:56.0)
            r5 = 6
            if (r9 != r5) goto L_0x0051
            android.net.Uri r6 = r7.f35731d
            if (r6 == 0) goto L_0x0051
            g8.d0 r9 = r8.I
            com.google.android.material.imageview.ShapeableImageView r9 = r9.f47211b
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.DST
            r9.setImageTintMode(r5)
            android.net.Uri r9 = r7.f35731d
            com.bumptech.glide.k r9 = r2.d(r9)
        L_0x0038:
            int r1 = com.tplink.libtputility.platform.a.b(r1, r4)
            com.bumptech.glide.request.a r9 = r9.z0(r1)
        L_0x0040:
            com.bumptech.glide.k r9 = (com.bumptech.glide.k) r9
            com.bumptech.glide.request.a r9 = r9.k()
        L_0x0046:
            com.bumptech.glide.k r9 = (com.bumptech.glide.k) r9
            g8.d0 r1 = r8.I
            com.google.android.material.imageview.ShapeableImageView r1 = r1.f47211b
            r9.u1(r1)
            goto L_0x00d0
        L_0x0051:
            if (r9 != r5) goto L_0x0083
            byte[] r6 = r7.f35733f
            if (r6 == 0) goto L_0x0083
            g8.d0 r9 = r8.I
            com.google.android.material.imageview.ShapeableImageView r9 = r9.f47211b
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.DST
            r9.setImageTintMode(r5)
            byte[] r9 = r7.f35733f
            com.bumptech.glide.k r9 = r2.e(r9)
            int r1 = com.tplink.libtputility.platform.a.b(r1, r4)
            com.bumptech.glide.request.a r9 = r9.z0(r1)
            com.bumptech.glide.k r9 = (com.bumptech.glide.k) r9
            com.bumptech.glide.load.engine.h r1 = com.bumptech.glide.load.engine.h.f18947a
            com.bumptech.glide.request.a r9 = r9.t(r1)
            com.bumptech.glide.k r9 = (com.bumptech.glide.k) r9
            com.bumptech.glide.request.a r9 = r9.M0(r3)
            com.bumptech.glide.k r9 = (com.bumptech.glide.k) r9
            com.bumptech.glide.request.a r9 = r9.u()
            goto L_0x0040
        L_0x0083:
            if (r9 != r5) goto L_0x0099
            java.io.File r9 = r7.f35732e
            if (r9 == 0) goto L_0x0099
            g8.d0 r9 = r8.I
            com.google.android.material.imageview.ShapeableImageView r9 = r9.f47211b
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.DST
            r9.setImageTintMode(r5)
            java.io.File r9 = r7.f35732e
            com.bumptech.glide.k r9 = r2.f(r9)
            goto L_0x0038
        L_0x0099:
            java.lang.String r9 = "custom"
            boolean r9 = r9.equals(r0)
            if (r9 == 0) goto L_0x00b9
            g8.d0 r9 = r8.I
            com.google.android.material.imageview.ShapeableImageView r9 = r9.f47211b
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_ATOP
            r9.setImageTintMode(r1)
            int r9 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.svg_upload
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            com.bumptech.glide.k r9 = r2.p(r9)
            com.bumptech.glide.request.a r9 = r9.j()
            goto L_0x0046
        L_0x00b9:
            g8.d0 r9 = r8.I
            com.google.android.material.imageview.ShapeableImageView r9 = r9.f47211b
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.DST
            r9.setImageTintMode(r5)
            int r9 = r7.h(r0)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            com.bumptech.glide.k r9 = r2.p(r9)
            goto L_0x0038
        L_0x00d0:
            g8.d0 r9 = r8.I
            android.widget.ImageView r9 = r9.f47212c
            java.lang.String r1 = r7.f35730c
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x00dd
            goto L_0x00df
        L_0x00dd:
            r3 = 8
        L_0x00df:
            r9.setVisibility(r3)
            android.view.View$OnClickListener r9 = r7.f35729b
            if (r9 == 0) goto L_0x00f5
            android.view.View r9 = r8.f13134a
            r9.setTag(r0)
            android.view.View r9 = r8.f13134a
            com.tplink.apps.feature.parentalcontrols.athome.adapter.z0 r1 = new com.tplink.apps.feature.parentalcontrols.athome.adapter.z0
            r1.<init>(r7)
            r9.setOnClickListener(r1)
        L_0x00f5:
            android.view.View r9 = r8.f13134a
            boolean r1 = r7.f35734g
            r1 = r1 ^ 1
            r9.setClickable(r1)
            android.view.View r8 = r8.f13134a
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r8)
            com.tplink.apps.feature.parentalcontrols.athome.adapter.a1 r9 = new com.tplink.apps.feature.parentalcontrols.athome.adapter.a1
            r9.<init>(r7, r0)
            com.tplink.design.util.accessibility.d r8 = r8.f(r9)
            r8.g()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.adapter.b1.onBindViewHolder(com.tplink.apps.feature.parentalcontrols.athome.adapter.b1$a, int):void");
    }

    @NonNull
    /* renamed from: n */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_parent_control_avatar, viewGroup, false));
    }

    public void o(File file, String str) {
        this.f35732e = file;
        if (!TextUtils.isEmpty(str)) {
            this.f35733f = Base64.decode(str, 2);
        }
        notifyItemChanged(6);
    }

    public void p(Uri uri) {
        this.f35731d = uri;
        this.f35730c = "default";
        notifyDataSetChanged();
    }

    public void q(View.OnClickListener onClickListener) {
        this.f35729b = onClickListener;
    }

    public void r(boolean z10) {
        this.f35734g = z10;
        notifyDataSetChanged();
    }

    public void s(String str) {
        if (!"custom".equals(str)) {
            this.f35730c = str;
            notifyDataSetChanged();
        }
    }
}
