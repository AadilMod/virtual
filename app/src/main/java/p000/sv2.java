package p000;

import java.net.URI;

/* JADX INFO: loaded from: classes.dex */
public final class sv2 implements tv2 {

    /* JADX INFO: renamed from: a */
    public final URI f12127a;

    public sv2(URI uri) {
        uri.getClass();
        this.f12127a = uri;
    }

    @Override // p000.tv2
    /* JADX INFO: renamed from: a */
    public final za0 mo7095a(wp1 wp1Var, tp1 tp1Var) {
        ((ab0) wp1Var).getClass();
        URI uri = this.f12127a;
        if (!"dns".equals(uri.getScheme())) {
            return null;
        }
        String path = uri.getPath();
        wx0.m8388l(path, "targetPath");
        wx0.m8386j(path.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", path, uri);
        String strSubstring = path.substring(1);
        uri.getAuthority();
        return new za0(strSubstring, tp1Var, x01.f14184p, new hk2(), ab0.f152a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sv2)) {
            return false;
        }
        return this.f12127a.equals(((sv2) obj).f12127a);
    }

    public final int hashCode() {
        return this.f12127a.hashCode();
    }

    public final String toString() {
        return this.f12127a.toString();
    }
}
