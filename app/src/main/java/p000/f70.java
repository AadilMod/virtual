package p000;

import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f70 implements qe2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3810a;

    /* JADX INFO: renamed from: b */
    public final Object f3811b;

    /* JADX INFO: renamed from: c */
    public final Object f3812c;

    public f70(File file) {
        this.f3810a = 1;
        file.getClass();
        this.f3811b = file;
        this.f3812c = vl0.f13410a;
    }

    @Override // p000.qe2
    public final Iterator iterator() {
        switch (this.f3810a) {
            case 0:
                return new e70(this);
            case 1:
                return new tl0(this);
            case 2:
                return new mw0(this);
            default:
                return new ls2(this);
        }
    }

    public /* synthetic */ f70(Object obj, vt0 vt0Var, int i) {
        this.f3810a = i;
        this.f3811b = obj;
        this.f3812c = vt0Var;
    }

    public f70(CharSequence charSequence, ju0 ju0Var) {
        this.f3810a = 0;
        charSequence.getClass();
        this.f3811b = charSequence;
        this.f3812c = ju0Var;
    }
}
