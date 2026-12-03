package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class qd0 extends View {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC0073bk f10872a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd0(RunnableC0073bk runnableC0073bk, Context context) {
        super(context);
        this.f10872a = runnableC0073bk;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.f10872a.run();
    }
}
