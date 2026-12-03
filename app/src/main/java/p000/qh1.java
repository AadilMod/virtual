package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class qh1 extends ah1 implements h71 {

    /* JADX INFO: renamed from: e0 */
    public static final Logger f10921e0 = Logger.getLogger(qh1.class.getName());

    /* JADX INFO: renamed from: f0 */
    public static final ak2 f10922f0;

    /* JADX INFO: renamed from: g0 */
    public static final ak2 f10923g0;

    /* JADX INFO: renamed from: h0 */
    public static final ak2 f10924h0;

    /* JADX INFO: renamed from: i0 */
    public static final zh1 f10925i0;

    /* JADX INFO: renamed from: j0 */
    public static final bh1 f10926j0;

    /* JADX INFO: renamed from: k0 */
    public static final eh1 f10927k0;

    /* JADX INFO: renamed from: l0 */
    public static final l60 f10928l0;

    /* JADX INFO: renamed from: A */
    public boolean f10929A;

    /* JADX INFO: renamed from: B */
    public final HashSet f10930B;

    /* JADX INFO: renamed from: C */
    public LinkedHashSet f10931C;

    /* JADX INFO: renamed from: D */
    public final Object f10932D;

    /* JADX INFO: renamed from: E */
    public final q60 f10933E;

    /* JADX INFO: renamed from: F */
    public final if2 f10934F;

    /* JADX INFO: renamed from: G */
    public final AtomicBoolean f10935G;

    /* JADX INFO: renamed from: H */
    public boolean f10936H;

    /* JADX INFO: renamed from: I */
    public boolean f10937I;

    /* JADX INFO: renamed from: J */
    public volatile boolean f10938J;

    /* JADX INFO: renamed from: K */
    public final CountDownLatch f10939K;

    /* JADX INFO: renamed from: L */
    public final dh1 f10940L;

    /* JADX INFO: renamed from: M */
    public final if2 f10941M;

    /* JADX INFO: renamed from: N */
    public final C0918un f10942N;

    /* JADX INFO: renamed from: O */
    public final C0731pn f10943O;

    /* JADX INFO: renamed from: P */
    public final e71 f10944P;

    /* JADX INFO: renamed from: Q */
    public final nh1 f10945Q;

    /* JADX INFO: renamed from: R */
    public zh1 f10946R;

    /* JADX INFO: renamed from: S */
    public boolean f10947S;

    /* JADX INFO: renamed from: T */
    public final boolean f10948T;

    /* JADX INFO: renamed from: U */
    public final b02 f10949U;

    /* JADX INFO: renamed from: V */
    public final long f10950V;

    /* JADX INFO: renamed from: W */
    public final long f10951W;

    /* JADX INFO: renamed from: X */
    public final boolean f10952X;

    /* JADX INFO: renamed from: Y */
    public final vg3 f10953Y;

    /* JADX INFO: renamed from: Z */
    public final o71 f10954Z;

    /* JADX INFO: renamed from: a */
    public final j71 f10955a;

    /* JADX INFO: renamed from: a0 */
    public final i12 f10956a0;

    /* JADX INFO: renamed from: b */
    public final String f10957b;

    /* JADX INFO: renamed from: b0 */
    public final f82 f10958b0;

    /* JADX INFO: renamed from: c */
    public final tv2 f10959c;

    /* JADX INFO: renamed from: c0 */
    public final C0777qv f10960c0;

    /* JADX INFO: renamed from: d */
    public final wp1 f10961d;

    /* JADX INFO: renamed from: d0 */
    public int f10962d0;

    /* JADX INFO: renamed from: e */
    public final tp1 f10963e;

    /* JADX INFO: renamed from: f */
    public final C0102cd f10964f;

    /* JADX INFO: renamed from: g */
    public final x52 f10965g;

    /* JADX INFO: renamed from: h */
    public final C0427hl f10966h;

    /* JADX INFO: renamed from: i */
    public final oh1 f10967i;

    /* JADX INFO: renamed from: j */
    public final Executor f10968j;

    /* JADX INFO: renamed from: k */
    public final ys1 f10969k;

    /* JADX INFO: renamed from: l */
    public final hh1 f10970l;

    /* JADX INFO: renamed from: m */
    public final hh1 f10971m;

    /* JADX INFO: renamed from: n */
    public final vq2 f10972n;

    /* JADX INFO: renamed from: o */
    public final fo2 f10973o;

    /* JADX INFO: renamed from: p */
    public final n40 f10974p;

    /* JADX INFO: renamed from: q */
    public final C0400gv f10975q;

    /* JADX INFO: renamed from: r */
    public final vm2 f10976r;

    /* JADX INFO: renamed from: s */
    public final long f10977s;

    /* JADX INFO: renamed from: t */
    public final i12 f10978t;

    /* JADX INFO: renamed from: u */
    public final vg3 f10979u;

    /* JADX INFO: renamed from: v */
    public final AbstractC0538kn f10980v;

    /* JADX INFO: renamed from: w */
    public final ArrayList f10981w;

    /* JADX INFO: renamed from: x */
    public ea2 f10982x;

    /* JADX INFO: renamed from: y */
    public boolean f10983y;

    /* JADX INFO: renamed from: z */
    public ih1 f10984z;

    static {
        ak2 ak2Var = ak2.f309n;
        f10922f0 = ak2Var.m242h("Channel shutdownNow invoked");
        f10923g0 = ak2Var.m242h("Channel shutdown invoked");
        f10924h0 = ak2Var.m242h("Subchannel shutdown invoked");
        f10925i0 = new zh1(null, new HashMap(), new HashMap(), null, null, null);
        f10926j0 = new bh1();
        f10927k0 = new eh1(0);
        f10928l0 = new l60(1);
    }

    public qh1(rh1 rh1Var, mt1 mt1Var, tv2 tv2Var, wp1 wp1Var, vg3 vg3Var, wz1 wz1Var, vm2 vm2Var, ArrayList arrayList, vq2 vq2Var) {
        my0 my0Var;
        int i;
        int i2 = 1;
        fo2 fo2Var = new fo2(new o50(this, i2));
        this.f10973o = fo2Var;
        i12 i12Var = new i12();
        i12Var.f5332a = new ArrayList();
        i12Var.f5333b = EnumC0254cw.f2728d;
        this.f10978t = i12Var;
        this.f10930B = new HashSet(16, 0.75f);
        this.f10932D = new Object();
        this.f10934F = new if2(this);
        this.f10935G = new AtomicBoolean(false);
        this.f10939K = new CountDownLatch(1);
        this.f10962d0 = 1;
        this.f10946R = f10925i0;
        this.f10947S = false;
        this.f10949U = new b02(4);
        this.f10953Y = d40.f2844d;
        my0 my0Var2 = new my0(this, 21);
        this.f10954Z = new o71(this, i2);
        this.f10956a0 = new i12(this);
        String str = rh1Var.f11529B;
        wx0.m8388l(str, "target");
        this.f10957b = str;
        j71 j71Var = new j71("Channel", str, j71.f6050d.incrementAndGet());
        this.f10955a = j71Var;
        wx0.m8388l(vq2Var, "timeProvider");
        this.f10972n = vq2Var;
        wz1 wz1Var2 = rh1Var.f11550w;
        wx0.m8388l(wz1Var2, "executorPool");
        this.f10969k = wz1Var2;
        Executor executor = (Executor) wz1Var2.mo4556d();
        wx0.m8388l(executor, "executor");
        this.f10968j = executor;
        this.f10965g = new x52(mt1Var);
        wz1 wz1Var3 = rh1Var.f11551x;
        wx0.m8388l(wz1Var3, "offloadExecutorPool");
        hh1 hh1Var = new hh1(wz1Var3);
        this.f10971m = hh1Var;
        C0427hl c0427hl = new C0427hl(this.f10965g, hh1Var);
        this.f10966h = c0427hl;
        oh1 oh1Var = new oh1(c0427hl.f5030a.mo3734o());
        this.f10967i = oh1Var;
        C0918un c0918un = new C0918un(j71Var, vq2Var.mo7987p(), hl0.m3742g("Channel for '", str, "'"));
        this.f10942N = c0918un;
        C0731pn c0731pn = new C0731pn(c0918un, vq2Var);
        this.f10943O = c0731pn;
        k12 k12Var = x01.f14181m;
        boolean z = rh1Var.f11538K;
        this.f10952X = z;
        C0102cd c0102cd = new C0102cd(rh1Var.f11530C);
        this.f10964f = c0102cd;
        wx0.m8388l(tv2Var, "targetUri");
        this.f10959c = tv2Var;
        wx0.m8388l(wp1Var, "nameResolverProvider");
        this.f10961d = wp1Var;
        uc2 uc2Var = new uc2(z, rh1Var.f11534G, rh1Var.f11535H, c0102cd);
        C0777qv c0777qv = new C0777qv(rh1Var.f11546S, rn1.m7062c());
        this.f10960c0 = c0777qv;
        C0640ne c0640ne = new C0640ne();
        nt1 nt1Var = (nt1) rh1Var.f11548U.f13766a;
        int iM5079t = li2.m5079t(nt1Var.f8681B);
        if (iM5079t != 0) {
            my0Var = my0Var2;
            if (iM5079t == 1) {
                i = 80;
            } else {
                C0933v1.m7857d(hl0.m3749n(nt1Var.f8681B).concat(" not handled"));
                i = 0;
            }
        } else {
            my0Var = my0Var2;
            i = 443;
        }
        c0640ne.f8396a = Integer.valueOf(i);
        k12Var.getClass();
        c0640ne.f8397b = k12Var;
        c0640ne.f8398c = fo2Var;
        c0640ne.f8400e = oh1Var;
        c0640ne.f8399d = uc2Var;
        c0640ne.f8401f = c0731pn;
        c0640ne.f8402g = hh1Var;
        c0640ne.f8403h = c0777qv;
        c0640ne.f8404i = rh1Var.f11553z;
        tp1 tp1Var = new tp1(c0640ne);
        this.f10963e = tp1Var;
        this.f10982x = m6767q(tv2Var, wp1Var, tp1Var);
        this.f10970l = new hh1(wz1Var);
        q60 q60Var = new q60(executor, fo2Var);
        this.f10933E = q60Var;
        q60Var.mo1058b(my0Var);
        this.f10979u = vg3Var;
        boolean z2 = rh1Var.f11540M;
        this.f10948T = z2;
        nh1 nh1Var = new nh1(this, this.f10982x.mo2620m());
        this.f10945Q = nh1Var;
        int size = arrayList.size();
        int i3 = 0;
        AbstractC0538kn c0285dr = nh1Var;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            c0285dr = new C0285dr(c0285dr, (nn1) obj);
        }
        this.f10980v = c0285dr;
        this.f10981w = new ArrayList(rh1Var.f11528A);
        wx0.m8388l(vm2Var, "stopwatchSupplier");
        this.f10976r = vm2Var;
        long j = rh1Var.f11533F;
        if (j == -1) {
            this.f10977s = j;
        } else {
            wx0.m8385i(j >= rh1.f11522X, "invalid idleTimeoutMillis %s", j);
            this.f10977s = rh1Var.f11533F;
        }
        this.f10958b0 = new f82(new ch1(this, 5), fo2Var, c0427hl.f5030a.mo3734o(), (hk2) vm2Var.get());
        n40 n40Var = rh1Var.f11531D;
        wx0.m8388l(n40Var, "decompressorRegistry");
        this.f10974p = n40Var;
        C0400gv c0400gv = rh1Var.f11532E;
        wx0.m8388l(c0400gv, "compressorRegistry");
        this.f10975q = c0400gv;
        this.f10951W = rh1Var.f11536I;
        this.f10950V = rh1Var.f11537J;
        dh1 dh1Var = new dh1(vq2Var);
        this.f10940L = dh1Var;
        this.f10941M = dh1Var.m2245a();
        e71 e71Var = rh1Var.f11539L;
        e71Var.getClass();
        this.f10944P = e71Var;
        if (z2) {
            return;
        }
        this.f10947S = true;
    }

    /* JADX INFO: renamed from: l */
    public static void m6764l(qh1 qh1Var) {
        if (qh1Var.f10936H) {
            for (w71 w71Var : qh1Var.f10930B) {
                fo2 fo2Var = w71Var.f13746m;
                ak2 ak2Var = f10922f0;
                fo2Var.execute(new q71(w71Var, ak2Var, 0));
                w71Var.f13746m.execute(new q71(w71Var, ak2Var, 1));
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m6765m(qh1 qh1Var) {
        if (!qh1Var.f10938J && qh1Var.f10935G.get() && qh1Var.f10930B.isEmpty()) {
            qh1Var.f10943O.mo6259j(2, "Terminated");
            qh1Var.f10969k.mo4557n(qh1Var.f10968j);
            qh1Var.f10970l.m3712a();
            qh1Var.f10971m.m3712a();
            qh1Var.f10966h.close();
            qh1Var.f10938J = true;
            qh1Var.f10939K.countDown();
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m6766n(qh1 qh1Var) {
        qh1Var.m6772t(true);
        q60 q60Var = qh1Var.f10933E;
        q60Var.m6658i(null);
        qh1Var.f10943O.mo6259j(2, "Entering IDLE state");
        qh1Var.f10978t.m3944b(EnumC0254cw.f2728d);
        o71 o71Var = qh1Var.f10954Z;
        Object[] objArr = {qh1Var.f10932D, q60Var};
        o71Var.getClass();
        for (int i = 0; i < 2; i++) {
            if (((Set) o71Var.f8967a).contains(objArr[i])) {
                qh1Var.m6769p();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static ea2 m6767q(tv2 tv2Var, wp1 wp1Var, tp1 tp1Var) {
        za0 za0VarMo7095a = tv2Var.mo7095a(wp1Var, tp1Var);
        if (za0VarMo7095a == null) {
            p41.m6413m(tv2Var, "cannot create a NameResolver for ");
            return null;
        }
        vg3 vg3Var = new vg3(19);
        oh1 oh1Var = tp1Var.f12482e;
        if (oh1Var != null) {
            return new ea2(za0VarMo7095a, new C1058yf(vg3Var, oh1Var, tp1Var.f12480c));
        }
        C0933v1.m7860g("ScheduledExecutorService not set in Builder");
        return null;
    }

    @Override // p000.h71
    /* JADX INFO: renamed from: c */
    public final j71 mo3090c() {
        return this.f10955a;
    }

    @Override // p000.AbstractC0538kn
    /* JADX INFO: renamed from: f */
    public final String mo2353f() {
        return this.f10980v.mo2353f();
    }

    @Override // p000.AbstractC0538kn
    /* JADX INFO: renamed from: g */
    public final AbstractC0772qq mo2354g(pn1 pn1Var, C0499jl c0499jl) {
        return this.f10980v.mo2354g(pn1Var, c0499jl);
    }

    @Override // p000.ah1
    /* JADX INFO: renamed from: h */
    public final void mo204h() {
        this.f10973o.execute(new ch1(this, 1));
    }

    @Override // p000.ah1
    /* JADX INFO: renamed from: i */
    public final EnumC0254cw mo205i() {
        EnumC0254cw enumC0254cw = (EnumC0254cw) this.f10978t.f5333b;
        if (enumC0254cw == null) {
            throw new UnsupportedOperationException("Channel state API is not implemented");
        }
        if (enumC0254cw == EnumC0254cw.f2728d) {
            this.f10973o.execute(new ch1(this, 2));
        }
        return enumC0254cw;
    }

    @Override // p000.ah1
    /* JADX INFO: renamed from: j */
    public final void mo206j(EnumC0254cw enumC0254cw, r01 r01Var) {
        this.f10973o.execute(new RunnableC0624mz(this, r01Var, enumC0254cw, 5, false));
    }

    @Override // p000.ah1
    /* JADX INFO: renamed from: k */
    public final ah1 mo207k() {
        C0731pn c0731pn = this.f10943O;
        int i = 1;
        c0731pn.mo6259j(1, "shutdownNow() called");
        c0731pn.mo6259j(1, "shutdown() called");
        int i2 = 0;
        boolean zCompareAndSet = this.f10935G.compareAndSet(false, true);
        nh1 nh1Var = this.f10945Q;
        fo2 fo2Var = this.f10973o;
        if (zCompareAndSet) {
            fo2Var.execute(new ch1(this, 3));
            nh1Var.f8480d.f10973o.execute(new lh1(nh1Var, i2));
            fo2Var.execute(new ch1(this, 0));
        }
        nh1Var.f8480d.f10973o.execute(new lh1(nh1Var, i));
        fo2Var.execute(new ch1(this, 4));
        return this;
    }

    /* JADX INFO: renamed from: o */
    public final void m6768o(boolean z) {
        ScheduledFuture scheduledFuture;
        f82 f82Var = this.f10958b0;
        f82Var.f3829f = false;
        if (!z || (scheduledFuture = f82Var.f3830g) == null) {
            return;
        }
        scheduledFuture.cancel(false);
        f82Var.f3830g = null;
    }

    /* JADX INFO: renamed from: p */
    public final void m6769p() {
        this.f10973o.m3115d();
        if (this.f10935G.get() || this.f10929A) {
            return;
        }
        if (((Set) this.f10954Z.f8967a).isEmpty()) {
            m6771s();
        } else {
            m6768o(false);
        }
        if (this.f10984z != null) {
            return;
        }
        this.f10943O.mo6259j(2, "Exiting idle mode");
        ih1 ih1Var = new ih1(this);
        C0102cd c0102cd = this.f10964f;
        c0102cd.getClass();
        ih1Var.f5561s = new C0066bd(c0102cd, ih1Var);
        this.f10984z = ih1Var;
        this.f10978t.m3944b(EnumC0254cw.f2725a);
        this.f10982x.mo2619B(new jh1(this, ih1Var, this.f10982x));
        this.f10983y = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: r */
    public final void m6770r(Throwable th) {
        q60 q60Var = this.f10933E;
        EnumC0254cw enumC0254cw = EnumC0254cw.f2727c;
        i12 i12Var = this.f10978t;
        C0731pn c0731pn = this.f10943O;
        nh1 nh1Var = this.f10945Q;
        if (this.f10929A) {
            return;
        }
        this.f10929A = true;
        try {
            m6768o(true);
            m6772t(false);
        } finally {
            ak2 ak2VarM241g = ak2.f308m.m242h("Panic! This is a bug!").m241g(th);
            qe1 qe1Var = qe1.f10882g;
            wx0.m8383g("drop status shouldn't be OK", !ak2VarM241g.m240f());
            q60Var.m6658i(new oe1(new qe1(null, ak2VarM241g, true)));
            nh1Var.m5627i(null);
            c0731pn.mo6259j(4, "PANIC! Entering TRANSIENT_FAILURE");
            i12Var.m3944b(enumC0254cw);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m6771s() {
        long j = this.f10977s;
        if (j == -1) {
            return;
        }
        f82 f82Var = this.f10958b0;
        f82Var.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(j);
        long jM3732a = f82Var.f3827d.m3732a() + nanos;
        f82Var.f3829f = true;
        if (jM3732a - f82Var.f3828e < 0 || f82Var.f3830g == null) {
            ScheduledFuture scheduledFuture = f82Var.f3830g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            f82Var.f3830g = f82Var.f3824a.schedule(new e82(f82Var, 1), nanos, TimeUnit.NANOSECONDS);
        }
        f82Var.f3828e = jM3732a;
    }

    /* JADX INFO: renamed from: t */
    public final void m6772t(boolean z) {
        this.f10973o.m3115d();
        if (z) {
            wx0.m8393q("nameResolver is not started", this.f10983y);
            wx0.m8393q("lbHelper is null", this.f10984z != null);
        }
        ea2 ea2Var = this.f10982x;
        if (ea2Var != null) {
            ea2Var.mo2622z();
            this.f10983y = false;
            if (z) {
                this.f10982x = m6767q(this.f10959c, this.f10961d, this.f10963e);
            } else {
                this.f10982x = null;
            }
        }
        ih1 ih1Var = this.f10984z;
        if (ih1Var != null) {
            ih1Var.f5561s.mo598v();
            this.f10984z = null;
        }
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8761f("logId", this.f10955a.f6053c);
        y90VarM8980u.m8760d(this.f10957b, "target");
        return y90VarM8980u.toString();
    }
}
