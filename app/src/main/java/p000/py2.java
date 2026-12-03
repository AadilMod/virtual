package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class py2 {

    /* JADX INFO: renamed from: a */
    public final t22 f10589a;

    /* JADX INFO: renamed from: b */
    public final w73 f10590b;

    /* JADX INFO: renamed from: c */
    public ev1 f10591c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f10592d;

    /* JADX INFO: renamed from: e */
    public final te0 f10593e;

    public py2(t22 t22Var, ev1 ev1Var) {
        this.f10589a = t22Var;
        p22 p22Var = t22Var.f12213b;
        int i = 23;
        C0777qv c0777qv = new C0777qv(p22Var.f10097e, i);
        tr1 c0777qv2 = p22Var.m6395d() ? new C0777qv(p22Var.f10097e, i) : new if2(p22Var);
        this.f10590b = new w73(c0777qv2);
        C0316el c0316el = (C0316el) ev1Var.f3683c;
        C0316el c0316el2 = (C0316el) ev1Var.f3682b;
        i51 i51Var = new i51(jf0.f6169e, t22Var.f12213b.f10097e);
        i51 i51Var2 = c0316el.f3541a;
        c0777qv.mo4068k(i51Var, i51Var2, null);
        i51 i51VarMo4068k = c0777qv2.mo4068k(i51Var, c0316el2.f3541a, null);
        this.f10591c = new ev1(29, new C0316el(i51VarMo4068k, c0316el2.f3542b, c0777qv2.mo4072m()), new C0316el(i51Var2, c0316el.f3542b, false));
        this.f10592d = new ArrayList();
        this.f10593e = new te0(t22Var);
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m6608a(ArrayList arrayList, i51 i51Var, gh0 gh0Var) {
        List listAsList = gh0Var == null ? this.f10592d : Arrays.asList(gh0Var);
        te0 te0Var = this.f10593e;
        te0Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C0112cn c0112cn = (C0112cn) obj;
            int i2 = c0112cn.f1761a;
            i51 i51Var2 = c0112cn.f1762b;
            if (li2.m5061b(i2, 4)) {
                e51 e51Var = (e51) te0Var.f12360c;
                rr1 rr1Var = c0112cn.f1763c.f5391a;
                rr1 rr1Var2 = i51Var2.f5391a;
                C1067yo c1067yo = C1067yo.f15060b;
                if (e51Var.compare(new zp1(c1067yo, rr1Var), new zp1(c1067yo, rr1Var2)) != 0) {
                    arrayList3.add(new C0112cn(3, i51Var2, c0112cn.f1764d, null));
                }
            }
        }
        te0Var.m7501A(arrayList2, 1, arrayList, listAsList, i51Var);
        te0Var.m7501A(arrayList2, 2, arrayList, listAsList, i51Var);
        te0Var.m7501A(arrayList2, 3, arrayList3, listAsList, i51Var);
        te0Var.m7501A(arrayList2, 4, arrayList, listAsList, i51Var);
        te0Var.m7501A(arrayList2, 5, arrayList, listAsList, i51Var);
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: b */
    public final List m6609b(gh0 gh0Var, u30 u30Var) {
        ?? arrayList;
        int i = 0;
        ArrayList arrayList2 = this.f10592d;
        if (u30Var != null) {
            arrayList = new ArrayList();
            mb1.m5310r("A cancel should cancel all event registrations", gh0Var == null);
            iw1 iw1Var = this.f10589a.f12212a;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                arrayList.add(new C0111cm((gh0) obj, u30Var, iw1Var));
            }
        } else {
            arrayList = Collections.EMPTY_LIST;
        }
        if (gh0Var == null) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((gh0) obj2).m3386g();
            }
            arrayList2.clear();
            return arrayList;
        }
        int i3 = -1;
        while (true) {
            if (i >= arrayList2.size()) {
                i = i3;
                break;
            }
            gh0 gh0Var2 = (gh0) arrayList2.get(i);
            if (gh0Var2.mo1125e(gh0Var)) {
                if (gh0Var2.f4513a.get()) {
                    break;
                }
                i3 = i;
            }
            i++;
        }
        if (i != -1) {
            gh0 gh0Var3 = (gh0) arrayList2.get(i);
            arrayList2.remove(i);
            gh0Var3.m3386g();
        }
        return arrayList;
    }
}
