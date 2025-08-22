package vj;

import android.content.Context;
import android.text.TextUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.d;
import java.util.ArrayList;
import java.util.List;

public class a {
    public static String a(Context context, String str) {
        int i10;
        if (!TextUtils.isEmpty(str)) {
            if (str.equals(context.getString(R.string.location_data_bedroom))) {
                i10 = R.string.location_bedroom;
            } else if (str.equals(context.getString(R.string.location_data_hallway))) {
                i10 = R.string.location_hallway;
            } else if (str.equals(context.getString(R.string.location_data_kitchen))) {
                i10 = R.string.location_kitchen;
            } else if (str.equals(context.getString(R.string.location_data_living_room))) {
                i10 = R.string.location_living_room;
            } else if (str.equals(context.getString(R.string.location_data_master_bedroom))) {
                i10 = R.string.location_main_bedroom;
            } else if (str.equals(context.getString(R.string.location_data_office))) {
                i10 = R.string.location_office;
            } else if (str.equals(context.getString(R.string.location_data_study))) {
                i10 = R.string.location_study;
            } else if (str.equals(context.getString(R.string.location_data_garden))) {
                i10 = R.string.location_garden;
            } else if (str.equals(context.getString(R.string.location_data_garage))) {
                i10 = R.string.location_garage;
            } else if (str.equals(context.getString(R.string.location_data_front_door))) {
                i10 = R.string.location_front_door;
            } else if (str.equals(context.getString(R.string.location_data_back_yard))) {
                i10 = R.string.location_back_yard;
            } else if (str.equals(context.getString(R.string.location_data_basement))) {
                i10 = R.string.location_basement;
            } else if (str.equals(context.getString(R.string.location_data_family_room))) {
                i10 = R.string.location_family_room;
            } else if (str.equals(context.getString(R.string.location_data_study_room))) {
                i10 = R.string.location_study_room;
            } else if (str.equals(context.getString(R.string.location_data_custom))) {
                i10 = R.string.location_custom;
            }
            return context.getString(i10);
        }
        i10 = R.string.common_select;
        return context.getString(i10);
    }

    public static List<d> b(Context context, boolean z10, boolean z11, boolean z12) {
        d dVar;
        Context context2 = context;
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(new d(R.string.location_garden, context2.getString(R.string.location_data_garden)));
            arrayList.add(new d(R.string.location_garage, context2.getString(R.string.location_data_garage)));
            arrayList.add(new d(R.string.location_front_door, context2.getString(R.string.location_data_front_door)));
            arrayList.add(new d(R.string.location_back_yard, context2.getString(R.string.location_data_back_yard)));
            arrayList.add(new d(R.string.location_living_room, context2.getString(R.string.location_data_living_room)));
            arrayList.add(new d(R.string.location_bedroom, context2.getString(R.string.location_data_bedroom)));
            dVar = new d(R.string.location_hallway, context2.getString(R.string.location_data_hallway));
        } else if (z12) {
            arrayList.add(new d(R.string.location_living_room, context2.getString(R.string.location_data_living_room)));
            arrayList.add(new d(R.string.location_bedroom, context2.getString(R.string.location_data_bedroom)));
            arrayList.add(new d(R.string.location_main_bedroom, context2.getString(R.string.location_data_master_bedroom)));
            arrayList.add(new d(R.string.location_office, context2.getString(R.string.location_data_office)));
            arrayList.add(new d(R.string.location_kitchen, context2.getString(R.string.location_data_kitchen)));
            arrayList.add(new d(R.string.location_hallway, context2.getString(R.string.location_data_hallway)));
            arrayList.add(new d(R.string.location_study_room, context2.getString(R.string.location_data_study_room)));
            arrayList.add(new d(R.string.location_basement, context2.getString(R.string.location_data_basement)));
            arrayList.add(new d(R.string.location_garage, context2.getString(R.string.location_data_garage)));
            dVar = new d(R.string.location_family_room, context2.getString(R.string.location_data_family_room));
        } else {
            arrayList.add(new d(R.string.location_bedroom, context2.getString(R.string.location_data_bedroom)));
            arrayList.add(new d(R.string.location_hallway, context2.getString(R.string.location_data_hallway)));
            arrayList.add(new d(R.string.location_kitchen, context2.getString(R.string.location_data_kitchen)));
            arrayList.add(new d(R.string.location_living_room, context2.getString(R.string.location_data_living_room)));
            arrayList.add(new d(R.string.location_main_bedroom, context2.getString(R.string.location_data_master_bedroom)));
            arrayList.add(new d(R.string.location_office, context2.getString(R.string.location_data_office)));
            dVar = new d(R.string.location_study, context2.getString(R.string.location_data_study));
        }
        arrayList.add(dVar);
        if (z11) {
            arrayList.add(new d(R.string.location_custom, (String) null, true));
        }
        return arrayList;
    }
}
