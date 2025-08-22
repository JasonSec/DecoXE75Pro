package com.tplink.tpm5.component.more.avs.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity;
import com.tplink.tpm5.component.account.cooperation.view.l;
import com.tplink.tpm5.component.more.avs.bean.AvsExampleItem;
import com.tplink.tpm5.util.spannable.d;
import gk.oe;
import java.util.ArrayList;
import java.util.List;
import nk.b;

public class f extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f61224a;

    /* renamed from: b  reason: collision with root package name */
    private final List<AvsExampleItem> f61225b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private boolean f61226c = false;

    /* renamed from: d  reason: collision with root package name */
    private boolean f61227d;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final oe I;

        public a(@NonNull View view) {
            super(view);
            this.I = oe.a(view);
        }
    }

    public f(Context context, boolean z10) {
        this.f61224a = context;
        this.f61227d = z10;
        g();
    }

    private void f() {
        Intent intent = new Intent(this.f61224a, WebInterfaceActivity.class);
        intent.setAction(l.f58365l);
        this.f61224a.startActivity(intent);
    }

    private void g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f61224a.getString(R.string.avs_example_router_note_1));
        arrayList.add(this.f61224a.getString(R.string.avs_example_router_note_2));
        arrayList.add(this.f61224a.getString(R.string.avs_example_router_note_3));
        AvsExampleItem avsExampleItem = new AvsExampleItem(R.drawable.svg_alexa_router, arrayList, !this.f61227d);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.f61224a.getString(R.string.avs_example_tea_note_1));
        arrayList2.add(this.f61224a.getString(R.string.avs_example_tea_note_2));
        arrayList2.add(this.f61224a.getString(R.string.avs_example_tea_note_3));
        arrayList2.add(this.f61224a.getString(R.string.avs_example_tea_note_4));
        arrayList2.add(this.f61224a.getString(R.string.avs_example_tea_note_5));
        AvsExampleItem avsExampleItem2 = new AvsExampleItem(R.drawable.svg_alexa_tea, arrayList2, false);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(this.f61224a.getString(R.string.avs_example_music_note_1));
        arrayList3.add(this.f61224a.getString(R.string.avs_example_music_note_2));
        arrayList3.add(this.f61224a.getString(R.string.avs_example_music_note_3));
        arrayList3.add(this.f61224a.getString(R.string.avs_example_music_note_4));
        AvsExampleItem avsExampleItem3 = new AvsExampleItem(R.drawable.svg_alexa_music, arrayList3, false);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(this.f61224a.getString(R.string.avs_example_light_note_1));
        arrayList4.add(this.f61224a.getString(R.string.avs_example_light_note_2));
        arrayList4.add(this.f61224a.getString(R.string.avs_example_light_note_3));
        AvsExampleItem avsExampleItem4 = new AvsExampleItem(R.drawable.svg_alexa_light, arrayList4, false);
        this.f61225b.add(avsExampleItem2);
        this.f61225b.add(avsExampleItem3);
        this.f61225b.add(avsExampleItem4);
        this.f61225b.add(avsExampleItem);
        notifyDataSetChanged();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        f();
    }

    public int getItemCount() {
        return this.f61225b.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        AvsExampleItem avsExampleItem = this.f61225b.get(i10);
        aVar.I.f84194e.setImageResource(avsExampleItem.getIconResId());
        aVar.I.f84193d.setAdapter(new g(avsExampleItem.getContentList()));
        aVar.I.f84191b.setVisibility(avsExampleItem.isShowAlexaSkill() ? 0 : 8);
        boolean z10 = this.f61226c;
        int i11 = z10 ? R.string.common_placeholder_format : R.string.avs_link_account_note;
        int i12 = z10 ? R.string.avs_link_account_router_skill : R.string.avs_link_account_enable_router_skill;
        d H = d.H();
        Context context = this.f61224a;
        aVar.I.f84191b.setText(H.p(context, i11, context.getString(i12), true, b.s(this.f61224a), b.v(this.f61224a), new e(this)));
        aVar.I.f84191b.setMovementMethod(d.H().I());
    }

    @NonNull
    /* renamed from: j */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_avs_example, viewGroup, false));
    }

    public void k(boolean z10) {
        this.f61226c = z10;
        notifyDataSetChanged();
    }
}
