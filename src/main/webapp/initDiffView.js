(function () {
    var toggle = document.getElementById("toggleView");
    if (!toggle) {
        return;
    }

    // Measure the collapsible sections before hiding the side-by-side view.
    if (document.querySelector(".collapseButton")) {
        initCollapseDiv();
    }
    init_sideBySide_singleLine_views();
    toggle.addEventListener("click", toggleSideBySide_SingleLine);
})();
