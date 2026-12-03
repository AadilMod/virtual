package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class q60 implements bi1 {

    /* JADX INFO: renamed from: c */
    public final Executor f10724c;

    /* JADX INFO: renamed from: d */
    public final fo2 f10725d;

    /* JADX INFO: renamed from: e */
    public o60 f10726e;

    /* JADX INFO: renamed from: f */
    public o60 f10727f;

    /* JADX INFO: renamed from: g */
    public o60 f10728g;

    /* JADX INFO: renamed from: h */
    public my0 f10729h;

    /* JADX INFO: renamed from: j */
    public volatile C0097c8 f10731j;

    /* JADX INFO: renamed from: a */
    public final j71 f10722a = j71.m4398a(q60.class, null);

    /* JADX INFO: renamed from: b */
    public final Object f10723b = new Object();

    /* JADX INFO: renamed from: i */
    public Collection f10730i = new LinkedHashSet();

    public q60(Executor executor, fo2 fo2Var) {
        Object obj = null;
        this.f10731j = new C0097c8(27, obj, obj);
        this.f10724c = executor;
        this.f10725d = fo2Var;
    }

    /* JADX INFO: renamed from: g */
    public static String m6655g(qe1 qe1Var) {
        if (qe1Var == null) {
            return "client channel: waiting for picker";
        }
        ak2 ak2Var = qe1Var.f10885c;
        if (qe1Var.f10883a != null) {
            return "subchannel returned by LB picker has no connected subchannel";
        }
        if (ak2Var.m240f()) {
            String str = qe1Var.f10888f;
            return str != null ? str : "client channel: waiting for picker";
        }
        return "wait_for_ready RPC failed with status: " + ak2Var;
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: a */
    public final void mo1057a(ak2 ak2Var) {
        Collection<p60> collection;
        o60 o60Var;
        mo1059d(ak2Var);
        synchronized (this.f10723b) {
            try {
                collection = this.f10730i;
                o60Var = this.f10728g;
                this.f10728g = null;
                if (!collection.isEmpty()) {
                    this.f10730i = Collections.EMPTY_LIST;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (o60Var != null) {
            for (p60 p60Var : collection) {
                ej0 ej0Var = new ej0(ak2Var, EnumC0505jr.f6373b, p60Var.f10170m);
                p60Var.m6423s();
                s60 s60VarM7645r = p60Var.m7645r(ej0Var);
                if (s60VarM7645r != null) {
                    s60VarM7645r.run();
                }
            }
            this.f10725d.execute(o60Var);
        }
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: b */
    public final Runnable mo1058b(ai1 ai1Var) {
        my0 my0Var = (my0) ai1Var;
        this.f10729h = my0Var;
        this.f10726e = new o60(my0Var, 0);
        this.f10727f = new o60(my0Var, 1);
        this.f10728g = new o60(my0Var, 2);
        return null;
    }

    @Override // p000.h71
    /* JADX INFO: renamed from: c */
    public final j71 mo3090c() {
        return this.f10722a;
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: d */
    public final void mo1059d(ak2 ak2Var) {
        o60 o60Var;
        synchronized (this.f10723b) {
            try {
                if (((ak2) this.f10731j.f1600c) != null) {
                    return;
                }
                this.f10731j = new C0097c8(27, (se1) this.f10731j.f1599b, ak2Var);
                this.f10725d.m3113b(new RunnableC0479j1(this, ak2Var));
                if (!m6657h() && (o60Var = this.f10728g) != null) {
                    this.f10725d.m3113b(o60Var);
                    this.f10728g = null;
                }
                this.f10725d.m3112a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [q60] */
    /* JADX WARN: Type inference failed for: r1v13, types: [q60] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [q60] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [q60] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [fo2] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // p000.InterfaceC0653nr
    /* JADX INFO: renamed from: e */
    public final InterfaceC0469ir mo3091e(pn1 pn1Var, fn1 fn1Var, C0499jl c0499jl, ay0[] ay0VarArr) throws Throwable {
        ?? r1;
        Throwable th;
        ?? r2;
        InterfaceC0469ir ej0Var;
        qe1 qe1VarMo5478a;
        ?? r3;
        Throwable th2;
        C0097c8 c0097c8;
        Throwable th3;
        String str;
        ay0[] ay0VarArr2;
        try {
            try {
                sg1 sg1Var = new sg1(4);
                wx0.m8388l(ay0VarArr, "tracers");
                ux1 ux1Var = new ux1(pn1Var, fn1Var, c0499jl, sg1Var);
                C0097c8 c0097c9 = this.f10731j;
                this = this;
                while (true) {
                    ak2 ak2Var = (ak2) c0097c9.f1600c;
                    if (ak2Var != null) {
                        ej0Var = new ej0(ak2Var, EnumC0505jr.f6372a, ay0VarArr);
                        break;
                    }
                    se1 se1Var = (se1) c0097c9.f1599b;
                    if (se1Var != null) {
                        try {
                            qe1VarMo5478a = se1Var.mo5478a(ux1Var);
                            C0499jl c0499jl2 = ux1Var.f13026a;
                            c0499jl2.getClass();
                            qe1VarMo5478a.getClass();
                            InterfaceC0653nr interfaceC0653nrM8426e = x01.m8426e(qe1VarMo5478a, c0499jl2.m4495b());
                            if (interfaceC0653nrM8426e != null) {
                                ej0Var = interfaceC0653nrM8426e.mo3091e(ux1Var.f13028c, ux1Var.f13027b, c0499jl2, ay0VarArr);
                                break;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r2 = this;
                            r2.f10725d.m3112a();
                            throw th;
                        }
                    } else {
                        qe1VarMo5478a = null;
                    }
                    qe1 qe1Var = qe1VarMo5478a;
                    synchronized (this.f10723b) {
                        try {
                            c0097c8 = this.f10731j;
                            if (c0097c9 == c0097c8) {
                                String str2 = "connecting";
                                if (qe1Var == null) {
                                    str = str2;
                                } else {
                                    try {
                                        if (qe1Var.f10883a != null) {
                                            str2 = "subchannel_state_mismatch";
                                        } else {
                                            try {
                                                if (qe1Var.f10885c.m240f()) {
                                                    String str3 = qe1Var.f10887e;
                                                    if (str3 != null) {
                                                        str = str3;
                                                    }
                                                } else {
                                                    str2 = "picker_failing_with_wait_for_ready";
                                                }
                                            } catch (Throwable th5) {
                                                th3 = th5;
                                                th2 = th3;
                                                r1 = this;
                                                throw th2;
                                            }
                                        }
                                        str = str2;
                                    } catch (Throwable th6) {
                                        th3 = th6;
                                    }
                                }
                                ?? r4 = this;
                                p60 p60VarM6656f = r4.m6656f(ux1Var, ay0VarArr, qe1Var, str, m6655g(qe1Var));
                                r4.f10725d.m3112a();
                                return p60VarM6656f;
                            }
                            r3 = this;
                            ay0VarArr2 = ay0VarArr;
                            try {
                            } catch (Throwable th7) {
                                th = th7;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            r3 = this;
                        }
                        th2 = th;
                        r1 = r3;
                    }
                    try {
                        throw th2;
                    } catch (Throwable th9) {
                        th = th9;
                        th = th;
                        r2 = r1;
                        r2.f10725d.m3112a();
                        throw th;
                    }
                    c0097c9 = c0097c8;
                    this = r3;
                    ay0VarArr = ay0VarArr2;
                }
                this = this.f10725d;
                this.m3112a();
                return ej0Var;
            } catch (Throwable th10) {
                r2 = this;
                th = th10;
            }
        } catch (Throwable th11) {
            th = th11;
            r1 = this;
        }
    }

    /* JADX INFO: renamed from: f */
    public final p60 m6656f(ux1 ux1Var, ay0[] ay0VarArr, qe1 qe1Var, String str, String str2) {
        int size;
        p60 p60Var = new p60(this, ux1Var, ay0VarArr, str, str2);
        if (ux1Var.f13026a.m4495b() && qe1Var != null && (qe1Var.f10883a != null || !qe1Var.f10885c.m240f())) {
            p60Var.f10171n = qe1Var.f10885c;
        }
        this.f10730i.add(p60Var);
        synchronized (this.f10723b) {
            size = this.f10730i.size();
        }
        if (size == 1) {
            this.f10725d.m3113b(this.f10726e);
        }
        for (ay0 ay0Var : ay0VarArr) {
            ay0Var.mo777f();
        }
        return p60Var;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m6657h() {
        boolean z;
        synchronized (this.f10723b) {
            z = !this.f10730i.isEmpty();
        }
        return z;
    }

    /* JADX INFO: renamed from: i */
    public final void m6658i(se1 se1Var) {
        o60 o60Var;
        synchronized (this.f10723b) {
            this.f10731j = new C0097c8(27, se1Var, (ak2) this.f10731j.f1600c);
            if (se1Var != null && m6657h()) {
                ArrayList arrayList = new ArrayList(this.f10730i);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    p60 p60Var = (p60) obj;
                    qe1 qe1VarMo5478a = se1Var.mo5478a(p60Var.f10168k);
                    C0499jl c0499jl = p60Var.f10168k.f13026a;
                    if (c0499jl.m4495b() && (qe1VarMo5478a.f10883a != null || !qe1VarMo5478a.f10885c.m240f())) {
                        p60Var.f10171n = qe1VarMo5478a.f10885c;
                    }
                    InterfaceC0653nr interfaceC0653nrM8426e = x01.m8426e(qe1VarMo5478a, c0499jl.m4495b());
                    if (interfaceC0653nrM8426e != null) {
                        p60Var.m6423s();
                        Executor executor = this.f10724c;
                        Executor executor2 = c0499jl.f6242b;
                        if (executor2 != null) {
                            executor = executor2;
                        }
                        C0548kx c0548kx = p60Var.f10169l;
                        C0548kx c0548kxM4896a = c0548kx.m4896a();
                        try {
                            ux1 ux1Var = p60Var.f10168k;
                            InterfaceC0469ir interfaceC0469irMo3091e = interfaceC0653nrM8426e.mo3091e(ux1Var.f13028c, ux1Var.f13027b, ux1Var.f13026a, p60Var.f10170m);
                            c0548kx.m4897c(c0548kxM4896a);
                            p60Var.m6423s();
                            s60 s60VarM7645r = p60Var.m7645r(interfaceC0469irMo3091e);
                            if (s60VarM7645r != null) {
                                executor.execute(s60VarM7645r);
                            }
                            arrayList2.add(p60Var);
                        } catch (Throwable th) {
                            c0548kx.m4897c(c0548kxM4896a);
                            throw th;
                        }
                    } else {
                        String str = "connecting";
                        if (qe1VarMo5478a.f10883a != null) {
                            str = "subchannel_state_mismatch";
                        } else if (qe1VarMo5478a.f10885c.m240f()) {
                            String str2 = qe1VarMo5478a.f10887e;
                            if (str2 != null) {
                                str = str2;
                            }
                        } else {
                            str = "picker_failing_with_wait_for_ready";
                        }
                        String strM6655g = m6655g(qe1VarMo5478a);
                        synchronized (p60Var) {
                            try {
                                if (p60Var.f12663d == null) {
                                    if (!Objects.equals(p60Var.f10172o, str)) {
                                        if (p60Var.f10172o != null) {
                                            for (ay0 ay0Var : p60Var.f10170m) {
                                                ay0Var.mo769M();
                                            }
                                        }
                                        p60Var.f10172o = str;
                                        p60Var.f10173p = null;
                                        for (ay0 ay0Var2 : p60Var.f10170m) {
                                            ay0Var2.mo771O(str, strM6655g != null ? strM6655g : "");
                                        }
                                    }
                                    if (strM6655g != null && !Objects.equals(p60Var.f10173p, strM6655g)) {
                                        p60Var.f10173p = strM6655g;
                                        for (ay0 ay0Var3 : p60Var.f10170m) {
                                            ay0Var3.mo770N(strM6655g);
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
                synchronized (this.f10723b) {
                    try {
                        if (m6657h()) {
                            int size2 = arrayList2.size();
                            while (i < size2) {
                                Object obj2 = arrayList2.get(i);
                                i++;
                                this.f10730i.remove((p60) obj2);
                            }
                            if (this.f10730i.isEmpty()) {
                                this.f10730i = new LinkedHashSet();
                            }
                            if (!m6657h()) {
                                this.f10725d.m3113b(this.f10727f);
                                if (((ak2) this.f10731j.f1600c) != null && (o60Var = this.f10728g) != null) {
                                    this.f10725d.m3113b(o60Var);
                                    this.f10728g = null;
                                }
                            }
                            this.f10725d.m3112a();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
    }
}
