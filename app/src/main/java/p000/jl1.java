package p000;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class jl1 extends FrameLayout implements InterfaceC0434hs {

    /* JADX INFO: renamed from: a */
    public final CollapsibleActionView f6251a;

    /* JADX WARN: Multi-variable type inference failed */
    public jl1(View view) {
        super(view.getContext());
        this.f6251a = (CollapsibleActionView) view;
        addView(view);
    }
}
