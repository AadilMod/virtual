package p000;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes.dex */
public final class yd2 {

    /* JADX INFO: renamed from: a */
    public final xd2 f14913a;

    public yd2(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f14913a = new wd2(nestedScrollView);
        } else {
            this.f14913a = new vh1(9);
        }
    }
}
