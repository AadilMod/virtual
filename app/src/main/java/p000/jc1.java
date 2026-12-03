package p000;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class jc1 {

    /* JADX INFO: renamed from: a */
    public final boolean f6121a;

    /* JADX INFO: renamed from: b */
    public kj0 f6122b;

    /* JADX INFO: renamed from: c */
    public wb1 f6123c;

    /* JADX INFO: renamed from: d */
    public final WeakReference f6124d;

    /* JADX INFO: renamed from: e */
    public int f6125e;

    /* JADX INFO: renamed from: f */
    public boolean f6126f;

    /* JADX INFO: renamed from: g */
    public boolean f6127g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f6128h;

    /* JADX INFO: renamed from: i */
    public final rj2 f6129i;

    public jc1(hc1 hc1Var) {
        new AtomicReference(null);
        this.f6121a = true;
        this.f6122b = new kj0();
        wb1 wb1Var = wb1.f13809b;
        this.f6123c = wb1Var;
        this.f6128h = new ArrayList();
        this.f6124d = new WeakReference(hc1Var);
        this.f6129i = new rj2(wb1Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m4445a(gc1 gc1Var) {
        cc1 l50Var;
        Object obj;
        hc1 hc1Var;
        vb1 vb1Var;
        m4447c("addObserver");
        wb1 wb1Var = this.f6123c;
        wb1 wb1Var2 = wb1.f13808a;
        if (wb1Var != wb1Var2) {
            wb1Var2 = wb1.f13809b;
        }
        ic1 ic1Var = new ic1();
        HashMap map = lc1.f7179a;
        boolean z = gc1Var instanceof cc1;
        boolean z2 = gc1Var instanceof ke0;
        int i = 2;
        Object obj2 = null;
        int i2 = 0;
        if (z && z2) {
            l50Var = new l50(i2, (ke0) gc1Var, (cc1) gc1Var);
        } else if (z2) {
            l50Var = new l50(i2, (ke0) gc1Var, obj2);
        } else if (z) {
            l50Var = (cc1) gc1Var;
        } else {
            Class<?> cls = gc1Var.getClass();
            if (lc1.m5014b(cls) == 2) {
                Object obj3 = lc1.f7180b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    lc1.m5013a((Constructor) list.get(0), gc1Var);
                    throw null;
                }
                int size = list.size();
                ew0[] ew0VarArr = new ew0[size];
                if (size > 0) {
                    lc1.m5013a((Constructor) list.get(0), gc1Var);
                    throw null;
                }
                l50Var = new o42(ew0VarArr, i);
            } else {
                l50Var = new l50(gc1Var);
            }
        }
        ic1Var.f5474b = l50Var;
        ic1Var.f5473a = wb1Var2;
        kj0 kj0Var = this.f6122b;
        ac2 ac2VarMo2216a = kj0Var.mo2216a(gc1Var);
        if (ac2VarMo2216a != null) {
            obj = ac2VarMo2216a.f177b;
        } else {
            HashMap map2 = kj0Var.f6804e;
            ac2 ac2Var = new ac2(gc1Var, ic1Var);
            kj0Var.f2922d++;
            ac2 ac2Var2 = kj0Var.f2920b;
            if (ac2Var2 == null) {
                kj0Var.f2919a = ac2Var;
                kj0Var.f2920b = ac2Var;
            } else {
                ac2Var2.f178c = ac2Var;
                ac2Var.f179d = ac2Var2;
                kj0Var.f2920b = ac2Var;
            }
            map2.put(gc1Var, ac2Var);
            obj = null;
        }
        if (((ic1) obj) == null && (hc1Var = (hc1) this.f6124d.get()) != null) {
            i2 = (this.f6125e != 0 || this.f6126f) ? 1 : 0;
            wb1 wb1VarM4446b = m4446b(gc1Var);
            this.f6125e++;
            while (ic1Var.f5473a.compareTo(wb1VarM4446b) < 0 && this.f6122b.f6804e.containsKey(gc1Var)) {
                wb1 wb1Var3 = ic1Var.f5473a;
                ArrayList arrayList = this.f6128h;
                arrayList.add(wb1Var3);
                tb1 tb1Var = vb1.Companion;
                wb1 wb1Var4 = ic1Var.f5473a;
                tb1Var.getClass();
                wb1Var4.getClass();
                int iOrdinal = wb1Var4.ordinal();
                if (iOrdinal == 1) {
                    vb1Var = vb1.ON_CREATE;
                } else if (iOrdinal != 2) {
                    vb1Var = iOrdinal != 3 ? null : vb1.ON_RESUME;
                } else {
                    vb1Var = vb1.ON_START;
                }
                if (vb1Var == null) {
                    p41.m6412l(ic1Var.f5473a, "no event up from ");
                    return;
                } else {
                    ic1Var.m4006a(hc1Var, vb1Var);
                    arrayList.remove(arrayList.size() - 1);
                    wb1VarM4446b = m4446b(gc1Var);
                }
            }
            if (i2 == 0) {
                m4451g();
            }
            this.f6125e--;
        }
    }

    /* JADX INFO: renamed from: b */
    public final wb1 m4446b(gc1 gc1Var) {
        HashMap map = this.f6122b.f6804e;
        ac2 ac2Var = map.containsKey(gc1Var) ? ((ac2) map.get(gc1Var)).f179d : null;
        wb1 wb1Var = ac2Var != null ? ((ic1) ac2Var.f177b).f5473a : null;
        ArrayList arrayList = this.f6128h;
        wb1 wb1Var2 = arrayList.isEmpty() ? null : (wb1) arrayList.get(arrayList.size() - 1);
        wb1 wb1Var3 = this.f6123c;
        wb1Var3.getClass();
        if (wb1Var == null || wb1Var.compareTo(wb1Var3) >= 0) {
            wb1Var = wb1Var3;
        }
        return (wb1Var2 == null || wb1Var2.compareTo(wb1Var) >= 0) ? wb1Var : wb1Var2;
    }

    /* JADX INFO: renamed from: c */
    public final void m4447c(String str) {
        if (this.f6121a) {
            C0011aa.m117D().f130q.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(hl0.m3742g("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4448d(vb1 vb1Var) {
        vb1Var.getClass();
        m4447c("handleLifecycleEvent");
        m4449e(vb1Var.m7967a());
    }

    /* JADX INFO: renamed from: e */
    public final void m4449e(wb1 wb1Var) {
        if (this.f6123c == wb1Var) {
            return;
        }
        hc1 hc1Var = (hc1) this.f6124d.get();
        wb1 wb1Var2 = this.f6123c;
        wb1Var2.getClass();
        wb1 wb1Var3 = wb1.f13809b;
        wb1 wb1Var4 = wb1.f13808a;
        if (wb1Var2 == wb1Var3 && wb1Var == wb1Var4) {
            throw new IllegalStateException(("State must be at least '" + wb1.f13810c + "' to be moved to '" + wb1Var + "' in component " + hc1Var).toString());
        }
        if (wb1Var2 == wb1Var4 && wb1Var2 != wb1Var) {
            throw new IllegalStateException(("State is '" + wb1Var4 + "' and cannot be moved to `" + wb1Var + "` in component " + hc1Var).toString());
        }
        this.f6123c = wb1Var;
        if (this.f6126f || this.f6125e != 0) {
            this.f6127g = true;
            return;
        }
        this.f6126f = true;
        m4451g();
        this.f6126f = false;
        if (this.f6123c == wb1Var4) {
            this.f6122b = new kj0();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4450f(gc1 gc1Var) {
        gc1Var.getClass();
        m4447c("removeObserver");
        this.f6122b.mo2217d(gc1Var);
    }

    /* JADX INFO: renamed from: g */
    public final void m4451g() {
        vb1 vb1Var;
        vb1 vb1Var2;
        hc1 hc1Var = (hc1) this.f6124d.get();
        if (hc1Var == null) {
            C0933v1.m7860g("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            kj0 kj0Var = this.f6122b;
            if (kj0Var.f2922d != 0) {
                ac2 ac2Var = kj0Var.f2919a;
                ac2Var.getClass();
                wb1 wb1Var = ((ic1) ac2Var.f177b).f5473a;
                ac2 ac2Var2 = this.f6122b.f2920b;
                ac2Var2.getClass();
                wb1 wb1Var2 = ((ic1) ac2Var2.f177b).f5473a;
                if (wb1Var == wb1Var2 && this.f6123c == wb1Var2) {
                    break;
                }
                this.f6127g = false;
                wb1 wb1Var3 = this.f6123c;
                ac2 ac2Var3 = this.f6122b.f2919a;
                ac2Var3.getClass();
                int iCompareTo = wb1Var3.compareTo(((ic1) ac2Var3.f177b).f5473a);
                ArrayList arrayList = this.f6128h;
                if (iCompareTo < 0) {
                    kj0 kj0Var2 = this.f6122b;
                    zb2 zb2Var = new zb2(kj0Var2.f2920b, kj0Var2.f2919a, 1);
                    kj0Var2.f2921c.put(zb2Var, Boolean.FALSE);
                    while (zb2Var.hasNext() && !this.f6127g) {
                        Map.Entry entry = (Map.Entry) zb2Var.next();
                        entry.getClass();
                        gc1 gc1Var = (gc1) entry.getKey();
                        ic1 ic1Var = (ic1) entry.getValue();
                        while (ic1Var.f5473a.compareTo(this.f6123c) > 0 && !this.f6127g && this.f6122b.f6804e.containsKey(gc1Var)) {
                            tb1 tb1Var = vb1.Companion;
                            wb1 wb1Var4 = ic1Var.f5473a;
                            tb1Var.getClass();
                            wb1Var4.getClass();
                            int iOrdinal = wb1Var4.ordinal();
                            if (iOrdinal == 2) {
                                vb1Var2 = vb1.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                vb1Var2 = iOrdinal != 4 ? null : vb1.ON_PAUSE;
                            } else {
                                vb1Var2 = vb1.ON_STOP;
                            }
                            if (vb1Var2 == null) {
                                p41.m6412l(ic1Var.f5473a, "no event down from ");
                                return;
                            } else {
                                arrayList.add(vb1Var2.m7967a());
                                ic1Var.m4006a(hc1Var, vb1Var2);
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                }
                ac2 ac2Var4 = this.f6122b.f2920b;
                if (!this.f6127g && ac2Var4 != null && this.f6123c.compareTo(((ic1) ac2Var4.f177b).f5473a) > 0) {
                    kj0 kj0Var3 = this.f6122b;
                    kj0Var3.getClass();
                    bc2 bc2Var = new bc2(kj0Var3);
                    kj0Var3.f2921c.put(bc2Var, Boolean.FALSE);
                    while (bc2Var.hasNext() && !this.f6127g) {
                        Map.Entry entry2 = (Map.Entry) bc2Var.next();
                        gc1 gc1Var2 = (gc1) entry2.getKey();
                        ic1 ic1Var2 = (ic1) entry2.getValue();
                        while (ic1Var2.f5473a.compareTo(this.f6123c) < 0 && !this.f6127g && this.f6122b.f6804e.containsKey(gc1Var2)) {
                            arrayList.add(ic1Var2.f5473a);
                            tb1 tb1Var2 = vb1.Companion;
                            wb1 wb1Var5 = ic1Var2.f5473a;
                            tb1Var2.getClass();
                            wb1Var5.getClass();
                            int iOrdinal2 = wb1Var5.ordinal();
                            if (iOrdinal2 == 1) {
                                vb1Var = vb1.ON_CREATE;
                            } else if (iOrdinal2 != 2) {
                                vb1Var = iOrdinal2 != 3 ? null : vb1.ON_RESUME;
                            } else {
                                vb1Var = vb1.ON_START;
                            }
                            if (vb1Var == null) {
                                p41.m6412l(ic1Var2.f5473a, "no event up from ");
                                return;
                            } else {
                                ic1Var2.m4006a(hc1Var, vb1Var);
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f6127g = false;
        this.f6129i.m7038E(this.f6123c);
    }
}
