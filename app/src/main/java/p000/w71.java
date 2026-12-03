package p000;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class w71 implements h71 {

    /* JADX INFO: renamed from: A */
    public final jm2 f13732A;

    /* JADX INFO: renamed from: B */
    public final String f13733B;

    /* JADX INFO: renamed from: a */
    public final j71 f13734a;

    /* JADX INFO: renamed from: b */
    public final String f13735b;

    /* JADX INFO: renamed from: c */
    public final vg3 f13736c;

    /* JADX INFO: renamed from: d */
    public final te0 f13737d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0735pr f13738e;

    /* JADX INFO: renamed from: f */
    public final ScheduledExecutorService f13739f;

    /* JADX INFO: renamed from: g */
    public final e71 f13740g;

    /* JADX INFO: renamed from: h */
    public final if2 f13741h;

    /* JADX INFO: renamed from: i */
    public final sn1 f13742i;

    /* JADX INFO: renamed from: j */
    public final AbstractC0694on f13743j;

    /* JADX INFO: renamed from: k */
    public final boolean f13744k;

    /* JADX INFO: renamed from: l */
    public final List f13745l;

    /* JADX INFO: renamed from: m */
    public final fo2 f13746m;

    /* JADX INFO: renamed from: n */
    public final C0609mk f13747n;

    /* JADX INFO: renamed from: o */
    public volatile List f13748o;

    /* JADX INFO: renamed from: p */
    public ji0 f13749p;

    /* JADX INFO: renamed from: q */
    public final hk2 f13750q;

    /* JADX INFO: renamed from: r */
    public ev1 f13751r;

    /* JADX INFO: renamed from: s */
    public ev1 f13752s;

    /* JADX INFO: renamed from: t */
    public bi1 f13753t;

    /* JADX INFO: renamed from: w */
    public t71 f13756w;

    /* JADX INFO: renamed from: x */
    public volatile t71 f13757x;

    /* JADX INFO: renamed from: z */
    public ak2 f13759z;

    /* JADX INFO: renamed from: u */
    public final ArrayList f13754u = new ArrayList();

    /* JADX INFO: renamed from: v */
    public final o71 f13755v = new o71(this, 0);

    /* JADX INFO: renamed from: y */
    public volatile C0290dw f13758y = C0290dw.m2404a(EnumC0254cw.f2728d);

    public w71(s31 s31Var, String str, vg3 vg3Var, C0427hl c0427hl, ScheduledExecutorService scheduledExecutorService, vm2 vm2Var, fo2 fo2Var, te0 te0Var, e71 e71Var, if2 if2Var, C0918un c0918un, j71 j71Var, AbstractC0694on abstractC0694on, ArrayList arrayList, String str2, C0777qv c0777qv) {
        List list = (List) s31Var.f11802c;
        wx0.m8388l(list, "addressGroups");
        wx0.m8383g("addressGroups is empty", !list.isEmpty());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wx0.m8388l(it.next(), "addressGroups contains null entry");
        }
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f13748o = listUnmodifiableList;
        C0609mk c0609mk = new C0609mk();
        c0609mk.f7887c = listUnmodifiableList;
        this.f13747n = c0609mk;
        this.f13735b = str;
        this.f13736c = vg3Var;
        this.f13738e = c0427hl;
        this.f13739f = scheduledExecutorService;
        this.f13750q = (hk2) vm2Var.get();
        this.f13746m = fo2Var;
        this.f13742i = c0777qv;
        this.f13737d = te0Var;
        this.f13740g = e71Var;
        this.f13741h = if2Var;
        wx0.m8388l(c0918un, "channelTracer");
        wx0.m8388l(j71Var, "logId");
        this.f13734a = j71Var;
        wx0.m8388l(abstractC0694on, "channelLogger");
        this.f13743j = abstractC0694on;
        this.f13745l = arrayList;
        this.f13744k = ((Boolean) s31Var.m7176B(v41.f13143f)).booleanValue();
        this.f13733B = str2;
        this.f13732A = new jm2(c0777qv);
    }

    /* JADX INFO: renamed from: f */
    public static void m8149f(w71 w71Var, EnumC0254cw enumC0254cw) {
        w71Var.f13746m.m3115d();
        w71Var.m8152h(C0290dw.m2404a(enumC0254cw));
    }

    /* JADX INFO: renamed from: g */
    public static void m8150g(w71 w71Var) {
        SocketAddress socketAddress;
        c31 c31Var;
        C0609mk c0609mk = w71Var.f13747n;
        fo2 fo2Var = w71Var.f13746m;
        fo2Var.m3115d();
        wx0.m8393q("Should have no reconnectTask scheduled", w71Var.f13751r == null);
        if (c0609mk.f7885a == 0 && c0609mk.f7886b == 0) {
            hk2 hk2Var = w71Var.f13750q;
            hk2Var.f5018a = false;
            hk2Var.m3733b();
        }
        SocketAddress socketAddress2 = (SocketAddress) ((lg0) ((List) c0609mk.f7887c).get(c0609mk.f7885a)).f7227a.get(c0609mk.f7886b);
        if (socketAddress2 instanceof c31) {
            c31Var = (c31) socketAddress2;
            socketAddress = c31Var.f1549b;
        } else {
            socketAddress = socketAddress2;
            c31Var = null;
        }
        C0490jc c0490jcM5376a = c0609mk.m5376a();
        String str = (String) c0490jcM5376a.f6118a.get(lg0.f7223d);
        C0698or c0698or = new C0698or();
        c0698or.f9914a = "unknown-authority";
        c0698or.f9915b = C0490jc.f6117b;
        if (str == null) {
            str = w71Var.f13735b;
        }
        wx0.m8388l(str, "authority");
        c0698or.f9914a = str;
        c0698or.f9915b = c0490jcM5376a;
        wx0.m8388l(w71Var.f13742i, "metricRecorder");
        c0698or.f9916c = c31Var;
        v71 v71Var = new v71();
        v71Var.f13193q = w71Var.f13734a;
        t71 t71Var = new t71(w71Var.f13738e.mo3735s(socketAddress, c0698or, v71Var), w71Var.f13741h);
        v71Var.f13193q = t71Var.mo3090c();
        w71Var.f13756w = t71Var;
        w71Var.f13754u.add(t71Var);
        Runnable runnableMo1058b = t71Var.mo1058b(new ph2(w71Var, t71Var));
        if (runnableMo1058b != null) {
            fo2Var.m3113b(runnableMo1058b);
        }
        w71Var.f13743j.mo6260k(2, "Started transport {0}", v71Var.f13193q);
    }

    /* JADX INFO: renamed from: i */
    public static String m8151i(ak2 ak2Var) {
        StringBuilder sb = new StringBuilder();
        zj2 zj2Var = ak2Var.f312a;
        Throwable th = ak2Var.f314c;
        sb.append(zj2Var);
        String str = ak2Var.f313b;
        if (str != null) {
            sb.append("(");
            sb.append(str);
            sb.append(")");
        }
        if (th != null) {
            sb.append("[");
            sb.append(th);
            sb.append("]");
        }
        return sb.toString();
    }

    @Override // p000.h71
    /* JADX INFO: renamed from: c */
    public final j71 mo3090c() {
        return this.f13734a;
    }

    /* JADX INFO: renamed from: h */
    public final void m8152h(C0290dw c0290dw) {
        this.f13746m.m3115d();
        if (this.f13758y.f3204a != c0290dw.f3204a) {
            wx0.m8392p(c0290dw.f3204a, "Cannot transition out of SHUTDOWN to %s", this.f13758y.f3204a != EnumC0254cw.f2729e);
            if (this.f13744k && c0290dw.f3204a == EnumC0254cw.f2727c) {
                this.f13758y = C0290dw.m2404a(EnumC0254cw.f2728d);
            } else {
                this.f13758y = c0290dw;
            }
            ((te1) this.f13737d.f12359b).mo4278a(c0290dw);
        }
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8761f("logId", this.f13734a.f6053c);
        y90VarM8980u.m8760d(this.f13748o, "addressGroups");
        return y90VarM8980u.toString();
    }
}
