package p000;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class k82 implements j20, g20 {

    /* JADX INFO: renamed from: a */
    public final k40 f6669a;

    /* JADX INFO: renamed from: b */
    public final i40 f6670b;

    /* JADX INFO: renamed from: c */
    public int f6671c;

    /* JADX INFO: renamed from: d */
    public int f6672d = -1;

    /* JADX INFO: renamed from: e */
    public na1 f6673e;

    /* JADX INFO: renamed from: f */
    public List f6674f;

    /* JADX INFO: renamed from: m */
    public int f6675m;

    /* JADX INFO: renamed from: n */
    public volatile do1 f6676n;

    /* JADX INFO: renamed from: o */
    public File f6677o;

    /* JADX INFO: renamed from: p */
    public l82 f6678p;

    public k82(i40 i40Var, k40 k40Var) {
        this.f6670b = i40Var;
        this.f6669a = k40Var;
    }

    @Override // p000.j20
    /* JADX INFO: renamed from: b */
    public final boolean mo876b() {
        List list;
        boolean z;
        List list2;
        boolean z2;
        ArrayList arrayListM4034G;
        ArrayList arrayListM3963a = this.f6670b.m3963a();
        if (arrayListM3963a.isEmpty()) {
            return false;
        }
        i40 i40Var = this.f6670b;
        n62 n62VarM2866a = i40Var.f5359c.m2866a();
        Class<?> cls = i40Var.f5360d.getClass();
        Class cls2 = i40Var.f5363g;
        Class cls3 = i40Var.f5367k;
        te0 te0Var = n62VarM2866a.f8253h;
        bp1 bp1Var = (bp1) ((AtomicReference) te0Var.f12359b).getAndSet(null);
        if (bp1Var == null) {
            bp1Var = new bp1(cls, cls2, cls3);
        } else {
            bp1Var.f1373a = cls;
            bp1Var.f1374b = cls2;
            bp1Var.f1375c = cls3;
        }
        synchronized (((C0942va) te0Var.f12360c)) {
            list = (List) ((C0942va) te0Var.f12360c).get(bp1Var);
        }
        ((AtomicReference) te0Var.f12359b).set(bp1Var);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            te0 te0Var2 = n62VarM2866a.f8246a;
            synchronized (te0Var2) {
                arrayListM4034G = ((if2) te0Var2.f12359b).m4034G(cls);
            }
            int size = arrayListM4034G.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListM4034G.get(i);
                i++;
                ArrayList arrayListM2848u = n62VarM2866a.f8248c.m2848u((Class) obj, cls2);
                int size2 = arrayListM2848u.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayListM2848u.get(i2);
                    i2++;
                    Class cls4 = (Class) obj2;
                    if (!n62VarM2866a.f8251f.m7539a(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            z = false;
            te0 te0Var3 = n62VarM2866a.f8253h;
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            synchronized (((C0942va) te0Var3.f12360c)) {
                ((C0942va) te0Var3.f12360c).put(new bp1(cls, cls2, cls3), listUnmodifiableList);
            }
            list2 = arrayList;
        } else {
            z = false;
            list2 = list;
        }
        if (list2.isEmpty()) {
            if (File.class.equals(this.f6670b.f5367k)) {
                return z;
            }
            StringBuilder sb = new StringBuilder("Failed to find any load path from ");
            sb.append(this.f6670b.f5360d.getClass());
            Class cls5 = this.f6670b.f5367k;
            sb.append(" to ");
            sb.append(cls5);
            throw new IllegalStateException(sb.toString());
        }
        while (true) {
            List list3 = this.f6674f;
            if (list3 != null && this.f6675m < list3.size()) {
                this.f6676n = null;
                boolean z3 = z;
                while (!z3 && this.f6675m < this.f6674f.size()) {
                    List list4 = this.f6674f;
                    int i3 = this.f6675m;
                    this.f6675m = i3 + 1;
                    eo1 eo1Var = (eo1) list4.get(i3);
                    File file = this.f6677o;
                    i40 i40Var2 = this.f6670b;
                    this.f6676n = eo1Var.mo2181b(file, i40Var2.f5361e, i40Var2.f5362f, i40Var2.f5365i);
                    if (this.f6676n != null && this.f6670b.m3965c(this.f6676n.f3091c.mo249a()) != null) {
                        this.f6676n.f3091c.mo251e(this.f6670b.f5371o, this);
                        z3 = true;
                    }
                }
                return z3;
            }
            int i4 = this.f6672d + 1;
            this.f6672d = i4;
            if (i4 >= list2.size()) {
                int i5 = this.f6671c + 1;
                this.f6671c = i5;
                if (i5 >= arrayListM3963a.size()) {
                    return z;
                }
                this.f6672d = z ? 1 : 0;
            }
            na1 na1Var = (na1) arrayListM3963a.get(this.f6671c);
            Class cls6 = (Class) list2.get(this.f6672d);
            hs2 hs2VarM3967e = this.f6670b.m3967e(cls6);
            i40 i40Var3 = this.f6670b;
            this.f6678p = new l82(i40Var3.f5359c.f3704a, na1Var, i40Var3.f5370n, i40Var3.f5361e, i40Var3.f5362f, hs2VarM3967e, cls6, i40Var3.f5365i);
            File fileMo1002g = i40Var3.f5364h.m3943a().mo1002g(this.f6678p);
            this.f6677o = fileMo1002g;
            if (fileMo1002g != null) {
                this.f6673e = na1Var;
                this.f6674f = this.f6670b.f5359c.m2866a().m5557f(fileMo1002g);
                z2 = false;
                this.f6675m = 0;
            } else {
                z2 = false;
            }
            z = z2;
        }
    }

    @Override // p000.g20
    /* JADX INFO: renamed from: c */
    public final void mo877c(Exception exc) {
        this.f6669a.mo3954a(this.f6678p, exc, this.f6676n.f3091c, 4);
    }

    @Override // p000.j20
    public final void cancel() {
        do1 do1Var = this.f6676n;
        if (do1Var != null) {
            do1Var.f3091c.cancel();
        }
    }

    @Override // p000.g20
    /* JADX INFO: renamed from: f */
    public final void mo878f(Object obj) {
        this.f6669a.mo3955c(this.f6673e, obj, this.f6676n.f3091c, 4, this.f6678p);
    }
}
