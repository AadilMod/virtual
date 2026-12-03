package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: ta */
/* JADX INFO: loaded from: classes.dex */
public final class C0868ta implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: a */
    public int f12314a;

    /* JADX INFO: renamed from: b */
    public int f12315b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f12316c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0942va f12317d;

    public C0868ta(C0942va c0942va) {
        this.f12317d = c0942va;
        this.f12314a = c0942va.f277c - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f12316c) {
            C0933v1.m7860g("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.f12315b;
            C0942va c0942va = this.f12317d;
            if (mb1.m5298b(key, c0942va.m213g(i)) && mb1.m5298b(entry.getValue(), c0942va.m217k(this.f12315b))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f12316c) {
            return this.f12317d.m213g(this.f12315b);
        }
        C0933v1.m7860g("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f12316c) {
            return this.f12317d.m217k(this.f12315b);
        }
        C0933v1.m7860g("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12315b < this.f12314a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f12316c) {
            C0933v1.m7860g("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.f12315b;
        C0942va c0942va = this.f12317d;
        Object objM213g = c0942va.m213g(i);
        Object objM217k = c0942va.m217k(this.f12315b);
        return (objM213g == null ? 0 : objM213g.hashCode()) ^ (objM217k != null ? objM217k.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            p41.m6411k();
            return null;
        }
        this.f12315b++;
        this.f12316c = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f12316c) {
            throw new IllegalStateException();
        }
        this.f12317d.mo215i(this.f12315b);
        this.f12315b--;
        this.f12314a--;
        this.f12316c = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f12316c) {
            return this.f12317d.mo216j(this.f12315b, obj);
        }
        C0933v1.m7860g("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
