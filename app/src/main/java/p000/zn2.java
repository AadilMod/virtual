package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class zn2 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f15666a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f15667b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC0773qr f15668c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ do2 f15669d;

    public zn2(do2 do2Var, long j, boolean z, InterfaceC0773qr interfaceC0773qr) {
        this.f15669d = do2Var;
        this.f15666a = j;
        this.f15667b = z;
        this.f15668c = interfaceC0773qr;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        zv2 zv2Var;
        long j;
        zv2 zv2Var2;
        boolean z;
        boolean zM4224t;
        do2 do2Var = this.f15669d;
        yr1 yr1Var = do2Var.f3098g;
        yr1Var.m8928g();
        o51 o51Var = do2Var.f3093b;
        ArrayList arrayList = (ArrayList) o51Var.f8860c;
        int size = arrayList.size();
        boolean z2 = false;
        int i = 0;
        do {
            zv2Var = null;
            j = this.f15666a;
            if (i >= size) {
                zv2Var2 = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            zv2Var2 = (zv2) obj;
        } while (zv2Var2.f15751a != j);
        ArrayList arrayList2 = (ArrayList) o51Var.f8860c;
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            zv2 zv2Var3 = (zv2) obj2;
            if (zv2Var3.f15751a == j) {
                zv2Var = zv2Var3;
                break;
            }
            i2++;
        }
        boolean z3 = true;
        mb1.m5310r("removeWrite called with nonexistent writeId", zv2Var != null);
        arrayList2.remove(zv2Var);
        zv2Var.getClass();
        iw1 iw1Var = zv2Var.f15752b;
        int size3 = arrayList2.size() - 1;
        boolean z4 = true;
        boolean z5 = false;
        while (z4 && size3 >= 0) {
            zv2 zv2Var4 = (zv2) arrayList2.get(size3);
            zv2Var4.getClass();
            iw1 iw1Var2 = zv2Var4.f15752b;
            if (size3 >= i2) {
                if (!zv2Var4.m9278c()) {
                    Iterator it = zv2Var4.m9276a().f4220a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = z3;
                            zM4224t = false;
                            break;
                        }
                        z = z3;
                        if (iw1Var2.m4222q((iw1) ((Map.Entry) it.next()).getKey()).m4224t(iw1Var)) {
                            zM4224t = z;
                            break;
                        }
                        z3 = z;
                    }
                } else {
                    zM4224t = iw1Var2.m4224t(iw1Var);
                    z = z3;
                }
                if (zM4224t) {
                    z4 = false;
                }
                size3--;
                z3 = z;
            } else {
                z = z3;
            }
            if (iw1Var.m4224t(iw1Var2)) {
                z5 = z;
            }
            size3--;
            z3 = z;
        }
        boolean z6 = z3;
        if (z4) {
            if (z5) {
                o51Var.f8859b = o51.m5768J(arrayList2, o51.f8856m, iw1.f5843d);
                if (arrayList2.size() > 0) {
                    o51Var.f8861d = Long.valueOf(((zv2) arrayList2.get(arrayList2.size() - 1)).f15751a);
                } else {
                    o51Var.f8861d = -1L;
                }
            } else if (zv2Var.m9278c()) {
                C0363fv c0363fv = (C0363fv) o51Var.f8859b;
                c0363fv.getClass();
                o51Var.f8859b = iw1Var.isEmpty() ? C0363fv.f4219b : new C0363fv(c0363fv.f4220a.m2980v(iw1Var, f41.f3777d));
            } else {
                Iterator it2 = zv2Var.m9276a().f4220a.iterator();
                while (it2.hasNext()) {
                    iw1 iw1Var3 = (iw1) ((Map.Entry) it2.next()).getKey();
                    C0363fv c0363fv2 = (C0363fv) o51Var.f8859b;
                    iw1 iw1VarM4222q = iw1Var.m4222q(iw1Var3);
                    c0363fv2.getClass();
                    o51Var.f8859b = iw1VarM4222q.isEmpty() ? C0363fv.f4219b : new C0363fv(c0363fv2.f4220a.m2980v(iw1VarM4222q, f41.f3777d));
                }
            }
            z2 = z6;
        }
        zv2Var2.getClass();
        iw1 iw1Var4 = zv2Var2.f15752b;
        boolean z7 = this.f15667b;
        if (!z7) {
            HashMap mapM2457h = dy0.m2457h(this.f15668c);
            if (zv2Var2.m9278c()) {
                dy0.m2469v(zv2Var2.m9277b(), new lx2(do2Var, iw1Var4), mapM2457h);
                yr1Var.m8928g();
            } else {
                dy0.m2468u(zv2Var2.m9276a(), do2Var, iw1Var4, mapM2457h);
                yr1Var.m8928g();
            }
        }
        if (!z2) {
            return Collections.EMPTY_LIST;
        }
        f41 f41VarM2979u = f41.f3777d;
        if (zv2Var2.m9278c()) {
            f41VarM2979u = f41VarM2979u.m2979u(iw1.f5843d, Boolean.TRUE);
        } else {
            Iterator it3 = zv2Var2.m9276a().f4220a.iterator();
            while (it3.hasNext()) {
                f41VarM2979u = f41VarM2979u.m2979u((iw1) ((Map.Entry) it3.next()).getKey(), Boolean.TRUE);
            }
        }
        return do2.m2328a(do2Var, new C0971w2(iw1Var4, f41VarM2979u, z7));
    }
}
