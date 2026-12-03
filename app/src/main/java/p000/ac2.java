package p000;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ac2 implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public final Object f176a;

    /* JADX INFO: renamed from: b */
    public final Object f177b;

    /* JADX INFO: renamed from: c */
    public ac2 f178c;

    /* JADX INFO: renamed from: d */
    public ac2 f179d;

    public ac2(Object obj, Object obj2) {
        this.f176a = obj;
        this.f177b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ac2)) {
            return false;
        }
        ac2 ac2Var = (ac2) obj;
        return this.f176a.equals(ac2Var.f176a) && this.f177b.equals(ac2Var.f177b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f176a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f177b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f177b.hashCode() ^ this.f176a.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f176a + "=" + this.f177b;
    }
}
