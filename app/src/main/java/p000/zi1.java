package p000;

import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class zi1 extends AbstractC0819s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ if2 f15549a;

    public zi1(if2 if2Var) {
        this.f15549a = if2Var;
    }

    @Override // p000.AbstractC0819s, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof wi1) {
            return super.contains((wi1) obj);
        }
        return false;
    }

    @Override // p000.AbstractC0819s
    /* JADX INFO: renamed from: d */
    public final int mo3669d() {
        return ((Matcher) this.f15549a.f5506b).groupCount() + 1;
    }

    @Override // p000.AbstractC0819s, java.util.Collection
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ls2(new f70(new C0417hb(new t61(0, size() - 1, 1), 1), new C0782r(this, 10), 3));
    }

    /* JADX INFO: renamed from: q */
    public final wi1 m9215q(int i) {
        Matcher matcher = (Matcher) this.f15549a.f5506b;
        t61 t61VarM3340G = gf2.m3340G(matcher.start(i), matcher.end(i));
        if (t61VarM3340G.f11380a < 0) {
            return null;
        }
        String strGroup = matcher.group(i);
        strGroup.getClass();
        return new wi1(strGroup, t61VarM3340G);
    }
}
