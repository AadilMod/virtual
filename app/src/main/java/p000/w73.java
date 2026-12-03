package p000;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class w73 implements cl1, rl1, gl1, InterfaceC0255cx, r33, h72, InterfaceC0057b4, ku0, pk1 {

    /* JADX INFO: renamed from: b */
    public static w73 f13763b;

    /* JADX INFO: renamed from: c */
    public static final fw0 f13764c = new fw0(1);

    /* JADX INFO: renamed from: d */
    public static final eh1 f13765d = new eh1(16);

    /* JADX INFO: renamed from: a */
    public Object f13766a;

    public w73(int i) {
        gm1 gm1Var;
        switch (i) {
            case 4:
                this.f13766a = new Handler(Looper.getMainLooper());
                break;
            case 13:
                this.f13766a = new rj2(yt2.f15126b);
                break;
            case 24:
                vg3 vg3Var = vg3.f13365d;
                byte[] bArr = z61.f15270a;
                this.f13766a = vg3Var;
                break;
            default:
                v02 v02Var = v02.f13073c;
                try {
                    gm1Var = (gm1) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    gm1Var = f13764c;
                }
                gm1[] gm1VarArr = {fw0.f4239b, gm1Var};
                ci1 ci1Var = new ci1();
                ci1Var.f1707a = gm1VarArr;
                Charset charset = a71.f92a;
                this.f13766a = ci1Var;
                break;
        }
    }

    /* JADX INFO: renamed from: z */
    public static synchronized w73 m8155z(Context context) {
        w73 w73Var;
        Context applicationContext = context.getApplicationContext();
        synchronized (w73.class) {
            w73Var = f13763b;
            if (w73Var == null) {
                w73Var = new w73(applicationContext, 0);
                f13763b = w73Var;
            }
        }
        return w73Var;
        return w73Var;
    }

    /* JADX INFO: renamed from: A */
    public synchronized void m8156A() {
        ik2 ik2Var = (ik2) this.f13766a;
        ReentrantLock reentrantLock = ik2Var.f5637a;
        reentrantLock.lock();
        try {
            ik2Var.f5638b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // p000.pk1
    /* JADX INFO: renamed from: a */
    public void mo2746a() {
        ((pk1) ((yj1) this.f13766a).f15002b).mo2746a();
    }

    @Override // p000.ku0
    public Object apply(Object obj) {
        List list = (List) obj;
        Collections.sort(list, (ib0) this.f13766a);
        return list;
    }

    @Override // p000.pk1, p000.gh2
    /* JADX INFO: renamed from: b */
    public void mo2747b(ra0 ra0Var) {
        ua0.m7668s((yj1) this.f13766a, ra0Var);
    }

    @Override // p000.InterfaceC0255cx
    public C0365fx build() {
        return new C0365fx(new ja2(((ContentInfo.Builder) this.f13766a).build()));
    }

    @Override // p000.h72
    /* JADX INFO: renamed from: c */
    public void mo3640c() {
        gn0 gn0Var;
        bn0 bn0Var = (bn0) this.f13766a;
        dn0 dn0Var = bn0Var.f1356n;
        if (dn0Var.f3059p != null && (gn0Var = dn0Var.f3060q) != null) {
            ((na0) gn0Var).m5592i(en0.f3577b);
        }
        Activity activity = bn0Var.f1354f;
        yx0.m8972m();
        dn0Var.m2286c(activity);
        dn0Var.f3059p = null;
        dn0Var.f3060q = null;
    }

    @Override // p000.InterfaceC0255cx
    /* JADX INFO: renamed from: d */
    public void mo2056d(Uri uri) {
        ((ContentInfo.Builder) this.f13766a).setLinkUri(uri);
    }

    @Override // p000.gl1
    /* JADX INFO: renamed from: e */
    public void mo3418e(el1 el1Var, MenuItem menuItem) {
        ((ViewOnKeyListenerC0954vm) this.f13766a).f13429f.removeCallbacksAndMessages(el1Var);
    }

    @Override // p000.rl1
    /* JADX INFO: renamed from: f */
    public void mo3093f(el1 el1Var, boolean z) {
        ((LayoutInflaterFactory2C0752q7) this.f13766a).m6672p(el1Var);
    }

    @Override // p000.InterfaceC0057b4
    /* JADX INFO: renamed from: g */
    public void mo892g(Object obj) {
        Map map = (Map) obj;
        at0 at0Var = (at0) this.f13766a;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        xs0 xs0Var = (xs0) at0Var.f968C.pollFirst();
        if (xs0Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = xs0Var.f14581a;
            if (at0Var.f981c.m4086z(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // p000.cl1
    /* JADX INFO: renamed from: h */
    public boolean mo1444h(el1 el1Var, MenuItem menuItem) {
        InterfaceC0823s3 interfaceC0823s3 = ((ActionMenuView) this.f13766a).f526F;
        if (interfaceC0823s3 == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((s82) interfaceC0823s3).f11874a).f558M.f11802c).iterator();
        while (it.hasNext()) {
            if (((us0) it.next()).f12980a.m710o()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.gl1
    /* JADX INFO: renamed from: i */
    public void mo3419i(el1 el1Var, hl1 hl1Var) {
        ViewOnKeyListenerC0954vm viewOnKeyListenerC0954vm = (ViewOnKeyListenerC0954vm) this.f13766a;
        Handler handler = viewOnKeyListenerC0954vm.f13429f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC0954vm.f13431n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (el1Var == ((C0917um) arrayList.get(i)).f12873b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new RunnableC0707p(this, i2 < arrayList.size() ? (C0917um) arrayList.get(i2) : null, hl1Var, el1Var, 1), el1Var, SystemClock.uptimeMillis() + 200);
    }

    /* JADX INFO: renamed from: j */
    public ev1 m8157j(ev1 ev1Var, iw1 iw1Var, C0363fv c0363fv, sy2 sy2Var, rr1 rr1Var, boolean z, C0844so c0844so) {
        ev1 ev1VarM8158m;
        Map.Entry entry;
        C1067yo c1067yo;
        ev1 ev1VarM8158m2 = ev1Var;
        C0363fv c0363fvM3161d = c0363fv;
        C0316el c0316el = (C0316el) ev1VarM8158m2.f3683c;
        if (c0316el.f3541a.f5391a.isEmpty() && !c0316el.f3542b) {
            return ev1VarM8158m2;
        }
        mb1.m5310r("Can't have a merge that is an overwrite", ((rr1) c0363fvM3161d.f4220a.f3778a) == null);
        if (!iw1Var.isEmpty()) {
            c0363fvM3161d = C0363fv.f4219b.m3161d(iw1Var, c0363fvM3161d);
        }
        rr1 rr1Var2 = c0316el.f3541a.f5391a;
        c0363fvM3161d.getClass();
        HashMap map = new HashMap();
        for (Map.Entry entry2 : c0363fvM3161d.f4220a.f3779b) {
            map.put((C1067yo) entry2.getKey(), new C0363fv((f41) entry2.getValue()));
        }
        Iterator it = map.entrySet().iterator();
        loop1: while (true) {
            ev1VarM8158m = ev1VarM8158m2;
            do {
                if (!it.hasNext()) {
                    break loop1;
                }
                entry = (Map.Entry) it.next();
                c1067yo = (C1067yo) entry.getKey();
            } while (!rr1Var2.mo1775l(c1067yo));
            ev1VarM8158m2 = m8158m(ev1VarM8158m, new iw1(c1067yo), ((C0363fv) entry.getValue()).m3162q(rr1Var2.mo1768e(c1067yo)), sy2Var, rr1Var, z, c0844so);
        }
        for (Map.Entry entry3 : map.entrySet()) {
            C1067yo c1067yo2 = (C1067yo) entry3.getKey();
            boolean z2 = !c0316el.m2751a(c1067yo2) && ((rr1) ((C0363fv) entry3.getValue()).f4220a.f3778a) == null;
            if (!rr1Var2.mo1775l(c1067yo2) && !z2) {
                ev1VarM8158m = m8158m(ev1VarM8158m, new iw1(c1067yo2), ((C0363fv) entry3.getValue()).m3162q(rr1Var2.mo1768e(c1067yo2)), sy2Var, rr1Var, z, c0844so);
            }
        }
        return ev1VarM8158m;
    }

    @Override // p000.cl1
    /* JADX INFO: renamed from: k */
    public void mo1445k(el1 el1Var) {
        z42 z42Var = ((ActionMenuView) this.f13766a).f521A;
        if (z42Var != null) {
            z42Var.mo1445k(el1Var);
        }
    }

    @Override // p000.InterfaceC0255cx
    /* JADX INFO: renamed from: l */
    public void mo2057l(int i) {
        ((ContentInfo.Builder) this.f13766a).setFlags(i);
    }

    /* JADX INFO: renamed from: m */
    public ev1 m8158m(ev1 ev1Var, iw1 iw1Var, rr1 rr1Var, sy2 sy2Var, rr1 rr1Var2, boolean z, C0844so c0844so) {
        iw1 iw1Var2;
        i51 i51VarMo4052b;
        C0316el c0316el = (C0316el) ev1Var.f3683c;
        i51 i51Var = c0316el.f3541a;
        tr1 tr1VarMo4065i = (tr1) this.f13766a;
        if (!z) {
            tr1VarMo4065i = tr1VarMo4065i.mo4065i();
        }
        tr1 tr1Var = tr1VarMo4065i;
        boolean z2 = true;
        if (!iw1Var.isEmpty()) {
            if (!tr1Var.mo4072m() || c0316el.f3543c) {
                C1067yo c1067yoM4226v = iw1Var.m4226v();
                iw1Var2 = iw1Var;
                if (!c0316el.m2752b(iw1Var2) && iw1Var2.size() > 1) {
                    return ev1Var;
                }
                iw1 iw1VarM4228y = iw1Var2.m4228y();
                rr1 rr1VarMo1778o = i51Var.f5391a.mo1768e(c1067yoM4226v).mo1778o(iw1VarM4228y, rr1Var);
                boolean zEquals = c1067yoM4226v.equals(C1067yo.f15062d);
                i51 i51Var2 = c0316el.f3541a;
                i51VarMo4052b = zEquals ? tr1Var.mo4052b(i51Var2, rr1VarMo1778o) : tr1Var.mo4078q(i51Var2, c1067yoM4226v, rr1VarMo1778o, iw1VarM4228y, f13765d, null);
            } else {
                mb1.m5310r("An empty path should have been caught in the other branch", !iw1Var.isEmpty());
                C1067yo c1067yoM4226v2 = iw1Var.m4226v();
                i51VarMo4052b = tr1Var.mo4068k(i51Var, i51Var.m3973q(c1067yoM4226v2, i51Var.f5391a.mo1768e(c1067yoM4226v2).mo1778o(iw1Var.m4228y(), rr1Var)), null);
            }
            if (!c0316el.f3542b && !iw1Var2.isEmpty()) {
                z2 = false;
            }
            ev1 ev1Var2 = new ev1(29, (C0316el) ev1Var.f3682b, new C0316el(i51VarMo4052b, z2, tr1Var.mo4072m()));
            return m8163r(ev1Var2, iw1Var, sy2Var, new s31(sy2Var, ev1Var2, rr1Var2, 26), c0844so);
        }
        i51VarMo4052b = tr1Var.mo4068k(i51Var, new i51(rr1Var, tr1Var.getIndex()), null);
        iw1Var2 = iw1Var;
        if (!c0316el.f3542b) {
            z2 = false;
        }
        ev1 ev1Var3 = new ev1(29, (C0316el) ev1Var.f3682b, new C0316el(i51VarMo4052b, z2, tr1Var.mo4072m()));
        return m8163r(ev1Var3, iw1Var, sy2Var, new s31(sy2Var, ev1Var3, rr1Var2, 26), c0844so);
    }

    /* JADX INFO: renamed from: n */
    public ev1 m8159n(ev1 ev1Var, iw1 iw1Var, rr1 rr1Var, sy2 sy2Var, rr1 rr1Var2, C0844so c0844so) {
        rr1 rr1VarM7384e;
        rr1 rr1Var3;
        rr1 rr1VarMo1778o = rr1Var;
        tr1 tr1Var = (tr1) this.f13766a;
        C0316el c0316el = (C0316el) ev1Var.f3682b;
        boolean z = c0316el.f3542b;
        i51 i51Var = c0316el.f3541a;
        s31 s31Var = new s31(sy2Var, ev1Var, rr1Var2, 26);
        if (iw1Var.isEmpty()) {
            return ev1Var.m2831O(tr1Var.mo4068k(i51Var, new i51(rr1VarMo1778o, tr1Var.getIndex()), c0844so), true, tr1Var.mo4072m());
        }
        C1067yo c1067yoM4226v = iw1Var.m4226v();
        C1067yo c1067yo = C1067yo.f15062d;
        boolean zEquals = c1067yoM4226v.equals(c1067yo);
        i51 i51Var2 = c0316el.f3541a;
        if (zEquals) {
            return ev1Var.m2831O(tr1Var.mo4052b(i51Var2, rr1VarMo1778o), z, c0316el.f3543c);
        }
        iw1 iw1VarM4228y = iw1Var.m4228y();
        rr1 rr1VarMo1768e = i51Var2.f5391a.mo1768e(c1067yoM4226v);
        if (iw1VarM4228y.isEmpty()) {
            rr1Var3 = rr1VarMo1778o;
        } else {
            if (c0316el.m2751a(c1067yoM4226v)) {
                rr1VarM7384e = i51Var.f5391a.mo1768e(c1067yoM4226v);
            } else {
                rr1VarM7384e = sy2Var.m7384e(c1067yoM4226v, rr1Var2 != null ? new C0316el(new i51(rr1Var2, qa1.f10821a), true, false) : (C0316el) ev1Var.f3683c);
            }
            if (rr1VarM7384e == null) {
                rr1VarMo1778o = jf0.f6169e;
            } else if (iw1VarM4228y.m4225u().equals(c1067yo) && rr1VarM7384e.mo1771h(iw1VarM4228y.m4227w()).isEmpty()) {
                rr1Var3 = rr1VarM7384e;
            } else {
                rr1VarMo1778o = rr1VarM7384e.mo1778o(iw1VarM4228y, rr1VarMo1778o);
            }
            rr1Var3 = rr1VarMo1778o;
        }
        return !rr1VarMo1768e.equals(rr1Var3) ? ev1Var.m2831O(tr1Var.mo4078q(c0316el.f3541a, c1067yoM4226v, rr1Var3, iw1VarM4228y, s31Var, c0844so), z, tr1Var.mo4072m()) : ev1Var;
    }

    /* JADX INFO: renamed from: o */
    public boolean m8160o(int i, int i2) {
        RunnableC0637nb runnableC0637nb = (RunnableC0637nb) this.f13766a;
        Object obj = runnableC0637nb.f8345a.get(i);
        Object obj2 = runnableC0637nb.f8346b.get(i2);
        if (obj != null && obj2 != null) {
            runnableC0637nb.f8348d.f10246b.getClass();
            return ((rd1) obj).equals((rd1) obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        throw new AssertionError();
    }

    @Override // p000.pk1, p000.gh2
    public void onError(Throwable th) {
        ((pk1) ((yj1) this.f13766a).f15002b).onError(th);
    }

    @Override // p000.pk1, p000.gh2
    public void onSuccess(Object obj) {
        ((pk1) ((yj1) this.f13766a).f15002b).onSuccess(obj);
    }

    /* JADX INFO: renamed from: p */
    public boolean m8161p(int i, int i2) {
        RunnableC0637nb runnableC0637nb = (RunnableC0637nb) this.f13766a;
        Object obj = runnableC0637nb.f8345a.get(i);
        Object obj2 = runnableC0637nb.f8346b.get(i2);
        if (obj == null || obj2 == null) {
            return obj == null && obj2 == null;
        }
        runnableC0637nb.f8348d.f10246b.getClass();
        rd1 rd1Var = (rd1) obj;
        rd1 rd1Var2 = (rd1) obj2;
        if ((rd1Var instanceof qd1) && (rd1Var2 instanceof qd1)) {
            return ((qd1) rd1Var).f10873a.equals(((qd1) rd1Var2).f10873a);
        }
        if ((rd1Var instanceof pd1) && (rd1Var2 instanceof pd1)) {
            return mb1.m5298b(((pd1) rd1Var).f10283a.getTag(), ((pd1) rd1Var2).f10283a.getTag());
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public C0925uu m8162q() {
        o51 o51Var = (o51) this.f13766a;
        if (o51Var == null) {
            throw new IllegalStateException(o51.class.getCanonicalName() + " must be set");
        }
        C0925uu c0925uu = new C0925uu();
        int i = 0;
        c0925uu.f12994a = bc0.m1013a(new p51(o51Var, i));
        int i2 = 2;
        c12 c12VarM1013a = bc0.m1013a(new p51(o51Var, i2));
        c0925uu.f12995b = c12VarM1013a;
        int i3 = 1;
        p51 p51Var = new p51(o51Var, i3);
        c0925uu.f12996c = p51Var;
        c0925uu.f12997d = bc0.m1013a(new C0275dg((c12) c0925uu.f12994a, c12VarM1013a, p51Var, 3));
        c0925uu.f12998e = bc0.m1013a(new C0275dg((c12) c0925uu.f12994a, (c12) c0925uu.f12995b, (p51) c0925uu.f12996c, i2));
        c0925uu.f12999f = bc0.m1013a(new C0275dg((c12) c0925uu.f12994a, (c12) c0925uu.f12995b, (p51) c0925uu.f12996c, i));
        c0925uu.f13000m = bc0.m1013a(new C0275dg((c12) c0925uu.f12994a, (c12) c0925uu.f12995b, (p51) c0925uu.f12996c, i3));
        return c0925uu;
    }

    /* JADX INFO: renamed from: r */
    public ev1 m8163r(ev1 ev1Var, iw1 iw1Var, sy2 sy2Var, sr1 sr1Var, C0844so c0844so) {
        rr1 rr1VarM7384e;
        rr1 rr1VarM5794p;
        tr1 tr1Var = (tr1) this.f13766a;
        C0316el c0316el = (C0316el) ev1Var.f3682b;
        i51 i51VarMo4078q = c0316el.f3541a;
        C0316el c0316el2 = (C0316el) ev1Var.f3683c;
        i51 i51Var = c0316el2.f3541a;
        if (sy2Var.m7392s(iw1Var) != null) {
            return ev1Var;
        }
        if (iw1Var.isEmpty()) {
            mb1.m5310r("If change path is empty, we must have complete server data", c0316el2.f3542b);
            if (c0316el2.f3543c) {
                rr1 rr1VarM2845r = ev1Var.m2845r();
                if (!(rr1VarM2845r instanceof C0247cp)) {
                    rr1VarM2845r = jf0.f6169e;
                }
                rr1VarM5794p = sy2Var.m7385f(rr1VarM2845r);
            } else {
                rr1VarM5794p = ((o51) sy2Var.f12165c).m5794p((iw1) sy2Var.f12164b, ev1Var.m2845r(), Collections.EMPTY_LIST, false);
            }
            i51VarMo4078q = tr1Var.mo4068k(c0316el.f3541a, new i51(rr1VarM5794p, tr1Var.getIndex()), c0844so);
        } else {
            C1067yo c1067yoM4226v = iw1Var.m4226v();
            if (c1067yoM4226v.equals(C1067yo.f15062d)) {
                mb1.m5310r("Can't have a priority with additional path components", iw1Var.size() == 1);
                rr1 rr1VarM7386i = sy2Var.m7386i(iw1Var, i51VarMo4078q.f5391a, i51Var.f5391a);
                if (rr1VarM7386i != null) {
                    i51VarMo4078q = tr1Var.mo4052b(i51VarMo4078q, rr1VarM7386i);
                }
            } else {
                iw1 iw1VarM4228y = iw1Var.m4228y();
                if (c0316el.m2751a(c1067yoM4226v)) {
                    rr1 rr1VarM7386i2 = sy2Var.m7386i(iw1Var, i51VarMo4078q.f5391a, i51Var.f5391a);
                    rr1 rr1Var = i51VarMo4078q.f5391a;
                    rr1VarM7384e = rr1VarM7386i2 != null ? rr1Var.mo1768e(c1067yoM4226v).mo1778o(iw1VarM4228y, rr1VarM7386i2) : rr1Var.mo1768e(c1067yoM4226v);
                } else {
                    rr1VarM7384e = sy2Var.m7384e(c1067yoM4226v, c0316el2);
                }
                rr1 rr1Var2 = rr1VarM7384e;
                if (rr1Var2 != null) {
                    i51VarMo4078q = tr1Var.mo4078q(c0316el.f3541a, c1067yoM4226v, rr1Var2, iw1VarM4228y, sr1Var, c0844so);
                }
            }
        }
        return ev1Var.m2831O(i51VarMo4078q, c0316el.f3542b || iw1Var.isEmpty(), tr1Var.mo4072m());
    }

    /* JADX INFO: renamed from: s */
    public void m8164s(int i, int i2) {
        RunnableC0637nb runnableC0637nb = (RunnableC0637nb) this.f13766a;
        Object obj = runnableC0637nb.f8345a.get(i);
        Object obj2 = runnableC0637nb.f8346b.get(i2);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
        runnableC0637nb.f8348d.f10246b.getClass();
    }

    @Override // p000.InterfaceC0255cx
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f13766a).setExtras(bundle);
    }

    /* JADX INFO: renamed from: t */
    public oj2 m8165t() {
        return (oj2) ((rj2) this.f13766a).m7037D();
    }

    /* JADX INFO: renamed from: u */
    public void m8166u(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        ((AbstractC0459ih) this.f13766a).m4099a(0);
    }

    @Override // p000.rl1
    /* JADX INFO: renamed from: v */
    public boolean mo3094v(el1 el1Var) {
        Window.Callback callback = ((LayoutInflaterFactory2C0752q7) this.f13766a).f10780r.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, el1Var);
        return true;
    }

    /* JADX INFO: renamed from: w */
    public void m8167w(int i) {
        RecyclerView recyclerView = (RecyclerView) this.f13766a;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.m531m(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    /* JADX INFO: renamed from: x */
    public void m8168x(Exception exc) {
        c70 c70Var = (c70) this.f13766a;
        if (AbstractFutureC0296e1.f3271f.mo832c(c70Var, null, new C1080z0(exc))) {
            AbstractFutureC0296e1.m2493d(c70Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX INFO: renamed from: y */
    public void m8169y(oj2 oj2Var) {
        Object objM7037D;
        Object obj;
        oj2Var.getClass();
        rj2 rj2Var = (rj2) this.f13766a;
        do {
            objM7037D = rj2Var.m7037D();
            oj2 oj2Var2 = (oj2) objM7037D;
            if (oj2Var2 instanceof g42 ? true : mb1.m5298b(oj2Var2, yt2.f15126b)) {
                obj = oj2Var;
            } else if (oj2Var2 instanceof a20) {
                int i = oj2Var.f9103a;
                int i2 = oj2Var2.f9103a;
                obj = oj2Var2;
                if (i > i2) {
                    obj = oj2Var;
                }
            } else {
                boolean z = oj2Var2 instanceof am0;
                obj = oj2Var2;
                if (!z) {
                    p41.m6402a();
                    return;
                }
            }
            ji3 ji3Var = ho3.f5104c;
            if (objM7037D == null) {
                objM7037D = ji3Var;
            }
            if (obj == null) {
                obj = ji3Var;
            }
        } while (!rj2Var.m7039F(objM7037D, obj));
    }

    public w73(Context context, int i) {
        String strM4141e;
        switch (i) {
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                this.f13766a = new k00(context);
                break;
            default:
                ik2 ik2VarM4136a = ik2.m4136a(context);
                this.f13766a = ik2VarM4136a;
                ik2VarM4136a.m4138b();
                String strM4141e2 = ik2VarM4136a.m4141e("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(strM4141e2) && (strM4141e = ik2VarM4136a.m4141e(ik2.m4137f("googleSignInOptions", strM4141e2))) != null) {
                    try {
                        GoogleSignInOptions.m1497c(strM4141e);
                    } catch (JSONException unused) {
                        return;
                    }
                }
                break;
        }
    }

    public /* synthetic */ w73(Object obj) {
        this.f13766a = obj;
    }

    public w73(ClipData clipData, int i) {
        this.f13766a = AbstractC0977w8.m8181l(clipData, i);
    }
}
