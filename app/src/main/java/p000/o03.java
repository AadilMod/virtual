package p000;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class o03 {
    /* JADX INFO: renamed from: a */
    public static void m5753a(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    /* JADX INFO: renamed from: b */
    public static void m5754b(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    /* JADX INFO: renamed from: c */
    public static void m5755c(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
