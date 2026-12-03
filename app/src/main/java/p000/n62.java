package p000;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n62 {

    /* JADX INFO: renamed from: a */
    public final te0 f8246a;

    /* JADX INFO: renamed from: b */
    public final tf0 f8247b;

    /* JADX INFO: renamed from: c */
    public final ev1 f8248c;

    /* JADX INFO: renamed from: d */
    public final p11 f8249d;

    /* JADX INFO: renamed from: e */
    public final r20 f8250e;

    /* JADX INFO: renamed from: f */
    public final tf0 f8251f;

    /* JADX INFO: renamed from: g */
    public final p11 f8252g;

    /* JADX INFO: renamed from: h */
    public final te0 f8253h = new te0(27);

    /* JADX INFO: renamed from: i */
    public final xe1 f8254i = new xe1();

    /* JADX INFO: renamed from: j */
    public final o51 f8255j;

    public n62() {
        o51 o51Var = new o51(new oy1(20), new po2(20), new vg3(20), 25, false);
        this.f8255j = o51Var;
        this.f8246a = new te0(o51Var);
        int i = 0;
        this.f8247b = new tf0(0);
        this.f8248c = new ev1(12);
        this.f8249d = new p11(2);
        this.f8250e = new r20(0);
        this.f8251f = new tf0(2);
        this.f8252g = new p11(1);
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        ev1 ev1Var = this.f8248c;
        synchronized (ev1Var) {
            try {
                ArrayList arrayList2 = new ArrayList((ArrayList) ev1Var.f3682b);
                ((ArrayList) ev1Var.f3682b).clear();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((ArrayList) ev1Var.f3682b).add((String) obj);
                }
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    String str = (String) obj2;
                    if (!arrayList.contains(str)) {
                        ((ArrayList) ev1Var.f3682b).add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5552a(Class cls, qf0 qf0Var) {
        tf0 tf0Var = this.f8247b;
        synchronized (tf0Var) {
            tf0Var.f12368a.add(new sf0(cls, qf0Var));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5553b(Class cls, p82 p82Var) {
        p11 p11Var = this.f8249d;
        synchronized (p11Var) {
            p11Var.f10064a.add(new q82(cls, p82Var));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5554c(Class cls, Class cls2, fo1 fo1Var) {
        te0 te0Var = this.f8246a;
        synchronized (te0Var) {
            if2 if2Var = (if2) te0Var.f12359b;
            synchronized (if2Var) {
                try {
                    ep1 ep1Var = new ep1(cls, cls2, fo1Var);
                    ArrayList arrayList = (ArrayList) if2Var.f5506b;
                    arrayList.add(arrayList.size(), ep1Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((xb0) te0Var.f12360c).f14317a.clear();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5555d(String str, Class cls, Class cls2, m82 m82Var) {
        ev1 ev1Var = this.f8248c;
        synchronized (ev1Var) {
            ev1Var.m2847t(str).add(new n82(cls, cls2, m82Var));
        }
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m5556e() {
        ArrayList arrayList;
        p11 p11Var = this.f8252g;
        synchronized (p11Var) {
            arrayList = p11Var.f10064a;
        }
        if (arrayList.isEmpty()) {
            throw new m62("Failed to find image header parser.");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final List m5557f(Object obj) {
        List listUnmodifiableList;
        te0 te0Var = this.f8246a;
        te0Var.getClass();
        Class<?> cls = obj.getClass();
        synchronized (te0Var) {
            go1 go1Var = (go1) ((xb0) te0Var.f12360c).f14317a.get(cls);
            listUnmodifiableList = go1Var == null ? null : go1Var.f4614a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(((if2) te0Var.f12359b).m4070l(cls));
                if (((go1) ((xb0) te0Var.f12360c).f14317a.put(cls, new go1(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new m62("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }
        int size = listUnmodifiableList.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z = true;
        for (int i = 0; i < size; i++) {
            eo1 eo1Var = (eo1) listUnmodifiableList.get(i);
            if (eo1Var.mo2180a(obj)) {
                if (z) {
                    arrayList = new ArrayList(size - i);
                    z = false;
                }
                arrayList.add(eo1Var);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new m62("Found ModelLoaders for model class: " + listUnmodifiableList + ", but none that handle this specific model instance: " + obj);
    }

    /* JADX INFO: renamed from: g */
    public final p20 m5558g(Object obj) {
        p20 p20VarMo4797b;
        r20 r20Var = this.f8250e;
        synchronized (r20Var) {
            try {
                f40.m2927e(obj);
                o20 o20Var = (o20) r20Var.f11332a.get(obj.getClass());
                if (o20Var == null) {
                    for (o20 o20Var2 : r20Var.f11332a.values()) {
                        if (o20Var2.mo4796a().isAssignableFrom(obj.getClass())) {
                            o20Var = o20Var2;
                            break;
                        }
                    }
                }
                if (o20Var == null) {
                    o20Var = r20.f11331b;
                }
                p20VarMo4797b = o20Var.mo4797b(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return p20VarMo4797b;
    }

    /* JADX INFO: renamed from: h */
    public final void m5559h(Class cls, m82 m82Var) {
        ev1 ev1Var = this.f8248c;
        synchronized (ev1Var) {
            ev1Var.m2847t("legacy_prepend_all").add(0, new n82(Uri.class, cls, m82Var));
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5560i(o20 o20Var) {
        r20 r20Var = this.f8250e;
        synchronized (r20Var) {
            r20Var.f11332a.put(o20Var.mo4796a(), o20Var);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m5561j(Class cls, Class cls2, w82 w82Var) {
        tf0 tf0Var = this.f8251f;
        synchronized (tf0Var) {
            tf0Var.f12368a.add(new fs2(cls, cls2, w82Var));
        }
    }
}
