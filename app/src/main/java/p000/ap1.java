package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class ap1 extends v41 {

    /* JADX INFO: renamed from: A */
    public static final Logger f909A = Logger.getLogger(ap1.class.getName());

    /* JADX INFO: renamed from: B */
    public static final int f910B = new Random().nextInt();

    /* JADX INFO: renamed from: w */
    public final f40 f912w;

    /* JADX INFO: renamed from: x */
    public boolean f913x;

    /* JADX INFO: renamed from: z */
    public EnumC0254cw f915z;

    /* JADX INFO: renamed from: v */
    public ArrayList f911v = new ArrayList(0);

    /* JADX INFO: renamed from: y */
    public final tx1 f914y = new tx1();

    public ap1(f40 f40Var) {
        this.f912w = f40Var;
        f909A.log(Level.FINE, "Created");
    }

    /* JADX INFO: renamed from: I */
    public static LinkedHashMap m593I(re1 re1Var) {
        List<lg0> list = re1Var.f11486a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(gf2.m3352a(list.size()));
        for (lg0 lg0Var : list) {
            s31 s31VarM6979a = re1Var.m6979a();
            s31VarM6979a.f11802c = Collections.singletonList(lg0Var);
            C0490jc c0490jc = C0490jc.f6117b;
            Boolean bool = Boolean.TRUE;
            IdentityHashMap identityHashMap = new IdentityHashMap(c0490jc.f6118a.size() + 1);
            identityHashMap.putAll(c0490jc.f6118a);
            identityHashMap.put(v41.f13145h, bool);
            s31VarM6979a.f11801b = new C0490jc(identityHashMap);
            s31VarM6979a.f11803d = null;
            linkedHashMap.put(new zo1(lg0Var), s31VarM6979a.m7204o());
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: J */
    public final ak2 m594J(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(gf2.m3352a(this.f911v.size()));
        ArrayList arrayList = this.f911v;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pa2 pa2Var = (pa2) obj;
            linkedHashMap2.put(pa2Var.f10238a, pa2Var);
        }
        ak2 ak2Var = ak2.f300e;
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            pa2 pa2Var2 = (pa2) linkedHashMap2.remove(entry.getKey());
            if (pa2Var2 == null) {
                ra2 ra2Var = (ra2) this;
                pa2Var2 = new pa2(ra2Var, entry.getKey(), ra2Var.f914y);
            }
            arrayList2.add(pa2Var2);
        }
        int size2 = arrayList2.isEmpty() ? 0 : (int) ((((long) f910B) & 4294967295L) % (4294967295L & ((long) arrayList2.size())));
        wx0.m8383g("number to skip cannot be negative", size2 >= 0);
        q81 q81Var = new q81(arrayList2, size2, 0);
        wx0.m8383g("limit is negative", size2 >= 0);
        Iterable[] iterableArr = {q81Var, new q81(arrayList2, size2, 1)};
        for (int i2 = 0; i2 < 2; i2++) {
            iterableArr[i2].getClass();
        }
        zq0 zq0Var = new zq0(iterableArr.length, iterableArr);
        s81 s81Var = new s81();
        s81Var.f11871b = r81.f11403e;
        s81Var.f11872c = zq0Var;
        while (s81Var.hasNext()) {
            pa2 pa2Var3 = (pa2) s81Var.next();
            re1 re1Var = (re1) linkedHashMap.get(pa2Var3.f10238a);
            if (re1Var != null) {
                ak2 ak2VarMo596b = pa2Var3.f10239b.mo596b(re1Var);
                if (!ak2VarMo596b.m240f()) {
                    ak2Var = ak2VarMo596b;
                }
            }
        }
        this.f911v = arrayList2;
        mo595K();
        for (pa2 pa2Var4 : linkedHashMap2.values()) {
            pa2Var4.f10239b.mo598v();
            pa2Var4.f10240c = EnumC0254cw.f2729e;
            f909A.log(Level.FINE, "Child balancer {0} deleted", pa2Var4.f10238a);
        }
        return ak2Var;
    }

    /* JADX INFO: renamed from: K */
    public abstract void mo595K();

    @Override // p000.v41
    /* JADX INFO: renamed from: b */
    public final ak2 mo596b(re1 re1Var) {
        f909A.log(Level.FINE, "Received resolution result: {0}", re1Var);
        try {
            this.f913x = true;
            LinkedHashMap linkedHashMapM593I = m593I(re1Var);
            if (!linkedHashMapM593I.isEmpty()) {
                return m594J(linkedHashMapM593I);
            }
            ak2 ak2VarM242h = ak2.f309n.m242h("NameResolver returned no usable address. " + re1Var);
            mo597o(ak2VarM242h);
            return ak2VarM242h;
        } finally {
            this.f913x = false;
        }
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: o */
    public final void mo597o(ak2 ak2Var) {
        if (this.f915z != EnumC0254cw.f2726b) {
            this.f912w.mo2973y(EnumC0254cw.f2727c, new oe1(qe1.m6742a(ak2Var)));
        }
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: v */
    public final void mo598v() {
        Level level = Level.FINE;
        Logger logger = f909A;
        logger.log(level, "Shutdown");
        ArrayList arrayList = this.f911v;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pa2 pa2Var = (pa2) obj;
            pa2Var.f10239b.mo598v();
            pa2Var.f10240c = EnumC0254cw.f2729e;
            logger.log(Level.FINE, "Child balancer {0} deleted", pa2Var.f10238a);
        }
        this.f911v.clear();
    }
}
