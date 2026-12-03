package p000;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.aadil.virtual.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class at0 {

    /* JADX INFO: renamed from: A */
    public C0410h4 f966A;

    /* JADX INFO: renamed from: B */
    public C0410h4 f967B;

    /* JADX INFO: renamed from: C */
    public ArrayDeque f968C;

    /* JADX INFO: renamed from: D */
    public boolean f969D;

    /* JADX INFO: renamed from: E */
    public boolean f970E;

    /* JADX INFO: renamed from: F */
    public boolean f971F;

    /* JADX INFO: renamed from: G */
    public boolean f972G;

    /* JADX INFO: renamed from: H */
    public boolean f973H;

    /* JADX INFO: renamed from: I */
    public ArrayList f974I;

    /* JADX INFO: renamed from: J */
    public ArrayList f975J;

    /* JADX INFO: renamed from: K */
    public ArrayList f976K;

    /* JADX INFO: renamed from: L */
    public dt0 f977L;

    /* JADX INFO: renamed from: M */
    public final RunnableC0479j1 f978M;

    /* JADX INFO: renamed from: b */
    public boolean f980b;

    /* JADX INFO: renamed from: d */
    public ArrayList f982d;

    /* JADX INFO: renamed from: e */
    public ArrayList f983e;

    /* JADX INFO: renamed from: g */
    public mu1 f985g;

    /* JADX INFO: renamed from: l */
    public final te0 f990l;

    /* JADX INFO: renamed from: m */
    public final CopyOnWriteArrayList f991m;

    /* JADX INFO: renamed from: n */
    public final ss0 f992n;

    /* JADX INFO: renamed from: o */
    public final ss0 f993o;

    /* JADX INFO: renamed from: p */
    public final ss0 f994p;

    /* JADX INFO: renamed from: q */
    public final ss0 f995q;

    /* JADX INFO: renamed from: r */
    public final us0 f996r;

    /* JADX INFO: renamed from: s */
    public int f997s;

    /* JADX INFO: renamed from: t */
    public js0 f998t;

    /* JADX INFO: renamed from: u */
    public ay0 f999u;

    /* JADX INFO: renamed from: v */
    public hs0 f1000v;

    /* JADX INFO: renamed from: w */
    public hs0 f1001w;

    /* JADX INFO: renamed from: x */
    public final vs0 f1002x;

    /* JADX INFO: renamed from: y */
    public final po2 f1003y;

    /* JADX INFO: renamed from: z */
    public C0410h4 f1004z;

    /* JADX INFO: renamed from: a */
    public final ArrayList f979a = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final if2 f981c = new if2(13);

    /* JADX INFO: renamed from: f */
    public final rs0 f984f = new rs0(this);

    /* JADX INFO: renamed from: h */
    public final y90 f986h = new y90(this);

    /* JADX INFO: renamed from: i */
    public final AtomicInteger f987i = new AtomicInteger();

    /* JADX INFO: renamed from: j */
    public final Map f988j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k */
    public final Map f989k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [ss0] */
    /* JADX WARN: Type inference failed for: r0v13, types: [ss0] */
    /* JADX WARN: Type inference failed for: r0v14, types: [ss0] */
    /* JADX WARN: Type inference failed for: r0v15, types: [ss0] */
    public at0() {
        Collections.synchronizedMap(new HashMap());
        this.f990l = new te0(this);
        this.f991m = new CopyOnWriteArrayList();
        final int i = 0;
        this.f992n = new InterfaceC0049ax(this) { // from class: ss0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ at0 f12101b;

            {
                this.f12101b = this;
            }

            @Override // p000.InterfaceC0049ax
            public final void accept(Object obj) {
                int i2 = i;
                at0 at0Var = this.f12101b;
                switch (i2) {
                    case 0:
                        if (at0Var.m677H()) {
                            at0Var.m703h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (at0Var.m677H() && num.intValue() == 80) {
                            at0Var.m707l(false);
                            break;
                        }
                        break;
                    case 2:
                        gp1 gp1Var = (gp1) obj;
                        if (at0Var.m677H()) {
                            boolean z = gp1Var.f4640a;
                            at0Var.m708m(false);
                        }
                        break;
                    default:
                        vx1 vx1Var = (vx1) obj;
                        if (at0Var.m677H()) {
                            boolean z2 = vx1Var.f13637a;
                            at0Var.m713r(false);
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.f993o = new InterfaceC0049ax(this) { // from class: ss0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ at0 f12101b;

            {
                this.f12101b = this;
            }

            @Override // p000.InterfaceC0049ax
            public final void accept(Object obj) {
                int i3 = i2;
                at0 at0Var = this.f12101b;
                switch (i3) {
                    case 0:
                        if (at0Var.m677H()) {
                            at0Var.m703h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (at0Var.m677H() && num.intValue() == 80) {
                            at0Var.m707l(false);
                            break;
                        }
                        break;
                    case 2:
                        gp1 gp1Var = (gp1) obj;
                        if (at0Var.m677H()) {
                            boolean z = gp1Var.f4640a;
                            at0Var.m708m(false);
                        }
                        break;
                    default:
                        vx1 vx1Var = (vx1) obj;
                        if (at0Var.m677H()) {
                            boolean z2 = vx1Var.f13637a;
                            at0Var.m713r(false);
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.f994p = new InterfaceC0049ax(this) { // from class: ss0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ at0 f12101b;

            {
                this.f12101b = this;
            }

            @Override // p000.InterfaceC0049ax
            public final void accept(Object obj) {
                int i4 = i3;
                at0 at0Var = this.f12101b;
                switch (i4) {
                    case 0:
                        if (at0Var.m677H()) {
                            at0Var.m703h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (at0Var.m677H() && num.intValue() == 80) {
                            at0Var.m707l(false);
                            break;
                        }
                        break;
                    case 2:
                        gp1 gp1Var = (gp1) obj;
                        if (at0Var.m677H()) {
                            boolean z = gp1Var.f4640a;
                            at0Var.m708m(false);
                        }
                        break;
                    default:
                        vx1 vx1Var = (vx1) obj;
                        if (at0Var.m677H()) {
                            boolean z2 = vx1Var.f13637a;
                            at0Var.m713r(false);
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.f995q = new InterfaceC0049ax(this) { // from class: ss0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ at0 f12101b;

            {
                this.f12101b = this;
            }

            @Override // p000.InterfaceC0049ax
            public final void accept(Object obj) {
                int i5 = i4;
                at0 at0Var = this.f12101b;
                switch (i5) {
                    case 0:
                        if (at0Var.m677H()) {
                            at0Var.m703h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (at0Var.m677H() && num.intValue() == 80) {
                            at0Var.m707l(false);
                            break;
                        }
                        break;
                    case 2:
                        gp1 gp1Var = (gp1) obj;
                        if (at0Var.m677H()) {
                            boolean z = gp1Var.f4640a;
                            at0Var.m708m(false);
                        }
                        break;
                    default:
                        vx1 vx1Var = (vx1) obj;
                        if (at0Var.m677H()) {
                            boolean z2 = vx1Var.f13637a;
                            at0Var.m713r(false);
                        }
                        break;
                }
            }
        };
        this.f996r = new us0(this);
        this.f997s = -1;
        this.f1002x = new vs0(this);
        this.f1003y = new po2(22);
        this.f968C = new ArrayDeque();
        this.f978M = new RunnableC0479j1(this, 15);
    }

    /* JADX INFO: renamed from: F */
    public static boolean m668F(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    /* JADX INFO: renamed from: G */
    public static boolean m669G(hs0 hs0Var) {
        if (hs0Var.f5164J && hs0Var.f5165K) {
            return true;
        }
        ArrayList arrayListM4031D = hs0Var.f5155A.f981c.m4031D();
        int size = arrayListM4031D.size();
        boolean zM669G = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListM4031D.get(i);
            i++;
            hs0 hs0Var2 = (hs0) obj;
            if (hs0Var2 != null) {
                zM669G = m669G(hs0Var2);
            }
            if (zM669G) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m670I(hs0 hs0Var) {
        if (hs0Var == null) {
            return true;
        }
        if (hs0Var.f5165K) {
            return hs0Var.f5202y == null || m670I(hs0Var.f5156B);
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m671J(hs0 hs0Var) {
        if (hs0Var == null) {
            return true;
        }
        at0 at0Var = hs0Var.f5202y;
        return hs0Var == at0Var.f1001w && m671J(at0Var.f1000v);
    }

    /* JADX INFO: renamed from: A */
    public final hs0 m672A(int i) {
        if2 if2Var = this.f981c;
        ArrayList arrayList = (ArrayList) if2Var.f5506b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hs0 hs0Var = (hs0) arrayList.get(size);
            if (hs0Var != null && hs0Var.f5157C == i) {
                return hs0Var;
            }
        }
        for (ht0 ht0Var : ((HashMap) if2Var.f5507c).values()) {
            if (ht0Var != null) {
                hs0 hs0Var2 = ht0Var.f5218c;
                if (hs0Var2.f5157C == i) {
                    return hs0Var2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public final hs0 m673B(String str) {
        if2 if2Var = this.f981c;
        ArrayList arrayList = (ArrayList) if2Var.f5506b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hs0 hs0Var = (hs0) arrayList.get(size);
            if (hs0Var != null && str.equals(hs0Var.f5159E)) {
                return hs0Var;
            }
        }
        for (ht0 ht0Var : ((HashMap) if2Var.f5507c).values()) {
            if (ht0Var != null) {
                hs0 hs0Var2 = ht0Var.f5218c;
                if (str.equals(hs0Var2.f5159E)) {
                    return hs0Var2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public final ViewGroup m674C(hs0 hs0Var) {
        ViewGroup viewGroup = hs0Var.f5167M;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (hs0Var.f5158D <= 0 || !this.f999u.mo114A()) {
            return null;
        }
        View viewMo115z = this.f999u.mo115z(hs0Var.f5158D);
        if (viewMo115z instanceof ViewGroup) {
            return (ViewGroup) viewMo115z;
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public final vs0 m675D() {
        hs0 hs0Var = this.f1000v;
        return hs0Var != null ? hs0Var.f5202y.m675D() : this.f1002x;
    }

    /* JADX INFO: renamed from: E */
    public final po2 m676E() {
        hs0 hs0Var = this.f1000v;
        return hs0Var != null ? hs0Var.f5202y.m676E() : this.f1003y;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m677H() {
        hs0 hs0Var = this.f1000v;
        if (hs0Var == null) {
            return true;
        }
        return hs0Var.m3861v() && this.f1000v.m3857r().m677H();
    }

    /* JADX INFO: renamed from: K */
    public final boolean m678K() {
        return this.f970E || this.f971F;
    }

    /* JADX INFO: renamed from: L */
    public final void m679L(int i, boolean z) {
        js0 js0Var;
        if (this.f998t == null && i != -1) {
            C0933v1.m7860g("No activity");
            return;
        }
        if (z || i != this.f997s) {
            this.f997s = i;
            if2 if2Var = this.f981c;
            HashMap map = (HashMap) if2Var.f5507c;
            ArrayList arrayList = (ArrayList) if2Var.f5506b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ht0 ht0Var = (ht0) map.get(((hs0) obj).f5189f);
                if (ht0Var != null) {
                    ht0Var.m3875k();
                }
            }
            for (ht0 ht0Var2 : map.values()) {
                if (ht0Var2 != null) {
                    ht0Var2.m3875k();
                    hs0 hs0Var = ht0Var2.f5218c;
                    if (hs0Var.f5196s && !hs0Var.m3863x()) {
                        if2Var.m4048X(ht0Var2);
                    }
                }
            }
            m693Z();
            if (this.f969D && (js0Var = this.f998t) != null && this.f997s == 7) {
                js0Var.f6393q.invalidateOptionsMenu();
                this.f969D = false;
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m680M() {
        if (this.f998t == null) {
            return;
        }
        this.f970E = false;
        this.f971F = false;
        this.f977L.f3172g = false;
        for (hs0 hs0Var : this.f981c.m4039L()) {
            if (hs0Var != null) {
                hs0Var.f5155A.m680M();
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m681N() {
        m718w(new zs0(this, -1, 0), false);
    }

    /* JADX INFO: renamed from: O */
    public final boolean m682O() {
        m720y(false);
        m719x(true);
        hs0 hs0Var = this.f1001w;
        if (hs0Var != null && hs0Var.m3853n().m682O()) {
            return true;
        }
        boolean zM683P = m683P(this.f974I, this.f975J, -1, 0);
        if (zM683P) {
            this.f980b = true;
            try {
                m685R(this.f974I, this.f975J);
                m699d();
            } catch (Throwable th) {
                m699d();
                throw th;
            }
        }
        m697b0();
        m716u();
        ((HashMap) this.f981c.f5507c).values().removeAll(Collections.singleton(null));
        return zM683P;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m683P(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        ArrayList arrayList3 = this.f982d;
        int size = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.f982d.size() - 1;
            } else {
                int size2 = this.f982d.size() - 1;
                while (size2 >= 0) {
                    C0641nf c0641nf = (C0641nf) this.f982d.get(size2);
                    if (i >= 0 && i == c0641nf.f8431s) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        C0641nf c0641nf2 = (C0641nf) this.f982d.get(size - 1);
                        if (i < 0 || i != c0641nf2.f8431s) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.f982d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.f982d.size() - 1; size3 >= size; size3--) {
            arrayList.add((C0641nf) this.f982d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public final void m684Q(hs0 hs0Var) {
        if (m668F(2)) {
            Objects.toString(hs0Var);
        }
        boolean zM3863x = hs0Var.m3863x();
        if (hs0Var.f5161G && zM3863x) {
            return;
        }
        if2 if2Var = this.f981c;
        synchronized (((ArrayList) if2Var.f5506b)) {
            ((ArrayList) if2Var.f5506b).remove(hs0Var);
        }
        hs0Var.f5195r = false;
        if (m669G(hs0Var)) {
            this.f969D = true;
        }
        hs0Var.f5196s = true;
        m692Y(hs0Var);
    }

    /* JADX INFO: renamed from: R */
    public final void m685R(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            C0933v1.m7860g("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((C0641nf) arrayList.get(i)).f8428p) {
                if (i2 != i) {
                    m721z(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((C0641nf) arrayList.get(i2)).f8428p) {
                        i2++;
                    }
                }
                m721z(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            m721z(arrayList, arrayList2, i2, size);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m686S(Bundle bundle) {
        te0 te0Var;
        int i;
        int i2;
        ht0 ht0Var;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle4 = bundle.getBundle(str)) != null) {
                bundle4.setClassLoader(this.f998t.f6390n.getClassLoader());
                this.f989k.put(str.substring(7), bundle4);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle3 = bundle.getBundle(str2)) != null) {
                bundle3.setClassLoader(this.f998t.f6390n.getClassLoader());
                map.put(str2.substring(9), bundle3);
            }
        }
        if2 if2Var = this.f981c;
        HashMap map2 = (HashMap) if2Var.f5508d;
        HashMap map3 = (HashMap) if2Var.f5507c;
        map2.clear();
        map2.putAll(map);
        bt0 bt0Var = (bt0) bundle.getParcelable("state");
        if (bt0Var == null) {
            return;
        }
        map3.clear();
        ArrayList arrayList = bt0Var.f1433a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            te0Var = this.f990l;
            i = 2;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle bundleM4073m0 = if2Var.m4073m0((String) obj, null);
            if (bundleM4073m0 != null) {
                hs0 hs0Var = (hs0) this.f977L.f3167b.get(((gt0) bundleM4073m0.getParcelable("state")).f4676b);
                if (hs0Var != null) {
                    if (m668F(2)) {
                        hs0Var.toString();
                    }
                    ht0Var = new ht0(te0Var, if2Var, hs0Var, bundleM4073m0);
                    bundle2 = bundleM4073m0;
                } else {
                    ht0Var = new ht0(this.f990l, this.f981c, this.f998t.f6390n.getClassLoader(), m675D(), bundleM4073m0);
                    bundle2 = bundleM4073m0;
                }
                hs0 hs0Var2 = ht0Var.f5218c;
                hs0Var2.f5183b = bundle2;
                hs0Var2.f5202y = this;
                if (m668F(2)) {
                    hs0Var2.toString();
                }
                ht0Var.m3877m(this.f998t.f6390n.getClassLoader());
                if2Var.m4047W(ht0Var);
                ht0Var.f5220e = this.f997s;
            }
        }
        dt0 dt0Var = this.f977L;
        dt0Var.getClass();
        ArrayList arrayList2 = new ArrayList(dt0Var.f3167b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            hs0 hs0Var3 = (hs0) obj2;
            if (map3.get(hs0Var3.f5189f) == null) {
                if (m668F(2)) {
                    hs0Var3.toString();
                    Objects.toString(bt0Var.f1433a);
                }
                this.f977L.m2390e(hs0Var3);
                hs0Var3.f5202y = this;
                ht0 ht0Var2 = new ht0(te0Var, if2Var, hs0Var3);
                ht0Var2.f5220e = 1;
                ht0Var2.m3875k();
                hs0Var3.f5196s = true;
                ht0Var2.m3875k();
            }
        }
        ArrayList arrayList3 = bt0Var.f1434b;
        ((ArrayList) if2Var.f5506b).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                hs0 hs0VarM4085y = if2Var.m4085y(str3);
                if (hs0VarM4085y == null) {
                    C0933v1.m7860g(hl0.m3742g("No instantiated fragment for (", str3, ")"));
                    return;
                } else {
                    if (m668F(2)) {
                        hs0VarM4085y.toString();
                    }
                    if2Var.m4059f(hs0VarM4085y);
                }
            }
        }
        if (bt0Var.f1435c != null) {
            this.f982d = new ArrayList(bt0Var.f1435c.length);
            int i6 = 0;
            while (true) {
                C0678of[] c0678ofArr = bt0Var.f1435c;
                if (i6 >= c0678ofArr.length) {
                    break;
                }
                C0678of c0678of = c0678ofArr[i6];
                ArrayList arrayList4 = c0678of.f8969b;
                C0641nf c0641nf = new C0641nf(this);
                int[] iArr = c0678of.f8968a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    lt0 lt0Var = new lt0();
                    int i9 = i7 + 1;
                    lt0Var.f7438a = iArr[i7];
                    if (m668F(i)) {
                        Objects.toString(c0641nf);
                        int i10 = iArr[i9];
                    }
                    int i11 = i;
                    lt0Var.f7445h = wb1.values()[c0678of.f8970c[i8]];
                    lt0Var.f7446i = wb1.values()[c0678of.f8971d[i8]];
                    int i12 = i7 + 2;
                    lt0Var.f7440c = iArr[i9] != 0;
                    int i13 = iArr[i12];
                    lt0Var.f7441d = i13;
                    int i14 = iArr[i7 + 3];
                    lt0Var.f7442e = i14;
                    int i15 = i7 + 5;
                    int i16 = iArr[i7 + 4];
                    lt0Var.f7443f = i16;
                    i7 += 6;
                    int i17 = iArr[i15];
                    lt0Var.f7444g = i17;
                    c0641nf.f8414b = i13;
                    c0641nf.f8415c = i14;
                    c0641nf.f8416d = i16;
                    c0641nf.f8417e = i17;
                    c0641nf.m5614b(lt0Var);
                    i8++;
                    i = i11;
                }
                int i18 = i;
                c0641nf.f8418f = c0678of.f8972e;
                c0641nf.f8421i = c0678of.f8973f;
                c0641nf.f8419g = true;
                c0641nf.f8422j = c0678of.f8975n;
                c0641nf.f8423k = c0678of.f8976o;
                c0641nf.f8424l = c0678of.f8977p;
                c0641nf.f8425m = c0678of.f8978q;
                c0641nf.f8426n = c0678of.f8979r;
                c0641nf.f8427o = c0678of.f8980s;
                c0641nf.f8428p = c0678of.f8981t;
                c0641nf.f8431s = c0678of.f8974m;
                for (int i19 = 0; i19 < arrayList4.size(); i19++) {
                    String str4 = (String) arrayList4.get(i19);
                    if (str4 != null) {
                        ((lt0) c0641nf.f8413a.get(i19)).f7439b = if2Var.m4085y(str4);
                    }
                }
                c0641nf.m5615c(1);
                if (m668F(i18)) {
                    c0641nf.toString();
                    PrintWriter printWriter = new PrintWriter(new tf1());
                    c0641nf.m5618f("  ", printWriter, false);
                    printWriter.close();
                }
                this.f982d.add(c0641nf);
                i6++;
                i = i18;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.f982d = null;
        }
        this.f987i.set(bt0Var.f1436d);
        String str5 = bt0Var.f1437e;
        if (str5 != null) {
            hs0 hs0VarM4085y2 = if2Var.m4085y(str5);
            this.f1001w = hs0VarM4085y2;
            m712q(hs0VarM4085y2);
        }
        ArrayList arrayList5 = bt0Var.f1438f;
        if (arrayList5 != null) {
            while (i2 < arrayList5.size()) {
                this.f988j.put((String) arrayList5.get(i2), (C0723pf) bt0Var.f1439m.get(i2));
                i2++;
            }
        }
        this.f968C = new ArrayDeque(bt0Var.f1440n);
    }

    /* JADX INFO: renamed from: T */
    public final Bundle m687T() {
        int i;
        ArrayList arrayList;
        C0678of[] c0678ofArr;
        int size;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Iterator it = m700e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            z50 z50Var = (z50) it.next();
            if (z50Var.f15256e) {
                m668F(2);
                z50Var.f15256e = false;
                z50Var.m9072c();
            }
        }
        Iterator it2 = m700e().iterator();
        while (it2.hasNext()) {
            ((z50) it2.next()).m9074e();
        }
        m720y(true);
        this.f970E = true;
        this.f977L.f3172g = true;
        if2 if2Var = this.f981c;
        if2Var.getClass();
        HashMap map = (HashMap) if2Var.f5507c;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (ht0 ht0Var : map.values()) {
            if (ht0Var != null) {
                hs0 hs0Var = ht0Var.f5218c;
                String str = hs0Var.f5189f;
                Bundle bundle3 = new Bundle();
                hs0 hs0Var2 = ht0Var.f5218c;
                if (hs0Var2.f5181a == -1 && (bundle = hs0Var2.f5183b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new gt0(hs0Var2));
                if (hs0Var2.f5181a > -1) {
                    Bundle bundle4 = new Bundle();
                    hs0Var2.mo989K(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    ht0Var.f5216a.m7525u(false);
                    Bundle bundle5 = new Bundle();
                    hs0Var2.f5180Z.m2823G(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle bundleM687T = hs0Var2.f5155A.m687T();
                    if (!bundleM687T.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", bundleM687T);
                    }
                    if (hs0Var2.f5168N != null) {
                        ht0Var.m3879o();
                    }
                    SparseArray<? extends Parcelable> sparseArray = hs0Var2.f5185c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = hs0Var2.f5187d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = hs0Var2.f5190m;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                if2Var.m4073m0(str, bundle3);
                arrayList2.add(hs0Var.f5189f);
                if (m668F(2)) {
                    hs0Var.toString();
                    Objects.toString(hs0Var.f5183b);
                }
            }
        }
        HashMap map2 = (HashMap) this.f981c.f5508d;
        if (map2.isEmpty()) {
            m668F(2);
            return bundle2;
        }
        if2 if2Var2 = this.f981c;
        synchronized (((ArrayList) if2Var2.f5506b)) {
            try {
                if (((ArrayList) if2Var2.f5506b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) if2Var2.f5506b).size());
                    ArrayList arrayList3 = (ArrayList) if2Var2.f5506b;
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        hs0 hs0Var3 = (hs0) obj;
                        arrayList.add(hs0Var3.f5189f);
                        if (m668F(2)) {
                            hs0Var3.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList4 = this.f982d;
        if (arrayList4 == null || (size = arrayList4.size()) <= 0) {
            c0678ofArr = null;
        } else {
            c0678ofArr = new C0678of[size];
            for (i = 0; i < size; i++) {
                c0678ofArr[i] = new C0678of((C0641nf) this.f982d.get(i));
                if (m668F(2)) {
                    Objects.toString(this.f982d.get(i));
                }
            }
        }
        bt0 bt0Var = new bt0();
        bt0Var.f1437e = null;
        ArrayList arrayList5 = new ArrayList();
        bt0Var.f1438f = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        bt0Var.f1439m = arrayList6;
        bt0Var.f1433a = arrayList2;
        bt0Var.f1434b = arrayList;
        bt0Var.f1435c = c0678ofArr;
        bt0Var.f1436d = this.f987i.get();
        hs0 hs0Var4 = this.f1001w;
        if (hs0Var4 != null) {
            bt0Var.f1437e = hs0Var4.f5189f;
        }
        arrayList5.addAll(this.f988j.keySet());
        arrayList6.addAll(this.f988j.values());
        bt0Var.f1440n = new ArrayList(this.f968C);
        bundle2.putParcelable("state", bt0Var);
        for (String str2 : this.f989k.keySet()) {
            bundle2.putBundle(li2.m5067h("result_", str2), (Bundle) this.f989k.get(str2));
        }
        for (String str3 : map2.keySet()) {
            bundle2.putBundle(li2.m5067h("fragment_", str3), (Bundle) map2.get(str3));
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: U */
    public final void m688U() {
        synchronized (this.f979a) {
            try {
                if (this.f979a.size() == 1) {
                    this.f998t.f6391o.removeCallbacks(this.f978M);
                    this.f998t.f6391o.post(this.f978M);
                    m697b0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m689V(hs0 hs0Var, boolean z) {
        ViewGroup viewGroupM674C = m674C(hs0Var);
        if (viewGroupM674C == null || !(viewGroupM674C instanceof ms0)) {
            return;
        }
        ((ms0) viewGroupM674C).setDrawDisappearingViewsLast(!z);
    }

    /* JADX INFO: renamed from: W */
    public final void m690W(hs0 hs0Var, wb1 wb1Var) {
        if (hs0Var == this.f981c.m4085y(hs0Var.f5189f) && (hs0Var.f5203z == null || hs0Var.f5202y == this)) {
            hs0Var.f5176V = wb1Var;
        } else {
            qm0.m6796f("Fragment ", hs0Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m691X(hs0 hs0Var) {
        if (hs0Var != null) {
            if (hs0Var != this.f981c.m4085y(hs0Var.f5189f) || (hs0Var.f5203z != null && hs0Var.f5202y != this)) {
                qm0.m6796f("Fragment ", hs0Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        hs0 hs0Var2 = this.f1001w;
        this.f1001w = hs0Var;
        m712q(hs0Var2);
        m712q(this.f1001w);
    }

    /* JADX INFO: renamed from: Y */
    public final void m692Y(hs0 hs0Var) {
        ViewGroup viewGroupM674C = m674C(hs0Var);
        if (viewGroupM674C != null) {
            fs0 fs0Var = hs0Var.f5171Q;
            if ((fs0Var == null ? 0 : fs0Var.f4194e) + (fs0Var == null ? 0 : fs0Var.f4193d) + (fs0Var == null ? 0 : fs0Var.f4192c) + (fs0Var == null ? 0 : fs0Var.f4191b) > 0) {
                if (viewGroupM674C.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupM674C.setTag(R.id.visible_removing_fragment_view_tag, hs0Var);
                }
                hs0 hs0Var2 = (hs0) viewGroupM674C.getTag(R.id.visible_removing_fragment_view_tag);
                fs0 fs0Var2 = hs0Var.f5171Q;
                boolean z = fs0Var2 != null ? fs0Var2.f4190a : false;
                if (hs0Var2.f5171Q == null) {
                    return;
                }
                hs0Var2.m3851l().f4190a = z;
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m693Z() {
        ArrayList arrayListM4030C = this.f981c.m4030C();
        int size = arrayListM4030C.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM4030C.get(i);
            i++;
            ht0 ht0Var = (ht0) obj;
            hs0 hs0Var = ht0Var.f5218c;
            if (hs0Var.f5169O) {
                if (this.f980b) {
                    this.f973H = true;
                } else {
                    hs0Var.f5169O = false;
                    ht0Var.m3875k();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final ht0 m694a(hs0 hs0Var) {
        String str = hs0Var.f5175U;
        if (str != null) {
            jt0.m4585c(hs0Var, str);
        }
        if (m668F(2)) {
            hs0Var.toString();
        }
        ht0 ht0VarM701f = m701f(hs0Var);
        hs0Var.f5202y = this;
        if2 if2Var = this.f981c;
        if2Var.m4047W(ht0VarM701f);
        if (!hs0Var.f5161G) {
            if2Var.m4059f(hs0Var);
            hs0Var.f5196s = false;
            if (hs0Var.f5168N == null) {
                hs0Var.f5172R = false;
            }
            if (m669G(hs0Var)) {
                this.f969D = true;
            }
        }
        return ht0VarM701f;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m695a0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new tf1());
        js0 js0Var = this.f998t;
        if (js0Var == null) {
            try {
                m717v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            js0Var.f6393q.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m696b(js0 js0Var, ay0 ay0Var, hs0 hs0Var) {
        if (this.f998t != null) {
            C0933v1.m7860g("Already attached");
            return;
        }
        this.f998t = js0Var;
        this.f999u = ay0Var;
        this.f1000v = hs0Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f991m;
        if (hs0Var != null) {
            copyOnWriteArrayList.add(new ws0(hs0Var));
        } else if (js0Var != null) {
            copyOnWriteArrayList.add(js0Var);
        }
        if (this.f1000v != null) {
            m697b0();
        }
        int i = 0;
        if (js0Var != null) {
            mu1 mu1VarM5466l = js0Var.f6393q.m5466l();
            this.f985g = mu1VarM5466l;
            hc1 hc1Var = hs0Var != null ? hs0Var : js0Var;
            mu1VarM5466l.getClass();
            y90 y90Var = this.f986h;
            y90Var.getClass();
            final jc1 jc1VarMo3682i = hc1Var.mo3682i();
            if (jc1VarMo3682i.f6123c != wb1.f13808a) {
                hu1 hu1Var = new hu1(y90Var, new iu1(y90Var, hc1Var));
                ((ArrayList) y90Var.f14796c).add(hu1Var);
                hu1Var.m3884b(false);
                if2 if2Var = mu1VarM5466l.m5468a().f6955c;
                if2Var.getClass();
                if (((LinkedHashSet) if2Var.f5508d).add(hu1Var)) {
                    uq1 uq1Var = (uq1) if2Var.f5507c;
                    uq1Var.getClass();
                    if (hu1Var.f5229c != null) {
                        throw new IllegalArgumentException(("Handler '" + hu1Var + "' is already registered with a dispatcher").toString());
                    }
                    uq1Var.f12938e.addFirst(hu1Var);
                    hu1Var.f5229c = if2Var;
                    uq1Var.m7791b();
                }
                final l50 l50Var = new l50(hu1Var, mu1VarM5466l, jc1VarMo3682i);
                jc1VarMo3682i.m4445a(l50Var);
                ((CopyOnWriteArrayList) y90Var.f14797d).add(new AutoCloseable() { // from class: ju1
                    @Override // java.lang.AutoCloseable
                    public final void close() {
                        jc1VarMo3682i.m4450f(l50Var);
                    }
                });
            }
        }
        if (hs0Var != null) {
            dt0 dt0Var = hs0Var.f5202y.f977L;
            HashMap map = dt0Var.f3168c;
            dt0 dt0Var2 = (dt0) map.get(hs0Var.f5189f);
            if (dt0Var2 == null) {
                dt0Var2 = new dt0(dt0Var.f3170e);
                map.put(hs0Var.f5189f, dt0Var2);
            }
            this.f977L = dt0Var2;
        } else if (js0Var != null) {
            this.f977L = (dt0) new my0(js0Var.f6393q.mo3848g(), dt0.f3166h).m5502u(dt0.class);
        } else {
            this.f977L = new dt0(false);
        }
        this.f977L.f3172g = m678K();
        this.f981c.f5509e = this.f977L;
        js0 js0Var2 = this.f998t;
        if (js0Var2 != null && hs0Var == null) {
            ev1 ev1VarMo3846b = js0Var2.mo3846b();
            ev1VarMo3846b.m2825I("android:support:fragments", new ts0(this, i));
            Bundle bundleM2839l = ev1VarMo3846b.m2839l("android:support:fragments");
            if (bundleM2839l != null) {
                m686S(bundleM2839l);
            }
        }
        js0 js0Var3 = this.f998t;
        if (js0Var3 != null) {
            C0545ku c0545ku = js0Var3.f6393q.f8043o;
            String strConcat = "FragmentManager:".concat(hs0Var != null ? li2.m5071l(new StringBuilder(), hs0Var.f5189f, ":") : "");
            this.f1004z = c0545ku.m4868c(strConcat.concat("StartActivityForResult"), new C0093c4(3), new ja2(this, 17));
            this.f966A = c0545ku.m4868c(strConcat.concat("StartIntentSenderForResult"), new C0093c4(4), new C0777qv(this, 20));
            this.f967B = c0545ku.m4868c(strConcat.concat("RequestPermissions"), new C0093c4(1), new w73(this));
        }
        js0 js0Var4 = this.f998t;
        if (js0Var4 != null) {
            ks0 ks0Var = js0Var4.f6393q;
            ss0 ss0Var = this.f992n;
            ss0Var.getClass();
            ks0Var.f8044p.add(ss0Var);
        }
        js0 js0Var5 = this.f998t;
        if (js0Var5 != null) {
            ks0 ks0Var2 = js0Var5.f6393q;
            ss0 ss0Var2 = this.f993o;
            ss0Var2.getClass();
            ks0Var2.f8045q.add(ss0Var2);
        }
        js0 js0Var6 = this.f998t;
        if (js0Var6 != null) {
            ks0 ks0Var3 = js0Var6.f6393q;
            ss0 ss0Var3 = this.f994p;
            ss0Var3.getClass();
            ks0Var3.f8047s.add(ss0Var3);
        }
        js0 js0Var7 = this.f998t;
        if (js0Var7 != null) {
            ks0 ks0Var4 = js0Var7.f6393q;
            ss0 ss0Var4 = this.f995q;
            ss0Var4.getClass();
            ks0Var4.f8048t.add(ss0Var4);
        }
        js0 js0Var8 = this.f998t;
        if (js0Var8 == null || hs0Var != null) {
            return;
        }
        ks0 ks0Var5 = js0Var8.f6393q;
        us0 us0Var = this.f996r;
        us0Var.getClass();
        s31 s31Var = ks0Var5.f8037c;
        ((CopyOnWriteArrayList) s31Var.f11802c).add(us0Var);
        ((Runnable) s31Var.f11801b).run();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m697b0() {
        synchronized (this.f979a) {
            try {
                if (!this.f979a.isEmpty()) {
                    this.f986h.m8768m(true);
                    return;
                }
                y90 y90Var = this.f986h;
                ArrayList arrayList = this.f982d;
                y90Var.m8768m((arrayList != null ? arrayList.size() : 0) > 0 && m671J(this.f1000v));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m698c(hs0 hs0Var) {
        if (m668F(2)) {
            Objects.toString(hs0Var);
        }
        if (hs0Var.f5161G) {
            hs0Var.f5161G = false;
            if (hs0Var.f5195r) {
                return;
            }
            this.f981c.m4059f(hs0Var);
            if (m668F(2)) {
                hs0Var.toString();
            }
            if (m669G(hs0Var)) {
                this.f969D = true;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m699d() {
        this.f980b = false;
        this.f975J.clear();
        this.f974I.clear();
    }

    /* JADX INFO: renamed from: e */
    public final HashSet m700e() {
        z50 z50Var;
        HashSet hashSet = new HashSet();
        ArrayList arrayListM4030C = this.f981c.m4030C();
        int size = arrayListM4030C.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM4030C.get(i);
            i++;
            ViewGroup viewGroup = ((ht0) obj).f5218c.f5167M;
            if (viewGroup != null) {
                m676E().getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof z50) {
                    z50Var = (z50) tag;
                } else {
                    z50Var = new z50(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, z50Var);
                }
                hashSet.add(z50Var);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: f */
    public final ht0 m701f(hs0 hs0Var) {
        String str = hs0Var.f5189f;
        if2 if2Var = this.f981c;
        ht0 ht0Var = (ht0) ((HashMap) if2Var.f5507c).get(str);
        if (ht0Var != null) {
            return ht0Var;
        }
        ht0 ht0Var2 = new ht0(this.f990l, if2Var, hs0Var);
        ht0Var2.m3877m(this.f998t.f6390n.getClassLoader());
        ht0Var2.f5220e = this.f997s;
        return ht0Var2;
    }

    /* JADX INFO: renamed from: g */
    public final void m702g(hs0 hs0Var) {
        if (m668F(2)) {
            Objects.toString(hs0Var);
        }
        if (hs0Var.f5161G) {
            return;
        }
        hs0Var.f5161G = true;
        if (hs0Var.f5195r) {
            if (m668F(2)) {
                hs0Var.toString();
            }
            if2 if2Var = this.f981c;
            synchronized (((ArrayList) if2Var.f5506b)) {
                ((ArrayList) if2Var.f5506b).remove(hs0Var);
            }
            hs0Var.f5195r = false;
            if (m669G(hs0Var)) {
                this.f969D = true;
            }
            m692Y(hs0Var);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m703h(boolean z) {
        if (z && this.f998t != null) {
            m695a0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (hs0 hs0Var : this.f981c.m4039L()) {
            if (hs0Var != null) {
                hs0Var.f5166L = true;
                if (z) {
                    hs0Var.f5155A.m703h(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m704i() {
        if (this.f997s >= 1) {
            for (hs0 hs0Var : this.f981c.m4039L()) {
                if (hs0Var != null) {
                    if (!hs0Var.f5160F ? hs0Var.f5155A.m704i() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m705j() {
        if (this.f997s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (hs0 hs0Var : this.f981c.m4039L()) {
            if (hs0Var != null && m670I(hs0Var)) {
                if (hs0Var.f5160F ? false : (hs0Var.f5164J && hs0Var.f5165K) | hs0Var.f5155A.m705j()) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(hs0Var);
                    z = true;
                }
            }
        }
        if (this.f983e != null) {
            for (int i = 0; i < this.f983e.size(); i++) {
                hs0 hs0Var2 = (hs0) this.f983e.get(i);
                if (arrayList == null || !arrayList.contains(hs0Var2)) {
                    hs0Var2.getClass();
                }
            }
        }
        this.f983e = arrayList;
        return z;
    }

    /* JADX INFO: renamed from: k */
    public final void m706k() throws Exception {
        boolean z;
        boolean zIsTerminated;
        this.f972G = true;
        m720y(true);
        Iterator it = m700e().iterator();
        while (it.hasNext()) {
            ((z50) it.next()).m9074e();
        }
        js0 js0Var = this.f998t;
        if2 if2Var = this.f981c;
        if (js0Var != null) {
            z = ((dt0) if2Var.f5509e).f3171f;
        } else {
            ks0 ks0Var = js0Var.f6390n;
            z = ks0Var != null ? !ks0Var.isChangingConfigurations() : true;
        }
        int i = 0;
        if (z) {
            Iterator it2 = this.f988j.values().iterator();
            while (it2.hasNext()) {
                ArrayList arrayList = ((C0723pf) it2.next()).f10300a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    dt0 dt0Var = (dt0) if2Var.f5509e;
                    dt0Var.getClass();
                    m668F(3);
                    dt0Var.m2389d((String) obj);
                }
            }
        }
        m715t(-1);
        js0 js0Var2 = this.f998t;
        if (js0Var2 != null) {
            ks0 ks0Var2 = js0Var2.f6393q;
            ss0 ss0Var = this.f993o;
            ss0Var.getClass();
            ks0Var2.f8045q.remove(ss0Var);
        }
        js0 js0Var3 = this.f998t;
        if (js0Var3 != null) {
            ks0 ks0Var3 = js0Var3.f6393q;
            ss0 ss0Var2 = this.f992n;
            ss0Var2.getClass();
            ks0Var3.f8044p.remove(ss0Var2);
        }
        js0 js0Var4 = this.f998t;
        if (js0Var4 != null) {
            ks0 ks0Var4 = js0Var4.f6393q;
            ss0 ss0Var3 = this.f994p;
            ss0Var3.getClass();
            ks0Var4.f8047s.remove(ss0Var3);
        }
        js0 js0Var5 = this.f998t;
        if (js0Var5 != null) {
            ks0 ks0Var5 = js0Var5.f6393q;
            ss0 ss0Var4 = this.f995q;
            ss0Var4.getClass();
            ks0Var5.f8048t.remove(ss0Var4);
        }
        js0 js0Var6 = this.f998t;
        if (js0Var6 != null && this.f1000v == null) {
            ks0 ks0Var6 = js0Var6.f6393q;
            us0 us0Var = this.f996r;
            us0Var.getClass();
            s31 s31Var = ks0Var6.f8037c;
            ((CopyOnWriteArrayList) s31Var.f11802c).remove(us0Var);
            if (((HashMap) s31Var.f11803d).remove(us0Var) == null) {
                ((Runnable) s31Var.f11801b).run();
            } else {
                qm0.m6792b();
            }
        }
        this.f998t = null;
        this.f999u = null;
        this.f1000v = null;
        if (this.f985g != null) {
            y90 y90Var = this.f986h;
            ArrayList arrayList2 = (ArrayList) y90Var.f14796c;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) y90Var.f14797d;
            Iterator it3 = copyOnWriteArrayList.iterator();
            it3.getClass();
            while (it3.hasNext()) {
                AutoCloseable autoCloseable = (AutoCloseable) it3.next();
                if (autoCloseable instanceof AutoCloseable) {
                    autoCloseable.close();
                } else if (autoCloseable instanceof ExecutorService) {
                    ExecutorService executorService = (ExecutorService) autoCloseable;
                    if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                        executorService.shutdown();
                        boolean z2 = false;
                        while (!zIsTerminated) {
                            try {
                                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                            } catch (InterruptedException unused) {
                                if (!z2) {
                                    executorService.shutdownNow();
                                    z2 = true;
                                }
                            }
                        }
                        if (z2) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } else if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                } else if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                } else {
                    if (!(autoCloseable instanceof MediaDrm)) {
                        pt1.m6578l();
                        return;
                    }
                    ((MediaDrm) autoCloseable).release();
                }
            }
            copyOnWriteArrayList.clear();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((hu1) obj2).m3883a();
            }
            arrayList2.clear();
            this.f985g = null;
        }
        C0410h4 c0410h4 = this.f1004z;
        if (c0410h4 != null) {
            c0410h4.m3607b();
            this.f966A.m3607b();
            this.f967B.m3607b();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m707l(boolean z) {
        if (z && this.f998t != null) {
            m695a0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (hs0 hs0Var : this.f981c.m4039L()) {
            if (hs0Var != null) {
                hs0Var.f5166L = true;
                if (z) {
                    hs0Var.f5155A.m707l(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m708m(boolean z) {
        if (z && this.f998t != null) {
            m695a0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (hs0 hs0Var : this.f981c.m4039L()) {
            if (hs0Var != null && z) {
                hs0Var.f5155A.m708m(true);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m709n() {
        ArrayList arrayListM4031D = this.f981c.m4031D();
        int size = arrayListM4031D.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM4031D.get(i);
            i++;
            hs0 hs0Var = (hs0) obj;
            if (hs0Var != null) {
                hs0Var.m3862w();
                hs0Var.f5155A.m709n();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m710o() {
        if (this.f997s >= 1) {
            for (hs0 hs0Var : this.f981c.m4039L()) {
                if (hs0Var != null) {
                    if (!hs0Var.f5160F ? hs0Var.f5155A.m710o() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m711p() {
        if (this.f997s < 1) {
            return;
        }
        for (hs0 hs0Var : this.f981c.m4039L()) {
            if (hs0Var != null && !hs0Var.f5160F) {
                hs0Var.f5155A.m711p();
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m712q(hs0 hs0Var) {
        if (hs0Var != null) {
            if (hs0Var != this.f981c.m4085y(hs0Var.f5189f)) {
                return;
            }
            hs0Var.f5202y.getClass();
            boolean zM671J = m671J(hs0Var);
            Boolean bool = hs0Var.f5194q;
            if (bool == null || bool.booleanValue() != zM671J) {
                hs0Var.f5194q = Boolean.valueOf(zM671J);
                at0 at0Var = hs0Var.f5155A;
                at0Var.m697b0();
                at0Var.m712q(at0Var.f1001w);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m713r(boolean z) {
        if (z && this.f998t != null) {
            m695a0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (hs0 hs0Var : this.f981c.m4039L()) {
            if (hs0Var != null && z) {
                hs0Var.f5155A.m713r(true);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m714s() {
        if (this.f997s < 1) {
            return false;
        }
        boolean z = false;
        for (hs0 hs0Var : this.f981c.m4039L()) {
            if (hs0Var != null && m670I(hs0Var)) {
                if (hs0Var.f5160F ? false : hs0Var.f5155A.m714s() | (hs0Var.f5164J && hs0Var.f5165K)) {
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: t */
    public final void m715t(int i) {
        try {
            this.f980b = true;
            for (ht0 ht0Var : ((HashMap) this.f981c.f5507c).values()) {
                if (ht0Var != null) {
                    ht0Var.f5220e = i;
                }
            }
            m679L(i, false);
            Iterator it = m700e().iterator();
            while (it.hasNext()) {
                ((z50) it.next()).m9074e();
            }
            this.f980b = false;
            m720y(true);
        } catch (Throwable th) {
            this.f980b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        hs0 hs0Var = this.f1000v;
        if (hs0Var != null) {
            sb.append(hs0Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f1000v)));
            sb.append("}");
        } else {
            js0 js0Var = this.f998t;
            if (js0Var != null) {
                sb.append(js0Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f998t)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m716u() {
        if (this.f973H) {
            this.f973H = false;
            m693Z();
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m717v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        if2 if2Var = this.f981c;
        ArrayList arrayList = (ArrayList) if2Var.f5506b;
        String str3 = str + "    ";
        HashMap map = (HashMap) if2Var.f5507c;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (ht0 ht0Var : map.values()) {
                printWriter.print(str);
                if (ht0Var != null) {
                    hs0 hs0Var = ht0Var.f5218c;
                    printWriter.println(hs0Var);
                    hs0Var.mo3850k(str3, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                hs0 hs0Var2 = (hs0) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(hs0Var2.toString());
            }
        }
        ArrayList arrayList2 = this.f983e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                hs0 hs0Var3 = (hs0) this.f983e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(hs0Var3.toString());
            }
        }
        ArrayList arrayList3 = this.f982d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                C0641nf c0641nf = (C0641nf) this.f982d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(c0641nf.toString());
                c0641nf.m5618f(str2, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f987i.get());
        synchronized (this.f979a) {
            try {
                int size4 = this.f979a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (ys0) this.f979a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f998t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f999u);
        if (this.f1000v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1000v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f997s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f970E);
        printWriter.print(" mStopped=");
        printWriter.print(this.f971F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f972G);
        if (this.f969D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f969D);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m718w(ys0 ys0Var, boolean z) {
        if (!z) {
            if (this.f998t == null) {
                if (this.f972G) {
                    C0933v1.m7860g("FragmentManager has been destroyed");
                    return;
                } else {
                    C0933v1.m7860g("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (m678K()) {
                C0933v1.m7860g("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.f979a) {
            try {
                if (this.f998t == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f979a.add(ys0Var);
                    m688U();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m719x(boolean z) {
        if (this.f980b) {
            C0933v1.m7860g("FragmentManager is already executing transactions");
            return;
        }
        if (this.f998t == null) {
            if (this.f972G) {
                C0933v1.m7860g("FragmentManager has been destroyed");
                return;
            } else {
                C0933v1.m7860g("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.f998t.f6391o.getLooper()) {
            C0933v1.m7860g("Must be called from main thread of fragment host");
            return;
        }
        if (!z && m678K()) {
            C0933v1.m7860g("Can not perform this action after onSaveInstanceState");
        } else if (this.f974I == null) {
            this.f974I = new ArrayList();
            this.f975J = new ArrayList();
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m720y(boolean z) {
        boolean zMo5613a;
        ArrayList arrayList;
        m719x(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.f974I;
            ArrayList arrayList3 = this.f975J;
            synchronized (this.f979a) {
                if (this.f979a.isEmpty()) {
                    zMo5613a = false;
                } else {
                    try {
                        int size = this.f979a.size();
                        int i = 0;
                        zMo5613a = false;
                        while (true) {
                            arrayList = this.f979a;
                            if (i >= size) {
                                break;
                            }
                            zMo5613a |= ((ys0) arrayList.get(i)).mo5613a(arrayList2, arrayList3);
                            i++;
                            throw th;
                        }
                        arrayList.clear();
                        this.f998t.f6391o.removeCallbacks(this.f978M);
                    } catch (Throwable th) {
                        this.f979a.clear();
                        this.f998t.f6391o.removeCallbacks(this.f978M);
                        throw th;
                    }
                }
            }
            if (!zMo5613a) {
                m697b0();
                m716u();
                ((HashMap) this.f981c.f5507c).values().removeAll(Collections.singleton(null));
                return z2;
            }
            z2 = true;
            this.f980b = true;
            try {
                m685R(this.f974I, this.f975J);
                m699d();
            } catch (Throwable th2) {
                m699d();
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0238 A[PHI: r14
      0x0238: PHI (r14v20 int) = (r14v19 int), (r14v22 int) binds: [B:103:0x0225, B:107:0x022f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:220:0x04db  */
    /* JADX WARN: Code duplicated, block: B:64:0x0182  */
    /* JADX WARN: Code duplicated, block: B:65:0x0188  */
    /* JADX INFO: renamed from: z */
    public final void m721z(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        Object objPrevious;
        ViewGroup viewGroup;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        int i6;
        if2 if2Var = this.f981c;
        boolean z4 = ((C0641nf) arrayList.get(i)).f8428p;
        ArrayList arrayList3 = this.f976K;
        if (arrayList3 == null) {
            this.f976K = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.f976K.addAll(if2Var.m4039L());
        hs0 hs0Var = this.f1001w;
        int i7 = i;
        boolean z5 = false;
        while (true) {
            int i8 = 1;
            if (i7 >= i2) {
                boolean z6 = z4;
                this.f976K.clear();
                if (!z6 && this.f997s >= 1) {
                    for (int i9 = i; i9 < i2; i9++) {
                        ArrayList arrayList4 = ((C0641nf) arrayList.get(i9)).f8413a;
                        int size = arrayList4.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj = arrayList4.get(i10);
                            i10++;
                            hs0 hs0Var2 = ((lt0) obj).f7439b;
                            if (hs0Var2 != null && hs0Var2.f5202y != null) {
                                if2Var.m4047W(m701f(hs0Var2));
                            }
                        }
                    }
                }
                for (int i11 = i; i11 < i2; i11++) {
                    C0641nf c0641nf = (C0641nf) arrayList.get(i11);
                    if (((Boolean) arrayList2.get(i11)).booleanValue()) {
                        c0641nf.m5615c(-1);
                        at0 at0Var = c0641nf.f8429q;
                        ArrayList arrayList5 = c0641nf.f8413a;
                        boolean z7 = true;
                        for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                            lt0 lt0Var = (lt0) arrayList5.get(size2);
                            hs0 hs0Var3 = lt0Var.f7439b;
                            if (hs0Var3 != null) {
                                if (hs0Var3.f5171Q != null) {
                                    hs0Var3.m3851l().f4190a = z7;
                                }
                                int i12 = c0641nf.f8418f;
                                int i13 = 8194;
                                int i14 = 4097;
                                if (i12 != 4097) {
                                    if (i12 != 8194) {
                                        i13 = 4100;
                                        if (i12 != 8197) {
                                            i14 = 4099;
                                            if (i12 != 4099) {
                                                i13 = i12 != 4100 ? 0 : 8197;
                                            } else {
                                                i13 = i14;
                                            }
                                        }
                                    } else {
                                        i13 = i14;
                                    }
                                }
                                if (hs0Var3.f5171Q != null || i13 != 0) {
                                    hs0Var3.m3851l();
                                    hs0Var3.f5171Q.f4195f = i13;
                                }
                                hs0Var3.m3851l();
                                hs0Var3.f5171Q.getClass();
                            }
                            switch (lt0Var.f7438a) {
                                case 1:
                                    hs0Var3.m3843T(lt0Var.f7441d, lt0Var.f7442e, lt0Var.f7443f, lt0Var.f7444g);
                                    z7 = true;
                                    at0Var.m689V(hs0Var3, true);
                                    at0Var.m684Q(hs0Var3);
                                    break;
                                case 2:
                                default:
                                    qm0.m6793c(lt0Var.f7438a, "Unknown cmd: ");
                                    return;
                                case 3:
                                    hs0Var3.m3843T(lt0Var.f7441d, lt0Var.f7442e, lt0Var.f7443f, lt0Var.f7444g);
                                    at0Var.m694a(hs0Var3);
                                    z7 = true;
                                    break;
                                case 4:
                                    hs0Var3.m3843T(lt0Var.f7441d, lt0Var.f7442e, lt0Var.f7443f, lt0Var.f7444g);
                                    at0Var.getClass();
                                    if (m668F(2)) {
                                        Objects.toString(hs0Var3);
                                    }
                                    if (hs0Var3.f5160F) {
                                        hs0Var3.f5160F = false;
                                        hs0Var3.f5172R = !hs0Var3.f5172R;
                                    }
                                    z7 = true;
                                    break;
                                case 5:
                                    hs0Var3.m3843T(lt0Var.f7441d, lt0Var.f7442e, lt0Var.f7443f, lt0Var.f7444g);
                                    at0Var.m689V(hs0Var3, true);
                                    if (m668F(2)) {
                                        Objects.toString(hs0Var3);
                                    }
                                    if (!hs0Var3.f5160F) {
                                        hs0Var3.f5160F = true;
                                        hs0Var3.f5172R = !hs0Var3.f5172R;
                                        at0Var.m692Y(hs0Var3);
                                    }
                                    z7 = true;
                                    break;
                                case 6:
                                    hs0Var3.m3843T(lt0Var.f7441d, lt0Var.f7442e, lt0Var.f7443f, lt0Var.f7444g);
                                    at0Var.m698c(hs0Var3);
                                    z7 = true;
                                    break;
                                case 7:
                                    hs0Var3.m3843T(lt0Var.f7441d, lt0Var.f7442e, lt0Var.f7443f, lt0Var.f7444g);
                                    at0Var.m689V(hs0Var3, true);
                                    at0Var.m702g(hs0Var3);
                                    z7 = true;
                                    break;
                                case 8:
                                    at0Var.m691X(null);
                                    z7 = true;
                                    break;
                                case 9:
                                    at0Var.m691X(hs0Var3);
                                    z7 = true;
                                    break;
                                case 10:
                                    at0Var.m690W(hs0Var3, lt0Var.f7445h);
                                    z7 = true;
                                    break;
                            }
                        }
                    } else {
                        c0641nf.m5615c(1);
                        at0 at0Var2 = c0641nf.f8429q;
                        ArrayList arrayList6 = c0641nf.f8413a;
                        int size3 = arrayList6.size();
                        for (int i15 = 0; i15 < size3; i15++) {
                            lt0 lt0Var2 = (lt0) arrayList6.get(i15);
                            hs0 hs0Var4 = lt0Var2.f7439b;
                            if (hs0Var4 != null) {
                                if (hs0Var4.f5171Q != null) {
                                    hs0Var4.m3851l().f4190a = false;
                                }
                                int i16 = c0641nf.f8418f;
                                if (hs0Var4.f5171Q != null || i16 != 0) {
                                    hs0Var4.m3851l();
                                    hs0Var4.f5171Q.f4195f = i16;
                                }
                                hs0Var4.m3851l();
                                hs0Var4.f5171Q.getClass();
                            }
                            switch (lt0Var2.f7438a) {
                                case 1:
                                    hs0Var4.m3843T(lt0Var2.f7441d, lt0Var2.f7442e, lt0Var2.f7443f, lt0Var2.f7444g);
                                    at0Var2.m689V(hs0Var4, false);
                                    at0Var2.m694a(hs0Var4);
                                    break;
                                case 2:
                                default:
                                    qm0.m6793c(lt0Var2.f7438a, "Unknown cmd: ");
                                    return;
                                case 3:
                                    hs0Var4.m3843T(lt0Var2.f7441d, lt0Var2.f7442e, lt0Var2.f7443f, lt0Var2.f7444g);
                                    at0Var2.m684Q(hs0Var4);
                                    break;
                                case 4:
                                    hs0Var4.m3843T(lt0Var2.f7441d, lt0Var2.f7442e, lt0Var2.f7443f, lt0Var2.f7444g);
                                    at0Var2.getClass();
                                    if (m668F(2)) {
                                        Objects.toString(hs0Var4);
                                    }
                                    if (!hs0Var4.f5160F) {
                                        hs0Var4.f5160F = true;
                                        hs0Var4.f5172R = !hs0Var4.f5172R;
                                        at0Var2.m692Y(hs0Var4);
                                    }
                                    break;
                                case 5:
                                    hs0Var4.m3843T(lt0Var2.f7441d, lt0Var2.f7442e, lt0Var2.f7443f, lt0Var2.f7444g);
                                    at0Var2.m689V(hs0Var4, false);
                                    if (m668F(2)) {
                                        Objects.toString(hs0Var4);
                                    }
                                    if (hs0Var4.f5160F) {
                                        hs0Var4.f5160F = false;
                                        hs0Var4.f5172R = !hs0Var4.f5172R;
                                    }
                                    break;
                                case 6:
                                    hs0Var4.m3843T(lt0Var2.f7441d, lt0Var2.f7442e, lt0Var2.f7443f, lt0Var2.f7444g);
                                    at0Var2.m702g(hs0Var4);
                                    break;
                                case 7:
                                    hs0Var4.m3843T(lt0Var2.f7441d, lt0Var2.f7442e, lt0Var2.f7443f, lt0Var2.f7444g);
                                    at0Var2.m689V(hs0Var4, false);
                                    at0Var2.m698c(hs0Var4);
                                    break;
                                case 8:
                                    at0Var2.m691X(hs0Var4);
                                    break;
                                case 9:
                                    at0Var2.m691X(null);
                                    break;
                                case 10:
                                    at0Var2.m690W(hs0Var4, lt0Var2.f7446i);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                for (int i17 = i; i17 < i2; i17++) {
                    C0641nf c0641nf2 = (C0641nf) arrayList.get(i17);
                    if (zBooleanValue) {
                        for (int size4 = c0641nf2.f8413a.size() - 1; size4 >= 0; size4--) {
                            hs0 hs0Var5 = ((lt0) c0641nf2.f8413a.get(size4)).f7439b;
                            if (hs0Var5 != null) {
                                m701f(hs0Var5).m3875k();
                            }
                        }
                    } else {
                        ArrayList arrayList7 = c0641nf2.f8413a;
                        int size5 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size5) {
                            Object obj2 = arrayList7.get(i18);
                            i18++;
                            hs0 hs0Var6 = ((lt0) obj2).f7439b;
                            if (hs0Var6 != null) {
                                m701f(hs0Var6).m3875k();
                            }
                        }
                    }
                }
                m679L(this.f997s, true);
                HashSet<z50> hashSet = new HashSet();
                for (int i19 = i; i19 < i2; i19++) {
                    ArrayList arrayList8 = ((C0641nf) arrayList.get(i19)).f8413a;
                    int size6 = arrayList8.size();
                    int i20 = 0;
                    while (i20 < size6) {
                        Object obj3 = arrayList8.get(i20);
                        i20++;
                        hs0 hs0Var7 = ((lt0) obj3).f7439b;
                        if (hs0Var7 != null && (viewGroup = hs0Var7.f5167M) != null) {
                            hashSet.add(z50.m9069f(viewGroup, this));
                        }
                    }
                }
                for (z50 z50Var : hashSet) {
                    z50Var.f15255d = zBooleanValue;
                    synchronized (z50Var.f15253b) {
                        try {
                            z50Var.m9075g();
                            ArrayList arrayList9 = z50Var.f15253b;
                            ListIterator listIterator = arrayList9.listIterator(arrayList9.size());
                            while (true) {
                                if (listIterator.hasPrevious()) {
                                    objPrevious = listIterator.previous();
                                    ui2 ui2Var = (ui2) objPrevious;
                                    View view = ui2Var.f12814c.f5168N;
                                    view.getClass();
                                    char c = 4;
                                    if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                                        int visibility = view.getVisibility();
                                        if (visibility == 0) {
                                            c = 2;
                                        } else if (visibility != 4) {
                                            if (visibility != 8) {
                                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                                            }
                                            c = 3;
                                        }
                                    }
                                    if (ui2Var.f12812a != 2 || c == 2) {
                                    }
                                } else {
                                    objPrevious = null;
                                }
                            }
                            z50Var.f15256e = false;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    z50Var.m9072c();
                }
                for (int i21 = i; i21 < i2; i21++) {
                    C0641nf c0641nf3 = (C0641nf) arrayList.get(i21);
                    if (((Boolean) arrayList2.get(i21)).booleanValue() && c0641nf3.f8431s >= 0) {
                        c0641nf3.f8431s = -1;
                    }
                    c0641nf3.getClass();
                }
                return;
            }
            C0641nf c0641nf4 = (C0641nf) arrayList.get(i7);
            boolean zBooleanValue2 = ((Boolean) arrayList2.get(i7)).booleanValue();
            ArrayList arrayList10 = this.f976K;
            if (zBooleanValue2) {
                z = z4;
                i3 = i7;
                z2 = z5;
                int i22 = 1;
                ArrayList arrayList11 = c0641nf4.f8413a;
                int size7 = arrayList11.size() - 1;
                while (size7 >= 0) {
                    lt0 lt0Var3 = (lt0) arrayList11.get(size7);
                    int i23 = lt0Var3.f7438a;
                    if (i23 == i22) {
                        arrayList10.remove(lt0Var3.f7439b);
                    } else if (i23 != 3) {
                        switch (i23) {
                            case 6:
                                arrayList10.add(lt0Var3.f7439b);
                                break;
                            case 7:
                                arrayList10.remove(lt0Var3.f7439b);
                                break;
                            case 8:
                                hs0Var = null;
                                break;
                            case 9:
                                hs0Var = lt0Var3.f7439b;
                                break;
                            case 10:
                                lt0Var3.f7446i = lt0Var3.f7445h;
                                break;
                        }
                    } else {
                        arrayList10.add(lt0Var3.f7439b);
                    }
                    size7--;
                    i22 = 1;
                }
            } else {
                ArrayList arrayList12 = c0641nf4.f8413a;
                int i24 = 0;
                while (i24 < arrayList12.size()) {
                    lt0 lt0Var4 = (lt0) arrayList12.get(i24);
                    int i25 = lt0Var4.f7438a;
                    if (i25 != i8) {
                        if (i25 != 2) {
                            if (i25 == 3 || i25 == 6) {
                                z4 = z4;
                                arrayList10.remove(lt0Var4.f7439b);
                                hs0 hs0Var8 = lt0Var4.f7439b;
                                if (hs0Var8 == hs0Var) {
                                    arrayList12.add(i24, new lt0(9, hs0Var8));
                                    i24++;
                                    i5 = i7;
                                    z3 = z5;
                                    i4 = 1;
                                    hs0Var = null;
                                }
                            } else if (i25 == 7) {
                                i4 = 1;
                            } else if (i25 != 8) {
                                z4 = z4;
                            } else {
                                z4 = z4;
                                arrayList12.add(i24, new lt0(9, hs0Var, 0));
                                lt0Var4.f7440c = true;
                                i24++;
                                hs0Var = lt0Var4.f7439b;
                            }
                            i5 = i7;
                            z3 = z5;
                            i4 = 1;
                        } else {
                            z4 = z4;
                            hs0 hs0Var9 = lt0Var4.f7439b;
                            int i26 = hs0Var9.f5158D;
                            int size8 = arrayList10.size() - 1;
                            boolean z8 = false;
                            while (size8 >= 0) {
                                int i27 = i7;
                                hs0 hs0Var10 = (hs0) arrayList10.get(size8);
                                boolean z9 = z5;
                                if (hs0Var10.f5158D != i26) {
                                    i26 = i26;
                                } else if (hs0Var10 == hs0Var9) {
                                    i26 = i26;
                                    z8 = true;
                                } else {
                                    if (hs0Var10 == hs0Var) {
                                        i6 = 0;
                                        arrayList12.add(i24, new lt0(9, hs0Var10, 0));
                                        i24++;
                                        hs0Var = null;
                                    } else {
                                        i6 = 0;
                                    }
                                    lt0 lt0Var5 = new lt0(3, hs0Var10, i6);
                                    lt0Var5.f7441d = lt0Var4.f7441d;
                                    lt0Var5.f7443f = lt0Var4.f7443f;
                                    lt0Var5.f7442e = lt0Var4.f7442e;
                                    lt0Var5.f7444g = lt0Var4.f7444g;
                                    arrayList12.add(i24, lt0Var5);
                                    arrayList10.remove(hs0Var10);
                                    i24++;
                                    hs0Var = hs0Var;
                                }
                                size8--;
                                i26 = i26;
                                z5 = z9;
                                i7 = i27;
                            }
                            i5 = i7;
                            z3 = z5;
                            i4 = 1;
                            if (z8) {
                                arrayList12.remove(i24);
                                i24--;
                            } else {
                                lt0Var4.f7438a = 1;
                                lt0Var4.f7440c = true;
                                arrayList10.add(hs0Var9);
                            }
                        }
                        i24 += i4;
                        i8 = i4;
                        z4 = z4;
                        z5 = z3;
                        i7 = i5;
                    } else {
                        i4 = i8;
                    }
                    i5 = i7;
                    z3 = z5;
                    arrayList10.add(lt0Var4.f7439b);
                    i24 += i4;
                    i8 = i4;
                    z4 = z4;
                    z5 = z3;
                    i7 = i5;
                }
                z = z4;
                i3 = i7;
                z2 = z5;
            }
            z5 = z2 || c0641nf4.f8419g;
            i7 = i3 + 1;
            z4 = z;
        }
    }
}
