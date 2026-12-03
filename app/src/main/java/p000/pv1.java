package p000;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class pv1 extends v41 {

    /* JADX INFO: renamed from: E */
    public static final ii3 f10518E = new ii3("endpointTrackerKey", 5);

    /* JADX INFO: renamed from: A */
    public final ScheduledExecutorService f10519A;

    /* JADX INFO: renamed from: B */
    public ev1 f10520B;

    /* JADX INFO: renamed from: C */
    public Long f10521C;

    /* JADX INFO: renamed from: D */
    public final AbstractC0694on f10522D;

    /* JADX INFO: renamed from: v */
    public final gv1 f10523v;

    /* JADX INFO: renamed from: w */
    public final HashMap f10524w;

    /* JADX INFO: renamed from: x */
    public final fo2 f10525x;

    /* JADX INFO: renamed from: y */
    public final o01 f10526y;

    /* JADX INFO: renamed from: z */
    public final vg3 f10527z;

    public pv1(f40 f40Var) {
        vg3 vg3Var = vg3.f13367f;
        this.f10524w = new HashMap();
        AbstractC0694on abstractC0694onMo2967k = f40Var.mo2967k();
        this.f10522D = abstractC0694onMo2967k;
        this.f10526y = new o01(new m01(this, f40Var));
        this.f10523v = new gv1();
        fo2 fo2VarMo2969n = f40Var.mo2969n();
        wx0.m8388l(fo2VarMo2969n, "syncContext");
        this.f10525x = fo2VarMo2969n;
        ScheduledExecutorService scheduledExecutorServiceMo2968m = f40Var.mo2968m();
        wx0.m8388l(scheduledExecutorServiceMo2968m, "timeService");
        this.f10519A = scheduledExecutorServiceMo2968m;
        this.f10527z = vg3Var;
        abstractC0694onMo2967k.mo6259j(1, "OutlierDetection lb created.");
    }

    /* JADX INFO: renamed from: I */
    public static boolean m6593I(List list) {
        Iterator it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((lg0) it.next()).f7227a.size();
            if (size > 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: J */
    public static ArrayList m6594J(gv1 gv1Var, int i) {
        ArrayList arrayList = new ArrayList();
        for (fv1 fv1Var : gv1Var.f4705a.values()) {
            if (fv1Var.m3168c() >= i) {
                arrayList.add(fv1Var);
            }
        }
        return arrayList;
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: b */
    public final ak2 mo596b(re1 re1Var) {
        kv1 kv1Var;
        HashMap map = this.f10524w;
        gv1 gv1Var = this.f10523v;
        AbstractC0694on abstractC0694on = this.f10522D;
        abstractC0694on.mo6260k(1, "Received resolution result: {0}", re1Var);
        kv1 kv1Var2 = (kv1) re1Var.f11488c;
        HashSet<Set> hashSet = new HashSet();
        HashMap map2 = new HashMap();
        for (lg0 lg0Var : re1Var.f11486a) {
            a41 a41VarM56x = a41.m56x(lg0Var.f7227a);
            hashSet.add(a41VarM56x);
            for (SocketAddress socketAddress : lg0Var.f7227a) {
                if (map2.containsKey(socketAddress)) {
                    abstractC0694on.mo6260k(3, "Unexpected duplicated address {0} belongs to multiple endpoints", socketAddress);
                }
                map2.put(socketAddress, a41VarM56x);
            }
        }
        gv1Var.f4705a.keySet().retainAll(hashSet);
        Iterator it = gv1Var.f4705a.values().iterator();
        while (it.hasNext()) {
            ((fv1) it.next()).f4227a = kv1Var2;
        }
        HashMap map3 = gv1Var.f4705a;
        for (Set set : hashSet) {
            if (!map3.containsKey(set)) {
                map3.put(set, new fv1(kv1Var2));
            }
        }
        map.clear();
        for (Map.Entry entry : map2.entrySet()) {
            map.put((SocketAddress) entry.getKey(), (fv1) gv1Var.f4705a.get(entry.getValue()));
        }
        if (kv1Var2.f6976e == null && kv1Var2.f6977f == null) {
            ev1 ev1Var = this.f10520B;
            if (ev1Var != null) {
                ev1Var.m2834g();
                this.f10521C = null;
                for (fv1 fv1Var : gv1Var.f4705a.values()) {
                    if (fv1Var.m3169d()) {
                        fv1Var.m3170e();
                    }
                    fv1Var.f4231e = 0;
                }
            }
            kv1Var = kv1Var2;
        } else {
            Long l = this.f10521C;
            long jMax = kv1Var2.f6972a;
            if (l != null) {
                this.f10527z.getClass();
                jMax = Math.max(0L, jMax - (System.nanoTime() - this.f10521C.longValue()));
            }
            long j = jMax;
            ev1 ev1Var2 = this.f10520B;
            if (ev1Var2 != null) {
                ev1Var2.m2834g();
                for (fv1 fv1Var2 : gv1Var.f4705a.values()) {
                    ev1 ev1Var3 = fv1Var2.f4228b;
                    ((AtomicLong) ev1Var3.f3682b).set(0L);
                    ((AtomicLong) ev1Var3.f3683c).set(0L);
                    ev1 ev1Var4 = fv1Var2.f4229c;
                    ((AtomicLong) ev1Var4.f3682b).set(0L);
                    ((AtomicLong) ev1Var4.f3683c).set(0L);
                }
            }
            fo2 fo2Var = this.f10525x;
            kv1Var = kv1Var2;
            RunnableC0624mz runnableC0624mz = new RunnableC0624mz(this, kv1Var, abstractC0694on, 6, false);
            long j2 = kv1Var.f6972a;
            ScheduledExecutorService scheduledExecutorService = this.f10519A;
            fo2Var.getClass();
            eo2 eo2Var = new eo2(runnableC0624mz);
            this.f10520B = new ev1(eo2Var, scheduledExecutorService.scheduleWithFixedDelay(new sn2(fo2Var, eo2Var, runnableC0624mz, j2), j, j2, TimeUnit.NANOSECONDS));
        }
        o01 o01Var = this.f10526y;
        s31 s31VarM6979a = re1Var.m6979a();
        s31VarM6979a.f11803d = kv1Var.f6978g;
        return o01Var.mo596b(s31VarM6979a.m7204o());
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: o */
    public final void mo597o(ak2 ak2Var) {
        this.f10526y.mo597o(ak2Var);
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: v */
    public final void mo598v() {
        this.f10526y.mo598v();
    }
}
