package p000;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class qg1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10907a;

    /* JADX INFO: renamed from: b */
    public int f10908b;

    /* JADX INFO: renamed from: c */
    public int f10909c;

    /* JADX INFO: renamed from: d */
    public int f10910d;

    /* JADX INFO: renamed from: e */
    public int f10911e;

    /* JADX INFO: renamed from: f */
    public final Object f10912f;

    /* JADX INFO: renamed from: g */
    public final Object f10913g;

    public qg1(int i) {
        this.f10907a = 0;
        this.f10908b = i;
        if (i <= 0) {
            pt1.m6581o("maxSize <= 0");
            throw null;
        }
        this.f10912f = new ja2(22);
        this.f10913g = new w11(29);
    }

    /* JADX INFO: renamed from: a */
    public void m6749a() {
        ArrayList arrayList = (ArrayList) this.f10912f;
        View view = (View) arrayList.get(arrayList.size() - 1);
        fj2 fj2Var = (fj2) view.getLayoutParams();
        this.f10909c = ((StaggeredGridLayoutManager) this.f10913g).f814r.mo1209b(view);
        fj2Var.getClass();
    }

    /* JADX INFO: renamed from: b */
    public void m6750b() {
        ((ArrayList) this.f10912f).clear();
        this.f10908b = Integer.MIN_VALUE;
        this.f10909c = Integer.MIN_VALUE;
        this.f10910d = 0;
    }

    /* JADX INFO: renamed from: c */
    public int m6751c() {
        boolean z = ((StaggeredGridLayoutManager) this.f10913g).f819w;
        ArrayList arrayList = (ArrayList) this.f10912f;
        return z ? m6753e(arrayList.size() - 1, -1) : m6753e(0, arrayList.size());
    }

    /* JADX INFO: renamed from: d */
    public int m6752d() {
        boolean z = ((StaggeredGridLayoutManager) this.f10913g).f819w;
        ArrayList arrayList = (ArrayList) this.f10912f;
        return z ? m6753e(0, arrayList.size()) : m6753e(arrayList.size() - 1, -1);
    }

    /* JADX INFO: renamed from: e */
    public int m6753e(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f10913g;
        int iMo1218k = staggeredGridLayoutManager.f814r.mo1218k();
        int iMo1214g = staggeredGridLayoutManager.f814r.mo1214g();
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View view = (View) ((ArrayList) this.f10912f).get(i);
            int iMo1212e = staggeredGridLayoutManager.f814r.mo1212e(view);
            int iMo1209b = staggeredGridLayoutManager.f814r.mo1209b(view);
            boolean z = iMo1212e <= iMo1214g;
            boolean z2 = iMo1209b >= iMo1218k;
            if (z && z2 && (iMo1212e < iMo1218k || iMo1209b > iMo1214g)) {
                return b52.m930H(view);
            }
            i += i3;
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public Object m6754f(Object obj) {
        synchronized (((w11) this.f10913g)) {
            ja2 ja2Var = (ja2) this.f10912f;
            ja2Var.getClass();
            Object obj2 = ((LinkedHashMap) ja2Var.f6097b).get(obj);
            if (obj2 != null) {
                this.f10910d++;
                return obj2;
            }
            this.f10911e++;
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public int m6755g(int i) {
        int i2 = this.f10909c;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (((ArrayList) this.f10912f).size() == 0) {
            return i;
        }
        m6749a();
        return this.f10909c;
    }

    /* JADX INFO: renamed from: h */
    public View m6756h(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f10913g;
        ArrayList arrayList = (ArrayList) this.f10912f;
        View view = null;
        if (i2 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f819w && b52.m930H(view2) >= i) || ((!staggeredGridLayoutManager.f819w && b52.m930H(view2) <= i) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            View view3 = (View) arrayList.get(i3);
            if ((staggeredGridLayoutManager.f819w && b52.m930H(view3) <= i) || ((!staggeredGridLayoutManager.f819w && b52.m930H(view3) >= i) || !view3.hasFocusable())) {
                break;
            }
            i3++;
            view = view3;
        }
        return view;
    }

    /* JADX INFO: renamed from: i */
    public int m6757i(int i) {
        ArrayList arrayList = (ArrayList) this.f10912f;
        int i2 = this.f10908b;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (arrayList.size() == 0) {
            return i;
        }
        View view = (View) arrayList.get(0);
        fj2 fj2Var = (fj2) view.getLayoutParams();
        this.f10908b = ((StaggeredGridLayoutManager) this.f10913g).f814r.mo1212e(view);
        fj2Var.getClass();
        return this.f10908b;
    }

    /* JADX INFO: renamed from: j */
    public Object m6758j(Object obj, Object obj2) {
        Object objPut;
        obj2.getClass();
        synchronized (((w11) this.f10913g)) {
            this.f10909c++;
            ja2 ja2Var = (ja2) this.f10912f;
            ja2Var.getClass();
            objPut = ((LinkedHashMap) ja2Var.f6097b).put(obj, obj2);
            if (objPut != null) {
                this.f10909c--;
            }
        }
        int i = this.f10908b;
        while (true) {
            synchronized (((w11) this.f10913g)) {
                try {
                    if (this.f10909c < 0 || (((LinkedHashMap) ((ja2) this.f10912f).f6097b).isEmpty() && this.f10909c != 0)) {
                        break;
                    }
                    if (this.f10909c > i && !((LinkedHashMap) ((ja2) this.f10912f).f6097b).isEmpty()) {
                        Set setEntrySet = ((LinkedHashMap) ((ja2) this.f10912f).f6097b).entrySet();
                        setEntrySet.getClass();
                        Object next = null;
                        if (setEntrySet instanceof List) {
                            List list = (List) setEntrySet;
                            if (!list.isEmpty()) {
                                next = list.get(0);
                            }
                        } else {
                            Iterator it = setEntrySet.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                            }
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry == null) {
                            return objPut;
                        }
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        ja2 ja2Var2 = (ja2) this.f10912f;
                        ja2Var2.getClass();
                        key.getClass();
                        ((LinkedHashMap) ja2Var2.f6097b).remove(key);
                        int i2 = this.f10909c;
                        value.getClass();
                        this.f10909c = i2 - 1;
                    }
                    return objPut;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public String toString() {
        String str;
        switch (this.f10907a) {
            case 0:
                synchronized (((w11) this.f10913g)) {
                    try {
                        int i = this.f10910d;
                        int i2 = this.f10911e + i;
                        str = "LruCache[maxSize=" + this.f10908b + ",hits=" + this.f10910d + ",misses=" + this.f10911e + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public qg1(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
        this.f10907a = 1;
        this.f10913g = staggeredGridLayoutManager;
        this.f10912f = new ArrayList();
        this.f10908b = Integer.MIN_VALUE;
        this.f10909c = Integer.MIN_VALUE;
        this.f10910d = 0;
        this.f10911e = i;
    }
}
