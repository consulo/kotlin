package com.intellij.find.findUsages;

// consulo.kotlin.compat.find.AbstractFindUsagesDialog (Consulo has no AWT find dialogs; never shown)
@SuppressWarnings("all")
public abstract class AbstractFindUsagesDialog {
    protected final com.intellij.openapi.project.Project myProject = null;
    protected final com.intellij.find.findUsages.FindUsagesOptions myFindUsagesOptions = null;
    protected com.intellij.ui.StateRestoringCheckBox myCbToSearchForTextOccurrences;
    public final com.intellij.openapi.project.Project getProject() { return null; }
    protected void init() { }
    protected abstract javax.swing.JPanel createFindWhatPanel();
    protected void addUsagesOptions(javax.swing.JPanel optionsPanel) { }
    protected void update() { }
    protected void setOKActionEnabled(boolean enabled) { }
    protected boolean isOKActionEnabled() { return true; }
    protected boolean shouldDoOkAction() { return true; }
    protected void doOKAction() { }
    public javax.swing.JComponent getPreferredFocusedControl() { return null; }
    public void calcFindUsagesOptions(com.intellij.find.findUsages.FindUsagesOptions options) { }
}
