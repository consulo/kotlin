package consulo.kotlin.compat.psi;

import consulo.language.psi.scope.GlobalSearchScope;

/** IntelliJ's {@code BoundedSearchScope}: a scope that names a cheaper scope containing it (a hint, unused by Consulo). */
public interface BoundedSearchScope {
    GlobalSearchScope getBoundingScope();
}
