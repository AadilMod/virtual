package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class vf2 extends bg2 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f13357c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Matrix f13358d;

    public vf2(ArrayList arrayList, Matrix matrix) {
        this.f13357c = arrayList;
        this.f13358d = matrix;
    }

    @Override // p000.bg2
    /* JADX INFO: renamed from: a */
    public final void mo1044a(Matrix matrix, qf2 qf2Var, int i, Canvas canvas) {
        ArrayList arrayList = this.f13357c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((bg2) obj).mo1044a(this.f13358d, qf2Var, i, canvas);
        }
    }
}
