package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class pg1 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f10313a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b */
    public final long f10314b;

    /* JADX INFO: renamed from: c */
    public long f10315c;

    public pg1(long j) {
        this.f10314b = j;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Object m6476a(Object obj) {
        og1 og1Var;
        og1Var = (og1) this.f10313a.get(obj);
        return og1Var != null ? og1Var.f9029a : null;
    }

    /* JADX INFO: renamed from: b */
    public int mo6477b(Object obj) {
        return 1;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Object m6478d(Object obj, Object obj2) {
        int iMo6477b = mo6477b(obj2);
        long j = iMo6477b;
        if (j >= this.f10314b) {
            mo1120c(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f10315c += j;
        }
        og1 og1Var = (og1) this.f10313a.put(obj, obj2 == null ? null : new og1(obj2, iMo6477b));
        if (og1Var != null) {
            this.f10315c -= (long) og1Var.f9030b;
            if (!og1Var.f9029a.equals(obj2)) {
                mo1120c(obj, og1Var.f9029a);
            }
        }
        m6479e(this.f10314b);
        return og1Var != null ? og1Var.f9029a : null;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m6479e(long j) {
        while (this.f10315c > j) {
            Iterator it = this.f10313a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            og1 og1Var = (og1) entry.getValue();
            this.f10315c -= (long) og1Var.f9030b;
            Object key = entry.getKey();
            it.remove();
            mo1120c(key, og1Var.f9029a);
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo1120c(Object obj, Object obj2) {
    }
}
