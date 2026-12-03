package p000;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class dt0 extends oz2 {

    /* JADX INFO: renamed from: h */
    public static final ct0 f3166h = new ct0(0);

    /* JADX INFO: renamed from: e */
    public final boolean f3170e;

    /* JADX INFO: renamed from: b */
    public final HashMap f3167b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f3168c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashMap f3169d = new HashMap();

    /* JADX INFO: renamed from: f */
    public boolean f3171f = false;

    /* JADX INFO: renamed from: g */
    public boolean f3172g = false;

    public dt0(boolean z) {
        this.f3170e = z;
    }

    @Override // p000.oz2
    /* JADX INFO: renamed from: b */
    public final void mo2387b() {
        if (at0.m668F(3)) {
            toString();
        }
        this.f3171f = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m2388c(hs0 hs0Var) {
        if (this.f3172g) {
            at0.m668F(2);
            return;
        }
        String str = hs0Var.f5189f;
        HashMap map = this.f3167b;
        if (map.containsKey(str)) {
            return;
        }
        map.put(hs0Var.f5189f, hs0Var);
        if (at0.m668F(2)) {
            hs0Var.toString();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2389d(String str) {
        HashMap map = this.f3168c;
        dt0 dt0Var = (dt0) map.get(str);
        if (dt0Var != null) {
            dt0Var.mo2387b();
            map.remove(str);
        }
        HashMap map2 = this.f3169d;
        sz2 sz2Var = (sz2) map2.get(str);
        if (sz2Var != null) {
            sz2Var.m7399a();
            map2.remove(str);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2390e(hs0 hs0Var) {
        if (this.f3172g) {
            at0.m668F(2);
        } else {
            if (this.f3167b.remove(hs0Var.f5189f) == null || !at0.m668F(2)) {
                return;
            }
            hs0Var.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dt0.class == obj.getClass()) {
            dt0 dt0Var = (dt0) obj;
            if (this.f3167b.equals(dt0Var.f3167b) && this.f3168c.equals(dt0Var.f3168c) && this.f3169d.equals(dt0Var.f3169d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3169d.hashCode() + ((this.f3168c.hashCode() + (this.f3167b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f3167b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f3168c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f3169d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
