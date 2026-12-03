package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class u60 implements InterfaceC0469ir {

    /* JADX INFO: renamed from: a */
    public final String f12660a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f12661b;

    /* JADX INFO: renamed from: c */
    public InterfaceC0542kr f12662c;

    /* JADX INFO: renamed from: d */
    public InterfaceC0469ir f12663d;

    /* JADX INFO: renamed from: e */
    public ak2 f12664e;

    /* JADX INFO: renamed from: g */
    public t60 f12666g;

    /* JADX INFO: renamed from: h */
    public long f12667h;

    /* JADX INFO: renamed from: i */
    public long f12668i;

    /* JADX INFO: renamed from: f */
    public List f12665f = new ArrayList();

    /* JADX INFO: renamed from: j */
    public ArrayList f12669j = new ArrayList();

    public u60(String str) {
        this.f12660a = str;
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: a */
    public final void mo3064a(InterfaceC0959vr interfaceC0959vr) {
        wx0.m8393q("May only be called before start", this.f12662c == null);
        this.f12669j.add(new RunnableC0592m3(13, this, interfaceC0959vr));
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: b */
    public final boolean mo3065b() {
        if (this.f12661b) {
            return this.f12663d.mo3065b();
        }
        return false;
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: c */
    public final void mo3066c(int i) {
        wx0.m8393q("May only be called before start", this.f12662c == null);
        this.f12669j.add(new r60(this, i, 2));
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: d */
    public final void mo3067d(n40 n40Var) {
        wx0.m8393q("May only be called before start", this.f12662c == null);
        wx0.m8388l(n40Var, "decompressorRegistry");
        this.f12669j.add(new RunnableC0592m3(14, this, n40Var));
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: e */
    public final void mo3068e(int i) {
        wx0.m8393q("May only be called after start", this.f12662c != null);
        if (this.f12661b) {
            this.f12663d.mo3068e(i);
        } else {
            m7642n(new r60(this, i, 0));
        }
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: f */
    public final void mo3069f(int i) {
        wx0.m8393q("May only be called before start", this.f12662c == null);
        this.f12669j.add(new r60(this, i, 1));
    }

    @Override // p000.nk2
    public final void flush() {
        wx0.m8393q("May only be called after start", this.f12662c != null);
        if (this.f12661b) {
            this.f12663d.flush();
        } else {
            m7642n(new s60(this, 2));
        }
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: g */
    public void mo3070g(ak2 ak2Var) {
        boolean z = false;
        boolean z2 = true;
        wx0.m8393q("May only be called after start", this.f12662c != null);
        wx0.m8388l(ak2Var, "reason");
        synchronized (this) {
            try {
                InterfaceC0469ir interfaceC0469ir = this.f12663d;
                if (interfaceC0469ir == null) {
                    xr1 xr1Var = xr1.f14572a;
                    if (interfaceC0469ir != null) {
                        z2 = false;
                    }
                    wx0.m8392p(interfaceC0469ir, "realStream already set to %s", z2);
                    this.f12663d = xr1Var;
                    this.f12668i = System.nanoTime();
                    this.f12664e = ak2Var;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m7642n(new RunnableC0592m3(17, this, ak2Var));
            return;
        }
        m7643o();
        mo6422q(ak2Var);
        this.f12662c.mo2837j(ak2Var, EnumC0505jr.f6372a, new fn1());
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: h */
    public final void mo2736h(InterfaceC0542kr interfaceC0542kr) {
        ak2 ak2Var;
        boolean z;
        wx0.m8388l(interfaceC0542kr, "listener");
        wx0.m8393q("already started", this.f12662c == null);
        synchronized (this) {
            try {
                ak2Var = this.f12664e;
                z = this.f12661b;
                if (!z) {
                    t60 t60Var = new t60(interfaceC0542kr);
                    this.f12666g = t60Var;
                    interfaceC0542kr = t60Var;
                }
                this.f12662c = interfaceC0542kr;
                this.f12667h = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ak2Var != null) {
            interfaceC0542kr.mo2837j(ak2Var, EnumC0505jr.f6372a, new fn1());
        } else if (z) {
            m7644p(interfaceC0542kr);
        }
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: i */
    public void mo2737i(c61 c61Var) {
        synchronized (this) {
            try {
                if (this.f12662c == null) {
                    return;
                }
                if (this.f12663d != null) {
                    c61Var.m1311a("" + (this.f12668i - this.f12667h) + "ns", this.f12660a + "_delay");
                    this.f12663d.mo2737i(c61Var);
                } else {
                    c61Var.m1311a("" + (System.nanoTime() - this.f12667h) + "ns", this.f12660a + "_delay");
                    c61Var.f1579b.add("was_still_waiting");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: j */
    public final void mo3071j(d40 d40Var) {
        wx0.m8393q("May only be called before start", this.f12662c == null);
        this.f12669j.add(new RunnableC0592m3(15, this, d40Var));
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: k */
    public final void mo3072k(n02 n02Var) {
        wx0.m8393q("May only be called after start", this.f12662c != null);
        if (this.f12661b) {
            this.f12663d.mo3072k(n02Var);
        } else {
            m7642n(new RunnableC0592m3(16, this, n02Var));
        }
    }

    @Override // p000.nk2
    /* JADX INFO: renamed from: l */
    public final void mo3073l() {
        wx0.m8393q("May only be called before start", this.f12662c == null);
        this.f12669j.add(new s60(this, 0));
    }

    @Override // p000.InterfaceC0469ir
    /* JADX INFO: renamed from: m */
    public final void mo3074m() {
        wx0.m8393q("May only be called after start", this.f12662c != null);
        m7642n(new s60(this, 3));
    }

    /* JADX INFO: renamed from: n */
    public final void m7642n(Runnable runnable) {
        wx0.m8393q("May only be called after start", this.f12662c != null);
        synchronized (this) {
            try {
                if (this.f12661b) {
                    runnable.run();
                } else {
                    this.f12665f.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f A[Catch: all -> 0x002d, TryCatch #1 {all -> 0x002d, blocks: (B:11:0x001f, B:13:0x0027, B:14:0x002b, B:18:0x002f, B:19:0x0033), top: B:41:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:23:0x003e A[LOOP:3: B:21:0x0038->B:23:0x003e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0027 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005f, code lost:
    
        if (r0.hasNext() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0061, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7643o() {
        t60 t60Var;
        List arrayList;
        Iterator it;
        List list;
        List arrayList2 = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.f12665f.isEmpty()) {
                    break;
                }
                list = this.f12665f;
                this.f12665f = arrayList2;
            }
            if (t60Var != null) {
                return;
            }
            arrayList = new ArrayList();
            while (true) {
                synchronized (t60Var) {
                    try {
                        if (t60Var.f12263c.isEmpty()) {
                            t60Var.f12263c = null;
                            t60Var.f12262b = true;
                            return;
                        } else {
                            List list2 = t60Var.f12263c;
                            t60Var.f12263c = arrayList;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                it = list2.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                list2.clear();
                arrayList = list2;
            }
            list.clear();
            arrayList2 = list;
        }
        this.f12665f = null;
        this.f12661b = true;
        t60Var = this.f12666g;
        if (t60Var != null) {
            return;
        }
        arrayList = new ArrayList();
        while (true) {
            synchronized (t60Var) {
                if (t60Var.f12263c.isEmpty()) {
                    t60Var.f12263c = null;
                    t60Var.f12262b = true;
                    return;
                }
                List list3 = t60Var.f12263c;
                t60Var.f12263c = arrayList;
                it = list3.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                list3.clear();
                arrayList = list3;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m7644p(InterfaceC0542kr interfaceC0542kr) {
        ArrayList arrayList = this.f12669j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        this.f12669j = null;
        this.f12663d.mo2736h(interfaceC0542kr);
    }

    /* JADX INFO: renamed from: r */
    public final s60 m7645r(InterfaceC0469ir interfaceC0469ir) {
        synchronized (this) {
            try {
                if (this.f12663d != null) {
                    return null;
                }
                wx0.m8388l(interfaceC0469ir, "stream");
                InterfaceC0469ir interfaceC0469ir2 = this.f12663d;
                wx0.m8392p(interfaceC0469ir2, "realStream already set to %s", interfaceC0469ir2 == null);
                this.f12663d = interfaceC0469ir;
                this.f12668i = System.nanoTime();
                InterfaceC0542kr interfaceC0542kr = this.f12662c;
                if (interfaceC0542kr == null) {
                    this.f12665f = null;
                    this.f12661b = true;
                }
                if (interfaceC0542kr == null) {
                    return null;
                }
                m7644p(interfaceC0542kr);
                return new s60(this, 1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void mo6422q(ak2 ak2Var) {
    }
}
