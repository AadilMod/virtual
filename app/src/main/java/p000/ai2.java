package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ai2 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f285a = -1;

    /* JADX INFO: renamed from: b */
    public boolean f286b;

    /* JADX INFO: renamed from: c */
    public Iterator f287c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ wh2 f288d;

    public ai2(wh2 wh2Var) {
        this.f288d = wh2Var;
    }

    /* JADX INFO: renamed from: a */
    public final Iterator m229a() {
        if (this.f287c == null) {
            this.f287c = this.f288d.f13892b.entrySet().iterator();
        }
        return this.f287c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f285a + 1;
        wh2 wh2Var = this.f288d;
        return i < wh2Var.f13891a.size() || (!wh2Var.f13892b.isEmpty() && m229a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f286b = true;
        int i = this.f285a + 1;
        this.f285a = i;
        wh2 wh2Var = this.f288d;
        return i < wh2Var.f13891a.size() ? (Map.Entry) wh2Var.f13891a.get(this.f285a) : (Map.Entry) m229a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f286b) {
            C0933v1.m7860g("remove() was called before next()");
            return;
        }
        this.f286b = false;
        int i = wh2.f13890f;
        wh2 wh2Var = this.f288d;
        wh2Var.m8265c();
        if (this.f285a >= wh2Var.f13891a.size()) {
            m229a().remove();
            return;
        }
        int i2 = this.f285a;
        this.f285a = i2 - 1;
        wh2Var.m8270i(i2);
    }
}
