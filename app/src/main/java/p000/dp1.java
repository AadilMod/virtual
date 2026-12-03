package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class dp1 implements h20, g20 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f3124a;

    /* JADX INFO: renamed from: b */
    public final my1 f3125b;

    /* JADX INFO: renamed from: c */
    public int f3126c;

    /* JADX INFO: renamed from: d */
    public oz1 f3127d;

    /* JADX INFO: renamed from: e */
    public g20 f3128e;

    /* JADX INFO: renamed from: f */
    public List f3129f;

    /* JADX INFO: renamed from: m */
    public boolean f3130m;

    public dp1(ArrayList arrayList, my1 my1Var) {
        this.f3125b = my1Var;
        if (arrayList.isEmpty()) {
            pt1.m6581o("Must not be empty.");
            throw null;
        }
        this.f3124a = arrayList;
        this.f3126c = 0;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: a */
    public final Class mo249a() {
        return ((h20) this.f3124a.get(0)).mo249a();
    }

    /* JADX INFO: renamed from: b */
    public final void m2340b() {
        if (this.f3130m) {
            return;
        }
        if (this.f3126c < this.f3124a.size() - 1) {
            this.f3126c++;
            mo251e(this.f3127d, this.f3128e);
        } else {
            f40.m2927e(this.f3129f);
            this.f3128e.mo877c(new hy0("Fetch failed", new ArrayList(this.f3129f)));
        }
    }

    @Override // p000.g20
    /* JADX INFO: renamed from: c */
    public final void mo877c(Exception exc) {
        List list = this.f3129f;
        f40.m2929f(list, "Argument must not be null");
        list.add(exc);
        m2340b();
    }

    @Override // p000.h20
    public final void cancel() {
        this.f3130m = true;
        ArrayList arrayList = this.f3124a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((h20) obj).cancel();
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: d */
    public final void mo250d() {
        List list = this.f3129f;
        if (list != null) {
            this.f3125b.mo5507c(list);
        }
        this.f3129f = null;
        ArrayList arrayList = this.f3124a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((h20) obj).mo250d();
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: e */
    public final void mo251e(oz1 oz1Var, g20 g20Var) {
        this.f3127d = oz1Var;
        this.f3128e = g20Var;
        this.f3129f = (List) this.f3125b.mo5508f();
        ((h20) this.f3124a.get(this.f3126c)).mo251e(oz1Var, this);
        if (this.f3130m) {
            cancel();
        }
    }

    @Override // p000.g20
    /* JADX INFO: renamed from: f */
    public final void mo878f(Object obj) {
        if (obj != null) {
            this.f3128e.mo878f(obj);
        } else {
            m2340b();
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: g */
    public final int mo252g() {
        return ((h20) this.f3124a.get(0)).mo252g();
    }
}
