package p000;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class zf2 extends ag2 {

    /* JADX INFO: renamed from: b */
    public float f15464b;

    /* JADX INFO: renamed from: c */
    public float f15465c;

    @Override // p000.ag2
    /* JADX INFO: renamed from: a */
    public final void mo203a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f269a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f15464b, this.f15465c);
        path.transform(matrix);
    }
}
