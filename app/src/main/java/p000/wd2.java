package p000;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes.dex */
public final class wd2 implements xd2 {

    /* JADX INFO: renamed from: a */
    public final ScrollFeedbackProvider f13841a;

    public wd2(NestedScrollView nestedScrollView) {
        this.f13841a = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // p000.xd2
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.f13841a.onScrollLimit(i, i2, i3, z);
    }

    @Override // p000.xd2
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.f13841a.onScrollProgress(i, i2, i3, i4);
    }
}
