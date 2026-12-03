package p000;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: w1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0970w1 extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    public final int f13673a;

    /* JADX INFO: renamed from: b */
    public final C0517k2 f13674b;

    /* JADX INFO: renamed from: c */
    public final int f13675c;

    public C0970w1(int i, C0517k2 c0517k2, int i2) {
        this.f13673a = i;
        this.f13674b = c0517k2;
        this.f13675c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f13673a);
        this.f13674b.f6481a.performAction(this.f13675c, bundle);
    }
}
