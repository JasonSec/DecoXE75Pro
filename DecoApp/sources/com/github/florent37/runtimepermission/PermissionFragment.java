package com.github.florent37.runtimepermission;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

public class PermissionFragment extends Fragment {

    /* renamed from: c  reason: collision with root package name */
    public static final String f20313c = "LIST_PERMISSIONS";

    /* renamed from: d  reason: collision with root package name */
    private static final int f20314d = 23;

    /* renamed from: a  reason: collision with root package name */
    private List<String> f20315a = new ArrayList();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a f20316b;

    interface a {
        void a(List<String> list, List<String> list2, List<String> list3);
    }

    public static PermissionFragment o0(List<String> list) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(f20313c, new ArrayList(list));
        PermissionFragment permissionFragment = new PermissionFragment();
        permissionFragment.setArguments(bundle);
        return permissionFragment;
    }

    public void onCreate(@Nullable Bundle bundle) {
        ArrayList<String> stringArrayList;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (stringArrayList = arguments.getStringArrayList(f20313c)) != null) {
            this.f20315a.addAll(stringArrayList);
        }
    }

    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        a aVar;
        if (i10 == 23 && strArr.length > 0 && (aVar = this.f20316b) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (int i11 = 0; i11 < strArr.length; i11++) {
                String str = strArr[i11];
                if (iArr[i11] == 0) {
                    arrayList.add(str);
                } else if (shouldShowRequestPermissionRationale(str)) {
                    arrayList2.add(str);
                } else {
                    arrayList3.add(str);
                }
            }
            aVar.a(arrayList, arrayList3, arrayList2);
            getFragmentManager().u().B(this).r();
        }
    }

    public void onResume() {
        super.onResume();
        if (this.f20315a.size() > 0) {
            String[] strArr = new String[this.f20315a.size()];
            this.f20315a.toArray(strArr);
            requestPermissions(strArr, 23);
            return;
        }
        getFragmentManager().u().B(this).r();
    }

    public PermissionFragment p0(@Nullable a aVar) {
        this.f20316b = aVar;
        return this;
    }
}
