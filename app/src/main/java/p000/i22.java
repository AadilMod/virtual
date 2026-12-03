package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class i22 {

    /* JADX INFO: renamed from: f */
    public static final yu1 f5338f;

    /* JADX INFO: renamed from: g */
    public static final yu1 f5339g;

    /* JADX INFO: renamed from: a */
    public final List f5340a;

    /* JADX INFO: renamed from: b */
    public List f5341b;

    /* JADX INFO: renamed from: c */
    public ap2 f5342c;

    /* JADX INFO: renamed from: d */
    public final List f5343d;

    /* JADX INFO: renamed from: e */
    public final v82 f5344e;

    static {
        nk0 nk0Var = nk0.f8512b;
        f5338f = new yu1(1, nk0Var);
        f5339g = new yu1(2, nk0Var);
    }

    public i22(v82 v82Var, List list) {
        List list2 = Collections.EMPTY_LIST;
        this.f5344e = v82Var;
        this.f5340a = list2;
        this.f5343d = list;
    }

    /* JADX INFO: renamed from: a */
    public final i22 m3956a(lk0 lk0Var) {
        v82 v82Var = this.f5344e;
        boolean zM4437t = jb0.m4437t(v82Var);
        List list = this.f5343d;
        iw2.m4271v(!(zM4437t && list.isEmpty()), "No filter is allowed for document query", new Object[0]);
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(lk0Var);
        List list2 = Collections.EMPTY_LIST;
        return new i22(v82Var, arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final TreeSet m3957b() {
        TreeSet treeSet = new TreeSet();
        Iterator it = this.f5343d.iterator();
        while (it.hasNext()) {
            for (lk0 lk0Var : ((zl0) it.next()).mo5094c()) {
                if (lk0Var.m5095f()) {
                    treeSet.add(lk0Var.f7318c);
                }
            }
        }
        return treeSet;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized List m3958c() {
        try {
            if (this.f5341b == null) {
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                for (yu1 yu1Var : Collections.EMPTY_LIST) {
                    arrayList.add(yu1Var);
                    hashSet.add(yu1Var.f15131b.mo5642q());
                }
                List list = Collections.EMPTY_LIST;
                int i = list.size() > 0 ? ((yu1) list.get(list.size() - 1)).f15130a : 1;
                for (nk0 nk0Var : m3957b()) {
                    if (!hashSet.contains(nk0Var.mo5642q()) && !nk0Var.equals(nk0.f8512b)) {
                        arrayList.add(new yu1(i, nk0Var));
                    }
                }
                if (!hashSet.contains(nk0.f8512b.mo5642q())) {
                    arrayList.add(li2.m5061b(i, 1) ? f5338f : f5339g);
                }
                this.f5341b = Collections.unmodifiableList(arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f5341b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3959d(kp1 kp1Var) {
        boolean z;
        boolean zEquals;
        if (kp1Var.m4851d()) {
            v82 v82Var = kp1Var.f6890a.f6106a;
            v82 v82Var2 = this.f5344e;
            if (jb0.m4437t(v82Var2)) {
                zEquals = v82Var2.equals(v82Var);
            } else {
                List list = v82Var2.f11958a;
                if (list.size() > v82Var.f11958a.size()) {
                    z = false;
                    break;
                }
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z = true;
                        break;
                    }
                    if (!v82Var2.m7282v(i).equals(v82Var.m7282v(i))) {
                        z = false;
                        break;
                    }
                    i++;
                }
                zEquals = z && v82Var2.f11958a.size() == v82Var.f11958a.size() - 1;
            }
            if (zEquals) {
                for (yu1 yu1Var : m3958c()) {
                    if (!yu1Var.f15131b.equals(nk0.f8512b)) {
                        if (kp1Var.f6894e.m9255e(yu1Var.f15131b) == null) {
                        }
                    }
                }
                Iterator it = this.f5343d.iterator();
                while (it.hasNext()) {
                    if (!((zl0) it.next()).mo3011d(kp1Var)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3960e() {
        List list = Collections.EMPTY_LIST;
        return this.f5343d.isEmpty() && (list.isEmpty() || (list.size() == 1 && ((yu1) list.get(0)).f15131b.equals(nk0.f8512b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i22.class != obj.getClass()) {
            return false;
        }
        return m3961f().equals(((i22) obj).m3961f());
    }

    /* JADX INFO: renamed from: f */
    public final synchronized ap2 m3961f() {
        if (this.f5342c == null) {
            List listM3958c = m3958c();
            synchronized (this) {
                this.f5342c = new ap2(this.f5344e, null, this.f5343d, listM3958c, -1L, null, null);
            }
        }
        return this.f5342c;
    }

    public final int hashCode() {
        return li2.m5079t(1) + (m3961f().hashCode() * 31);
    }

    public final String toString() {
        return "Query(target=" + m3961f().toString() + ";limitType=LIMIT_TO_FIRST)";
    }
}
