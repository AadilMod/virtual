package p000;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class wp2 extends f40 {

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Context f14011s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ TextPaint f14012t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ f40 f14013u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ xp2 f14014v;

    public wp2(xp2 xp2Var, Context context, TextPaint textPaint, f40 f40Var) {
        this.f14014v = xp2Var;
        this.f14011s = context;
        this.f14012t = textPaint;
        this.f14013u = f40Var;
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: q */
    public final void mo2970q(int i) {
        this.f14013u.mo2970q(i);
    }

    @Override // p000.f40
    /* JADX INFO: renamed from: r */
    public final void mo2971r(Typeface typeface, boolean z) {
        this.f14014v.m8630e(this.f14011s, this.f14012t, typeface);
        this.f14013u.mo2971r(typeface, z);
    }
}
