package kp;

import java.util.ArrayList;
import java.util.List;
import org.junit.experimental.theories.PotentialAssignment;
import org.junit.experimental.theories.b;
import org.junit.experimental.theories.suppliers.TestedOn;

public class a extends b {
    public List<PotentialAssignment> a(org.junit.experimental.theories.a aVar) {
        ArrayList arrayList = new ArrayList();
        for (int valueOf : ((TestedOn) aVar.g(TestedOn.class)).ints()) {
            arrayList.add(PotentialAssignment.a("ints", Integer.valueOf(valueOf)));
        }
        return arrayList;
    }
}
