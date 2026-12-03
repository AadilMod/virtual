package p000;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes.dex */
public final class ug3 extends lg3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ xg3 f12796e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug3(xg3 xg3Var) {
        super(1);
        this.f12796e = xg3Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        yg3 yg3Var = this.f12796e.f14404f;
        return new AbstractMap.SimpleImmutableEntry(yg3Var.f14966c.f6792n.get(i), yg3Var.f14967d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12796e.f14404f.f14967d.size();
    }
}
