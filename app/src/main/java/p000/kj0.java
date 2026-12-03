package p000;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class kj0 extends dc2 {

    /* JADX INFO: renamed from: e */
    public final HashMap f6804e = new HashMap();

    @Override // p000.dc2
    /* JADX INFO: renamed from: a */
    public final ac2 mo2216a(Object obj) {
        return (ac2) this.f6804e.get(obj);
    }

    @Override // p000.dc2
    /* JADX INFO: renamed from: d */
    public final Object mo2217d(Object obj) {
        Object objMo2217d = super.mo2217d(obj);
        this.f6804e.remove(obj);
        return objMo2217d;
    }
}
