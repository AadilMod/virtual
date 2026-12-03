package p000;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: zg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1096zg implements Cloneable {

    /* JADX INFO: renamed from: a */
    public int f15467a;

    /* JADX INFO: renamed from: d */
    public int f15470d;

    /* JADX INFO: renamed from: e */
    public int f15471e;

    /* JADX INFO: renamed from: p */
    public boolean f15476p;

    /* JADX INFO: renamed from: t */
    public boolean f15480t;

    /* JADX INFO: renamed from: u */
    public Resources.Theme f15481u;

    /* JADX INFO: renamed from: v */
    public boolean f15482v;

    /* JADX INFO: renamed from: x */
    public boolean f15484x;

    /* JADX INFO: renamed from: b */
    public t90 f15468b = t90.f12309d;

    /* JADX INFO: renamed from: c */
    public oz1 f15469c = oz1.f10034c;

    /* JADX INFO: renamed from: f */
    public boolean f15472f = true;

    /* JADX INFO: renamed from: m */
    public int f15473m = -1;

    /* JADX INFO: renamed from: n */
    public int f15474n = -1;

    /* JADX INFO: renamed from: o */
    public na1 f15475o = mf0.f7753b;

    /* JADX INFO: renamed from: q */
    public xu1 f15477q = new xu1();

    /* JADX INFO: renamed from: r */
    public C0353fl f15478r = new C0353fl(0);

    /* JADX INFO: renamed from: s */
    public Class f15479s = Object.class;

    /* JADX INFO: renamed from: w */
    public boolean f15483w = true;

    /* JADX INFO: renamed from: g */
    public static boolean m9165g(int i, int i2) {
        return (i & i2) != 0;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1096zg mo7449a(AbstractC1096zg abstractC1096zg) {
        if (this.f15482v) {
            return clone().mo7449a(abstractC1096zg);
        }
        int i = abstractC1096zg.f15467a;
        if (m9165g(abstractC1096zg.f15467a, 1048576)) {
            this.f15484x = abstractC1096zg.f15484x;
        }
        if (m9165g(abstractC1096zg.f15467a, 4)) {
            this.f15468b = abstractC1096zg.f15468b;
        }
        if (m9165g(abstractC1096zg.f15467a, 8)) {
            this.f15469c = abstractC1096zg.f15469c;
        }
        if (m9165g(abstractC1096zg.f15467a, 16)) {
            this.f15470d = 0;
            this.f15467a &= -33;
        }
        if (m9165g(abstractC1096zg.f15467a, 32)) {
            this.f15470d = abstractC1096zg.f15470d;
            this.f15467a &= -17;
        }
        if (m9165g(abstractC1096zg.f15467a, 64)) {
            this.f15471e = 0;
            this.f15467a &= -129;
        }
        if (m9165g(abstractC1096zg.f15467a, 128)) {
            this.f15471e = abstractC1096zg.f15471e;
            this.f15467a &= -65;
        }
        if (m9165g(abstractC1096zg.f15467a, 256)) {
            this.f15472f = abstractC1096zg.f15472f;
        }
        if (m9165g(abstractC1096zg.f15467a, 512)) {
            this.f15474n = abstractC1096zg.f15474n;
            this.f15473m = abstractC1096zg.f15473m;
        }
        if (m9165g(abstractC1096zg.f15467a, 1024)) {
            this.f15475o = abstractC1096zg.f15475o;
        }
        if (m9165g(abstractC1096zg.f15467a, 4096)) {
            this.f15479s = abstractC1096zg.f15479s;
        }
        if (m9165g(abstractC1096zg.f15467a, 8192)) {
            this.f15467a &= -16385;
        }
        if (m9165g(abstractC1096zg.f15467a, 16384)) {
            this.f15467a &= -8193;
        }
        if (m9165g(abstractC1096zg.f15467a, 32768)) {
            this.f15481u = abstractC1096zg.f15481u;
        }
        if (m9165g(abstractC1096zg.f15467a, 131072)) {
            this.f15476p = abstractC1096zg.f15476p;
        }
        if (m9165g(abstractC1096zg.f15467a, 2048)) {
            this.f15478r.putAll(abstractC1096zg.f15478r);
            this.f15483w = abstractC1096zg.f15483w;
        }
        this.f15467a |= abstractC1096zg.f15467a;
        this.f15477q.f14589b.mo214h(abstractC1096zg.f15477q.f14589b);
        m9175m();
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC1096zg clone() {
        try {
            AbstractC1096zg abstractC1096zg = (AbstractC1096zg) super.clone();
            xu1 xu1Var = new xu1();
            abstractC1096zg.f15477q = xu1Var;
            xu1Var.f14589b.mo214h(this.f15477q.f14589b);
            C0353fl c0353fl = new C0353fl(0);
            abstractC1096zg.f15478r = c0353fl;
            c0353fl.putAll(this.f15478r);
            abstractC1096zg.f15480t = false;
            abstractC1096zg.f15482v = false;
            return abstractC1096zg;
        } catch (CloneNotSupportedException e) {
            qm0.m6797h(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC1096zg m9166c(Class cls) {
        if (this.f15482v) {
            return clone().m9166c(cls);
        }
        this.f15479s = cls;
        this.f15467a |= 4096;
        m9175m();
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1096zg m9167d(t90 t90Var) {
        if (this.f15482v) {
            return clone().m9167d(t90Var);
        }
        this.f15468b = t90Var;
        this.f15467a |= 4;
        m9175m();
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1096zg m9168e(int i) {
        if (this.f15482v) {
            return clone().m9168e(i);
        }
        this.f15470d = i;
        this.f15467a = (this.f15467a | 32) & (-17);
        m9175m();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC1096zg) {
            return m9169f((AbstractC1096zg) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m9169f(AbstractC1096zg abstractC1096zg) {
        abstractC1096zg.getClass();
        return Float.compare(1.0f, 1.0f) == 0 && this.f15470d == abstractC1096zg.f15470d && this.f15471e == abstractC1096zg.f15471e && this.f15472f == abstractC1096zg.f15472f && this.f15473m == abstractC1096zg.f15473m && this.f15474n == abstractC1096zg.f15474n && this.f15476p == abstractC1096zg.f15476p && this.f15468b.equals(abstractC1096zg.f15468b) && this.f15469c == abstractC1096zg.f15469c && this.f15477q.equals(abstractC1096zg.f15477q) && this.f15478r.equals(abstractC1096zg.f15478r) && this.f15479s.equals(abstractC1096zg.f15479s) && this.f15475o.equals(abstractC1096zg.f15475o) && iw2.m4255d(this.f15481u, abstractC1096zg.f15481u);
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC1096zg m9170h(gc0 gc0Var, AbstractC0607mi abstractC0607mi) {
        if (this.f15482v) {
            return clone().m9170h(gc0Var, abstractC0607mi);
        }
        m9176n(gc0.f4439g, gc0Var);
        return m9181s(abstractC0607mi, false);
    }

    public int hashCode() {
        return iw2.m4274y(iw2.m4274y(iw2.m4274y(iw2.m4274y(iw2.m4274y(iw2.m4274y(iw2.m4274y(iw2.m4273x(0, iw2.m4273x(0, iw2.m4273x(1, iw2.m4273x(this.f15476p ? 1 : 0, iw2.m4273x(this.f15474n, iw2.m4273x(this.f15473m, iw2.m4273x(this.f15472f ? 1 : 0, iw2.m4274y(iw2.m4273x(0, iw2.m4274y(iw2.m4273x(this.f15471e, iw2.m4274y(iw2.m4273x(this.f15470d, iw2.m4273x(Float.floatToIntBits(1.0f), 17)), null)), null)), null)))))))), this.f15468b), this.f15469c), this.f15477q), this.f15478r), this.f15479s), this.f15475o), this.f15481u);
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC1096zg m9171i(int i, int i2) {
        if (this.f15482v) {
            return clone().m9171i(i, i2);
        }
        this.f15474n = i;
        this.f15473m = i2;
        this.f15467a |= 512;
        m9175m();
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC1096zg m9172j(int i) {
        if (this.f15482v) {
            return clone().m9172j(i);
        }
        this.f15471e = i;
        this.f15467a = (this.f15467a | 128) & (-65);
        m9175m();
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC1096zg m9173k() {
        if (this.f15482v) {
            return clone().m9173k();
        }
        this.f15469c = oz1.f10035d;
        this.f15467a |= 8;
        m9175m();
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC1096zg m9174l(uu1 uu1Var) {
        if (this.f15482v) {
            return clone().m9174l(uu1Var);
        }
        this.f15477q.f14589b.remove(uu1Var);
        m9175m();
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final void m9175m() {
        if (this.f15480t) {
            C0933v1.m7860g("You cannot modify locked T, consider clone()");
        }
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC1096zg m9176n(uu1 uu1Var, Object obj) {
        if (this.f15482v) {
            return clone().m9176n(uu1Var, obj);
        }
        f40.m2927e(uu1Var);
        f40.m2927e(obj);
        this.f15477q.f14589b.put(uu1Var, obj);
        m9175m();
        return this;
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC1096zg m9177o(na1 na1Var) {
        if (this.f15482v) {
            return clone().m9177o(na1Var);
        }
        this.f15475o = na1Var;
        this.f15467a |= 1024;
        m9175m();
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC1096zg m9178p() {
        if (this.f15482v) {
            return clone().m9178p();
        }
        this.f15472f = false;
        this.f15467a |= 256;
        m9175m();
        return this;
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC1096zg m9179q(Resources.Theme theme) {
        if (this.f15482v) {
            return clone().m9179q(theme);
        }
        this.f15481u = theme;
        int i = this.f15467a;
        if (theme != null) {
            this.f15467a = i | 32768;
            return m9176n(o82.f8894b, theme);
        }
        this.f15467a = (-32769) & i;
        return m9174l(o82.f8894b);
    }

    /* JADX INFO: renamed from: r */
    public final AbstractC1096zg m9180r(C0320ep c0320ep) {
        gc0 gc0Var = gc0.f4435c;
        if (this.f15482v) {
            return clone().m9180r(c0320ep);
        }
        m9176n(gc0.f4439g, gc0Var);
        return m9181s(c0320ep, true);
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC1096zg m9181s(hs2 hs2Var, boolean z) {
        if (this.f15482v) {
            return clone().m9181s(hs2Var, z);
        }
        lc0 lc0Var = new lc0(hs2Var, z);
        m9182t(Bitmap.class, hs2Var, z);
        m9182t(Drawable.class, lc0Var, z);
        m9182t(BitmapDrawable.class, lc0Var, z);
        m9182t(jx0.class, new lx0(hs2Var), z);
        m9175m();
        return this;
    }

    /* JADX INFO: renamed from: t */
    public final AbstractC1096zg m9182t(Class cls, hs2 hs2Var, boolean z) {
        if (this.f15482v) {
            return clone().m9182t(cls, hs2Var, z);
        }
        f40.m2927e(hs2Var);
        this.f15478r.put(cls, hs2Var);
        int i = this.f15467a;
        this.f15467a = 67584 | i;
        this.f15483w = false;
        if (z) {
            this.f15467a = i | 198656;
            this.f15476p = true;
        }
        m9175m();
        return this;
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC1096zg m9183u(hs2... hs2VarArr) {
        if (hs2VarArr.length > 1) {
            return m9181s(new fp1(hs2VarArr), true);
        }
        if (hs2VarArr.length == 1) {
            return m9181s(hs2VarArr[0], true);
        }
        m9175m();
        return this;
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC1096zg m9184v() {
        if (this.f15482v) {
            return clone().m9184v();
        }
        this.f15484x = true;
        this.f15467a |= 1048576;
        m9175m();
        return this;
    }
}
