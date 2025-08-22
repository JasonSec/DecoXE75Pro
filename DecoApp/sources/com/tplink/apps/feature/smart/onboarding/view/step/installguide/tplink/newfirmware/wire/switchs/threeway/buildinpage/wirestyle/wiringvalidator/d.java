package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.c;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class d extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<c> f41424a;

    /* renamed from: b  reason: collision with root package name */
    private final b f41425b;

    static class a extends RecyclerView.a0 {
        public a(View view) {
            super(view);
        }
    }

    public d(List<c> list, b bVar) {
        this.f41424a = list;
        this.f41425b = bVar;
    }

    public List<c> e() {
        return this.f41424a;
    }

    /* renamed from: f */
    public void onBindViewHolder(a aVar, int i10) {
        ((TWSWiringValidatorListItemView) aVar.f13134a).e(this.f41424a.get(i10));
        ((TWSWiringValidatorListItemView) aVar.f13134a).setListItemDelegate(this.f41425b);
    }

    @NotNull
    /* renamed from: g */
    public a onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.mp_iot_layout_iot_wire_in_guide_validator_item, viewGroup, false));
    }

    public int getItemCount() {
        return this.f41424a.size();
    }

    public void h() {
        List<c> list = this.f41424a;
        TWSWireColor tWSWireColor = TWSWireColor.BROWN;
        TWSWireType tWSWireType = TWSWireType.INCOMPATIBLE_VOLTAGE;
        list.add(3, new c(0, tWSWireColor, tWSWireType));
        this.f41424a.add(4, new c(0, TWSWireColor.ORANGE, tWSWireType));
        List<c> list2 = this.f41424a;
        TWSWireColor tWSWireColor2 = TWSWireColor.PURPLE;
        TWSWireType tWSWireType2 = TWSWireType.UNEXPECTED;
        list2.add(5, new c(0, tWSWireColor2, tWSWireType2));
        this.f41424a.add(6, new c(0, TWSWireColor.DARK_BLUE, TWSWireType.VALID));
        this.f41424a.add(7, new c(0, TWSWireColor.LIGHT_BLUE, tWSWireType2));
        this.f41424a.add(8, new c(0, TWSWireColor.GREY, tWSWireType));
        this.f41424a.add(9, new c(0, TWSWireColor.YELLOW, tWSWireType));
        List<c> list3 = this.f41424a;
        TWSWireColor tWSWireColor3 = TWSWireColor.GREEN_YELLOW;
        TWSWireType tWSWireType3 = TWSWireType.GROUND;
        list3.add(10, new c(0, tWSWireColor3, tWSWireType3));
        this.f41424a.add(11, new c(0, TWSWireColor.GREEN, tWSWireType3));
        notifyItemRangeInserted(3, 9);
    }
}
