package p000;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class x31 extends y31 {

    /* JADX INFO: renamed from: c */
    public final transient int f14221c;

    /* JADX INFO: renamed from: d */
    public final transient int f14222d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ y31 f14223e;

    public x31(y31 y31Var, int i, int i2) {
        this.f14223e = y31Var;
        this.f14221c = i;
        this.f14222d = i2;
    }

    @Override // p000.y31, java.util.List
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final y31 subList(int i, int i2) {
        wx0.m8390n(i, i2, this.f14222d);
        int i3 = this.f14221c;
        return this.f14223e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        wx0.m8387k(i, this.f14222d);
        return this.f14223e.get(i + this.f14221c);
    }

    @Override // p000.y31, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // p000.y31, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: q */
    public final Object[] mo5809q() {
        return this.f14223e.mo5809q();
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: s */
    public final int mo5810s() {
        return this.f14223e.mo5811t() + this.f14221c + this.f14222d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14222d;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: t */
    public final int mo5811t() {
        return this.f14223e.mo5811t() + this.f14221c;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: u */
    public final boolean mo5812u() {
        return true;
    }

    @Override // p000.y31, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
