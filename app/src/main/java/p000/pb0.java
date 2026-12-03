package p000;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pb0 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10252a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Comparator f10253b;

    public /* synthetic */ pb0(Comparator comparator, int i) {
        this.f10252a = i;
        this.f10253b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.f10252a;
        Comparator comparator = this.f10253b;
        switch (i) {
            case 0:
                kp1 kp1Var = (kp1) obj;
                kp1 kp1Var2 = (kp1) obj2;
                int iCompare = comparator.compare(kp1Var, kp1Var2);
                return iCompare == 0 ? kp1Var.f6890a.compareTo(kp1Var2.f6890a) : iCompare;
            case 1:
                return comparator.compare(((Map.Entry) obj).getValue(), ((Map.Entry) obj2).getValue());
            default:
                wb0 wb0Var = (wb0) obj;
                wb0 wb0Var2 = (wb0) obj2;
                int iCompare2 = Integer.compare(oy2.m6365b(wb0Var), oy2.m6365b(wb0Var2));
                return iCompare2 != 0 ? iCompare2 : comparator.compare(wb0Var.f13807b, wb0Var2.f13807b);
        }
    }
}
