package p000;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ej2 {

    /* JADX INFO: renamed from: a */
    public int f3526a;

    /* JADX INFO: renamed from: b */
    public int f3527b;

    /* JADX INFO: renamed from: c */
    public boolean f3528c;

    /* JADX INFO: renamed from: d */
    public boolean f3529d;

    /* JADX INFO: renamed from: e */
    public boolean f3530e;

    /* JADX INFO: renamed from: f */
    public int[] f3531f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ StaggeredGridLayoutManager f3532g;

    public ej2(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f3532g = staggeredGridLayoutManager;
        m2741a();
    }

    /* JADX INFO: renamed from: a */
    public final void m2741a() {
        this.f3526a = -1;
        this.f3527b = Integer.MIN_VALUE;
        this.f3528c = false;
        this.f3529d = false;
        this.f3530e = false;
        int[] iArr = this.f3531f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
