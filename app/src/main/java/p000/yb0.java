package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yb0 extends cj2 {

    /* JADX INFO: renamed from: c */
    public final v82[] f14822c;

    /* JADX INFO: renamed from: d */
    public final io2 f14823d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb0(v82[] v82VarArr, m71 m71Var) {
        super("documents", m71Var);
        v82VarArr.getClass();
        m71Var.getClass();
        this.f14822c = v82VarArr;
        this.f14823d = new io2(new C0331f(this, 3));
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: a */
    public final qe2 mo1409a(z42 z42Var) {
        return new f70(AbstractC0380gb.m3305O(this.f14822c), new f91(1, rx2.f11715a, rx2.class, "encodeValue", "encodeValue(Lcom/google/firebase/firestore/model/ResourcePath;)Lcom/google/firestore/v1/Value;", 0, 1), 3);
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: b */
    public final String mo1410b() {
        v82[] v82VarArr = this.f14822c;
        v82VarArr.getClass();
        if (v82VarArr.length != 0) {
            v82VarArr = (Comparable[]) Arrays.copyOf(v82VarArr, v82VarArr.length);
            if (v82VarArr.length > 1) {
                Arrays.sort(v82VarArr);
            }
        }
        List listAsList = Arrays.asList(v82VarArr);
        listAsList.getClass();
        return this.f1721a + '(' + AbstractC0617ms.m5431Q(listAsList, ",", null, null, null, 62) + ')';
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: c */
    public final List mo1411c(po2 po2Var, List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            kp1 kp1Var = (kp1) obj;
            if (kp1Var.m4851d() && ((HashSet) this.f14823d.m4182a()).contains(kp1Var.f6890a.f6106a.mo5642q())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yb0)) {
            return false;
        }
        yb0 yb0Var = (yb0) obj;
        return Arrays.equals(this.f14822c, yb0Var.f14822c) && mb1.m5298b(this.f1722b, yb0Var.f1722b);
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.f14822c) * 31;
        this.f1722b.getClass();
        return t62.f12265m.hashCode() + iHashCode;
    }
}
