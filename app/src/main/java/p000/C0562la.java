package p000;

import java.util.Comparator;

/* JADX INFO: renamed from: la */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0562la implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7155a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7156b;

    public /* synthetic */ C0562la(Object obj, int i) {
        this.f7155a = i;
        this.f7156b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.f7155a;
        Object obj3 = this.f7156b;
        switch (i) {
            case 0:
                return ((Number) ((C0453ia) obj3).invoke(obj, obj2)).intValue();
            case 1:
                return ((Number) ((C0453ia) obj3).invoke(obj, obj2)).intValue();
            default:
                for (vt0 vt0Var : (vt0[]) obj3) {
                    int iM2539d = e20.m2539d((Comparable) vt0Var.invoke(obj), (Comparable) vt0Var.invoke(obj2));
                    if (iM2539d != 0) {
                        return iM2539d;
                    }
                }
                return 0;
        }
    }
}
