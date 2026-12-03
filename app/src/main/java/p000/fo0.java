package p000;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class fo0 implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f4078a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ go0 f4079b;

    public fo0(go0 go0Var, View view) {
        this.f4079b = go0Var;
        this.f4078a = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        iw2.m4270u().post(new RunnableC0592m3(22, this, this));
    }
}
