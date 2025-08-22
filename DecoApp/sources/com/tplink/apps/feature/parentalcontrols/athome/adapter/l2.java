package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.k;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.request.h;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.libtputility.platform.a;
import g8.i0;
import java.util.ArrayList;
import java.util.List;
import ub.b;
import ub.c;

public class l2 extends b<ProfileAppMetadata> {

    /* renamed from: f  reason: collision with root package name */
    private final List<ProfileAppMetadata> f35911f;

    /* renamed from: g  reason: collision with root package name */
    private com.tplink.apps.data.parentalcontrols.athome.model.b f35912g;

    /* renamed from: h  reason: collision with root package name */
    private View.OnClickListener f35913h;

    public l2(List<ProfileAppMetadata> list, com.tplink.apps.data.parentalcontrols.athome.model.b bVar) {
        super(list, (b.c) null);
        ArrayList arrayList = new ArrayList();
        this.f35911f = arrayList;
        arrayList.addAll(list);
        this.f35912g = bVar;
    }

    private boolean m(String str, String str2) {
        com.tplink.apps.data.parentalcontrols.athome.model.b bVar = this.f35912g;
        boolean z10 = false;
        if (bVar == null) {
            return false;
        }
        if (bVar.f() != null) {
            z10 = this.f35912g.f().contains(str);
        }
        return this.f35912g.e() != null ? z10 | this.f35912g.e().contains(str2) : z10;
    }

    private void n(c cVar, ImageView imageView, String str) {
        Context context = cVar.f13134a.getContext();
        if (str != null) {
            h Y0 = h.Y0(new h0(30));
            k<Drawable> M = com.bumptech.glide.c.E(context).r(str);
            int i10 = c.g.ic_app_sample;
            ((k) ((k) ((k) M.B0(i10)).z(i10)).z0(a.b(context, 50.0f))).a(Y0).u1(imageView);
        }
    }

    public int getItemCount() {
        return this.f35911f.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull ub.c cVar, int i10) {
        i0 a10 = i0.a(cVar.f13134a);
        ProfileAppMetadata profileAppMetadata = this.f35911f.get(i10);
        a10.getRoot().setTag(profileAppMetadata);
        a10.getRoot().getTitle().setText(profileAppMetadata.getLocalizeAppName());
        a10.getRoot().getTitle().setSingleLine(false);
        a10.getRoot().setContentText(profileAppMetadata.getCategoryName());
        a10.getRoot().setActionMode(1);
        a10.getRoot().getActionRadio().setClickable(false);
        a10.getRoot().getActionRadio().setChecked(m(profileAppMetadata.getCategoryId(), profileAppMetadata.getAppId()));
        a10.getRoot().getStartIcon().setVisibility(0);
        n(cVar, a10.getRoot().getStartIcon(), profileAppMetadata.getAppIcon());
        a10.getRoot().getStartIcon().setImportantForAccessibility(2);
        a10.getRoot().setOnClickListener(this.f35913h);
    }

    @NonNull
    /* renamed from: i */
    public ub.c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return ub.c.S(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_parent_control_search_app, viewGroup, false));
    }

    public void o(View.OnClickListener onClickListener) {
        this.f35913h = onClickListener;
    }

    public void p(com.tplink.apps.data.parentalcontrols.athome.model.b bVar) {
        this.f35912g = bVar;
        notifyDataSetChanged();
    }

    public void q(List<ProfileAppMetadata> list) {
        this.f35911f.clear();
        this.f35911f.addAll(list);
        notifyDataSetChanged();
    }
}
