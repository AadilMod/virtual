package p000;

import android.content.res.Resources;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class p90 implements h20 {

    /* JADX INFO: renamed from: a */
    public final Resources.Theme f10223a;

    /* JADX INFO: renamed from: b */
    public final Resources f10224b;

    /* JADX INFO: renamed from: c */
    public final q90 f10225c;

    /* JADX INFO: renamed from: d */
    public final int f10226d;

    /* JADX INFO: renamed from: e */
    public Object f10227e;

    public p90(Resources.Theme theme, Resources resources, q90 q90Var, int i) {
        this.f10223a = theme;
        this.f10224b = resources;
        this.f10225c = q90Var;
        this.f10226d = i;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: a */
    public final Class mo249a() {
        return this.f10225c.mo5575a();
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: d */
    public final void mo250d() {
        Object obj = this.f10227e;
        if (obj != null) {
            try {
                this.f10225c.mo5576b(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: e */
    public final void mo251e(oz1 oz1Var, g20 g20Var) {
        try {
            Object objMo5577c = this.f10225c.mo5577c(this.f10226d, this.f10223a, this.f10224b);
            this.f10227e = objMo5577c;
            g20Var.mo878f(objMo5577c);
        } catch (Resources.NotFoundException e) {
            g20Var.mo877c(e);
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: g */
    public final int mo252g() {
        return 1;
    }

    @Override // p000.h20
    public final void cancel() {
    }
}
