package p000;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class og3 {

    /* JADX INFO: renamed from: a */
    public volatile int f9035a;

    /* JADX INFO: renamed from: b */
    public final te3 f9036b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f9037c;

    public og3(hm0 hm0Var) {
        hm0Var.m3763b();
        Context context = hm0Var.f5066a;
        te3 te3Var = new te3(hm0Var);
        this.f9037c = false;
        this.f9035a = 0;
        this.f9036b = te3Var;
        ComponentCallbacks2C0835sf.m7269b((Application) context.getApplicationContext());
        ComponentCallbacks2C0835sf.f11937e.m7270a(new u53(this, 1));
    }
}
