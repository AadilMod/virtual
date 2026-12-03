package p000;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w81 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13776a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ y81 f13777b;

    public /* synthetic */ w81(y81 y81Var, int i) {
        this.f13776a = i;
        this.f13777b = y81Var;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        int i = this.f13776a;
        y81 y81Var = this.f13777b;
        switch (i) {
            case 0:
                C0623my c0623my = (C0623my) obj;
                c0623my.getClass();
                Log.w(y52.m8739a(y81.class).m7339b(), "CorruptionException in " + y81Var.f14787a + " DataStore running in process " + Process.myPid(), c0623my);
                return new mp1(true);
            default:
                Context context = (Context) obj;
                context.getClass();
                String str = y81Var.f14787a;
                LinkedHashSet linkedHashSet = ig2.f5525a;
                linkedHashSet.getClass();
                return AbstractC0694on.m6243i(new gg2(context, str, jg2.f6178a, new c30(linkedHashSet, null, 2), new hg2(3, null)));
        }
    }
}
