package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import com.tplink.apps.feature.parentalcontrols.athome.adapter.b1;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.nbu.bean.kidshield.AvatarId;
import java.util.ArrayList;

public class i extends b1 {
    /* access modifiers changed from: protected */
    public int h(String str) {
        return n0.e(str);
    }

    /* access modifiers changed from: protected */
    public void j() {
        ArrayList arrayList = new ArrayList();
        this.f35728a = arrayList;
        arrayList.add(AvatarId.DEER);
        this.f35728a.add(AvatarId.DOG);
        this.f35728a.add(AvatarId.EAGLE);
        this.f35728a.add(AvatarId.SHARK);
        this.f35728a.add(AvatarId.PENGUIN);
        this.f35728a.add(AvatarId.SHEEP);
        this.f35728a.add(AvatarId.FROG);
        this.f35728a.add(AvatarId.BEAR);
    }

    public void s(String str) {
        this.f35730c = str;
        notifyDataSetChanged();
    }
}
