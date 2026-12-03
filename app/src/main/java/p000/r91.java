package p000;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class r91 {

    /* JADX INFO: renamed from: a */
    public final HashMap f11413a;

    public r91(int i) {
        switch (i) {
            case 1:
                this.f11413a = new HashMap();
                break;
            default:
                this.f11413a = new HashMap();
                new HashMap();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m6928a(v82 v82Var) {
        iw2.m4271v(v82Var.f11958a.size() % 2 == 1, "Expected a collection path.", new Object[0]);
        String strM7281u = v82Var.m7281u();
        v82 v82Var2 = (v82) v82Var.m7284x();
        HashMap map = this.f11413a;
        HashSet hashSet = (HashSet) map.get(strM7281u);
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(strM7281u, hashSet);
        }
        return hashSet.add(v82Var2);
    }
}
