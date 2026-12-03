package p000;

import java.util.HashMap;

/* JADX INFO: renamed from: so */
/* JADX INFO: loaded from: classes.dex */
public final class C0844so {

    /* JADX INFO: renamed from: a */
    public final HashMap f12075a;

    public C0844so(int i) {
        switch (i) {
            case 1:
                this.f12075a = new HashMap();
                break;
            default:
                this.f12075a = new HashMap();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7336a(C0112cn c0112cn) {
        int i = c0112cn.f1761a;
        i51 i51Var = c0112cn.f1762b;
        C1067yo c1067yo = c0112cn.f1764d;
        mb1.m5310r("Only child changes supported for tracking", i == 2 || i == 4 || i == 1);
        mb1.m5311s(!c1067yo.equals(C1067yo.f15062d));
        HashMap map = this.f12075a;
        if (!map.containsKey(c1067yo)) {
            map.put(c1067yo, c0112cn);
            return;
        }
        C0112cn c0112cn2 = (C0112cn) map.get(c1067yo);
        int i2 = c0112cn2.f1761a;
        i51 i51Var2 = c0112cn2.f1763c;
        if (i == 2 && i2 == 1) {
            map.put(c1067yo, new C0112cn(4, i51Var, c1067yo, c0112cn2.f1762b));
            return;
        }
        if (i == 1 && i2 == 2) {
            map.remove(c1067yo);
            return;
        }
        if (i == 1 && i2 == 4) {
            map.put(c1067yo, new C0112cn(1, i51Var2, c1067yo, null));
            return;
        }
        if (i == 4 && i2 == 2) {
            map.put(c1067yo, new C0112cn(2, i51Var, c1067yo, null));
            return;
        }
        if (i == 4 && i2 == 4) {
            map.put(c1067yo, new C0112cn(4, i51Var, c1067yo, i51Var2));
            return;
        }
        throw new IllegalStateException("Illegal combination of changes: " + c0112cn + " occurred after " + c0112cn2);
    }
}
