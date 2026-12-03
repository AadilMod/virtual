package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ls */
/* JADX INFO: loaded from: classes.dex */
public final class C0580ls extends cj2 {

    /* JADX INFO: renamed from: c */
    public final v82 f7424c;

    /* JADX INFO: renamed from: d */
    public final x30 f7425d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0580ls(v82 v82Var, x30 x30Var, m71 m71Var) {
        super("collection", m71Var);
        m71Var.getClass();
        this.f7424c = v82Var;
        this.f7425d = x30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.cj2
    /* JADX INFO: renamed from: a */
    public final qe2 mo1409a(z42 z42Var) {
        fx2 fx2VarM3539b0 = gx2.m3539b0();
        fx2VarM3539b0.m3196n("/".concat(this.f7424c.mo5642q()));
        return AbstractC0380gb.m3305O(new gx2[]{fx2VarM3539b0.m3525b()});
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: b */
    public final String mo1410b() {
        return this.f1721a + '(' + this.f7424c.mo5642q() + ')';
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: c */
    public final List mo1411c(po2 po2Var, List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            kp1 kp1Var = (kp1) obj;
            if (kp1Var.m4851d() && kp1Var.f6890a.m4440s().equals(this.f7424c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0580ls)) {
            return false;
        }
        C0580ls c0580ls = (C0580ls) obj;
        return this.f7424c.equals(c0580ls.f7424c) && this.f7425d.f14219b.equals(c0580ls.f7425d.f14219b) && mb1.m5298b(this.f1722b, c0580ls.f1722b);
    }

    public final int hashCode() {
        int iHashCode = (this.f7425d.f14219b.hashCode() + (this.f7424c.hashCode() * 31)) * 31;
        this.f1722b.getClass();
        return t62.f12265m.hashCode() + iHashCode;
    }
}
