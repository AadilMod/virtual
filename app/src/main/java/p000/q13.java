package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q13 extends cj2 {

    /* JADX INFO: renamed from: c */
    public final ni0 f10632c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q13(ni0 ni0Var, m71 m71Var) {
        super("where", m71Var);
        m71Var.getClass();
        this.f10632c = ni0Var;
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: a */
    public final qe2 mo1409a(z42 z42Var) {
        return AbstractC0380gb.m3305O(new gx2[]{this.f10632c.mo4135c(z42Var)});
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: b */
    public final String mo1410b() {
        return this.f1721a + '(' + this.f10632c.mo4133a() + ')';
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: c */
    public final List mo1411c(po2 po2Var, List list) {
        list.getClass();
        vt0 vt0VarMo4134b = this.f10632c.mo4134b(po2Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            gx2 gx2VarMo6996a = ((rg0) vt0VarMo4134b.invoke((kp1) obj)).mo6996a();
            if (gx2VarMo6996a != null ? gx2VarMo6996a.m3548H() : false) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q13)) {
            return false;
        }
        q13 q13Var = (q13) obj;
        return this.f10632c.equals(q13Var.f10632c) && mb1.m5298b(this.f1722b, q13Var.f1722b);
    }

    public final int hashCode() {
        int iHashCode = this.f10632c.hashCode() * 31;
        this.f1722b.getClass();
        return t62.f12265m.hashCode() + iHashCode;
    }
}
