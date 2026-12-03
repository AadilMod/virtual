package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i40 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f5357a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final ArrayList f5358b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public ey0 f5359c;

    /* JADX INFO: renamed from: d */
    public Object f5360d;

    /* JADX INFO: renamed from: e */
    public int f5361e;

    /* JADX INFO: renamed from: f */
    public int f5362f;

    /* JADX INFO: renamed from: g */
    public Class f5363g;

    /* JADX INFO: renamed from: h */
    public i12 f5364h;

    /* JADX INFO: renamed from: i */
    public xu1 f5365i;

    /* JADX INFO: renamed from: j */
    public Map f5366j;

    /* JADX INFO: renamed from: k */
    public Class f5367k;

    /* JADX INFO: renamed from: l */
    public boolean f5368l;

    /* JADX INFO: renamed from: m */
    public boolean f5369m;

    /* JADX INFO: renamed from: n */
    public na1 f5370n;

    /* JADX INFO: renamed from: o */
    public oz1 f5371o;

    /* JADX INFO: renamed from: p */
    public t90 f5372p;

    /* JADX INFO: renamed from: q */
    public boolean f5373q;

    /* JADX INFO: renamed from: r */
    public boolean f5374r;

    /* JADX INFO: renamed from: a */
    public final ArrayList m3963a() {
        boolean z = this.f5369m;
        ArrayList arrayList = this.f5358b;
        if (!z) {
            this.f5369m = true;
            arrayList.clear();
            ArrayList arrayListM3964b = m3964b();
            int size = arrayListM3964b.size();
            for (int i = 0; i < size; i++) {
                do1 do1Var = (do1) arrayListM3964b.get(i);
                na1 na1Var = do1Var.f3089a;
                List list = do1Var.f3090b;
                if (!arrayList.contains(na1Var)) {
                    arrayList.add(do1Var.f3089a);
                }
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (!arrayList.contains(list.get(i2))) {
                        arrayList.add((na1) list.get(i2));
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m3964b() {
        boolean z = this.f5368l;
        ArrayList arrayList = this.f5357a;
        if (!z) {
            this.f5368l = true;
            arrayList.clear();
            List listM5557f = this.f5359c.m2866a().m5557f(this.f5360d);
            int size = listM5557f.size();
            for (int i = 0; i < size; i++) {
                do1 do1VarMo2181b = ((eo1) listM5557f.get(i)).mo2181b(this.f5360d, this.f5361e, this.f5362f, this.f5365i);
                if (do1VarMo2181b != null) {
                    arrayList.add(do1VarMo2181b);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final we1 m3965c(Class cls) {
        we1 we1Var;
        Class cls2;
        Class cls3;
        Class cls4;
        we1 we1Var2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        w82 w82Var;
        Class cls5 = cls;
        n62 n62VarM2866a = this.f5359c.m2866a();
        Class cls6 = this.f5363g;
        Class cls7 = this.f5367k;
        xe1 xe1Var = n62VarM2866a.f8254i;
        bp1 bp1Var = (bp1) xe1Var.f14366b.getAndSet(null);
        if (bp1Var == null) {
            bp1Var = new bp1();
        }
        bp1Var.f1373a = cls5;
        bp1Var.f1374b = cls6;
        bp1Var.f1375c = cls7;
        synchronized (xe1Var.f14365a) {
            we1Var = (we1) xe1Var.f14365a.get(bp1Var);
        }
        xe1Var.f14366b.set(bp1Var);
        n62VarM2866a.f8254i.getClass();
        if (xe1.f14364c.equals(we1Var)) {
            return null;
        }
        if (we1Var != null) {
            return we1Var;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayListM2848u = n62VarM2866a.f8248c.m2848u(cls5, cls6);
        int size = arrayListM2848u.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            Class<?> cls8 = (Class) arrayListM2848u.get(i2);
            ArrayList arrayListM7539a = n62VarM2866a.f8251f.m7539a(cls8, cls7);
            int size2 = arrayListM7539a.size();
            int i4 = 0;
            while (i4 < size2) {
                int i5 = i4 + 1;
                Class cls9 = (Class) arrayListM7539a.get(i4);
                ev1 ev1Var = n62VarM2866a.f8248c;
                synchronized (ev1Var) {
                    arrayList = new ArrayList();
                    ArrayList arrayList4 = (ArrayList) ev1Var.f3682b;
                    int size3 = arrayList4.size();
                    arrayList2 = arrayListM7539a;
                    int i6 = 0;
                    while (i6 < size3) {
                        Object obj = arrayList4.get(i6);
                        int i7 = i6 + 1;
                        String str = (String) obj;
                        int i8 = size2;
                        List list = (List) ((HashMap) ev1Var.f3683c).get(str);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                n82 n82Var = (n82) it.next();
                                Iterator it2 = it;
                                if (n82Var.f8291a.isAssignableFrom(cls5) && cls8.isAssignableFrom(n82Var.f8292b)) {
                                    arrayList.add(n82Var.f8293c);
                                }
                                it = it2;
                            }
                        }
                        size2 = i8;
                        i6 = i7;
                    }
                    i = size2;
                }
                tf0 tf0Var = n62VarM2866a.f8251f;
                synchronized (tf0Var) {
                    if (cls9.isAssignableFrom(cls8)) {
                        w82Var = po2.f10424m;
                    } else {
                        ArrayList arrayList5 = tf0Var.f12368a;
                        int size4 = arrayList5.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size4) {
                                throw new IllegalArgumentException("No transcoder registered to transcode from " + cls8 + " to " + cls9);
                            }
                            Object obj2 = arrayList5.get(i9);
                            i9++;
                            fs2 fs2Var = (fs2) obj2;
                            ArrayList arrayList6 = arrayList5;
                            if (fs2Var.f4201a.isAssignableFrom(cls8) && cls9.isAssignableFrom(fs2Var.f4202b)) {
                                w82Var = fs2Var.f4203c;
                                break;
                            }
                            cls5 = cls;
                            arrayList5 = arrayList6;
                        }
                    }
                }
                arrayList3.add(new l40(cls5, cls8, cls9, arrayList, w82Var, n62VarM2866a.f8255j));
                cls5 = cls;
                i4 = i5;
                arrayListM7539a = arrayList2;
                size2 = i;
            }
            cls5 = cls;
            i2 = i3;
        }
        if (arrayList3.isEmpty()) {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            we1Var2 = null;
        } else {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            we1Var2 = new we1(cls2, cls3, cls4, arrayList3, n62VarM2866a.f8255j);
        }
        xe1 xe1Var2 = n62VarM2866a.f8254i;
        synchronized (xe1Var2.f14365a) {
            xe1Var2.f14365a.put(new bp1(cls2, cls3, cls4), we1Var2 != null ? we1Var2 : xe1.f14364c);
        }
        return we1Var2;
    }

    /* JADX INFO: renamed from: d */
    public final qf0 m3966d(Object obj) {
        qf0 qf0Var;
        tf0 tf0Var = this.f5359c.m2866a().f8247b;
        Class<?> cls = obj.getClass();
        synchronized (tf0Var) {
            ArrayList arrayList = tf0Var.f12368a;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    qf0Var = null;
                    break;
                }
                Object obj2 = arrayList.get(i);
                i++;
                sf0 sf0Var = (sf0) obj2;
                if (sf0Var.f11942a.isAssignableFrom(cls)) {
                    qf0Var = sf0Var.f11943b;
                    break;
                }
            }
        }
        if (qf0Var != null) {
            return qf0Var;
        }
        throw new m62("Failed to find source encoder for data class: " + obj.getClass());
    }

    /* JADX INFO: renamed from: e */
    public final hs2 m3967e(Class cls) {
        hs2 hs2Var = (hs2) this.f5366j.get(cls);
        if (hs2Var == null) {
            for (Map.Entry entry : this.f5366j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    hs2Var = (hs2) entry.getValue();
                    break;
                }
            }
        }
        if (hs2Var != null) {
            return hs2Var;
        }
        if (!this.f5366j.isEmpty() || !this.f5373q) {
            return hu2.f5232b;
        }
        pt1.m6579m(cls, ". If you wish to ignore unknown resource types, use the optional transformation methods.", "Missing transformation for ");
        return null;
    }
}
