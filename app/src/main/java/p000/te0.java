package p000;

import android.animation.Animator;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Log;
import android.util.SparseIntArray;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class te0 implements ue0, so0, cd2, InterfaceC0542kr, pk1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12358a;

    /* JADX INFO: renamed from: b */
    public Object f12359b;

    /* JADX INFO: renamed from: c */
    public Object f12360c;

    public te0(int i) {
        this.f12358a = i;
        switch (i) {
            case 12:
                this.f12359b = new q01(null);
                this.f12360c = new HashMap();
                break;
            case 27:
                this.f12359b = new AtomicReference();
                this.f12360c = new C0942va(0);
                break;
            case 29:
                Level level = Level.FINE;
                Logger logger = Logger.getLogger(wt1.class.getName());
                wx0.m8388l(level, "level");
                this.f12360c = level;
                wx0.m8388l(logger, "logger");
                this.f12359b = logger;
                break;
            default:
                this.f12359b = new SparseIntArray();
                this.f12360c = new SparseIntArray();
                break;
        }
    }

    /* JADX INFO: renamed from: E */
    public static int m7499E(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            i3++;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = 1;
            }
        }
        return i3 + 1 > i2 ? i4 + 1 : i4;
    }

    /* JADX INFO: renamed from: P */
    public static String m7500P(C0802rj c0802rj) {
        long j = c0802rj.f11564b;
        if (j <= 64) {
            return c0802rj.m7016E().mo1438s();
        }
        return c0802rj.m7017F((int) Math.min(j, 64L)).mo1438s() + "...";
    }

    /* JADX INFO: renamed from: A */
    public void m7501A(ArrayList arrayList, int i, ArrayList arrayList2, List list, i51 i51Var) {
        C0112cn c0112cn;
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            C0112cn c0112cn2 = (C0112cn) obj;
            if (li2.m5061b(c0112cn2.f1761a, i)) {
                arrayList3.add(c0112cn2);
            }
        }
        Collections.sort(arrayList3, new xg0(this, i2));
        int size2 = arrayList3.size();
        while (i2 < size2) {
            Object obj2 = arrayList3.get(i2);
            i2++;
            C0112cn c0112cn3 = (C0112cn) obj2;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                gh0 gh0Var = (gh0) it.next();
                if (gh0Var.mo1126f(i)) {
                    int i4 = c0112cn3.f1761a;
                    i51 i51Var2 = c0112cn3.f1762b;
                    C1067yo c1067yo = c0112cn3.f1764d;
                    int i5 = c0112cn3.f1761a;
                    if (li2.m5061b(i4, 5) || li2.m5061b(i5, 1)) {
                        c0112cn = c0112cn3;
                    } else {
                        rr1 rr1Var = i51Var2.f5391a;
                        e51 e51Var = (e51) this.f12360c;
                        e51 e51Var2 = i51Var.f5393c;
                        if (!e51Var2.equals(qa1.f10821a) && !e51Var2.equals(e51Var)) {
                            pt1.m6581o("Index not available in IndexedNode!");
                            return;
                        }
                        i51Var.m3972a();
                        if (Objects.equals(i51Var.f5392b, i51.f5390d)) {
                            i51Var.f5391a.mo1776m(c1067yo);
                        }
                        c0112cn = new C0112cn(i5, i51Var2, c1067yo, c0112cn3.f1763c);
                    }
                    arrayList.add(gh0Var.mo1122b(c0112cn, (t22) this.f12359b));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX INFO: renamed from: B */
    public CctBackendFactory m7502B(String str) {
        Bundle bundle;
        Map map;
        Object obj;
        if (((Map) this.f12360c) == null) {
            Context context = (Context) this.f12359b;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.f12360c = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.f12360c = map;
        }
        String str4 = (String) ((Map) this.f12360c).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    public Object m7503C(ly1 ly1Var) {
        HashMap map = (HashMap) this.f12360c;
        q01 q01Var = (q01) map.get(ly1Var);
        if (q01Var == null) {
            q01Var = new q01(ly1Var);
            map.put(ly1Var, q01Var);
        } else {
            ly1Var.mo5040a();
        }
        q01 q01Var2 = q01Var.f10620d;
        q01Var2.f10619c = q01Var.f10619c;
        q01Var.f10619c.f10620d = q01Var2;
        q01 q01Var3 = (q01) this.f12359b;
        q01Var.f10620d = q01Var3;
        q01 q01Var4 = q01Var3.f10619c;
        q01Var.f10619c = q01Var4;
        q01Var4.f10620d = q01Var;
        q01Var.f10620d.f10619c = q01Var;
        ArrayList arrayList = q01Var.f10618b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return q01Var.f10618b.remove(size - 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public z72 m7504D(Context context, ComponentCallbacks2C0115a componentCallbacks2C0115a, jc1 jc1Var, at0 at0Var, boolean z) {
        iw2.m4254c();
        iw2.m4254c();
        HashMap map = (HashMap) this.f12359b;
        z72 z72Var = (z72) map.get(jc1Var);
        if (z72Var != null) {
            return z72Var;
        }
        ec1 ec1Var = new ec1(jc1Var);
        vh1 vh1Var = (vh1) this.f12360c;
        w11 w11Var = new w11(this, at0Var);
        vh1Var.getClass();
        z72 z72Var2 = new z72(componentCallbacks2C0115a, ec1Var, w11Var, context);
        map.put(jc1Var, z72Var2);
        ec1Var.mo2643p(new kc1(this, jc1Var));
        if (z) {
            z72Var2.mo3036j();
        }
        return z72Var2;
    }

    /* JADX INFO: renamed from: F */
    public void m7505F() {
        ((SparseIntArray) this.f12359b).clear();
    }

    /* JADX INFO: renamed from: G */
    public boolean m7506G() {
        return ((Logger) this.f12359b).isLoggable((Level) this.f12360c);
    }

    /* JADX INFO: renamed from: H */
    public void m7507H(int i, int i2, C0802rj c0802rj, int i3, boolean z) {
        if (m7506G()) {
            ((Logger) this.f12359b).log((Level) this.f12360c, hl0.m3750o(i) + " DATA: streamId=" + i2 + " endStream=" + z + " length=" + i3 + " bytes=" + m7500P(c0802rj));
        }
    }

    /* JADX INFO: renamed from: I */
    public void m7508I(int i, int i2, ng0 ng0Var, C0110cl c0110cl) {
        if (m7506G()) {
            Logger logger = (Logger) this.f12359b;
            Level level = (Level) this.f12360c;
            StringBuilder sb = new StringBuilder();
            sb.append(hl0.m3750o(i));
            sb.append(" GO_AWAY: lastStreamId=");
            sb.append(i2);
            sb.append(" errorCode=");
            sb.append(ng0Var);
            sb.append(" length=");
            sb.append(c0110cl.mo1437q());
            sb.append(" bytes=");
            C0802rj c0802rj = new C0802rj();
            c0802rj.m7019H(c0110cl);
            sb.append(m7500P(c0802rj));
            logger.log(level, sb.toString());
        }
    }

    /* JADX INFO: renamed from: J */
    public void m7509J(int i, long j) {
        if (m7506G()) {
            ((Logger) this.f12359b).log((Level) this.f12360c, hl0.m3750o(i) + " PING: ack=false bytes=" + j);
        }
    }

    /* JADX INFO: renamed from: K */
    public void m7510K(int i, int i2, ng0 ng0Var) {
        if (m7506G()) {
            ((Logger) this.f12359b).log((Level) this.f12360c, hl0.m3750o(i) + " RST_STREAM: streamId=" + i2 + " errorCode=" + ng0Var);
        }
    }

    /* JADX INFO: renamed from: L */
    public void m7511L(int i, C0955vn c0955vn) {
        if (m7506G()) {
            Logger logger = (Logger) this.f12359b;
            Level level = (Level) this.f12360c;
            StringBuilder sb = new StringBuilder();
            sb.append(hl0.m3750o(i));
            sb.append(" SETTINGS: ack=false settings=");
            EnumMap enumMap = new EnumMap(xt1.class);
            for (xt1 xt1Var : xt1.values()) {
                if (c0955vn.m8015g(xt1Var.f14585a)) {
                    enumMap.put(xt1Var, Integer.valueOf(c0955vn.f13457c[xt1Var.f14585a]));
                }
            }
            sb.append(enumMap.toString());
            logger.log(level, sb.toString());
        }
    }

    /* JADX INFO: renamed from: M */
    public void m7512M(int i, int i2, long j) {
        if (m7506G()) {
            ((Logger) this.f12359b).log((Level) this.f12360c, hl0.m3750o(i) + " WINDOW_UPDATE: streamId=" + i2 + " windowSizeIncrement=" + j);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m7513N(ly1 ly1Var, Object obj) {
        HashMap map = (HashMap) this.f12360c;
        q01 q01Var = (q01) map.get(ly1Var);
        if (q01Var == null) {
            q01Var = new q01(ly1Var);
            q01Var.f10620d = q01Var;
            q01 q01Var2 = (q01) this.f12359b;
            q01Var.f10620d = q01Var2.f10620d;
            q01Var.f10619c = q01Var2;
            q01Var2.f10620d = q01Var;
            q01Var.f10620d.f10619c = q01Var;
            map.put(ly1Var, q01Var);
        } else {
            ly1Var.mo5040a();
        }
        if (q01Var.f10618b == null) {
            q01Var.f10618b = new ArrayList();
        }
        q01Var.f10618b.add(obj);
    }

    /* JADX INFO: renamed from: O */
    public Object m7514O() {
        q01 q01Var = (q01) this.f12359b;
        q01 q01Var2 = q01Var.f10620d;
        while (true) {
            boolean zEquals = q01Var2.equals(q01Var);
            Object obj = q01Var2.f10617a;
            if (zEquals) {
                return null;
            }
            ArrayList arrayList = q01Var2.f10618b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? q01Var2.f10618b.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            q01 q01Var3 = q01Var2.f10620d;
            q01Var3.f10619c = q01Var2.f10619c;
            q01Var2.f10619c.f10620d = q01Var3;
            ((HashMap) this.f12360c).remove(obj);
            ((ly1) obj).mo5040a();
            q01Var2 = q01Var2.f10620d;
        }
    }

    @Override // p000.pk1
    /* JADX INFO: renamed from: a */
    public void mo2746a() {
        switch (this.f12358a) {
            case 23:
                ((pk1) this.f12359b).mo2746a();
                break;
            default:
                ((pk1) this.f12359b).mo2746a();
                break;
        }
    }

    @Override // p000.pk1, p000.gh2
    /* JADX INFO: renamed from: b */
    public void mo2747b(ra0 ra0Var) {
        switch (this.f12358a) {
            case 23:
                ua0.m7668s((C0812rt) this.f12360c, ra0Var);
                break;
            default:
                ua0.m7668s((C0435ht) this.f12360c, ra0Var);
                break;
        }
    }

    @Override // p000.ue0
    /* JADX INFO: renamed from: c */
    public Object mo5339c() {
        return (pu2) this.f12359b;
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: d */
    public void mo2832d() {
        ((InterfaceC0542kr) this.f12359b).mo2832d();
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: e */
    public void mo2833e(fn1 fn1Var) {
        ((InterfaceC0542kr) this.f12359b).mo2833e(fn1Var);
    }

    @Override // p000.ue0
    /* JADX INFO: renamed from: f */
    public boolean mo5340f(CharSequence charSequence, int i, int i2, tt2 tt2Var) {
        if ((tt2Var.f12531c & 4) > 0) {
            return true;
        }
        if (((pu2) this.f12359b) == null) {
            this.f12359b = new pu2(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((vg3) this.f12360c).getClass();
        ((pu2) this.f12359b).setSpan(new ut2(tt2Var), i, i2, 33);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public void m7515h(Object obj, String str) {
        int length = str.length();
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(length + 1 + strValueOf.length());
        sb.append(str);
        sb.append("=");
        sb.append(strValueOf);
        ((ArrayList) this.f12359b).add(sb.toString());
    }

    /* JADX INFO: renamed from: i */
    public void m7516i(boolean z) {
        hs0 hs0Var = ((at0) this.f12360c).f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7516i(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: j */
    public void mo2837j(ak2 ak2Var, EnumC0505jr enumC0505jr, fn1 fn1Var) {
        if2 if2Var = ((s71) this.f12360c).f11856b.f12281b;
        if (ak2Var.m240f()) {
            ((cg1) if2Var.f5508d).mo99l();
        } else {
            ((cg1) if2Var.f5509e).mo99l();
        }
        ((InterfaceC0542kr) this.f12359b).mo2837j(ak2Var, enumC0505jr, fn1Var);
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: k */
    public void mo2838k(ja2 ja2Var) {
        ((InterfaceC0542kr) this.f12359b).mo2838k(ja2Var);
    }

    /* JADX INFO: renamed from: l */
    public void m7517l(boolean z) {
        at0 at0Var = (at0) this.f12360c;
        at0Var.f998t.getClass();
        hs0 hs0Var = at0Var.f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7517l(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m7518m(boolean z) {
        hs0 hs0Var = ((at0) this.f12360c).f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7518m(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m7519n(boolean z) {
        hs0 hs0Var = ((at0) this.f12360c).f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7519n(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m7520o(boolean z) {
        hs0 hs0Var = ((at0) this.f12360c).f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7520o(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // p000.pk1, p000.gh2
    public void onError(Throwable th) {
        switch (this.f12358a) {
            case 23:
                ((pk1) this.f12359b).onError(th);
                break;
            default:
                ((pk1) this.f12359b).onError(th);
                break;
        }
    }

    @Override // p000.pk1, p000.gh2
    public void onSuccess(Object obj) {
        switch (this.f12358a) {
            case 23:
                ((pk1) this.f12359b).onSuccess(obj);
                break;
            default:
                ((pk1) this.f12359b).onSuccess(obj);
                break;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m7521p(boolean z) {
        hs0 hs0Var = ((at0) this.f12360c).f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7521p(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m7522q(boolean z) {
        at0 at0Var = (at0) this.f12360c;
        at0Var.f998t.getClass();
        hs0 hs0Var = at0Var.f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7522q(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m7523r(boolean z) {
        hs0 hs0Var = ((at0) this.f12360c).f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7523r(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m7524s(boolean z) {
        hs0 hs0Var = ((at0) this.f12360c).f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7524s(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // p000.cd2
    public void start() {
        ((C0980wb) this.f12359b).m8221b(EnumC0943vb.f13260o, 15000L, new RunnableC0590m1(this, 22));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0090  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // p000.so0
    /* JADX INFO: renamed from: t */
    public Object mo822t(to0 to0Var, AbstractC0704ox abstractC0704ox) throws Throwable {
        yo0 yo0Var;
        Throwable th;
        vb2 vb2Var;
        te0 te0Var;
        so0 so0Var;
        bp0 bp0Var;
        dp0 dp0Var;
        int i = this.f12358a;
        fu2 fu2Var = fu2.f4218a;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        switch (i) {
            case 3:
                if (abstractC0704ox instanceof yo0) {
                    yo0Var = (yo0) abstractC0704ox;
                    int i2 = yo0Var.f15065b;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        yo0Var.f15065b = i2 - Integer.MIN_VALUE;
                    } else {
                        yo0Var = new yo0(this, abstractC0704ox);
                    }
                } else {
                    yo0Var = new yo0(this, abstractC0704ox);
                }
                Object obj = yo0Var.f15064a;
                int i3 = yo0Var.f15065b;
                if (i3 == 0) {
                    iw2.m4236H(obj);
                    vb2 vb2Var2 = new vb2(to0Var, yo0Var.getContext());
                    try {
                        a30 a30Var = (a30) this.f12359b;
                        try {
                            yo0Var.f15067d = this;
                            yo0Var.f15068e = to0Var;
                            yo0Var.f15069f = vb2Var2;
                            yo0Var.f15065b = 1;
                            if (a30Var.invoke(vb2Var2, yo0Var) != enumC0475iy) {
                                te0Var = this;
                                vb2Var = vb2Var2;
                                vb2Var.releaseIntercepted();
                                so0Var = (so0) te0Var.f12360c;
                                yo0Var.f15067d = null;
                                yo0Var.f15068e = null;
                                yo0Var.f15069f = null;
                                yo0Var.f15065b = 2;
                                if (so0Var.mo822t(to0Var, yo0Var) != enumC0475iy) {
                                    return fu2Var;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            vb2Var = vb2Var2;
                            vb2Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            iw2.m4236H(obj);
                            return fu2Var;
                        }
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    vb2Var = yo0Var.f15069f;
                    to0Var = yo0Var.f15068e;
                    te0Var = yo0Var.f15067d;
                    try {
                        iw2.m4236H(obj);
                        vb2Var.releaseIntercepted();
                        so0Var = (so0) te0Var.f12360c;
                        yo0Var.f15067d = null;
                        yo0Var.f15068e = null;
                        yo0Var.f15069f = null;
                        yo0Var.f15065b = 2;
                        if (so0Var.mo822t(to0Var, yo0Var) != enumC0475iy) {
                            return fu2Var;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        vb2Var.releaseIntercepted();
                        throw th;
                    }
                }
                return enumC0475iy;
            case 4:
                Object objMo822t = ((te0) this.f12359b).mo822t(new ap0(new t52(), to0Var, (c30) this.f12360c), abstractC0704ox);
                return objMo822t == enumC0475iy ? objMo822t : fu2Var;
            default:
                if (abstractC0704ox instanceof bp0) {
                    bp0Var = (bp0) abstractC0704ox;
                    int i4 = bp0Var.f1370b;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        bp0Var.f1370b = i4 - Integer.MIN_VALUE;
                    } else {
                        bp0Var = new bp0(this, abstractC0704ox);
                    }
                } else {
                    bp0Var = new bp0(this, abstractC0704ox);
                }
                Object obj2 = bp0Var.f1369a;
                int i5 = bp0Var.f1370b;
                if (i5 == 0) {
                    iw2.m4236H(obj2);
                    te0 te0Var2 = (te0) this.f12359b;
                    dp0 dp0Var2 = new dp0((b30) this.f12360c, to0Var);
                    try {
                        bp0Var.f1372d = dp0Var2;
                        bp0Var.f1370b = 1;
                        return te0Var2.mo822t(dp0Var2, bp0Var) == enumC0475iy ? enumC0475iy : fu2Var;
                    } catch (C0442i e) {
                        e = e;
                        dp0Var = dp0Var2;
                    }
                } else {
                    if (i5 != 1) {
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    dp0Var = bp0Var.f1372d;
                    try {
                        iw2.m4236H(obj2);
                        return fu2Var;
                    } catch (C0442i e2) {
                        e = e2;
                    }
                }
                if (e.f5299a != dp0Var) {
                    throw e;
                }
                ay0.m754l(bp0Var.getContext());
                return fu2Var;
        }
    }

    public String toString() {
        switch (this.f12358a) {
            case 12:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                q01 q01Var = (q01) this.f12359b;
                q01 q01Var2 = q01Var.f10619c;
                boolean z = false;
                while (!q01Var2.equals(q01Var)) {
                    sb.append('{');
                    sb.append(q01Var2.f10617a);
                    sb.append(':');
                    ArrayList arrayList = q01Var2.f10618b;
                    sb.append(arrayList != null ? arrayList.size() : 0);
                    sb.append("}, ");
                    q01Var2 = q01Var2.f10619c;
                    z = true;
                }
                if (z) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            case 15:
                y90 y90VarM8980u = yx0.m8980u(this);
                y90VarM8980u.m8760d((InterfaceC0542kr) this.f12359b, "delegate");
                return y90VarM8980u.toString();
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                return (String) this.f12359b;
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                StringBuilder sb2 = new StringBuilder(128);
                sb2.append("LoaderManager{");
                sb2.append(Integer.toHexString(System.identityHashCode(this)));
                sb2.append(" in ");
                Class<?> cls = ((hc1) this.f12359b).getClass();
                sb2.append(cls.getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(cls)));
                sb2.append("}}");
                return sb2.toString();
            case 28:
                StringBuilder sb3 = new StringBuilder(100);
                sb3.append(this.f12360c.getClass().getSimpleName());
                sb3.append('{');
                ArrayList arrayList2 = (ArrayList) this.f12359b;
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    sb3.append((String) arrayList2.get(i));
                    if (i < size - 1) {
                        sb3.append(", ");
                    }
                }
                sb3.append('}');
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m7525u(boolean z) {
        hs0 hs0Var = ((at0) this.f12360c).f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7525u(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public void m7526v(boolean z) {
        hs0 hs0Var = ((at0) this.f12360c).f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7526v(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m7527w(boolean z) {
        hs0 hs0Var = ((at0) this.f12360c).f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7527w(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m7528x(boolean z) {
        hs0 hs0Var = ((at0) this.f12360c).f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7528x(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public void m7529y(boolean z) {
        hs0 hs0Var = ((at0) this.f12360c).f1000v;
        if (hs0Var != null) {
            hs0Var.m3857r().f990l.m7529y(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f12359b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qm0.m6792b();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m7530z(String str, PrintWriter printWriter) {
        ze1 ze1Var = (ze1) this.f12360c;
        if (ze1Var.f15419b.f11977c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String strConcat = str.concat("    ");
        int i = 0;
        while (true) {
            si2 si2Var = ze1Var.f15419b;
            if (i >= si2Var.f11977c) {
                return;
            }
            ye1 ye1Var = (ye1) si2Var.f11976b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(ze1Var.f15419b.f11975a[i]);
            printWriter.print(": ");
            printWriter.println(ye1Var.toString());
            printWriter.print(strConcat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(strConcat);
            printWriter.print("mLoader=");
            printWriter.println(ye1Var.f14919l);
            n73 n73Var = ye1Var.f14919l;
            String strConcat2 = strConcat.concat("  ");
            n73Var.getClass();
            printWriter.print(strConcat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(n73Var.f8268a);
            if (n73Var.f8269b || n73Var.f8272e) {
                printWriter.print(strConcat2);
                printWriter.print("mStarted=");
                printWriter.print(n73Var.f8269b);
                printWriter.print(" mContentChanged=");
                printWriter.print(n73Var.f8272e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (n73Var.f8270c || n73Var.f8271d) {
                printWriter.print(strConcat2);
                printWriter.print("mAbandoned=");
                printWriter.print(n73Var.f8270c);
                printWriter.print(" mReset=");
                printWriter.println(n73Var.f8271d);
            }
            if (n73Var.f8274g != null) {
                printWriter.print(strConcat2);
                printWriter.print("mTask=");
                printWriter.print(n73Var.f8274g);
                printWriter.print(" waiting=");
                n73Var.f8274g.getClass();
                printWriter.println(false);
            }
            if (n73Var.f8275h != null) {
                printWriter.print(strConcat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(n73Var.f8275h);
                printWriter.print(" waiting=");
                n73Var.f8275h.getClass();
                printWriter.println(false);
            }
            if (ye1Var.f14921n != null) {
                printWriter.print(strConcat);
                printWriter.print("mCallbacks=");
                printWriter.println(ye1Var.f14921n);
                C0351fj c0351fj = ye1Var.f14921n;
                String strConcat3 = strConcat.concat("  ");
                c0351fj.getClass();
                printWriter.print(strConcat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(c0351fj.f4000b);
            }
            printWriter.print(strConcat);
            printWriter.print("mData=");
            n73 n73Var2 = ye1Var.f14919l;
            Object obj = ye1Var.f7393e;
            Object obj2 = obj != lp1.f7388k ? obj : null;
            n73Var2.getClass();
            StringBuilder sb = new StringBuilder(64);
            if (obj2 == null) {
                sb.append("null");
            } else {
                Class<?> cls = obj2.getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}");
            }
            printWriter.println(sb.toString());
            printWriter.print(strConcat);
            printWriter.print("mStarted=");
            printWriter.println(ye1Var.f7391c > 0);
            i++;
        }
    }

    public /* synthetic */ te0(int i, Object obj, Object obj2, boolean z) {
        this.f12358a = i;
        this.f12360c = obj;
        this.f12359b = obj2;
    }

    public /* synthetic */ te0(Object obj, int i) {
        this.f12358a = i;
        this.f12359b = obj;
        this.f12360c = null;
    }

    public /* synthetic */ te0(Object obj) {
        this.f12358a = 28;
        this.f12360c = obj;
        this.f12359b = new ArrayList();
    }

    public te0(vh1 vh1Var) {
        this.f12358a = 18;
        this.f12359b = new HashMap();
        this.f12360c = vh1Var;
    }

    public te0(o51 o51Var) {
        this.f12358a = 26;
        if2 if2Var = new if2(o51Var);
        this.f12360c = new xb0(1);
        this.f12359b = if2Var;
    }

    public te0(t22 t22Var) {
        this.f12358a = 1;
        this.f12359b = t22Var;
        this.f12360c = t22Var.f12213b.f10097e;
    }

    public te0(t30 t30Var) {
        this.f12358a = 2;
        this.f12359b = t30Var.f12218b;
        this.f12360c = t30Var.m7413a("EventRaiser");
    }

    public te0(hc1 hc1Var, sz2 sz2Var) {
        this.f12358a = 20;
        this.f12359b = hc1Var;
        this.f12360c = (ze1) new my0(sz2Var, ze1.f15418d).m5502u(ze1.class);
    }

    public te0(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f12358a = 17;
        this.f12359b = linearLayout;
        this.f12360c = textView2;
    }

    public te0(ak2 ak2Var, Object obj) {
        this.f12358a = 14;
        wx0.m8388l(ak2Var, "status");
        this.f12359b = ak2Var;
        this.f12360c = obj;
    }

    public te0(at0 at0Var) {
        this.f12358a = 7;
        this.f12359b = new CopyOnWriteArrayList();
        this.f12360c = at0Var;
    }

    public te0(Animator animator) {
        this.f12358a = 6;
        this.f12359b = null;
        this.f12360c = animator;
    }

    public te0(ArrayList arrayList, ArrayList arrayList2) {
        this.f12358a = 10;
        int size = arrayList.size();
        this.f12359b = new int[size];
        this.f12360c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.f12359b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.f12360c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public te0(int i, int i2) {
        this.f12358a = 10;
        this.f12359b = new int[]{i, i2};
        this.f12360c = new float[]{0.0f, 1.0f};
    }

    public te0(int i, int i2, int i3) {
        this.f12358a = 10;
        this.f12359b = new int[]{i, i2, i3};
        this.f12360c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public /* synthetic */ te0(int i, Object obj, Object obj2) {
        this.f12358a = i;
        this.f12359b = obj;
        this.f12360c = obj2;
    }
}
