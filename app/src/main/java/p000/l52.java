package p000;

import android.util.Log;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class l52 {

    /* JADX INFO: renamed from: a */
    public int f7080a;

    /* JADX INFO: renamed from: b */
    public int f7081b;

    /* JADX INFO: renamed from: c */
    public int f7082c;

    /* JADX INFO: renamed from: d */
    public int f7083d;

    /* JADX INFO: renamed from: e */
    public Interpolator f7084e;

    /* JADX INFO: renamed from: f */
    public boolean f7085f;

    /* JADX INFO: renamed from: g */
    public int f7086g;

    /* JADX INFO: renamed from: a */
    public final void m4963a(RecyclerView recyclerView) {
        int i = this.f7083d;
        if (i >= 0) {
            this.f7083d = -1;
            recyclerView.m505K(i);
            this.f7085f = false;
            return;
        }
        if (!this.f7085f) {
            this.f7086g = 0;
            return;
        }
        Interpolator interpolator = this.f7084e;
        if (interpolator != null && this.f7082c < 1) {
            C0933v1.m7860g("If you provide an interpolator, you must set a positive duration");
            return;
        }
        int i2 = this.f7082c;
        if (i2 < 1) {
            C0933v1.m7860g("Scroll duration must be a positive number");
            return;
        }
        recyclerView.f770j0.m6418b(this.f7080a, this.f7081b, i2, interpolator);
        int i3 = this.f7086g + 1;
        this.f7086g = i3;
        if (i3 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f7085f = false;
    }
}
