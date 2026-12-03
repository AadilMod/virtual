package p000;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: s7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDialogC0827s7 extends DialogC0738pu implements InterfaceC0060b7 {

    /* JADX INFO: renamed from: e */
    public LayoutInflaterFactory2C0752q7 f11850e;

    /* JADX INFO: renamed from: f */
    public final C0790r7 f11851f;

    /* JADX WARN: Type inference failed for: r2v2, types: [r7] */
    public AbstractDialogC0827s7(Context context, int i) {
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        super(context, i2);
        this.f11851f = new oa1() { // from class: r7
            @Override // p000.oa1
            /* JADX INFO: renamed from: d */
            public final boolean mo5183d(KeyEvent keyEvent) {
                return this.f11386a.m7220f(keyEvent);
            }
        };
        AbstractC0450i7 abstractC0450i7M7219e = m7219e();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((LayoutInflaterFactory2C0752q7) abstractC0450i7M7219e).f10764Y = i;
        abstractC0450i7M7219e.mo3979b();
    }

    @Override // p000.DialogC0738pu, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m6591d();
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m7219e();
        layoutInflaterFactory2C0752q7.m6676u();
        ((ViewGroup) layoutInflaterFactory2C0752q7.f10746G.findViewById(android.R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C0752q7.f10781s.m5264a(layoutInflaterFactory2C0752q7.f10780r.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        m7219e().mo3980c();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return k61.m4673g(this.f11851f, getWindow().getDecorView(), this, keyEvent);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC0450i7 m7219e() {
        if (this.f11850e == null) {
            ExecutorC0376g7 executorC0376g7 = AbstractC0450i7.f5398a;
            this.f11850e = new LayoutInflaterFactory2C0752q7(getContext(), getWindow(), this, this);
        }
        return this.f11850e;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7220f(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m7219e();
        layoutInflaterFactory2C0752q7.m6676u();
        return layoutInflaterFactory2C0752q7.f10780r.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m7219e();
        if (layoutInflaterFactory2C0752q7.f10782t != null) {
            layoutInflaterFactory2C0752q7.m6680y();
            layoutInflaterFactory2C0752q7.f10782t.getClass();
            layoutInflaterFactory2C0752q7.m6681z(0);
        }
    }

    @Override // p000.DialogC0738pu, android.app.Dialog
    public void onCreate(Bundle bundle) {
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m7219e();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(layoutInflaterFactory2C0752q7.f10779q);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(layoutInflaterFactory2C0752q7);
        } else {
            layoutInflaterFrom.getFactory2();
        }
        super.onCreate(bundle);
        m7219e().mo3979b();
    }

    @Override // p000.DialogC0738pu, android.app.Dialog
    public final void onStop() {
        super.onStop();
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m7219e();
        layoutInflaterFactory2C0752q7.m6680y();
        v13 v13Var = layoutInflaterFactory2C0752q7.f10782t;
        if (v13Var != null) {
            v13Var.f13107t = false;
            ba0 ba0Var = v13Var.f13106s;
            if (ba0Var != null) {
                ba0Var.m998a();
            }
        }
    }

    @Override // p000.DialogC0738pu, android.app.Dialog
    public void setContentView(int i) {
        m6591d();
        m7219e().mo3982f(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        m7219e().mo3985j(getContext().getString(i));
    }

    @Override // p000.DialogC0738pu, android.app.Dialog
    public void setContentView(View view) {
        m6591d();
        m7219e().mo3983g(view);
    }

    @Override // p000.DialogC0738pu, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m6591d();
        m7219e().mo3984i(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m7219e().mo3985j(charSequence);
    }
}
