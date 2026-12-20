package com.intellij.psi.search;

// consulo.kotlin.compat.psi.BoundedSearchScope
@SuppressWarnings("all")
public interface BoundedSearchScope {
    com.intellij.psi.search.GlobalSearchScope getBoundingScope();
}
