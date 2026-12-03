package p000;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class dc2 implements Iterable {

    /* JADX INFO: renamed from: a */
    public ac2 f2919a;

    /* JADX INFO: renamed from: b */
    public ac2 f2920b;

    /* JADX INFO: renamed from: c */
    public final WeakHashMap f2921c = new WeakHashMap();

    /* JADX INFO: renamed from: d */
    public int f2922d = 0;

    /* JADX INFO: renamed from: a */
    public ac2 mo2216a(Object obj) {
        ac2 ac2Var = this.f2919a;
        while (ac2Var != null && !ac2Var.f176a.equals(obj)) {
            ac2Var = ac2Var.f178c;
        }
        return ac2Var;
    }

    /* JADX INFO: renamed from: d */
    public Object mo2217d(Object obj) {
        ac2 ac2VarMo2216a = mo2216a(obj);
        if (ac2VarMo2216a == null) {
            return null;
        }
        this.f2922d--;
        WeakHashMap weakHashMap = this.f2921c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((cc2) it.next()).mo1014a(ac2VarMo2216a);
            }
        }
        ac2 ac2Var = ac2VarMo2216a.f179d;
        ac2 ac2Var2 = ac2VarMo2216a.f178c;
        if (ac2Var != null) {
            ac2Var.f178c = ac2Var2;
        } else {
            this.f2919a = ac2Var2;
        }
        ac2 ac2Var3 = ac2VarMo2216a.f178c;
        if (ac2Var3 != null) {
            ac2Var3.f179d = ac2Var;
        } else {
            this.f2920b = ac2Var;
        }
        ac2VarMo2216a.f178c = null;
        ac2VarMo2216a.f179d = null;
        return ac2VarMo2216a.f177b;
    }

    public final boolean equals(Object obj) {
        zb2 zb2Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dc2)) {
            return false;
        }
        dc2 dc2Var = (dc2) obj;
        if (this.f2922d != dc2Var.f2922d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = dc2Var.iterator();
        while (true) {
            zb2Var = (zb2) it;
            if (!zb2Var.hasNext()) {
                break;
            }
            zb2 zb2Var2 = (zb2) it2;
            if (!zb2Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) zb2Var.next();
            Object next = zb2Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (zb2Var.hasNext() || ((zb2) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            zb2 zb2Var = (zb2) it;
            if (!zb2Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) zb2Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        zb2 zb2Var = new zb2(this.f2919a, this.f2920b, 0);
        this.f2921c.put(zb2Var, Boolean.FALSE);
        return zb2Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            zb2 zb2Var = (zb2) it;
            if (!zb2Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) zb2Var.next()).toString());
            if (zb2Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
