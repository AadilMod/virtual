package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t72 extends AbstractC1096zg {

    /* JADX INFO: renamed from: A */
    public final Class f12282A;

    /* JADX INFO: renamed from: B */
    public final ey0 f12283B;

    /* JADX INFO: renamed from: C */
    public nw0 f12284C;

    /* JADX INFO: renamed from: D */
    public Object f12285D;

    /* JADX INFO: renamed from: E */
    public ArrayList f12286E;

    /* JADX INFO: renamed from: F */
    public t72 f12287F;

    /* JADX INFO: renamed from: G */
    public t72 f12288G;

    /* JADX INFO: renamed from: H */
    public final boolean f12289H = true;

    /* JADX INFO: renamed from: I */
    public boolean f12290I;

    /* JADX INFO: renamed from: J */
    public boolean f12291J;

    /* JADX INFO: renamed from: y */
    public final Context f12292y;

    /* JADX INFO: renamed from: z */
    public final z72 f12293z;

    static {
    }

    public t72(ComponentCallbacks2C0115a componentCallbacks2C0115a, z72 z72Var, Class cls, Context context) {
        c82 c82Var;
        this.f12293z = z72Var;
        this.f12282A = cls;
        this.f12292y = context;
        C0942va c0942va = z72Var.f15287a.f1834c.f3709f;
        nw0 nw0Var = (nw0) c0942va.get(cls);
        if (nw0Var == null) {
            for (Map.Entry entry : (C0756qa) c0942va.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    nw0Var = (nw0) entry.getValue();
                }
            }
        }
        this.f12284C = nw0Var == null ? ey0.f3703k : nw0Var;
        this.f12283B = componentCallbacks2C0115a.f1834c;
        Iterator it = z72Var.f15295o.iterator();
        while (it.hasNext()) {
            m7451w((x72) it.next());
        }
        synchronized (z72Var) {
            c82Var = z72Var.f15296p;
        }
        mo7449a(c82Var);
    }

    @Override // p000.AbstractC1096zg
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final t72 clone() {
        t72 t72Var = (t72) super.clone();
        t72Var.f12284C = t72Var.f12284C.clone();
        if (t72Var.f12286E != null) {
            t72Var.f12286E = new ArrayList(t72Var.f12286E);
        }
        t72 t72Var2 = t72Var.f12287F;
        if (t72Var2 != null) {
            t72Var.f12287F = t72Var2.clone();
        }
        t72 t72Var3 = t72Var.f12288G;
        if (t72Var3 != null) {
            t72Var.f12288G = t72Var3.clone();
        }
        return t72Var;
    }

    /* JADX INFO: renamed from: B */
    public final void m7445B(dp2 dp2Var, AbstractC1096zg abstractC1096zg) {
        f40.m2927e(dp2Var);
        if (!this.f12290I) {
            pt1.m6581o("You must call #load() before calling #into()");
            return;
        }
        r72 r72VarM7454z = m7454z(new Object(), dp2Var, null, this.f12284C, abstractC1096zg.f15469c, abstractC1096zg.f15474n, abstractC1096zg.f15473m, abstractC1096zg);
        r72 r72VarMo2341a = dp2Var.mo2341a();
        if (r72VarM7454z.mo5045b(r72VarMo2341a) && (abstractC1096zg.f15472f || !r72VarMo2341a.mo5053j())) {
            f40.m2929f(r72VarMo2341a, "Argument must not be null");
            if (r72VarMo2341a.isRunning()) {
                return;
            }
            r72VarMo2341a.mo5052i();
            return;
        }
        this.f12293z.m9081m(dp2Var);
        dp2Var.mo2344f(r72VarM7454z);
        z72 z72Var = this.f12293z;
        synchronized (z72Var) {
            z72Var.f15292f.f7967a.add(dp2Var);
            ph2 ph2Var = z72Var.f15290d;
            ((Set) ph2Var.f10336c).add(r72VarM7454z);
            if (ph2Var.f10335b) {
                r72VarM7454z.clear();
                Log.isLoggable("RequestTracker", 2);
                ((HashSet) ph2Var.f10337d).add(r72VarM7454z);
            } else {
                r72VarM7454z.mo5052i();
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m7446C(ImageView imageView) {
        AbstractC1096zg abstractC1096zgM9170h;
        dp2 c0496ji;
        iw2.m4254c();
        f40.m2927e(imageView);
        if (!AbstractC1096zg.m9165g(this.f15467a, 2048) && imageView.getScaleType() != null) {
            switch (s72.f11857a[imageView.getScaleType().ordinal()]) {
                case 1:
                    abstractC1096zgM9170h = clone().m9170h(gc0.f4436d, new C1065ym());
                    break;
                case 2:
                    abstractC1096zgM9170h = clone().m9170h(gc0.f4435c, new C1102zm());
                    abstractC1096zgM9170h.f15483w = true;
                    break;
                case 3:
                case 4:
                case 5:
                    abstractC1096zgM9170h = clone().m9170h(gc0.f4434b, new ho0());
                    abstractC1096zgM9170h.f15483w = true;
                    break;
                case 6:
                    abstractC1096zgM9170h = clone().m9170h(gc0.f4435c, new C1102zm());
                    abstractC1096zgM9170h.f15483w = true;
                    break;
                default:
                    abstractC1096zgM9170h = this;
                    break;
            }
        } else {
            abstractC1096zgM9170h = this;
        }
        this.f12283B.f3706c.getClass();
        Class cls = this.f12282A;
        if (Bitmap.class.equals(cls)) {
            c0496ji = new C0496ji(imageView, 0);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                pt1.m6579m(cls, ", try .as*(Class).transcode(ResourceTranscoder)", "Unhandled class: ");
                return;
            }
            c0496ji = new C0496ji(imageView, 1);
        }
        m7445B(c0496ji, abstractC1096zgM9170h);
    }

    /* JADX INFO: renamed from: D */
    public final t72 m7447D(uv0 uv0Var) {
        if (this.f15482v) {
            return clone().m7447D(uv0Var);
        }
        this.f12286E = null;
        return m7451w(uv0Var);
    }

    /* JADX INFO: renamed from: E */
    public final t72 m7448E(Object obj) {
        if (this.f15482v) {
            return clone().m7448E(obj);
        }
        this.f12285D = obj;
        this.f12290I = true;
        m9175m();
        return this;
    }

    @Override // p000.AbstractC1096zg
    public final boolean equals(Object obj) {
        if (!(obj instanceof t72)) {
            return false;
        }
        t72 t72Var = (t72) obj;
        return super.equals(t72Var) && Objects.equals(this.f12282A, t72Var.f12282A) && this.f12284C.equals(t72Var.f12284C) && Objects.equals(this.f12285D, t72Var.f12285D) && Objects.equals(this.f12286E, t72Var.f12286E) && Objects.equals(this.f12287F, t72Var.f12287F) && Objects.equals(this.f12288G, t72Var.f12288G) && this.f12289H == t72Var.f12289H && this.f12290I == t72Var.f12290I;
    }

    @Override // p000.AbstractC1096zg
    public final int hashCode() {
        return iw2.m4273x(this.f12290I ? 1 : 0, iw2.m4273x(this.f12289H ? 1 : 0, iw2.m4274y(iw2.m4274y(iw2.m4274y(iw2.m4274y(iw2.m4274y(iw2.m4274y(iw2.m4274y(super.hashCode(), this.f12282A), this.f12284C), this.f12285D), this.f12286E), this.f12287F), this.f12288G), null)));
    }

    /* JADX INFO: renamed from: w */
    public final t72 m7451w(x72 x72Var) {
        if (this.f15482v) {
            return clone().m7451w(x72Var);
        }
        if (x72Var != null) {
            if (this.f12286E == null) {
                this.f12286E = new ArrayList();
            }
            this.f12286E.add(x72Var);
        }
        m9175m();
        return this;
    }

    @Override // p000.AbstractC1096zg
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final t72 mo7449a(AbstractC1096zg abstractC1096zg) {
        f40.m2927e(abstractC1096zg);
        return (t72) super.mo7449a(abstractC1096zg);
    }

    /* JADX INFO: renamed from: y */
    public final t72 m7453y(t72 t72Var) {
        PackageInfo packageInfo;
        Context context = this.f12292y;
        t72 t72Var2 = (t72) t72Var.m9179q(context.getTheme());
        ConcurrentHashMap concurrentHashMap = AbstractC1089z9.f15312a;
        String packageName = context.getPackageName();
        ConcurrentHashMap concurrentHashMap2 = AbstractC1089z9.f15312a;
        na1 na1Var = (na1) concurrentHashMap2.get(packageName);
        if (na1Var == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
                packageInfo = null;
            }
            xs1 xs1Var = new xs1(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
            na1 na1Var2 = (na1) concurrentHashMap2.putIfAbsent(packageName, xs1Var);
            na1Var = na1Var2 == null ? xs1Var : na1Var2;
        }
        return (t72) t72Var2.m9177o(new C0713p5(context.getResources().getConfiguration().uiMode & 48, na1Var));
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
    /* JADX INFO: renamed from: z */
    public final r72 m7454z(Object obj, dp2 dp2Var, u72 u72Var, nw0 nw0Var, oz1 oz1Var, int i, int i2, AbstractC1096zg abstractC1096zg) {
        u72 u72Var2;
        u72 qg0Var;
        AbstractC1096zg abstractC1096zg2;
        r72 lh2Var;
        oz1 oz1Var2;
        if (this.f12288G != null) {
            qg0Var = new qg0(obj, u72Var);
            u72Var2 = qg0Var;
        } else {
            u72Var2 = null;
            qg0Var = u72Var;
        }
        t72 t72Var = this.f12287F;
        if (t72Var == null) {
            Context context = this.f12292y;
            ey0 ey0Var = this.f12283B;
            abstractC1096zg2 = abstractC1096zg;
            lh2Var = new lh2(context, ey0Var, obj, this.f12285D, this.f12282A, abstractC1096zg2, i, i2, oz1Var, dp2Var, this.f12286E, qg0Var, ey0Var.f3710g, nw0Var.f8715a);
        } else {
            if (this.f12291J) {
                C0933v1.m7860g("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
                return null;
            }
            nw0 nw0Var2 = t72Var.f12289H ? nw0Var : t72Var.f12284C;
            if (AbstractC1096zg.m9165g(t72Var.f15467a, 8)) {
                oz1Var2 = this.f12287F.f15469c;
            } else {
                int iOrdinal = oz1Var.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    oz1Var2 = oz1.f10032a;
                } else if (iOrdinal == 2) {
                    oz1Var2 = oz1.f10033b;
                } else {
                    if (iOrdinal != 3) {
                        pt1.m6580n(this.f15469c, "unknown priority: ");
                        return null;
                    }
                    oz1Var2 = oz1.f10034c;
                }
            }
            oz1 oz1Var3 = oz1Var2;
            t72 t72Var2 = this.f12287F;
            int i3 = t72Var2.f15474n;
            int i4 = t72Var2.f15473m;
            if (iw2.m4229A(i, i2)) {
                t72 t72Var3 = this.f12287F;
                if (!iw2.m4229A(t72Var3.f15474n, t72Var3.f15473m)) {
                    i3 = abstractC1096zg.f15474n;
                    i4 = abstractC1096zg.f15473m;
                }
            }
            int i5 = i4;
            int i6 = i3;
            uq2 uq2Var = new uq2(obj, qg0Var);
            Context context2 = this.f12292y;
            ey0 ey0Var2 = this.f12283B;
            lh2 lh2Var2 = new lh2(context2, ey0Var2, obj, this.f12285D, this.f12282A, abstractC1096zg, i, i2, oz1Var, dp2Var, this.f12286E, uq2Var, ey0Var2.f3710g, nw0Var.f8715a);
            this.f12291J = true;
            t72 t72Var4 = this.f12287F;
            r72 r72VarM7454z = t72Var4.m7454z(obj, dp2Var, uq2Var, nw0Var2, oz1Var3, i6, i5, t72Var4);
            this.f12291J = false;
            uq2Var.f12950c = lh2Var2;
            uq2Var.f12951d = r72VarM7454z;
            abstractC1096zg2 = abstractC1096zg;
            lh2Var = uq2Var;
        }
        if (u72Var2 == null) {
            return lh2Var;
        }
        t72 t72Var5 = this.f12288G;
        int i7 = t72Var5.f15474n;
        int i8 = t72Var5.f15473m;
        if (iw2.m4229A(i, i2)) {
            t72 t72Var6 = this.f12288G;
            if (!iw2.m4229A(t72Var6.f15474n, t72Var6.f15473m)) {
                i7 = abstractC1096zg2.f15474n;
                i8 = abstractC1096zg2.f15473m;
            }
        }
        t72 t72Var7 = this.f12288G;
        qg0 qg0Var2 = u72Var2;
        r72 r72VarM7454z2 = t72Var7.m7454z(obj, dp2Var, qg0Var2, t72Var7.f12284C, t72Var7.f15469c, i7, i8, t72Var7);
        qg0Var2.f10903c = lh2Var;
        qg0Var2.f10904d = r72VarM7454z2;
        return qg0Var2;
    }
}
