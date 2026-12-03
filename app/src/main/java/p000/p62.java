package p000;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p62 extends y31 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ q62 f10176c;

    public p62(q62 q62Var) {
        this.f10176c = q62Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        q62 q62Var = this.f10176c;
        wx0.m8387k(i, q62Var.f10735e);
        Object[] objArr = q62Var.f10734d;
        int i2 = i * 2;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10176c.f10735e;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: u */
    public final boolean mo5812u() {
        return true;
    }
}
