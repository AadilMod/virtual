package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.io.InputStream;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class w10 implements fo1, q90, ie0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13676a;

    /* JADX INFO: renamed from: b */
    public Context f13677b;

    public w10(Context context) {
        this.f13676a = 2;
        this.f13677b = context.getApplicationContext();
    }

    @Override // p000.q90
    /* JADX INFO: renamed from: a */
    public Class mo5575a() {
        return Drawable.class;
    }

    @Override // p000.q90
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo5576b(Object obj) {
    }

    @Override // p000.q90
    /* JADX INFO: renamed from: c */
    public Object mo5577c(int i, Resources.Theme theme, Resources resources) {
        Context context = this.f13677b;
        return yx0.m8968i(context, context, i, theme);
    }

    @Override // p000.ie0
    /* JADX INFO: renamed from: d */
    public void mo3136d(dy0 dy0Var) {
        ThreadFactoryC0583lv threadFactoryC0583lv = new ThreadFactoryC0583lv("EmojiCompatInitializer");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), threadFactoryC0583lv);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC0563lb(this, dy0Var, threadPoolExecutor, 10));
    }

    /* JADX INFO: renamed from: e */
    public x10 m8118e() {
        Context context = this.f13677b;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        x10 x10Var = new x10();
        x10Var.f14192a = cc0.m1374a(iw2.f5851e);
        int i = 1;
        C1078yz c1078yz = new C1078yz(context, 1);
        x10Var.f14193b = c1078yz;
        int i2 = 0;
        x10Var.f14194c = cc0.m1374a(new in1(c1078yz, new C1078yz(c1078yz, 0), i2));
        C1078yz c1078yz2 = x10Var.f14193b;
        x10Var.f14195d = new hh0(c1078yz2, 1);
        f12 f12VarM1374a = cc0.m1374a(new in1(x10Var.f14195d, cc0.m1374a(new hh0(c1078yz2, 0)), i));
        x10Var.f14196e = f12VarM1374a;
        oh0 oh0Var = new oh0(i);
        C1078yz c1078yz3 = x10Var.f14193b;
        md2 md2Var = new md2(c1078yz3, f12VarM1374a, oh0Var, i2);
        f12 f12Var = x10Var.f14192a;
        f12 f12Var2 = x10Var.f14194c;
        x10Var.f14197f = cc0.m1374a(new md2(new s50(f12Var, f12Var2, md2Var, f12VarM1374a, f12VarM1374a), new nv2(c1078yz3, f12Var2, f12VarM1374a, md2Var, f12Var, f12VarM1374a, f12VarM1374a), new t33(f12Var, f12VarM1374a, md2Var, f12VarM1374a), i));
        return x10Var;
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        switch (this.f13676a) {
            case 1:
                return new C0526kb(this.f13677b, this);
            default:
                return new C0526kb(this.f13677b, if2Var.m4066j(Integer.class, InputStream.class));
        }
    }

    public /* synthetic */ w10(Context context, int i) {
        this.f13676a = i;
        this.f13677b = context;
    }

    public /* synthetic */ w10() {
        this.f13676a = 0;
    }
}
