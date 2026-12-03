package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n42 {

    /* JADX INFO: renamed from: a */
    public final x30 f8205a;

    /* JADX INFO: renamed from: b */
    public final z42 f8206b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f8207c;

    /* JADX INFO: renamed from: d */
    public final io2 f8208d = new io2(new C0331f(this, 10));

    public n42(x30 x30Var, z42 z42Var, ArrayList arrayList, j40 j40Var) {
        this.f8205a = x30Var;
        this.f8206b = z42Var;
        this.f8207c = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final List m5541a(List list) {
        po2 po2Var = new po2(this);
        Iterator it = m5542b().iterator();
        while (it.hasNext()) {
            list = ((cj2) it.next()).mo1411c(po2Var, list);
        }
        return list;
    }

    /* JADX INFO: renamed from: b */
    public final List m5542b() {
        return (List) this.f8208d.m4182a();
    }

    /* JADX INFO: renamed from: c */
    public final ll2 m5543c() {
        jl2 jl2VarM5100w = ll2.m5100w();
        xx1 xx1VarM1264w = by1.m1264w();
        List<cj2> listM5542b = m5542b();
        ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM5542b, 10));
        for (cj2 cj2Var : listM5542b) {
            cj2Var.getClass();
            String str = cj2Var.f1721a;
            qe2<gx2> qe2VarMo1409a = cj2Var.mo1409a(this.f8206b);
            cj2Var.f1722b.getClass();
            yx1 yx1VarM790y = ay1.m790y();
            yx1VarM790y.m3527d();
            ay1.m787t((ay1) yx1VarM790y.f4710b, str);
            for (gx2 gx2Var : qe2VarMo1409a) {
                yx1VarM790y.m3527d();
                ay1.m789v((ay1) yx1VarM790y.f4710b, gx2Var);
            }
            m71.m5268a(new vu0(yx1VarM790y, yx1.class, "putOptions(Ljava/lang/String;Lcom/google/firestore/v1/Value;)Lcom/google/firestore/v1/Pipeline$Stage$Builder;", 1));
            arrayList.add((ay1) yx1VarM790y.m3525b());
        }
        xx1VarM1264w.m3527d();
        by1.m1262t((by1) xx1VarM1264w.f4710b, arrayList);
        by1 by1Var = (by1) xx1VarM1264w.m3525b();
        jl2VarM5100w.m3527d();
        ll2.m5098t((ll2) jl2VarM5100w.f4710b, by1Var);
        return (ll2) jl2VarM5100w.m3525b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n42)) {
            return false;
        }
        n42 n42Var = (n42) obj;
        if (this.f8205a.f14219b.equals(n42Var.f8205a.f14219b)) {
            return mb1.m5298b(m5542b(), n42Var.m5542b());
        }
        return false;
    }

    public final int hashCode() {
        return this.f8207c.hashCode() + (this.f8205a.f14219b.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC0617ms.m5431Q(m5542b(), "|", null, null, new lw1(1), 30);
    }
}
