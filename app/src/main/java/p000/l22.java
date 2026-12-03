package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l22 {

    /* JADX INFO: renamed from: a */
    public final o22 f7036a;

    /* JADX INFO: renamed from: b */
    public final j40 f7037b;

    /* JADX INFO: renamed from: c */
    public final yg0 f7038c;

    /* JADX INFO: renamed from: d */
    public boolean f7039d = false;

    /* JADX INFO: renamed from: e */
    public int f7040e = 1;

    /* JADX INFO: renamed from: f */
    public g03 f7041f;

    public l22(n22 n22Var, j40 j40Var, yg0 yg0Var) {
        this.f7036a = n22Var;
        this.f7038c = yg0Var;
        this.f7037b = j40Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4949a() {
        if (this.f7037b != null) {
            return !li2.m5061b(1, 2);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX INFO: renamed from: b */
    public final boolean m4950b(g03 g03Var) {
        boolean z;
        boolean z2 = true;
        iw2.m4271v(!g03Var.f4318d.isEmpty() || g03Var.f4321g, "We got a new snapshot with no changes?", new Object[0]);
        j40 j40Var = this.f7037b;
        if (!j40Var.f5993a) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = g03Var.f4318d;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                wb0 wb0Var = (wb0) obj;
                if (wb0Var.f13806a != vb0.f13265d) {
                    arrayList.add(wb0Var);
                }
            }
            g03Var = new g03(g03Var.f4315a, g03Var.f4316b, g03Var.f4317c, arrayList, g03Var.f4319e, g03Var.f4320f, g03Var.f4321g, true, g03Var.f4323i);
        }
        if (this.f7039d) {
            if (g03Var.f4318d.isEmpty()) {
                g03 g03Var2 = this.f7041f;
                z = (g03Var.f4321g || (g03Var2 != null && (g03Var2.f4320f.f2849a.isEmpty() ^ true) != (g03Var.f4320f.f2849a.isEmpty() ^ true))) ? j40Var.f5994b : false;
            } else {
                z = true;
            }
            if (z) {
                this.f7038c.mo2572a(g03Var, null);
            } else {
                z2 = false;
            }
        } else if (m4952d(g03Var, this.f7040e)) {
            m4951c(g03Var);
        } else {
            z2 = false;
        }
        this.f7041f = g03Var;
        return z2;
    }

    /* JADX INFO: renamed from: c */
    public final void m4951c(g03 g03Var) {
        iw2.m4271v(!this.f7039d, "Trying to raise initial event for second time", new Object[0]);
        o22 o22Var = g03Var.f4315a;
        qb0 qb0Var = g03Var.f4316b;
        d41 d41Var = g03Var.f4320f;
        boolean z = g03Var.f4319e;
        boolean z2 = g03Var.f4322h;
        boolean z3 = g03Var.f4323i;
        ArrayList arrayList = new ArrayList();
        Iterator it = qb0Var.f10829b.iterator();
        while (true) {
            C0078bp c0078bp = (C0078bp) it;
            if (!((Iterator) c0078bp.f1368b).hasNext()) {
                g03 g03Var2 = new g03(o22Var, qb0Var, qb0.m6720a(o22Var.m5758a()), arrayList, z, d41Var, true, z2, z3);
                this.f7039d = true;
                this.f7038c.mo2572a(g03Var2, null);
                return;
            }
            arrayList.add(new wb0(vb0.f13263b, (kp1) c0078bp.next()));
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4952d(g03 g03Var, int i) {
        iw2.m4271v(!this.f7039d, "Determining whether to raise first event but already had first event.", new Object[0]);
        if (g03Var.f4319e && m4949a()) {
            boolean zM5061b = li2.m5061b(i, 3);
            if (this.f7037b.f5995c && !zM5061b) {
                iw2.m4271v(g03Var.f4319e, "Waiting for sync, but snapshot is not from cache", new Object[0]);
                return false;
            }
            if (g03Var.f4316b.f10828a.isEmpty() && !g03Var.f4323i && !li2.m5061b(i, 3)) {
                return false;
            }
        }
        return true;
    }
}
