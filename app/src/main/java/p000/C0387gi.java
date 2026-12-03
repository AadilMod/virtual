package p000;

import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: renamed from: gi */
/* JADX INFO: loaded from: classes.dex */
public final class C0387gi implements w82, fo1 {

    /* JADX INFO: renamed from: a */
    public final Resources f4526a;

    public /* synthetic */ C0387gi(Resources resources) {
        this.f4526a = resources;
    }

    @Override // p000.w82
    /* JADX INFO: renamed from: m */
    public j82 mo3393m(j82 j82Var, xu1 xu1Var) {
        if (j82Var == null) {
            return null;
        }
        return new C0570li(this.f4526a, j82Var);
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        return new C0526kb(this.f4526a, if2Var.m4066j(Uri.class, InputStream.class));
    }
}
